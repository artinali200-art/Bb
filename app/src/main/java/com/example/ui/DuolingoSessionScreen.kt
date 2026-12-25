package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SlowMotionVideo
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.CurriculumRepository
import com.example.model.ExerciseStep
import com.example.model.Lesson
import com.example.model.VocabItem
import com.example.ui.theme.CrimsonError
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.GoldStreak
import com.example.ui.theme.IpaMonoFamily
import com.example.ui.theme.VioletSpark

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DuolingoSessionScreen(
    lesson: Lesson,
    accent: String,
    speakingText: String?,
    onSpeak: (text: String, slowMode: Boolean) -> Unit,
    onBookmarkVocab: (VocabItem) -> Unit,
    onSessionFinished: (scorePercent: Int, earnedXp: Int) -> Unit,
    onExit: () -> Unit
) {
    BackHandler(onBack = onExit)

    val steps = remember(lesson.id) { CurriculumRepository.buildDuolingoSession(lesson) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var hearts by remember { mutableIntStateOf(5) }
    var totalGraded by remember { mutableIntStateOf(0) }
    var totalCorrect by remember { mutableIntStateOf(0) }
    var combo by remember { mutableIntStateOf(0) }
    var maxCombo by remember { mutableIntStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }

    // Feedback dock state
    var hasChecked by remember { mutableStateOf(false) }
    var lastAnswerCorrect by remember { mutableStateOf(false) }
    var feedbackTitle by remember { mutableStateOf("") }
    var feedbackDetailEn by remember { mutableStateOf("") }
    var feedbackDetailKu by remember { mutableStateOf("") }

    // Step-specific interactive state
    var selectedChoiceIndex by remember(currentIndex) { mutableStateOf<Int?>(null) }

    // Word bank state
    val selectedWordIndices = remember(currentIndex) { mutableStateListOf<Int>() }

    // Pair match state
    val currentStep = steps.getOrNull(currentIndex)
    val shuffledLeft = remember(currentIndex) {
        if (currentStep is ExerciseStep.PairMatch) {
            currentStep.pairs.mapIndexed { idx, p -> idx to p.first }.shuffled()
        } else {
            emptyList()
        }
    }
    val shuffledRight = remember(currentIndex) {
        if (currentStep is ExerciseStep.PairMatch) {
            currentStep.pairs.mapIndexed { idx, p -> idx to p.second }.shuffled()
        } else {
            emptyList()
        }
    }
    val matchedPairIndices = remember(currentIndex) { mutableStateListOf<Int>() }
    var selectedLeftIdx by remember(currentIndex) { mutableStateOf<Int?>(null) }
    var selectedRightIdx by remember(currentIndex) { mutableStateOf<Int?>(null) }
    var pairMistakeOccurred by remember(currentIndex) { mutableStateOf(false) }

    // Auto-speak audio on VocabIntro, AudioChoice, or DialogueComplete
    LaunchedEffect(currentIndex, isFinished) {
        if (!isFinished && currentStep != null) {
            when (currentStep) {
                is ExerciseStep.VocabIntro -> onSpeak(currentStep.vocab.english, false)
                is ExerciseStep.AudioChoice -> onSpeak(currentStep.audioText, false)
                is ExerciseStep.DialogueComplete -> onSpeak(currentStep.lineAEn, false)
                else -> Unit
            }
        }
    }

    val animatedProgress by animateFloatAsState(
        targetValue = if (isFinished) 1f else (currentIndex + 1).toFloat() / steps.size.coerceAtLeast(1),
        label = "sessionProgress"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Duolingo Top Progress & Hearts Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            IconButton(
                onClick = onExit,
                modifier = Modifier.testTag("session_close_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = "Exit lesson"
                )
            }

            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier
                    .weight(1f)
                    .height(12.dp)
                    .clip(RoundedCornerShape(12.dp)),
                color = EmeraldSuccess,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )

            AnimatedVisibility(visible = combo >= 2 && !isFinished) {
                Surface(
                    color = GoldStreak,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LocalFireDepartment,
                            contentDescription = "Combo streak",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "${combo}x",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                    }
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.padding(end = 6.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Favorite,
                    contentDescription = "Hearts remaining",
                    tint = CrimsonError,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = "$hearts",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = CrimsonError
                )
            }
        }

        if (isFinished) {
            val accuracy = if (totalGraded > 0) ((totalCorrect * 100f) / totalGraded).toInt() else 100
            val comboBonus = (maxCombo * 5).coerceAtMost(35)
            val earnedXp = (((lesson.xpReward * accuracy) / 100f).toInt() + comboBonus).coerceAtLeast(25)
            SessionCompleteView(
                lesson = lesson,
                accuracy = accuracy,
                earnedXp = earnedXp,
                maxCombo = maxCombo,
                heartsLeft = hearts,
                onDone = onExit
            )
            return@Column
        }

        // Scrollable Exercise Stage
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                when (val step = currentStep) {
                    is ExerciseStep.VocabIntro -> {
                        VocabIntroStage(
                            vocab = step.vocab,
                            accent = accent,
                            speakingText = speakingText,
                            onSpeak = onSpeak,
                            onBookmark = { onBookmarkVocab(step.vocab) }
                        )
                    }

                    is ExerciseStep.PairMatch -> {
                        Text(
                            text = "Tap the matching pairs",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        SoraniText(
                            text = "وشە ئینگلیزییەکان بە واتا کوردییەکانیان ببەستەرەوە",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                shuffledLeft.forEach { (pairIdx, enText) ->
                                    val isMatched = pairIdx in matchedPairIndices
                                    val isSelected = selectedLeftIdx == pairIdx
                                    PairTile(
                                        text = enText,
                                        isRtl = false,
                                        isMatched = isMatched,
                                        isSelected = isSelected,
                                        onClick = {
                                            if (!isMatched && !hasChecked) {
                                                onSpeak(enText, false)
                                                selectedLeftIdx = pairIdx
                                                val rIdx = selectedRightIdx
                                                if (rIdx != null) {
                                                    if (rIdx == pairIdx) {
                                                        matchedPairIndices.add(pairIdx)
                                                        selectedLeftIdx = null
                                                        selectedRightIdx = null
                                                        if (matchedPairIndices.size == step.pairs.size) {
                                                            totalGraded++
                                                            if (!pairMistakeOccurred) {
                                                                totalCorrect++
                                                                combo++
                                                                if (combo > maxCombo) maxCombo = combo
                                                            } else {
                                                                combo = 0
                                                            }
                                                            hasChecked = true
                                                            lastAnswerCorrect = true
                                                            feedbackTitle = "ئافەرین! All pairs matched!"
                                                            feedbackDetailEn = "Great listening & vocabulary recall."
                                                            feedbackDetailKu = "هەموو جووتەکانت بە ڕاستی دۆزییەوە."
                                                        }
                                                    } else {
                                                        pairMistakeOccurred = true
                                                        combo = 0
                                                        if (hearts > 0) hearts--
                                                        selectedLeftIdx = null
                                                        selectedRightIdx = null
                                                    }
                                                }
                                            }
                                        }
                                    )
                                }
                            }

                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                shuffledRight.forEach { (pairIdx, kuText) ->
                                    val isMatched = pairIdx in matchedPairIndices
                                    val isSelected = selectedRightIdx == pairIdx
                                    PairTile(
                                        text = kuText,
                                        isRtl = true,
                                        isMatched = isMatched,
                                        isSelected = isSelected,
                                        onClick = {
                                            if (!isMatched && !hasChecked) {
                                                selectedRightIdx = pairIdx
                                                val lIdx = selectedLeftIdx
                                                if (lIdx != null) {
                                                    if (lIdx == pairIdx) {
                                                        matchedPairIndices.add(pairIdx)
                                                        selectedLeftIdx = null
                                                        selectedRightIdx = null
                                                        if (matchedPairIndices.size == step.pairs.size) {
                                                            totalGraded++
                                                            if (!pairMistakeOccurred) {
                                                                totalCorrect++
                                                                combo++
                                                                if (combo > maxCombo) maxCombo = combo
                                                            } else {
                                                                combo = 0
                                                            }
                                                            hasChecked = true
                                                            lastAnswerCorrect = true
                                                            feedbackTitle = "ئافەرین! All pairs matched!"
                                                            feedbackDetailEn = "Great listening & vocabulary recall."
                                                            feedbackDetailKu = "هەموو جووتەکانت بە ڕاستی دۆزییەوە."
                                                        }
                                                    } else {
                                                        pairMistakeOccurred = true
                                                        combo = 0
                                                        if (hearts > 0) hearts--
                                                        selectedLeftIdx = null
                                                        selectedRightIdx = null
                                                    }
                                                }
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }

                    is ExerciseStep.WordBankBuild -> {
                        Text(
                            text = step.promptEn,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )

                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                IconButton(
                                    onClick = { onSpeak(step.audioText, true) }
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Hear pronunciation hint",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                SoraniText(
                                    text = step.promptKu,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }

                        // Built Answer Tray
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            if (selectedWordIndices.isEmpty()) {
                                Text(
                                    text = "Tap words below to build the sentence...",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(18.dp)
                                )
                            } else {
                                FlowRow(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    selectedWordIndices.forEach { tileIdx ->
                                        val word = step.wordTiles[tileIdx]
                                        Surface(
                                            shape = RoundedCornerShape(12.dp),
                                            color = MaterialTheme.colorScheme.primaryContainer,
                                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                                            modifier = Modifier.clickable(enabled = !hasChecked) {
                                                selectedWordIndices.remove(tileIdx)
                                            }
                                        ) {
                                            Text(
                                                text = word,
                                                style = MaterialTheme.typography.titleSmall,
                                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Bottom Word Bank Pool
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            step.wordTiles.forEachIndexed { idx, word ->
                                val used = idx in selectedWordIndices
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (used) {
                                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                                    } else {
                                        MaterialTheme.colorScheme.surface
                                    },
                                    border = BorderStroke(
                                        1.5.dp,
                                        if (used) Color.Transparent else MaterialTheme.colorScheme.outline
                                    ),
                                    modifier = Modifier
                                        .testTag("word_tile_$idx")
                                        .clickable(enabled = !used && !hasChecked) {
                                            onSpeak(word, false)
                                            selectedWordIndices.add(idx)
                                        }
                                ) {
                                    Text(
                                        text = if (used) "     " else word,
                                        style = MaterialTheme.typography.titleSmall,
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                                    )
                                }
                            }
                        }
                    }

                    is ExerciseStep.AudioChoice -> {
                        Text(
                            text = "Tap what you hear",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        SoraniText(
                            text = step.promptKu,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Button(
                                onClick = { onSpeak(step.audioText, false) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(72.dp),
                                shape = RoundedCornerShape(18.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Play audio",
                                    modifier = Modifier.size(30.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "Listen ($accent)",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            OutlinedButton(
                                onClick = { onSpeak(step.audioText, true) },
                                modifier = Modifier.height(72.dp),
                                shape = RoundedCornerShape(18.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.SlowMotionVideo,
                                    contentDescription = "Slow audio",
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Slow")
                            }
                        }

                        ChoiceOptionsList(
                            options = step.options,
                            selectedIndex = selectedChoiceIndex,
                            correctIndex = step.correctIndex,
                            hasChecked = hasChecked,
                            onSelect = { idx ->
                                selectedChoiceIndex = idx
                                onSpeak(step.options[idx], false)
                            }
                        )
                    }

                    is ExerciseStep.MultipleChoice -> {
                        Text(
                            text = step.promptEn,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        SoraniText(
                            text = step.promptKu,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.primary
                        )

                        AudioActionRow(
                            textToSpeak = step.audioText,
                            currentlySpeaking = speakingText,
                            accentLabel = accent,
                            onSpeakNormal = { onSpeak(step.audioText, false) },
                            onSpeakSlow = { onSpeak(step.audioText, true) }
                        )

                        ChoiceOptionsList(
                            options = step.options,
                            selectedIndex = selectedChoiceIndex,
                            correctIndex = step.correctIndex,
                            hasChecked = hasChecked,
                            onSelect = { idx -> selectedChoiceIndex = idx }
                        )
                    }

                    is ExerciseStep.DialogueComplete -> {
                        Text(
                            text = "Complete the conversation",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        SoraniText(
                            text = "وەڵامی دروست بۆ گفتوگۆکە هەڵبژێرە",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        // Speaker A bubble
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                            ),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = step.speakerA,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = step.lineAEn,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    SoraniText(
                                        text = step.lineAKu,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                IconButton(onClick = { onSpeak(step.lineAEn, false) }) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Hear ${step.speakerA}",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }

                        // Speaker B prompt bubble
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "${step.speakerB} (Your reply):",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                SoraniText(
                                    text = step.promptReplyKu,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        ChoiceOptionsList(
                            options = step.options,
                            selectedIndex = selectedChoiceIndex,
                            correctIndex = step.correctIndex,
                            hasChecked = hasChecked,
                            onSelect = { idx ->
                                selectedChoiceIndex = idx
                                onSpeak(step.options[idx], false)
                            }
                        )
                    }

                    null -> Unit
                }
            }
        }

        // Bottom Duolingo Check / Continue Dock
        Surface(
            tonalElevation = 4.dp,
            color = when {
                hasChecked && lastAnswerCorrect -> EmeraldSuccess.copy(alpha = 0.14f)
                hasChecked && !lastAnswerCorrect -> CrimsonError.copy(alpha = 0.14f)
                else -> MaterialTheme.colorScheme.surface
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                AnimatedVisibility(visible = hasChecked) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = feedbackTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (lastAnswerCorrect) EmeraldSuccess else CrimsonError
                        )
                        if (feedbackDetailEn.isNotBlank()) {
                            Text(
                                text = feedbackDetailEn,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                        if (feedbackDetailKu.isNotBlank()) {
                            SoraniText(
                                text = feedbackDetailKu,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                val canProceedOrCheck = when (currentStep) {
                    is ExerciseStep.VocabIntro -> true
                    is ExerciseStep.PairMatch -> hasChecked
                    is ExerciseStep.WordBankBuild -> selectedWordIndices.isNotEmpty()
                    is ExerciseStep.AudioChoice -> selectedChoiceIndex != null
                    is ExerciseStep.MultipleChoice -> selectedChoiceIndex != null
                    is ExerciseStep.DialogueComplete -> selectedChoiceIndex != null
                    null -> false
                }

                val buttonLabel = when {
                    currentStep is ExerciseStep.VocabIntro -> "CONTINUE"
                    hasChecked -> "CONTINUE"
                    else -> "CHECK"
                }

                Button(
                    onClick = {
                        if (currentStep is ExerciseStep.VocabIntro || hasChecked) {
                            if (currentIndex + 1 < steps.size) {
                                currentIndex++
                                hasChecked = false
                                lastAnswerCorrect = false
                                feedbackTitle = ""
                                feedbackDetailEn = ""
                                feedbackDetailKu = ""
                            } else {
                                val accuracy = if (totalGraded > 0) {
                                    ((totalCorrect * 100f) / totalGraded).toInt()
                                } else {
                                    100
                                }
                                val comboBonus = (maxCombo * 5).coerceAtMost(35)
                                val earnedXp = (((lesson.xpReward * accuracy) / 100f).toInt() + comboBonus).coerceAtLeast(25)
                                onSessionFinished(accuracy, earnedXp)
                                isFinished = true
                            }
                        } else {
                            // Grade current interactive step
                            when (currentStep) {
                                is ExerciseStep.WordBankBuild -> {
                                    val built = selectedWordIndices.joinToString(" ") { currentStep.wordTiles[it] }
                                    val isRight = built.equals(currentStep.targetSentence, ignoreCase = true)
                                    totalGraded++
                                    if (isRight) {
                                        totalCorrect++
                                        combo++
                                        if (combo > maxCombo) maxCombo = combo
                                        onSpeak(currentStep.audioText, false)
                                    } else {
                                        combo = 0
                                        if (hearts > 0) hearts--
                                    }
                                    hasChecked = true
                                    lastAnswerCorrect = isRight
                                    feedbackTitle = if (isRight) "ئافەرین! Perfect sentence!" else "Correct sentence:"
                                    feedbackDetailEn = currentStep.targetSentence
                                    feedbackDetailKu = currentStep.explanationKu
                                }

                                is ExerciseStep.AudioChoice -> {
                                    val isRight = selectedChoiceIndex == currentStep.correctIndex
                                    totalGraded++
                                    if (isRight) {
                                        totalCorrect++
                                        combo++
                                        if (combo > maxCombo) maxCombo = combo
                                    } else {
                                        combo = 0
                                        if (hearts > 0) hearts--
                                    }
                                    hasChecked = true
                                    lastAnswerCorrect = isRight
                                    feedbackTitle = if (isRight) "ئافەرین! Spot on!" else "Correct: ${currentStep.options[currentStep.correctIndex]}"
                                    feedbackDetailEn = currentStep.explanationEn
                                    feedbackDetailKu = currentStep.explanationKu
                                }

                                is ExerciseStep.MultipleChoice -> {
                                    val isRight = selectedChoiceIndex == currentStep.correctIndex
                                    totalGraded++
                                    if (isRight) {
                                        totalCorrect++
                                        combo++
                                        if (combo > maxCombo) maxCombo = combo
                                    } else {
                                        combo = 0
                                        if (hearts > 0) hearts--
                                    }
                                    hasChecked = true
                                    lastAnswerCorrect = isRight
                                    feedbackTitle = if (isRight) "ئافەرین! Great job!" else "Correct: ${currentStep.options[currentStep.correctIndex]}"
                                    feedbackDetailEn = currentStep.explanationEn
                                    feedbackDetailKu = currentStep.explanationKu
                                }

                                is ExerciseStep.DialogueComplete -> {
                                    val isRight = selectedChoiceIndex == currentStep.correctIndex
                                    totalGraded++
                                    if (isRight) {
                                        totalCorrect++
                                        combo++
                                        if (combo > maxCombo) maxCombo = combo
                                        onSpeak(currentStep.options[currentStep.correctIndex], false)
                                    } else {
                                        combo = 0
                                        if (hearts > 0) hearts--
                                    }
                                    hasChecked = true
                                    lastAnswerCorrect = isRight
                                    feedbackTitle = if (isRight) "ئافەرین! Natural reply!" else "Best reply: ${currentStep.options[currentStep.correctIndex]}"
                                    feedbackDetailEn = currentStep.options[currentStep.correctIndex]
                                    feedbackDetailKu = currentStep.explanationKu
                                }

                                else -> Unit
                            }
                        }
                    },
                    enabled = canProceedOrCheck,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("session_primary_action"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = when {
                            hasChecked && !lastAnswerCorrect -> CrimsonError
                            else -> EmeraldSuccess
                        }
                    )
                ) {
                    Text(
                        text = buttonLabel,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }

    // Free practice refill when hearts hit 0 so learners never get blocked
    if (hearts == 0 && !isFinished) {
        AlertDialog(
            onDismissRequest = {},
            title = {
                Column {
                    Text("Out of Hearts!")
                    SoraniText(
                        text = "دڵەکانت تەواو بوون!",
                        style = MaterialTheme.typography.bodySmall,
                        color = CrimsonError
                    )
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Refill your hearts for free to keep practicing and master this lesson.")
                    SoraniText(
                        text = "دەتوانیت بە خۆڕایی دڵەکانت پڕ بکەیتەوە و بەردەوام بیت لە فێربوون.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = { hearts = 5 },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess)
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Refill 5 Hearts ❤️")
                }
            },
            dismissButton = {
                TextButton(onClick = onExit) {
                    Text("End Session")
                }
            }
        )
    }
}

@Composable
private fun VocabIntroStage(
    vocab: VocabItem,
    accent: String,
    speakingText: String?,
    onSpeak: (text: String, slowMode: Boolean) -> Unit,
    onBookmark: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = "NEW WORD • وشەی نوێ",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = vocab.english,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    SoraniText(
                        text = vocab.sorani,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                IconButton(onClick = onBookmark) {
                    Icon(
                        imageVector = Icons.Filled.BookmarkAdd,
                        contentDescription = "Save to flashcards",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = vocab.ipa,
                            style = MaterialTheme.typography.bodyMedium.copy(fontFamily = IpaMonoFamily)
                        )
                        SoraniText(
                            text = vocab.soraniPhonetic,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    Text(
                        text = vocab.pronunciationTipEn,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    SoraniText(
                        text = vocab.pronunciationTipKu,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            AudioActionRow(
                textToSpeak = vocab.english,
                currentlySpeaking = speakingText,
                accentLabel = accent,
                onSpeakNormal = { onSpeak(vocab.english, false) },
                onSpeakSlow = { onSpeak(vocab.english, true) }
            )

            Surface(
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(vocab.exampleEn, style = MaterialTheme.typography.bodyMedium)
                    SoraniText(
                        text = vocab.exampleKu,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun PairTile(
    text: String,
    isRtl: Boolean,
    isMatched: Boolean,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val bgColor = when {
        isMatched -> EmeraldSuccess.copy(alpha = 0.14f)
        isSelected -> MaterialTheme.colorScheme.primaryContainer
        else -> MaterialTheme.colorScheme.surface
    }
    val borderColor = when {
        isMatched -> EmeraldSuccess
        isSelected -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = !isMatched, onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = bgColor,
        border = BorderStroke(if (isSelected || isMatched) 2.dp else 1.dp, borderColor)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            if (isRtl) {
                SoraniText(
                    text = text,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    color = if (isMatched) EmeraldSuccess else MaterialTheme.colorScheme.onSurface
                )
            } else {
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    color = if (isMatched) EmeraldSuccess else MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
private fun ChoiceOptionsList(
    options: List<String>,
    selectedIndex: Int?,
    correctIndex: Int,
    hasChecked: Boolean,
    onSelect: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        options.forEachIndexed { idx, optionText ->
            val isSelected = selectedIndex == idx
            val isCorrect = idx == correctIndex
            val borderColor = when {
                !hasChecked && isSelected -> MaterialTheme.colorScheme.primary
                hasChecked && isCorrect -> EmeraldSuccess
                hasChecked && isSelected && !isCorrect -> CrimsonError
                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
            }
            val bgColor = when {
                hasChecked && isCorrect -> EmeraldSuccess.copy(alpha = 0.14f)
                hasChecked && isSelected && !isCorrect -> CrimsonError.copy(alpha = 0.14f)
                isSelected -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                else -> MaterialTheme.colorScheme.surface
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("session_option_$idx")
                    .clickable(enabled = !hasChecked) { onSelect(idx) },
                shape = RoundedCornerShape(14.dp),
                color = bgColor,
                border = BorderStroke(if (isSelected || (hasChecked && isCorrect)) 2.dp else 1.dp, borderColor)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = optionText,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                        modifier = Modifier.weight(1f)
                    )
                    if (hasChecked && isCorrect) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = "Correct",
                            tint = EmeraldSuccess,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SessionCompleteView(
    lesson: Lesson,
    accuracy: Int,
    earnedXp: Int,
    maxCombo: Int,
    heartsLeft: Int,
    onDone: () -> Unit
) {
    val mastered = accuracy >= 70
    val confettiTransition = rememberInfiniteTransition(label = "confetti")
    val confettiShift by confettiTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confettiFall"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        if (mastered) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val confettiColors = listOf(GoldStreak, EmeraldSuccess, VioletSpark, CrimsonError, Color(0xFF0EA5E9))
                for (i in 0 until 28) {
                    val x = ((i * 73) % 100) / 100f * size.width
                    val startY = ((i * 41) % 100) / 100f * size.height
                    val y = (startY + confettiShift * size.height) % size.height
                    val radius = if (i % 2 == 0) 7.dp.toPx() else 5.dp.toPx()
                    drawCircle(
                        color = confettiColors[i % confettiColors.size].copy(alpha = 0.72f),
                        radius = radius,
                        center = Offset(x, y)
                    )
                }
            }
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 500.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.EmojiEvents,
                    contentDescription = null,
                    tint = GoldStreak,
                    modifier = Modifier.size(72.dp)
                )
                Text(
                    text = if (mastered) "Lesson Complete!" else "Good Practice!",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                SoraniText(
                    text = if (mastered) {
                        "ئافەرین! وانەی \"${lesson.titleKu}\" بە سەرکەوتوویی تەواو بوو"
                    } else {
                        "دەستخۆش! بەردەوام بە تا دەگەیتە ٧٠٪ یان زیاتر"
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("XP Earned", style = MaterialTheme.typography.labelMedium)
                        Text(
                            "+$earnedXp",
                            style = MaterialTheme.typography.headlineSmall,
                            color = GoldStreak,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Accuracy", style = MaterialTheme.typography.labelMedium)
                        Text(
                            "$accuracy%",
                            style = MaterialTheme.typography.headlineSmall,
                            color = EmeraldSuccess,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Best Combo", style = MaterialTheme.typography.labelMedium)
                        Text(
                            "${maxCombo}x",
                            style = MaterialTheme.typography.headlineSmall,
                            color = VioletSpark,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Hearts", style = MaterialTheme.typography.labelMedium)
                        Text(
                            "$heartsLeft/5",
                            style = MaterialTheme.typography.headlineSmall,
                            color = CrimsonError,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))
                Button(
                    onClick = onDone,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("session_complete_continue"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess)
                ) {
                    Text(
                        text = "CONTINUE",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
