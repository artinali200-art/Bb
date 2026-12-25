package com.example.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class CefrLevel(
    val code: String,
    val unitNumber: Int,
    val titleEn: String,
    val titleKu: String,
    val subtitleEn: String,
    val subtitleKu: String
) {
    A1(
        "A1", 1, "Beginner", "سەرەتا",
        "Alphabet, first words, greetings & family",
        "ئەلفوبێ، یەکەم وشەکان، سڵاوکردن و خێزان"
    ),
    A2(
        "A2", 2, "Elementary", "بنەڕەتی",
        "Daily life, food, shopping & travel",
        "ژیانی ڕۆژانە، خواردن، بازاڕکردن و گەشت"
    ),
    B1(
        "B1", 3, "Intermediate", "ناوەند",
        "Stories, work, health & expressing ideas",
        "چیرۆک، کار، تەندروستی و دەربڕینی بیروڕا"
    ),
    B2(
        "B2", 4, "Upper-Intermediate", "ناوەندی باڵا",
        "Phrasal verbs, debate & modern media",
        "کردارە لێکدراوەکان، گفتوگۆ و میدیا"
    ),
    C1(
        "C1", 5, "Advanced", "پێشکەوتوو",
        "Idioms, academic writing & diplomacy",
        "ئیدیۆم، نووسینی ئەکادیمی و دیپلۆماسی"
    ),
    C2(
        "C2", 6, "Master", "شارەزا",
        "Rhetoric, subtle nuance & native fluency",
        "ڕەوانبێژی، وردەکاری و شارەزایی تەواو"
    )
}

data class AlphabetLetter(
    val upper: Char,
    val lower: Char,
    val nameEn: String,
    val soundSorani: String,
    val sampleWord: String,
    val sampleMeaningKu: String
)

data class DialogueLine(
    val speaker: String,
    val english: String,
    val sorani: String
)

data class VocabItem(
    val id: String,
    val english: String,
    val sorani: String,
    val ipa: String,
    val soraniPhonetic: String,
    val pronunciationTipEn: String,
    val pronunciationTipKu: String,
    val exampleEn: String,
    val exampleKu: String,
    val partOfSpeech: String
)

data class GrammarPoint(
    val titleEn: String,
    val titleKu: String,
    val explanationEn: String,
    val explanationKu: String,
    val pattern: String,
    val examples: List<Pair<String, String>>
)

enum class QuizType {
    MEANING_EN_TO_KU,
    MEANING_KU_TO_EN,
    AUDIO_LISTEN,
    FILL_BLANK
}

data class QuizQuestion(
    val id: String,
    val type: QuizType,
    val promptEn: String,
    val promptKu: String,
    val audioText: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationKu: String
)

sealed interface ExerciseStep {
    val stepId: String

    data class VocabIntro(
        override val stepId: String,
        val vocab: VocabItem
    ) : ExerciseStep

    data class PairMatch(
        override val stepId: String,
        val pairs: List<Pair<String, String>>
    ) : ExerciseStep

    data class WordBankBuild(
        override val stepId: String,
        val promptEn: String,
        val promptKu: String,
        val targetSentence: String,
        val wordTiles: List<String>,
        val audioText: String,
        val explanationKu: String
    ) : ExerciseStep

    data class AudioChoice(
        override val stepId: String,
        val promptEn: String,
        val promptKu: String,
        val audioText: String,
        val options: List<String>,
        val correctIndex: Int,
        val explanationEn: String,
        val explanationKu: String
    ) : ExerciseStep

    data class MultipleChoice(
        override val stepId: String,
        val promptEn: String,
        val promptKu: String,
        val audioText: String,
        val options: List<String>,
        val correctIndex: Int,
        val explanationEn: String,
        val explanationKu: String
    ) : ExerciseStep

    data class DialogueComplete(
        override val stepId: String,
        val speakerA: String,
        val lineAEn: String,
        val lineAKu: String,
        val speakerB: String,
        val promptReplyKu: String,
        val options: List<String>,
        val correctIndex: Int,
        val explanationKu: String
    ) : ExerciseStep
}

data class Lesson(
    val id: String,
    val level: CefrLevel,
    val order: Int,
    val titleEn: String,
    val titleKu: String,
    val subtitleEn: String,
    val subtitleKu: String,
    val durationMinutes: Int,
    val xpReward: Int,
    val vocab: List<VocabItem>,
    val grammarPoints: List<GrammarPoint>,
    val dialogue: List<DialogueLine> = emptyList(),
    val quiz: List<QuizQuestion>
)

data class SoundGuide(
    val id: String,
    val symbol: String,
    val titleEn: String,
    val titleKu: String,
    val soraniBridge: String,
    val mouthTipEn: String,
    val mouthTipKu: String,
    val practiceWords: List<Pair<String, String>>
)

data class MasteryRank(
    val titleEn: String,
    val titleKu: String
)

data class FunPhrase(
    val id: String,
    val categoryEn: String,
    val categoryKu: String,
    val english: String,
    val sorani: String,
    val pronunciationKu: String,
    val usageTipKu: String
)

data class AchievementBadge(
    val id: String,
    val titleEn: String,
    val titleKu: String,
    val unlocked: Boolean
)

data class StoryParagraph(
    val english: String,
    val sorani: String
)

data class ShortStory(
    val id: String,
    val level: CefrLevel,
    val titleEn: String,
    val titleKu: String,
    val summaryKu: String,
    val readMinutes: Int,
    val xpReward: Int,
    val paragraphs: List<StoryParagraph>,
    val questionEn: String,
    val questionKu: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationKu: String
)

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val totalXp: Long = 0L,
    val streakDays: Long = 1L,
    val preferredAccent: String = "US",
    val speechRate: Double = 1.0,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class LessonProgress(
    @DocumentId val id: String = "",
    val userId: String = "",
    val lessonId: String = "",
    val levelId: String = "A1",
    val bestScore: Long = 0L,
    val attempts: Long = 0L,
    val mastered: Boolean = false,
    @ServerTimestamp val completedAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class SavedCard(
    @DocumentId val id: String = "",
    val userId: String = "",
    val english: String = "",
    val sorani: String = "",
    val ipa: String = "",
    val soraniPhonetic: String = "",
    val levelId: String = "A1",
    val notes: String = "",
    val reviewCount: Long = 0L,
    val mastered: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
