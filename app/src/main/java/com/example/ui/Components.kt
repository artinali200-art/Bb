package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.SlowMotionVideo
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.model.CefrLevel
import com.example.model.UserProfile
import com.example.ui.theme.SoraniFontFamily
import kotlin.math.roundToInt

@Composable
fun SoraniText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = LocalTextStyle.current,
    color: Color = Color.Unspecified,
    maxLines: Int = Int.MAX_VALUE,
    textAlign: TextAlign? = null
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Text(
            text = text,
            modifier = modifier,
            style = style.copy(fontFamily = SoraniFontFamily),
            color = color,
            maxLines = maxLines,
            overflow = TextOverflow.Ellipsis,
            textAlign = textAlign
        )
    }
}

@Composable
fun levelAccentColor(level: CefrLevel): Color {
    return when (level) {
        CefrLevel.A1 -> Color(0xFF0F766E)
        CefrLevel.A2 -> Color(0xFF0369A1)
        CefrLevel.B1 -> Color(0xFFB45309)
        CefrLevel.B2 -> Color(0xFFC2410C)
        CefrLevel.C1 -> Color(0xFF7C3AED)
        CefrLevel.C2 -> Color(0xFF9F1239)
    }
}

@Composable
fun LevelBadge(
    level: CefrLevel,
    modifier: Modifier = Modifier
) {
    val accent = levelAccentColor(level)
    Surface(
        modifier = modifier,
        color = accent.copy(alpha = 0.14f),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f))
    ) {
        Text(
            text = "${level.code} • ${level.titleEn}",
            color = accent,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun AudioActionRow(
    textToSpeak: String,
    currentlySpeaking: String?,
    accentLabel: String,
    onSpeakNormal: () -> Unit,
    onSpeakSlow: () -> Unit,
    modifier: Modifier = Modifier,
    tagPrefix: String = "audio"
) {
    val isPlaying = currentlySpeaking == textToSpeak
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedButton(
            onClick = onSpeakNormal,
            modifier = Modifier
                .weight(1f)
                .testTag("${tagPrefix}_play_normal"),
            colors = if (isPlaying) {
                ButtonDefaults.outlinedButtonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            } else {
                ButtonDefaults.outlinedButtonColors()
            }
        ) {
            Icon(
                imageVector = if (isPlaying) Icons.Filled.GraphicEq else Icons.AutoMirrored.Filled.VolumeUp,
                contentDescription = "Listen in $accentLabel English",
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = if (isPlaying) "Speaking..." else "Listen ($accentLabel)",
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        OutlinedButton(
            onClick = onSpeakSlow,
            modifier = Modifier.testTag("${tagPrefix}_play_slow")
        ) {
            Icon(
                imageVector = Icons.Filled.SlowMotionVideo,
                contentDescription = "Listen slowly",
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text("Slow")
        }
    }
}

@Composable
fun UserSettingsDialog(
    profile: UserProfile?,
    fallbackName: String,
    onDismiss: () -> Unit,
    onSaveAudioSettings: (accent: String, rate: Double) -> Unit,
    onSignOut: () -> Unit
) {
    var selectedAccent by remember(profile?.preferredAccent) {
        mutableStateOf(profile?.preferredAccent ?: "US")
    }
    var speechRate by remember(profile?.speechRate) {
        mutableFloatStateOf((profile?.speechRate ?: 1.0).toFloat())
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column {
                Text(
                    text = profile?.displayName?.ifBlank { fallbackName } ?: fallbackName,
                    style = MaterialTheme.typography.titleLarge
                )
                SoraniText(
                    text = "ڕێکخستنی دەنگ و هەژمار",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("Total XP", style = MaterialTheme.typography.labelSmall)
                            Text(
                                "${profile?.totalXp ?: 0L} XP",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Study Streak", style = MaterialTheme.typography.labelSmall)
                            Text(
                                "${profile?.streakDays ?: 1L} Days",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Text(
                    text = "Pronunciation Accent / شێوەزار",
                    style = MaterialTheme.typography.titleSmall
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = selectedAccent == "US",
                        onClick = { selectedAccent = "US" },
                        label = { Text("American (US)") },
                        modifier = Modifier.testTag("accent_us_chip")
                    )
                    FilterChip(
                        selected = selectedAccent == "UK",
                        onClick = { selectedAccent = "UK" },
                        label = { Text("British (UK)") },
                        modifier = Modifier.testTag("accent_uk_chip")
                    )
                }

                Column {
                    val formattedRate = ((speechRate * 10).roundToInt() / 10.0)
                    Text(
                        text = "Normal Audio Speed: ${formattedRate}x",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Slider(
                        value = speechRate,
                        onValueChange = { speechRate = it },
                        valueRange = 0.6f..1.4f,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))
                OutlinedButton(
                    onClick = onSignOut,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sign_out_button"),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Logout,
                        contentDescription = "Sign out",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Sign Out")
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onSaveAudioSettings(selectedAccent, speechRate.toDouble())
                    onDismiss()
                },
                modifier = Modifier.testTag("save_settings_button")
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
