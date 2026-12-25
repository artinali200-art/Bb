package com.example.data

import com.example.model.AchievementBadge
import com.example.model.AlphabetLetter
import com.example.model.CefrLevel
import com.example.model.ExerciseStep
import com.example.model.FunPhrase
import com.example.model.Lesson
import com.example.model.MasteryRank
import com.example.model.QuizQuestion
import com.example.model.QuizType
import com.example.model.ShortStory
import com.example.model.SoundGuide
import java.util.Calendar

object CurriculumRepository {

    val allLessons: List<Lesson> by lazy {
        val raw = CurriculumBeginnerIntermediate.lessons +
            CurriculumAdvancedMaster.lessons +
            CurriculumExtraContent.extraLessons
        raw.map { lesson ->
            if (lesson.dialogue.isEmpty()) {
                val extraDialogue = CurriculumExtraContent.extraDialoguesByLessonId[lesson.id]
                if (extraDialogue != null) lesson.copy(dialogue = extraDialogue) else lesson
            } else {
                lesson
            }
        }.sortedBy { it.order }
    }

    val soundGuides: List<SoundGuide>
        get() = CurriculumAdvancedMaster.soundGuides

    val alphabetLetters: List<AlphabetLetter>
        get() = CurriculumExtraContent.alphabetLetters

    val funPhrases: List<FunPhrase>
        get() = CurriculumFunExtras.funPhrases

    val allStories: List<ShortStory>
        get() = CurriculumStories.allStories

    fun getStoryById(storyId: String): ShortStory? {
        return allStories.find { it.id == storyId }
    }

    fun getDailySpark(dayOffset: Int = 0): FunPhrase {
        val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        val idx = (dayOfYear + dayOffset).mod(funPhrases.size)
        return funPhrases[idx]
    }

    fun getAchievements(
        totalXp: Long,
        masteredCount: Int,
        streakDays: Long,
        savedCardsCount: Int
    ): List<AchievementBadge> {
        return listOf(
            AchievementBadge("first_crown", "First Crown", "یەکەم تاج", masteredCount >= 1),
            AchievementBadge("xp_150", "150 XP Spark", "١٥٠ خاڵ", totalXp >= 150L),
            AchievementBadge("collector", "Word Collector", "کۆکەرەوەی وشە", savedCardsCount >= 5),
            AchievementBadge("streak_3", "On Fire", "گڕوتینی خوێندن", streakDays >= 2L || masteredCount >= 3),
            AchievementBadge("half_way", "Rising Star", "ئەستێرەی گەش", masteredCount >= 9),
            AchievementBadge("master_all", "Sorani Master", "مامۆستای تەواو", masteredCount >= 16)
        )
    }

    fun getWordBlitzPairs(level: CefrLevel? = null, count: Int = 20): List<Pair<String, String>> {
        val pool = lessonsForLevel(level)
            .flatMap { it.vocab }
            .map { it.english to it.sorani }
            .distinctBy { it.first.lowercase() }
        return pool.shuffled().take(count)
    }

    fun lessonsForLevel(level: CefrLevel?): List<Lesson> {
        return if (level == null) allLessons else allLessons.filter { it.level == level }
    }

    fun getLessonById(lessonId: String): Lesson? {
        return allLessons.find { it.id == lessonId }
    }

    fun getMasteryRank(masteredCount: Int): MasteryRank {
        return when {
            masteredCount >= 16 -> MasteryRank("English Master", "مامۆستا و شارەزای ئینگلیزی")
            masteredCount >= 12 -> MasteryRank("Advanced Strategist", "شارەزای پێشکەوتوو")
            masteredCount >= 9 -> MasteryRank("Upper-Intermediate Pro", "پێشکەوتووی ناوەندی باڵا")
            masteredCount >= 6 -> MasteryRank("Intermediate Speaker", "گفتوگۆکەری ناوەند")
            masteredCount >= 3 -> MasteryRank("Elementary Explorer", "فێرخوازی بنەڕەتی")
            else -> MasteryRank("Beginner Explorer", "فێرخوازی سەرەتایی")
        }
    }

    fun buildMixedChallengeQuiz(level: CefrLevel? = null, maxQuestions: Int = 8): List<QuizQuestion> {
        val pool = lessonsForLevel(level).flatMap { it.quiz }
        return pool.shuffled().take(maxQuestions)
    }

