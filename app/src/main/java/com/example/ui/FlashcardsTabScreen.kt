package com.example.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.ViewList
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.SavedCard
import com.example.model.UiState
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.GoldStreak
import com.example.ui.theme.IpaMonoFamily

@Composable
fun FlashcardsTabScreen(
    savedCardsState: UiState<List<SavedCard>>,
    accent: String,
    speakingText: String?,
    onSpeak: (text: String, slowMode: Boolean) -> Unit,
    onAddCustomCard: (english: String, sorani: String, ipa: String, soraniPhonetic: String, notes: String) -> Unit,
    onToggleMastered: (cardId: String, mastered: Boolean) -> Unit,
    onDeleteCard: (cardId: String) -> Unit,
    modifier: Modifier = Modifier
) {
    var showAddDialog by remember { mutableStateOf(false) }
    var flipDeckMode by rememberSaveable { mutableStateOf(true) }

    Box(modifier = modifier.fillMaxSize()) {
        when (savedCardsState) {
            is UiState.Loading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
            is UiState.Error -> {
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = savedCardsState.message,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error,
                        textAlign = TextAlign.Center
                    )
                }
            }
            is UiState.Success -> {
                val cards = savedCardsState.data
                if (cards.isEmpty()) {
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Bookmarks,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(56.dp)
                        )
                        Text(
                            text = "No Saved Flashcards Yet",
                            style = MaterialTheme.typography.titleLarge,
                            textAlign = TextAlign.Center
                        )
                        SoraniText(
                            text = "هیچ وشەیەکت پاشەکەوت نەکردووە. دەتوانیت وشەکانی وانەکان پاشەکەوت بکەیت یان کارتی نوێ زیاد بکەیت!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    Column(modifier = Modifier.fillMaxSize()) {
                        val masteredCount = cards.count { it.mastered }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Study Deck (${cards.size})",
                                    style = MaterialTheme.typography.titleLarge
                                )
                                SoraniText(
                                    text = "$masteredCount دانە فێربوویت • ${cards.size - masteredCount} ماوە",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(
                                    selected = flipDeckMode,
                                    onClick = { flipDeckMode = true },
                                    label = { Text("Flip") },
                                    leadingIcon = {
                                        Icon(Icons.Filled.Style, contentDescription = null, modifier = Modifier.size(16.dp))
                                    },
                                    modifier = Modifier.testTag("flashcards_mode_flip")
                                )
                                FilterChip(
                                    selected = !flipDeckMode,
                                    onClick = { flipDeckMode = false },
                                    label = { Text("List") },
                                    leadingIcon = {
                                        Icon(Icons.Filled.ViewList, contentDescription = null, modifier = Modifier.size(16.dp))
                                    },
                                    modifier = Modifier.testTag("flashcards_mode_list")
                                )
                            }
                        }

                        if (flipDeckMode) {
                            FlipDeckStudyStage(
                                cards = cards,
                                accent = accent,
                                speakingText = speakingText,
                                onSpeak = onSpeak,
                                onToggleMastered = onToggleMastered,
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth()
                            )
                        } else {
                            LazyColumn(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth(),
                                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 92.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(cards, key = { it.id }) { card ->
                                    FlashcardItemCard(
                                        card = card,
                                        accent = accent,
                                        speakingText = speakingText,
                                        onSpeak = onSpeak,
                                        onToggleMastered = { onToggleMastered(card.id, !card.mastered) },
                                        onDelete = { onDeleteCard(card.id) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        ExtendedFloatingActionButton(
            onClick = { showAddDialog = true },
            icon = { Icon(Icons.Filled.Add, contentDescription = "Add flashcard") },
            text = { Text("Add Card") },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .testTag("add_flashcard_fab")
        )
    }

    if (showAddDialog) {
        AddFlashcardDialog(
            onDismiss = { showAddDialog = false },
            onSave = { en, ku, ipa, kuPhon, notes ->
                onAddCustomCard(en, ku, ipa, kuPhon, notes)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun FlipDeckStudyStage(
    cards: List<SavedCard>,
    accent: String,
    speakingText: String?,
    onSpeak: (text: String, slowMode: Boolean) -> Unit,
    onToggleMastered: (cardId: String, mastered: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var deckIndex by rememberSaveable { mutableIntStateOf(0) }
    val safeIndex = deckIndex.mod(cards.size)
    val card = cards[safeIndex]
    var isFlipped by remember(card.id, safeIndex) { mutableStateOf(false) }

    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 420),
        label = "flashcardFlip"
    )
    val density = LocalDensity.current.density

    Column(
        modifier = modifier.padding(start = 18.dp, end = 18.dp, top = 8.dp, bottom = 92.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Card ${safeIndex + 1} of ${cards.size}",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "Tap card to flip • کلیک بکە بۆ هەڵگێڕانەوە",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 12f * density
                }
                .testTag("flip_flashcard_surface")
                .clickable { isFlipped = !isFlipped },
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(
                1.5.dp,
                if (card.mastered) EmeraldSuccess else MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
            ),
            colors = CardDefaults.cardColors(
                containerColor = if (rotation <= 90f) {
                    MaterialTheme.colorScheme.surface
                } else {
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                }
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            if (rotation <= 90f) {
                // Front Side: English + IPA + Audio
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = card.levelId,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Icon(
                            imageVector = Icons.Filled.Flip,
                            contentDescription = "Flip card",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = card.english,
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center
                        )
                        if (card.ipa.isNotBlank()) {
                            Text(
                                text = card.ipa,
                                style = MaterialTheme.typography.titleMedium.copy(fontFamily = IpaMonoFamily),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        if (card.soraniPhonetic.isNotBlank()) {
                            SoraniText(
                                text = "خوێندنەوە: ${card.soraniPhonetic}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }

                    AudioActionRow(
                        textToSpeak = card.english,
                        currentlySpeaking = speakingText,
                        accentLabel = accent,
                        onSpeakNormal = { onSpeak(card.english, false) },
                        onSpeakSlow = { onSpeak(card.english, true) },
                        tagPrefix = "flip_card"
                    )
                }
            } else {
                // Back Side: Kurdish Sorani Meaning & Notes (rotated 180° back so text reads cleanly)
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer { rotationY = 180f }
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "KURDISH SORANI MEANING",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Icon(
                            imageVector = Icons.Filled.Flip,
                            contentDescription = "Flip card back",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SoraniText(
                            text = card.sorani,
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        if (card.notes.isNotBlank()) {
                            Surface(
                                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = card.notes,
                                    style = MaterialTheme.typography.bodyMedium,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }

                    Text(
                        text = card.english,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = {
                    if (card.mastered) {
                        onToggleMastered(card.id, false)
                    }
                    isFlipped = false
                    deckIndex++
                },
                modifier = Modifier
                    .weight(1f)
                    .defaultMinSize(minHeight = 48.dp)
                    .testTag("flip_deck_review_again"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Review Later")
            }

            Button(
                onClick = {
                    if (!card.mastered) {
                        onToggleMastered(card.id, true)
                    }
                    isFlipped = false
                    deckIndex++
                },
                modifier = Modifier
                    .weight(1f)
                    .defaultMinSize(minHeight = 48.dp)
                    .testTag("flip_deck_got_it"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess)
            ) {
                Icon(Icons.Filled.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Got It!", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun FlashcardItemCard(
    card: SavedCard,
    accent: String,
    speakingText: String?,
    onSpeak: (text: String, slowMode: Boolean) -> Unit,
    onToggleMastered: () -> Unit,
    onDelete: () -> Unit
) {
    var revealed by remember(card.id) { mutableStateOf(true) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { revealed = !revealed },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = if (card.mastered) BorderStroke(1.dp, EmeraldSuccess.copy(alpha = 0.45f)) else null,
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = if (card.mastered) GoldStreak.copy(alpha = 0.18f) else MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = card.levelId,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (card.mastered) GoldStreak else MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onToggleMastered,
                        modifier = Modifier.testTag("toggle_mastered_${card.id}")
                    ) {
                        Icon(
                            imageVector = if (card.mastered) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircleOutline,
                            contentDescription = if (card.mastered) "Mark unmastered" else "Mark mastered",
                            tint = if (card.mastered) EmeraldSuccess else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier.testTag("delete_card_${card.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.DeleteOutline,
                            contentDescription = "Delete flashcard",
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }

            Text(
                text = card.english,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            if (card.ipa.isNotBlank() || card.soraniPhonetic.isNotBlank()) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (card.ipa.isNotBlank()) {
                        Text(
                            text = card.ipa,
                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = IpaMonoFamily),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (card.soraniPhonetic.isNotBlank()) {
                        SoraniText(
                            text = "• ${card.soraniPhonetic}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }

            if (revealed) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        SoraniText(
                            text = card.sorani,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (card.notes.isNotBlank()) {
                            Text(
                                text = card.notes,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                Text(
                    text = "Tap card to reveal Kurdish Sorani translation",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            AudioActionRow(
                textToSpeak = card.english,
                currentlySpeaking = speakingText,
                accentLabel = accent,
                onSpeakNormal = { onSpeak(card.english, false) },
                onSpeakSlow = { onSpeak(card.english, true) },
                tagPrefix = "card_${card.id}"
            )
        }
    }
}

@Composable
private fun AddFlashcardDialog(
    onDismiss: () -> Unit,
    onSave: (english: String, sorani: String, ipa: String, soraniPhonetic: String, notes: String) -> Unit
) {
    var english by remember { mutableStateOf("") }
    var sorani by remember { mutableStateOf("") }
    var soraniPhonetic by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column {
                Text("Add Custom Flashcard")
                SoraniText(
                    text = "زیادکردنی کارتی وشەی نوێ",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = english,
                    onValueChange = { english = it },
                    label = { Text("English word or phrase *") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("new_card_english")
                )
                OutlinedTextField(
                    value = sorani,
                    onValueChange = { sorani = it },
                    label = { Text("Kurdish Sorani meaning *") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("new_card_sorani")
                )
                OutlinedTextField(
                    value = soraniPhonetic,
                    onValueChange = { soraniPhonetic = it },
                    label = { Text("Sorani sound guide (optional)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Example sentence or note (optional)") },
                    maxLines = 2,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onSave(english, sorani, "", soraniPhonetic, notes) },
                enabled = english.isNotBlank() && sorani.isNotBlank(),
                modifier = Modifier.testTag("confirm_add_card_button")
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
