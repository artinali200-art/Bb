package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.QuizQuestion
import com.example.model.QuizType
import com.example.ui.theme.CrimsonError
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.GoldStreak

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    titleEn: String,
    titleKu: String,
    questions: List<QuizQuestion>,
    xpReward: Int,
    accent: String,
    speakingText: String?,
    onSpeak: (text: String, slowMode: Boolean) -> Unit,
    onQuizCompleted: (scorePercent: Int, earnedXp: Int) -> Unit,
    onExit: () -> Unit
) {
    BackHandler(onBack = onExit)

    if (questions.isEmpty()) {
        onExit()
        return
    }

    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var hasSubmitted by remember { mutableStateOf(false) }
    var correctCount by remember { mutableIntStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }

    val currentQuestion = questions[currentIndex]

    LaunchedEffect(currentIndex, isFinished) {
        if (!isFinished && currentQuestion.type == QuizType.AUDIO_LISTEN) {
            onSpeak(currentQuestion.audioText, false)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = titleEn,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1
                        )
                        SoraniText(
                            text = titleKu,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onExit,
                        modifier = Modifier.testTag("quiz_exit_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Exit quiz"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (!isFinished) {
                    val progress = (currentIndex + 1).toFloat() / questions.size
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Question ${currentIndex + 1} of ${questions.size}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Score: $correctCount",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(8.dp))
                        )
                    }

                    val badgeLabel = when (currentQuestion.type) {
                        QuizType.MEANING_EN_TO_KU -> "English → Sorani Meaning"
                        QuizType.MEANING_KU_TO_EN -> "Sorani → English Meaning"
                        QuizType.AUDIO_LISTEN -> "Audio Listening Comprehension"
                        QuizType.FILL_BLANK -> "Grammar & Context"
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = badgeLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = currentQuestion.promptEn,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            SoraniText(
                                text = currentQuestion.promptKu,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )

                            AudioActionRow(
                                textToSpeak = currentQuestion.audioText,
                                currentlySpeaking = speakingText,
                                accentLabel = accent,
                                onSpeakNormal = { onSpeak(currentQuestion.audioText, false) },
                                onSpeakSlow = { onSpeak(currentQuestion.audioText, true) },
                                tagPrefix = "quiz_q"
                            )
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        currentQuestion.options.forEachIndexed { idx, optionText ->
                            val isSelected = selectedOption == idx
                            val isCorrectOption = idx == currentQuestion.correctIndex

                            val borderColor = when {
                                !hasSubmitted && isSelected -> MaterialTheme.colorScheme.primary
                                hasSubmitted && isCorrectOption -> EmeraldSuccess
                                hasSubmitted && isSelected && !isCorrectOption -> CrimsonError
                                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                            }
                            val containerColor = when {
                                hasSubmitted && isCorrectOption -> EmeraldSuccess.copy(alpha = 0.12f)
                                hasSubmitted && isSelected && !isCorrectOption -> CrimsonError.copy(alpha = 0.12f)
                                isSelected -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                                else -> MaterialTheme.colorScheme.surface
                            }

                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("quiz_option_$idx")
                                    .clickable(enabled = !hasSubmitted) {
                                        selectedOption = idx
                                    },
                                shape = RoundedCornerShape(14.dp),
                                color = containerColor,
                                border = BorderStroke(if (isSelected || (hasSubmitted && isCorrectOption)) 2.dp else 1.dp, borderColor)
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
                                    if (hasSubmitted && isCorrectOption) {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = "Correct",
                                            tint = EmeraldSuccess,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    } else if (hasSubmitted && isSelected) {
                                        Icon(
                                            imageVector = Icons.Filled.Close,
                                            contentDescription = "Incorrect",
                                            tint = CrimsonError,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    AnimatedVisibility(visible = hasSubmitted) {
                        val wasCorrect = selectedOption == currentQuestion.correctIndex
                        Surface(
                            color = if (wasCorrect) {
                                EmeraldSuccess.copy(alpha = 0.12f)
                            } else {
                                CrimsonError.copy(alpha = 0.12f)
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = if (wasCorrect) "Correct! / ئافەرین!" else "Not quite! / هەوڵبدەرەوە!",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (wasCorrect) EmeraldSuccess else CrimsonError,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = currentQuestion.explanationEn,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                SoraniText(
                                    text = currentQuestion.explanationKu,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    if (!hasSubmitted) {
                        Button(
                            onClick = {
                                if (selectedOption == currentQuestion.correctIndex) {
                                    correctCount++
                                }
                                hasSubmitted = true
                            },
                            enabled = selectedOption != null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("quiz_check_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Check Answer", style = MaterialTheme.typography.titleMedium)
                        }
                    } else {
                        Button(
                            onClick = {
                                if (currentIndex + 1 < questions.size) {
                                    currentIndex++
                                    selectedOption = null
                                    hasSubmitted = false
                                } else {
                                    val finalPercent = ((correctCount * 100f) / questions.size).toInt()
                                    val earned = ((xpReward * finalPercent) / 100f).toInt().coerceAtLeast(10)
                                    onQuizCompleted(finalPercent, earned)
                                    isFinished = true
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("quiz_next_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(
                                text = if (currentIndex + 1 < questions.size) "Next Question" else "Finish Quiz",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                } else {
                    val finalPercent = ((correctCount * 100f) / questions.size).toInt()
                    val mastered = finalPercent >= 70
                    val earnedXp = ((xpReward * finalPercent) / 100f).toInt().coerceAtLeast(10)

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.EmojiEvents,
                                contentDescription = null,
                                tint = if (mastered) GoldStreak else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(64.dp)
                            )
                            Text(
                                text = if (mastered) "Lesson Mastered!" else "Quiz Complete!",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            SoraniText(
                                text = if (mastered) {
                                    "پیرۆزە! ئەم وانەیەت بە سەرکەوتوویی تەواو کرد"
                                } else {
                                    "دەستخۆش! بەردەوام بە لە ڕاهێنان بۆ گەیشتن بە ٧٠٪ یان زیاتر"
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
                                    Text("Accuracy", style = MaterialTheme.typography.labelMedium)
                                    Text(
                                        text = "$finalPercent%",
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = if (mastered) EmeraldSuccess else MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("XP Earned", style = MaterialTheme.typography.labelMedium)
                                    Text(
                                        text = "+$earnedXp XP",
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = MaterialTheme.colorScheme.secondary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))
                            Button(
                                onClick = onExit,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("quiz_done_button")
                            ) {
                                Text("Back to Lessons")
                            }
                            OutlinedButton(
                                onClick = {
                                    currentIndex = 0
                                    selectedOption = null
                                    hasSubmitted = false
                                    correctCount = 0
                                    isFinished = false
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                            ) {
                                Text("Retry Quiz")
                            }
                        }
                    }
                }
            }
        }
    }
}
