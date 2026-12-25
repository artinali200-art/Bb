package com.example.ui

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Abc
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CurriculumRepository
import com.example.model.AlphabetLetter
import com.example.model.SoundGuide
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.GoldStreak
import com.example.ui.theme.IpaMonoFamily

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AudioLabTabScreen(
    accent: String,
    ttsReady: Boolean,
    speakingText: String?,
    onChangeAccent: (String) -> Unit,
    onSpeak: (text: String, slowMode: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var customPhrase by rememberSaveable {
        mutableStateOf("Thank you for teaching me English!")
    }
    val alphabetLetters = CurriculumRepository.alphabetLetters
    var selectedLetterChar by rememberSaveable { mutableStateOf("A") }
    val selectedLetter = remember(selectedLetterChar, alphabetLetters) {
        alphabetLetters.find { it.upper.toString() == selectedLetterChar } ?: alphabetLetters.first()
    }

    var recognizedSpeech by rememberSaveable { mutableStateOf<String?>(null) }
    var speechFeedbackEn by rememberSaveable { mutableStateOf<String?>(null) }
    var speechFeedbackKu by rememberSaveable { mutableStateOf<String?>(null) }
    var speechMatched by rememberSaveable { mutableStateOf<Boolean?>(null) }

    val speechLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val matches = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            val spoken = matches?.firstOrNull()?.trim().orEmpty()
            if (spoken.isNotBlank()) {
                recognizedSpeech = spoken
                val ratio = computeWordMatchRatio(target = customPhrase, spoken = spoken)
                if (ratio >= 0.7f) {
                    speechMatched = true
                    speechFeedbackEn = "Great pronunciation! (${(ratio * 100).toInt()}% match)"
                    speechFeedbackKu = "ئافەرین! گۆکردنەکەت زۆر باشە."
                } else {
                    speechMatched = false
                    speechFeedbackEn = "Close! Listen slowly and try once more. (${(ratio * 100).toInt()}% match)"
                    speechFeedbackKu = "زۆر نزیک بوو! جارێکی تر بە هێواشی گوێ بگرە و دووبارەی بکەرەوە."
                }
            }
        }
    }

    val trickySamples = listOf(
        "Through",
        "Wednesday",
        "Comfortable",
        "Schedule",
        "Pronunciation",
        "Quintessential"
    )

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Live Audio Pronunciation Studio + Speaking Practice
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.RecordVoiceOver,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Column {
                            Text(
                                text = "Live Audio & Speaking Studio",
                                style = MaterialTheme.typography.titleLarge
                            )
                            SoraniText(
                                text = "تاقیگەی ڕاستەوخۆی دەنگ و قسەکردن",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Accent:",
                            style = MaterialTheme.typography.labelLarge
                        )
                        FilterChip(
                            selected = accent == "US",
                            onClick = { onChangeAccent("US") },
                            label = { Text("American (US)") },
                            modifier = Modifier.testTag("lab_accent_us")
                        )
                        FilterChip(
                            selected = accent == "UK",
                            onClick = { onChangeAccent("UK") },
                            label = { Text("British (UK)") },
                            modifier = Modifier.testTag("lab_accent_uk")
                        )
                    }

                    OutlinedTextField(
                        value = customPhrase,
                        onValueChange = {
                            customPhrase = it
                            recognizedSpeech = null
                            speechFeedbackEn = null
                            speechFeedbackKu = null
                            speechMatched = null
                        },
                        label = { Text("Type any English word or sentence") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("custom_tts_input"),
                        maxLines = 3
                    )

                    if (!ttsReady) {
                        Text(
                            text = "Initializing audio voice engine...",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    AudioActionRow(
                        textToSpeak = customPhrase,
                        currentlySpeaking = speakingText,
                        accentLabel = accent,
                        onSpeakNormal = { onSpeak(customPhrase, false) },
                        onSpeakSlow = { onSpeak(customPhrase, true) },
                        tagPrefix = "lab_custom"
                    )

                    // Speaking & Shadowing Check
                    Button(
                        onClick = {
                            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                                putExtra(
                                    RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                                )
                                putExtra(
                                    RecognizerIntent.EXTRA_LANGUAGE,
                                    if (accent == "UK") "en-GB" else "en-US"
                                )
                                putExtra(RecognizerIntent.EXTRA_PROMPT, "Say: $customPhrase")
                            }
                            val canRecognize = context.packageManager.resolveActivity(intent, 0) != null
                            if (canRecognize) {
                                try {
                                    speechLauncher.launch(intent)
                                } catch (_: ActivityNotFoundException) {
                                    speechMatched = null
                                    recognizedSpeech = null
                                    speechFeedbackEn = "Shadowing Mode: Listen closely and repeat aloud after the voice."
                                    speechFeedbackKu = "دۆخی دووبارەکردنەوە: بە وردی گوێ بگرە و بە دەنگی بەرز دووبارەی بکەرەوە."
                                    onSpeak(customPhrase, true)
                                }
                            } else {
                                speechMatched = null
                                recognizedSpeech = null
                                speechFeedbackEn = "Shadowing Mode: Voice check unavailable here — listen slowly and repeat aloud."
                                speechFeedbackKu = "دۆخی دووبارەکردنەوە: پشکنینی دەنگ لەم ئامێرەدا نییە — گوێ بگرە و لەگەڵیدا بڵێرەوە."
                                onSpeak(customPhrase, true)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = 48.dp)
                            .testTag("speak_practice_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondary,
                            contentColor = MaterialTheme.colorScheme.onSecondary
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Mic,
                            contentDescription = "Practice speaking phrase",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Speak & Check • ڕاهێنانی قسەکردن")
                    }

                    if (speechFeedbackEn != null) {
                        val containerTint = when (speechMatched) {
                            true -> EmeraldSuccess.copy(alpha = 0.14f)
                            false -> GoldStreak.copy(alpha = 0.18f)
                            null -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                        }
                        Surface(
                            color = containerTint,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                if (recognizedSpeech != null) {
                                    Text(
                                        text = "You said: \"$recognizedSpeech\"",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    if (speechMatched == true) {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = null,
                                            tint = EmeraldSuccess,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                    Text(
                                        text = speechFeedbackEn.orEmpty(),
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                                if (speechFeedbackKu != null) {
                                    SoraniText(
                                        text = speechFeedbackKu.orEmpty(),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }

                    Text(
                        text = "Quick tricky words:",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        trickySamples.forEach { sample ->
                            AssistChip(
                                onClick = {
                                    customPhrase = sample
                                    onSpeak(sample, false)
                                },
                                label = { Text(sample) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Speak $sample",
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            )
                        }
                    }
                }
            }
        }

        // 2. Interactive A-Z Alphabet & Phonics Explorer
        item {
            AlphabetPhonicsExplorerCard(
                letters = alphabetLetters,
                selectedLetter = selectedLetter,
                speakingText = speakingText,
                onSelectLetter = { letter ->
                    selectedLetterChar = letter.upper.toString()
                    onSpeak("${letter.upper}. ${letter.sampleWord}", false)
                },
                onSpeakSampleSlow = { letter ->
                    onSpeak(letter.sampleWord, true)
                }
            )
        }

        // 3. Difficult Sounds for Sorani Speakers
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "English Sounds Guide for Sorani Speakers",
                    style = MaterialTheme.typography.titleLarge
                )
                SoraniText(
                    text = "ڕێنمایی دەنگە قورسەکانی ئینگلیزی بۆ کوردیزمانان",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        items(CurriculumRepository.soundGuides, key = { it.id }) { guide ->
            SoundGuideCard(
                guide = guide,
                speakingText = speakingText,
                onSpeakWord = { word -> onSpeak(word, true) }
            )
        }

        item {
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun AlphabetPhonicsExplorerCard(
    letters: List<AlphabetLetter>,
    selectedLetter: AlphabetLetter,
    speakingText: String?,
    onSelectLetter: (AlphabetLetter) -> Unit,
    onSpeakSampleSlow: (AlphabetLetter) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Abc,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp)
                )
                Column {
                    Text(
                        text = "Interactive A–Z Phonics Explorer",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    SoraniText(
                        text = "فێربوونی هەموو ٢٦ پیتی ئینگلیزی بە دەنگەوە",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(letters, key = { it.upper }) { letter ->
                    val isSelected = letter.upper == selectedLetter.upper
                    Surface(
                        color = if (isSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                        },
                        shape = RoundedCornerShape(12.dp),
                        border = if (isSelected) {
                            BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
                        } else {
                            null
                        },
                        modifier = Modifier
                            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                            .testTag("alphabet_tile_${letter.upper}")
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onSelectLetter(letter) }
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = "${letter.upper}${letter.lower}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.onPrimary
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                }
                            )
                        }
                    }
                }
            }

            Surface(
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "${selectedLetter.upper} ${selectedLetter.lower}",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = selectedLetter.nameEn,
                                style = MaterialTheme.typography.titleMedium.copy(fontFamily = IpaMonoFamily),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        SoraniText(
                            text = selectedLetter.soundSorani,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Example: ${selectedLetter.sampleWord}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            SoraniText(
                                text = "نموونە: ${selectedLetter.sampleMeaningKu}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        OutlinedButton(
                            onClick = { onSpeakSampleSlow(selectedLetter) },
                            modifier = Modifier
                                .defaultMinSize(minHeight = 48.dp)
                                .testTag("alphabet_speak_slow")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Hear ${selectedLetter.sampleWord}",
                                modifier = Modifier.size(18.dp),
                                tint = if (speakingText == selectedLetter.sampleWord) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                }
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Hear Slowly")
                        }
                    }
                }
            }
        }
    }
}

private fun computeWordMatchRatio(target: String, spoken: String): Float {
    val cleanTarget = target.lowercase().replace(Regex("[^a-z0-9\\s]"), "").split(Regex("\\s+")).filter { it.isNotBlank() }
    val cleanSpoken = spoken.lowercase().replace(Regex("[^a-z0-9\\s]"), "").split(Regex("\\s+")).filter { it.isNotBlank() }
    if (cleanTarget.isEmpty()) return 0f
    val spokenSet = cleanSpoken.toSet()
    val hits = cleanTarget.count { it in spokenSet }
    return hits.toFloat() / cleanTarget.size.toFloat()
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SoundGuideCard(
    guide: SoundGuide,
    speakingText: String?,
    onSpeakWord: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
                ) {
                    Text(
                        text = guide.symbol,
                        style = MaterialTheme.typography.titleLarge.copy(fontFamily = IpaMonoFamily),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = guide.titleEn,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    SoraniText(
                        text = guide.titleKu,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                SoraniText(
                    text = guide.soraniBridge,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(10.dp)
                )
            }

            Text(
                text = guide.mouthTipEn,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            SoraniText(
                text = guide.mouthTipKu,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = "Tap any word to hear it slowly:",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                guide.practiceWords.forEach { (englishWord, soraniNote) ->
                    val isPlaying = speakingText == englishWord
                    AssistChip(
                        onClick = { onSpeakWord(englishWord) },
                        label = {
                            Column(modifier = Modifier.padding(vertical = 2.dp)) {
                                Text(
                                    text = englishWord,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isPlaying) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                                )
                                SoraniText(
                                    text = soraniNote,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Hear $englishWord",
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    )
                }
            }
        }
    }
}