    /**
     * Generates a rich Duolingo-style interactive lesson flow:
     * 1. New Word Intros (with Sorani phonetics & audio)
     * 2. Tap-the-Pairs Matching (English <-> Kurdish Sorani)
     * 3. Word-Bank Sentence Builders (from grammar/vocab examples)
     * 4. Audio Listening & Multiple Choice Challenges
     */
    fun buildDuolingoSession(lesson: Lesson): List<ExerciseStep> {
        val steps = mutableListOf<ExerciseStep>()

        // 1. Introduce first two vocabulary items
        lesson.vocab.take(2).forEachIndexed { idx, vocab ->
            steps.add(
                ExerciseStep.VocabIntro(
                    stepId = "${lesson.id}_intro_$idx",
                    vocab = vocab
                )
            )
        }

        // 2. Pair matching exercise across lesson vocabulary
        val matchPairs = lesson.vocab.take(4).map { it.english to it.sorani }
        if (matchPairs.size >= 2) {
            steps.add(
                ExerciseStep.PairMatch(
                    stepId = "${lesson.id}_match",
                    pairs = matchPairs
                )
            )
        }

        // 3. Introduce third vocab item if available
        lesson.vocab.getOrNull(2)?.let { thirdVocab ->
            steps.add(
                ExerciseStep.VocabIntro(
                    stepId = "${lesson.id}_intro_2",
                    vocab = thirdVocab
                )
            )
        }

        // 4. First Word-Bank Sentence Builder from grammar or vocab example
        val firstExample = lesson.grammarPoints.firstOrNull()?.examples?.firstOrNull()
            ?: lesson.vocab.firstOrNull()?.let { it.exampleEn to it.exampleKu }
        firstExample?.let { (enSentence, kuSentence) ->
            buildWordBankStep(
                stepId = "${lesson.id}_wordbank_1",
                enSentence = enSentence,
                kuSentence = kuSentence
            )?.let { steps.add(it) }
        }

        // 5. Quiz steps (Audio Listening + Multiple Choice)
        lesson.quiz.forEach { q ->
            if (q.type == QuizType.AUDIO_LISTEN) {
                steps.add(
                    ExerciseStep.AudioChoice(
                        stepId = "${lesson.id}_${q.id}",
                        promptEn = q.promptEn,
                        promptKu = q.promptKu,
                        audioText = q.audioText,
                        options = q.options,
                        correctIndex = q.correctIndex,
                        explanationEn = q.explanationEn,
                        explanationKu = q.explanationKu
                    )
                )
            } else {
                steps.add(
                    ExerciseStep.MultipleChoice(
                        stepId = "${lesson.id}_${q.id}",
                        promptEn = q.promptEn,
                        promptKu = q.promptKu,
                        audioText = q.audioText,
                        options = q.options,
                        correctIndex = q.correctIndex,
                        explanationEn = q.explanationEn,
                        explanationKu = q.explanationKu
                    )
                )
            }
        }

        // 6. Interactive Dialogue Completion step if lesson has a 2+ line dialogue
        if (lesson.dialogue.size >= 2) {
            val lineA = lesson.dialogue[0]
            val lineB = lesson.dialogue[1]
            val distractorLines = allLessons
                .filter { it.id != lesson.id }
                .flatMap { it.dialogue }
                .map { it.english }
                .filter { it != lineB.english && it.length <= 75 }
                .distinct()
                .shuffled()
                .take(2)
            if (distractorLines.size == 2) {
                val options = (listOf(lineB.english) + distractorLines).shuffled()
                steps.add(
                    ExerciseStep.DialogueComplete(
                        stepId = "${lesson.id}_dialogue_complete",
                        speakerA = lineA.speaker,
                        lineAEn = lineA.english,
                        lineAKu = lineA.sorani,
                        speakerB = lineB.speaker,
                        promptReplyKu = lineB.sorani,
                        options = options,
                        correctIndex = options.indexOf(lineB.english),
                        explanationKu = "وەڵامی گونجاو: ${lineB.english}"
                    )
                )
            }
        }

        // 7. Second Word-Bank Sentence Builder from dialogue or second vocab example for extra mastery
        val secondExample = lesson.dialogue.lastOrNull()?.let { it.english to it.sorani }
            ?: lesson.vocab.getOrNull(1)?.let { it.exampleEn to it.exampleKu }
        if (secondExample != null && secondExample.first != firstExample?.first) {
            buildWordBankStep(
                stepId = "${lesson.id}_wordbank_2",
                enSentence = secondExample.first,
                kuSentence = secondExample.second
            )?.let { steps.add(it) }
        }

        return steps
    }

    private fun buildWordBankStep(
        stepId: String,
        enSentence: String,
        kuSentence: String
    ): ExerciseStep.WordBankBuild? {
        val cleanTokens = enSentence
            .replace(".", "")
            .replace("!", "")
            .replace("?", "")
            .replace(",", "")
            .replace("—", "")
            .trim()
            .split(Regex("\\s+"))
            .filter { it.isNotBlank() }

        if (cleanTokens.size !in 3..10) return null
        val distractors = listOf("always", "yesterday", "maybe")
            .filter { d -> cleanTokens.none { it.equals(d, ignoreCase = true) } }
            .take(2)
        val tiles = (cleanTokens + distractors).shuffled()

        return ExerciseStep.WordBankBuild(
            stepId = stepId,
            promptEn = "Tap the words to translate into English",
            promptKu = kuSentence,
            targetSentence = cleanTokens.joinToString(" "),
            wordTiles = tiles,
            audioText = enSentence,
            explanationKu = "ڕستە دروستەکە: $enSentence"
        )
    }
}
