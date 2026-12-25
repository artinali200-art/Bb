package com.example.ui

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CurriculumRepository
import com.example.model.CefrLevel
import com.example.model.FunPhrase
import com.example.model.Lesson
import com.example.model.LessonProgress
import com.example.model.UiState
import com.example.model.UserProfile
import com.example.ui.theme.CrimsonError
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.GoldStreak
import com.example.ui.theme.SkyPulse

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DuolingoPathScreen(
    userProfileState: UiState<UserProfile?>,
    lessonProgressState: UiState<List<LessonProgress>>,
    savedCardsCount: Int,
    selectedLevel: CefrLevel?,
    onSelectLevel: (CefrLevel?) -> Unit,
    onStartDuolingoLesson: (String) -> Unit,
    onOpenGuidebook: (String) -> Unit,
    onOpenStory: (String) -> Unit,
    onSpeakPhrase: (String) -> Unit,
    onSaveSparkCard: (FunPhrase) -> Unit,
    modifier: Modifier = Modifier
) {
    val profile = (userProfileState as? UiState.Success)?.data
    val progressList = (lessonProgressState as? UiState.Success)?.data ?: emptyList()
    val progressMap = progressList.associateBy { it.lessonId }
    val allLessons = CurriculumRepository.allLessons
    val masteredCount = progressList.count { it.mastered }

    // Highlight the first lesson not yet mastered as the active "START" step
    val nextActiveLesson = remember(allLessons, progressMap) {
        allLessons.firstOrNull { progressMap[it.id]?.mastered != true }
            ?: allLessons.firstOrNull()
    }
    val nextActiveLessonId = nextActiveLesson?.id
    val masteryRank = remember(masteredCount) {
        CurriculumRepository.getMasteryRank(masteredCount)
    }

    var sparkOffset by remember { mutableIntStateOf(0) }
    val dailySpark = remember(sparkOffset) {
        CurriculumRepository.getDailySpark(sparkOffset)
    }
    val badges = remember(profile?.totalXp, masteredCount, profile?.streakDays, savedCardsCount) {
        CurriculumRepository.getAchievements(
            totalXp = profile?.totalXp ?: 0L,
            masteredCount = masteredCount,
            streakDays = profile?.streakDays ?: 1L,
            savedCardsCount = savedCardsCount
        )
    }

    var selectedNodeLesson by remember { mutableStateOf<Lesson?>(null) }

    val unitsToShow = if (selectedLevel == null) {
        CefrLevel.entries
    } else {
        listOf(selectedLevel)
    }

    Column(modifier = modifier.fillMaxSize()) {
        DuolingoTopStatsBar(
            masteredCount = masteredCount,
            totalLessons = allLessons.size,
            storiesCompleted = CurriculumRepository.allStories.count { progressMap[it.id]?.mastered == true },
            totalStories = CurriculumRepository.allStories.size
        )

        if (nextActiveLesson != null) {
            MascotRankHeroCard(
                rankTitleEn = masteryRank.titleEn,
                rankTitleKu = masteryRank.titleKu,
                masteredCount = masteredCount,
                totalLessons = allLessons.size,
                totalXp = profile?.totalXp ?: 0L,
                nextLesson = nextActiveLesson,
                onContinueClick = { onStartDuolingoLesson(nextActiveLesson.id) }
            )
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    selected = selectedLevel == null,
                    onClick = { onSelectLevel(null) },
                    label = { Text("All Units") },
                    modifier = Modifier.testTag("level_filter_all")
                )
            }
            items(CefrLevel.entries) { level ->
                FilterChip(
                    selected = selectedLevel == level,
                    onClick = { onSelectLevel(level) },
                    label = { Text("${level.code} • ${level.titleEn}") },
                    modifier = Modifier.testTag("level_filter_${level.code}")
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (selectedLevel == null) {
                item(key = "daily_spark_card") {
                    DailyWordSparkCard(
                        spark = dailySpark,
                        onSpeak = onSpeakPhrase,
                        onNextSpark = { sparkOffset++ },
                        onSaveCard = onSaveSparkCard
                    )
                }

                item(key = "achievement_trophies") {
                    AchievementTrophiesStrip(badges = badges)
                }

                item(key = "stories_shortcut_banner") {
                    val featuredStory = CurriculumRepository.allStories.firstOrNull {
                        progressMap[it.id]?.mastered != true
                    } ?: CurriculumRepository.allStories.firstOrNull()
                    if (featuredStory != null) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .testTag("path_stories_shortcut")
                                .clickable { onOpenStory(featuredStory.id) },
                            shape = RoundedCornerShape(18.dp),
                            border = BorderStroke(1.dp, SkyPulse.copy(alpha = 0.3f)),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(
                                                SkyPulse.copy(alpha = 0.14f),
                                                MaterialTheme.colorScheme.surface
                                            )
                                        )
                                    )
                                    .padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.img_stories_banner_1797894850083),
                                    contentDescription = "Featured mini-story",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(width = 76.dp, height = 56.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "STORY TIME • ${featuredStory.level.code}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SkyPulse,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                    Text(
                                        text = featuredStory.titleEn,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    SoraniText(
                                        text = featuredStory.titleKu,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        maxLines = 1
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Filled.PlayArrow,
                                    contentDescription = "Read story",
                                    tint = SkyPulse,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                        }
                    }
                }
            }

            unitsToShow.forEach { level ->
                val unitLessons = CurriculumRepository.lessonsForLevel(level)
                item(key = "unit_header_${level.code}") {
                    UnitBannerCard(
                        level = level,
                        completedInUnit = unitLessons.count { progressMap[it.id]?.mastered == true },
                        totalInUnit = unitLessons.size,
                        onOpenGuidebook = {
                            unitLessons.firstOrNull()?.let { onOpenGuidebook(it.id) }
                        }
                    )
                }

                item(key = "unit_path_${level.code}") {
                    WindingPathSection(
                        lessons = unitLessons,
                        progressMap = progressMap,
                        nextActiveLessonId = nextActiveLessonId,
                        unitColor = levelAccentColor(level),
                        onNodeClick = { lesson -> selectedNodeLesson = lesson }
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }

    val activeSheetLesson = selectedNodeLesson
    if (activeSheetLesson != null) {
        val progress = progressMap[activeSheetLesson.id]
        val accent = levelAccentColor(activeSheetLesson.level)
        ModalBottomSheet(
            onDismissRequest = { selectedNodeLesson = null }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LevelBadge(level = activeSheetLesson.level)
                    if (progress != null) {
                        Text(
                            text = "Best Score: ${progress.bestScore}%",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (progress.mastered) EmeraldSuccess else accent,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Text(
                    text = activeSheetLesson.titleEn,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                SoraniText(
                    text = activeSheetLesson.titleKu,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = activeSheetLesson.subtitleEn,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(4.dp))

                ChunkyButton(
                    onClick = {
                        val id = activeSheetLesson.id
                        selectedNodeLesson = null
                        onStartDuolingoLesson(id)
                    },
                    containerColor = accent,
                    lipColor = darkenForLip(accent),
                    testTagName = "start_duolingo_lesson_button"
                ) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (progress?.mastered == true) {
                            "PRACTICE AGAIN (+${activeSheetLesson.xpReward} XP)"
                        } else {
                            "START LESSON (+${activeSheetLesson.xpReward} XP)"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                OutlinedButton(
                    onClick = {
                        val id = activeSheetLesson.id
                        selectedNodeLesson = null
                        onOpenGuidebook(id)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("open_lesson_guidebook_button"),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.MenuBook,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Guidebook & Audio Words (وشە و ڕێزمان)")
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
private fun DuolingoTopStatsBar(
    masteredCount: Int,
    totalLessons: Int,
    storiesCompleted: Int,
    totalStories: Int
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            StatBadge(
                icon = Icons.Filled.EmojiEvents,
                tint = EmeraldSuccess,
                value = "$masteredCount/$totalLessons Crowns",
                label = "Crowns"
            )
            StatBadge(
                icon = Icons.AutoMirrored.Filled.MenuBook,
                tint = SkyPulse,
                value = "$storiesCompleted/$totalStories Stories",
                label = "Stories"
            )
            StatBadge(
                icon = Icons.Filled.Favorite,
                tint = CrimsonError,
                value = "5",
                label = "Hearts"
            )
        }
    }
}

// MasteryRankResumeCard replaced by MascotRankHeroCard in PathDiscoveryCards.kt

@Composable
private fun StatBadge(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    value: String,
    label: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = tint,
            modifier = Modifier.size(22.dp)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun UnitBannerCard(
    level: CefrLevel,
    completedInUnit: Int,
    totalInUnit: Int,
    onOpenGuidebook: () -> Unit
) {
    val accent = levelAccentColor(level)
    Box(modifier = Modifier.fillMaxWidth()) {
        // 3D bottom lip under the unit banner
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(top = 5.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(darkenForLip(accent, 0.72f))
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 5.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(
                    Brush.horizontalGradient(
                        listOf(accent, accent.copy(alpha = 0.85f))
                    )
                )
        ) {
            // Subtle decorative sparkle orbs
            Canvas(modifier = Modifier.matchParentSize()) {
                drawCircle(
                    color = Color.White.copy(alpha = 0.08f),
                    radius = size.height * 0.65f,
                    center = Offset(size.width * 0.86f, size.height * 0.15f)
                )
                drawCircle(
                    color = Color.White.copy(alpha = 0.06f),
                    radius = size.height * 0.42f,
                    center = Offset(size.width * 0.12f, size.height * 0.92f)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = "UNIT ${level.unitNumber} • ${level.code} ${level.titleEn.uppercase()}",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White.copy(alpha = 0.92f),
                        fontWeight = FontWeight.ExtraBold
                    )
                    SoraniText(
                        text = "${level.titleKu} — ${level.subtitleKu}",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                    Text(
                        text = "$completedInUnit / $totalInUnit completed",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.88f)
                    )
                }

                Surface(
                    color = Color.White.copy(alpha = 0.22f),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.4f))
                ) {
                    IconButton(
                        onClick = onOpenGuidebook,
                        modifier = Modifier.testTag("unit_guidebook_${level.code}")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = "Open Unit Guidebook",
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WindingPathSection(
    lessons: List<Lesson>,
    progressMap: Map<String, LessonProgress>,
    nextActiveLessonId: String?,
    unitColor: Color,
    onNodeClick: (Lesson) -> Unit
) {
    val offsets: List<Dp> = remember(lessons.size) {
        val pattern = listOf(0.dp, 52.dp, 0.dp, (-52).dp)
        lessons.indices.map { idx -> pattern[idx % pattern.size] }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        // Draw smooth curved cubic Bezier stepping road connecting nodes
        if (lessons.size > 1) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(((lessons.size - 1) * 128).dp)
                    .padding(top = 48.dp)
            ) {
                val centerX = size.width / 2f
                val stepY = 128.dp.toPx()
                val roadPath = Path().apply {
                    moveTo(centerX + offsets[0].toPx(), 0f)
                    for (i in 0 until lessons.size - 1) {
                        val x1 = centerX + offsets[i].toPx()
                        val y1 = i * stepY
                        val x2 = centerX + offsets[i + 1].toPx()
                        val y2 = (i + 1) * stepY
                        val midY = (y1 + y2) / 2f
                        cubicTo(x1, midY, x2, midY, x2, y2)
                    }
                }
                drawPath(
                    path = roadPath,
                    color = unitColor.copy(alpha = 0.14f),
                    style = Stroke(width = 16.dp.toPx(), cap = StrokeCap.Round)
                )
                drawPath(
                    path = roadPath,
                    color = unitColor.copy(alpha = 0.42f),
                    style = Stroke(
                        width = 5.dp.toPx(),
                        cap = StrokeCap.Round,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(18f, 16f), 0f)
                    )
                )
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            lessons.forEachIndexed { idx, lesson ->
                val progress = progressMap[lesson.id]
                val isMastered = progress?.mastered == true
                val isCurrent = lesson.id == nextActiveLessonId

                PathLessonNode(
                    lesson = lesson,
                    isMastered = isMastered,
                    isCurrent = isCurrent,
                    bestScore = progress?.bestScore?.toInt(),
                    unitColor = unitColor,
                    horizontalOffset = offsets[idx],
                    onClick = { onNodeClick(lesson) }
                )
            }
        }
    }
}

@Composable
private fun PathLessonNode(
    lesson: Lesson,
    isMastered: Boolean,
    isCurrent: Boolean,
    bestScore: Int?,
    unitColor: Color,
    horizontalOffset: Dp,
    onClick: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = if (isCurrent) 1.08f else 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(900),
            repeatMode = RepeatMode.Reverse
        ),
        label = "nodePulse"
    )

    val circleColor = when {
        isMastered -> GoldStreak
        isCurrent -> unitColor
        else -> unitColor.copy(alpha = 0.82f)
    }

    Column(
        modifier = Modifier
            .offset(x = horizontalOffset)
            .width(156.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (isCurrent) {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.5.dp, unitColor),
                shadowElevation = 3.dp,
                modifier = Modifier.padding(bottom = 6.dp)
            ) {
                Text(
                    text = "START • دەستپێبکە",
                    style = MaterialTheme.typography.labelSmall,
                    color = unitColor,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }

        // 3D Duolingo-style circular button with bottom lip shadow
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.scale(pulseScale)
        ) {
            // Outer active ring
            if (isCurrent) {
                Box(
                    modifier = Modifier
                        .size(88.dp)
                        .clip(CircleShape)
                        .background(unitColor.copy(alpha = 0.18f))
                )
            }

            // Bottom 3D lip
            Box(
                modifier = Modifier
                    .padding(top = 7.dp)
                    .size(76.dp)
                    .clip(CircleShape)
                    .background(darkenForLip(circleColor, 0.70f))
            )

            // Main clickable circular node with glossy top sheen
            Surface(
                modifier = Modifier
                    .size(76.dp)
                    .testTag("path_node_${lesson.id}")
                    .clip(CircleShape)
                    .clickable(onClick = onClick),
                shape = CircleShape,
                color = circleColor
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Canvas(modifier = Modifier.matchParentSize()) {
                        drawCircle(
                            color = Color.White.copy(alpha = 0.22f),
                            radius = size.width * 0.34f,
                            center = Offset(size.width * 0.35f, size.height * 0.24f)
                        )
                    }
                    Icon(
                        imageVector = when {
                            isMastered -> Icons.Filled.Check
                            isCurrent -> Icons.Filled.PlayArrow
                            else -> Icons.Filled.Star
                        },
                        contentDescription = lesson.titleEn,
                        tint = Color.White,
                        modifier = Modifier.size(34.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = lesson.titleEn,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
            maxLines = 2
        )
        SoraniText(
            text = lesson.titleKu,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center,
            maxLines = 1
        )
        if (bestScore != null) {
            Text(
                text = "Best $bestScore%",
                style = MaterialTheme.typography.labelSmall,
                color = if (isMastered) EmeraldSuccess else MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
