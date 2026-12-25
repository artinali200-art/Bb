package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.CurriculumRepository
import com.example.ui.theme.CrimsonError
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.GoldStreak
import com.example.ui.theme.VioletSpark
import kotlinx.coroutines.delay

@Composable
fun WordBlitzGameScreen(
    onSpeak: (text: String, slowMode: Boolean) -> Unit,
    onGameFinished: (scorePercent: Int, earnedXp: Int) -> Unit,
    onExit: () -> Unit
) {
    BackHandler(onBack = onExit)

    val totalSeconds = 45
    var roundKey by remember { mutableIntStateOf(0) }
    var secondsLeft by remember(roundKey) { mutableIntStateOf(totalSeconds) }
    var score by remember(roundKey) { mutableIntStateOf(0) }
    var combo by remember(roundKey) { mutableIntStateOf(0) }
    var maxCombo by remember(roundKey) { mutableIntStateOf(0) }
    var totalAttempts by remember(roundKey) { mutableIntStateOf(0) }
    var totalMatches by remember(roundKey) { mutableIntStateOf(0) }
    var isGameOver by remember(roundKey) { mutableStateOf(false) }
    var resultRecorded by remember(roundKey) { mutableStateOf(false) }

    var poolIndex by remember(roundKey) { mutableIntStateOf(0) }
    val masterPool = remember(roundKey) { CurriculumRepository.getWordBlitzPairs(null, 40) }
    val activePairs = remember(roundKey, poolIndex) {
        val slice = masterPool.drop(poolIndex * 4).take(4)
        if (slice.size >= 2) slice else masterPool.shuffled().take(4)
    }

    val leftColumn = remember(activePairs) {
        activePairs.mapIndexed { idx, pair -> idx to pair.first }.shuffled()
    }
    val rightColumn = remember(activePairs) {
        activePairs.mapIndexed { idx, pair -> idx to pair.second }.shuffled()
    }
    val matchedIndices = remember(activePairs) { mutableStateListOf<Int>() }
    var selectedLeft by remember(activePairs) { mutableStateOf<Int?>(null) }
    var selectedRight by remember(activePairs) { mutableStateOf<Int?>(null) }
    var wrongFlash by remember { mutableStateOf(false) }

    LaunchedEffect(wrongFlash) {
        if (wrongFlash) {
            delay(320L)
            wrongFlash = false
        }
    }

    LaunchedEffect(roundKey, isGameOver) {
        while (!isGameOver && secondsLeft > 0) {
            delay(1000L)
            secondsLeft--
            if (secondsLeft <= 0) {
                isGameOver = true
            }
        }
    }

    LaunchedEffect(isGameOver) {
        if (isGameOver && !resultRecorded) {
            resultRecorded = true
            val accuracy = if (totalAttempts > 0) {
                ((totalMatches * 100f) / totalAttempts).toInt().coerceIn(0, 100)
            } else {
                0
            }
            val earnedXp = (score / 4).coerceIn(if (totalMatches > 0) 20 else 5, 160)
            onGameFinished(accuracy, earnedXp)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Arcade Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            IconButton(
                onClick = onExit,
                modifier = Modifier.testTag("blitz_close_button")
            ) {
                Icon(Icons.Filled.Close, contentDescription = "Close Word Blitz")
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Timer,
                            contentDescription = "Time left",
                            tint = if (secondsLeft <= 10) CrimsonError else VioletSpark,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "${secondsLeft}s",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (secondsLeft <= 10) CrimsonError else MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Bolt,
                            contentDescription = "Score",
                            tint = GoldStreak,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "$score pts",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = GoldStreak
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = { (secondsLeft.toFloat() / totalSeconds.toFloat()).coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(10.dp)),
                    color = if (secondsLeft <= 10) CrimsonError else VioletSpark,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }
        }

        if (isGameOver) {
            val accuracy = if (totalAttempts > 0) {
                ((totalMatches * 100f) / totalAttempts).toInt().coerceIn(0, 100)
            } else {
                0
            }
            val earnedXp = (score / 4).coerceIn(if (totalMatches > 0) 20 else 5, 160)

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 500.dp),
                    shape = RoundedCornerShape(24.dp),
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
                            modifier = Modifier.size(68.dp)
                        )
                        Text(
                            text = "Word Blitz Complete!",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        SoraniText(
                            text = "ئافەرین! $totalMatches جووتت بە خێرایی دۆزییەوە!",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("Score", style = MaterialTheme.typography.labelMedium)
                                Text(
                                    "$score",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = VioletSpark,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("Max Combo", style = MaterialTheme.typography.labelMedium)
                                Text(
                                    "${maxCombo}x",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = Color(0xFFF97316),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("XP Earned", style = MaterialTheme.typography.labelMedium)
                                Text(
                                    "+$earnedXp",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = GoldStreak,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Text(
                            text = "Accuracy: $accuracy%",
                            style = MaterialTheme.typography.labelLarge,
                            color = EmeraldSuccess,
                            fontWeight = FontWeight.Bold
                        )

                        Button(
                            onClick = { roundKey++ },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("blitz_play_again_button"),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = VioletSpark)
                        ) {
                            Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Play Again", fontWeight = FontWeight.Bold)
                        }

                        OutlinedButton(
                            onClick = onExit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("blitz_done_button"),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text("Back to Arena")
                        }
                    }
                }
            }
            return@Column
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.horizontalGradient(
                            listOf(VioletSpark, Color(0xFF9333EA))
                        )
                    )
                    .padding(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "45s Word Blitz!",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        SoraniText(
                            text = "بە خێرایی وشە ئینگلیزی و کوردییەکان بگونجێنە",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }

                    AnimatedVisibility(visible = combo >= 2) {
                        Surface(
                            color = GoldStreak,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.LocalFireDepartment,
                                    contentDescription = "Combo",
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "${combo}x",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    leftColumn.forEach { (idx, enWord) ->
                        val isMatched = idx in matchedIndices
                        val isSelected = selectedLeft == idx
                        BlitzTile(
                            text = enWord,
                            isRtl = false,
                            isMatched = isMatched,
                            isSelected = isSelected,
                            isWrongFlash = wrongFlash && isSelected,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                if (!isMatched) {
                                    onSpeak(enWord, false)
                                    selectedLeft = idx
                                    val r = selectedRight
                                    if (r != null) {
                                        totalAttempts++
                                        if (r == idx) {
                                            matchedIndices.add(idx)
                                            totalMatches++
                                            combo++
                                            if (combo > maxCombo) maxCombo = combo
                                            val multiplier = combo.coerceAtMost(4)
                                            score += 15 * multiplier
                                            selectedLeft = null
                                            selectedRight = null
                                            if (matchedIndices.size == activePairs.size) {
                                                poolIndex++
                                            }
                                        } else {
                                            combo = 0
                                            wrongFlash = true
                                            selectedLeft = null
                                            selectedRight = null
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
                    rightColumn.forEach { (idx, kuWord) ->
                        val isMatched = idx in matchedIndices
                        val isSelected = selectedRight == idx
                        BlitzTile(
                            text = kuWord,
                            isRtl = true,
                            isMatched = isMatched,
                            isSelected = isSelected,
                            isWrongFlash = wrongFlash && isSelected,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                if (!isMatched) {
                                    selectedRight = idx
                                    val l = selectedLeft
                                    if (l != null) {
                                        totalAttempts++
                                        if (l == idx) {
                                            matchedIndices.add(idx)
                                            totalMatches++
                                            combo++
                                            if (combo > maxCombo) maxCombo = combo
                                            val multiplier = combo.coerceAtMost(4)
                                            score += 15 * multiplier
                                            selectedLeft = null
                                            selectedRight = null
                                            if (matchedIndices.size == activePairs.size) {
                                                poolIndex++
                                            }
                                        } else {
                                            combo = 0
                                            wrongFlash = true
                                            selectedLeft = null
                                            selectedRight = null
                                        }
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BlitzTile(
    text: String,
    isRtl: Boolean,
    isMatched: Boolean,
    isSelected: Boolean,
    isWrongFlash: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val bgColor by animateColorAsState(
        targetValue = when {
            isMatched -> EmeraldSuccess.copy(alpha = 0.14f)
            isWrongFlash -> CrimsonError.copy(alpha = 0.16f)
            isSelected -> VioletSpark.copy(alpha = 0.16f)
            else -> MaterialTheme.colorScheme.surface
        },
        label = "blitzTileBg"
    )
    val borderColor = when {
        isMatched -> EmeraldSuccess
        isWrongFlash -> CrimsonError
        isSelected -> VioletSpark
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 56.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(enabled = !isMatched, onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = bgColor,
        border = BorderStroke(if (isSelected || isMatched) 2.dp else 1.dp, borderColor)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 10.dp),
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
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    color = if (isMatched) EmeraldSuccess else MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
