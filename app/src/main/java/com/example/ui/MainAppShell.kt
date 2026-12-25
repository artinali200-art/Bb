package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Route
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.audio.PronunciationAudioManager
import com.example.auth.signOut
import com.example.data.CurriculumRepository
import com.example.data.LearningProgressRepository
import com.example.model.CefrLevel
import com.example.model.UiState
import com.example.ui.theme.GoldStreak
import com.google.firebase.firestore.FirebaseFirestore

private const val ROUTE_DASHBOARD = "dashboard"
private const val ROUTE_DUOLINGO_SESSION = "duolingo_session/{lessonId}"
private const val ROUTE_LESSON_DETAIL = "lesson_detail/{lessonId}"
private const val ROUTE_LESSON_QUIZ = "lesson_quiz/{lessonId}"
private const val ROUTE_MIXED_QUIZ = "mixed_quiz"
private const val ROUTE_WORD_BLITZ = "word_blitz"
private const val ROUTE_STORY_READER = "story_reader/{storyId}"

private data class NavTab(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppShell(
    currentUserId: String,
    displayName: String
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val viewModel: LearningViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                LearningViewModel(
                    repository = LearningProgressRepository(db),
                    currentUserId = currentUserId,
                    initialDisplayName = displayName
                )
            }
        }
    )

    val audioManager = remember(context) { PronunciationAudioManager(context) }
    DisposableEffect(audioManager) {
        onDispose { audioManager.shutdown() }
    }

    val userProfileState by viewModel.userProfile.collectAsStateWithLifecycle()
    val lessonProgressState by viewModel.lessonProgress.collectAsStateWithLifecycle()
    val savedCardsState by viewModel.savedCards.collectAsStateWithLifecycle()
    val selectedLevel by viewModel.selectedLevel.collectAsStateWithLifecycle()
    val statusMessage by viewModel.statusMessage.collectAsStateWithLifecycle()

    val ttsReady by audioManager.isReady.collectAsStateWithLifecycle()
    val speakingText by audioManager.speakingText.collectAsStateWithLifecycle()

    val profile = (userProfileState as? UiState.Success)?.data
    val activeAccent = profile?.preferredAccent ?: "US"
    val activeSpeechRate = (profile?.speechRate ?: 1.0).toFloat()

    LaunchedEffect(activeAccent, activeSpeechRate) {
        audioManager.updatePreferences(activeAccent, activeSpeechRate)
    }

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(statusMessage) {
        val msg = statusMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusMessage()
        }
    }

    var showSettingsDialog by remember { mutableStateOf(false) }
    val navController = rememberNavController()

    val tabs = remember {
        listOf(
            NavTab("Path", Icons.Filled.Route, Icons.Outlined.Route, "tab_learn"),
            NavTab("Audio Lab", Icons.Filled.GraphicEq, Icons.Outlined.GraphicEq, "tab_audio"),
            NavTab("Arena", Icons.Filled.Quiz, Icons.Outlined.Quiz, "tab_quiz"),
            NavTab("Cards", Icons.Filled.Bookmarks, Icons.Outlined.Bookmarks, "tab_cards")
        )
    }
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }

    NavHost(
        navController = navController,
        startDestination = ROUTE_DASHBOARD
    ) {
        composable(ROUTE_DASHBOARD) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useRail = maxWidth >= 600.dp

                Scaffold(
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    contentWindowInsets = WindowInsets.navigationBars,
                    topBar = {
                        TopAppBar(
                            title = {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Surface(
                                        shape = CircleShape,
                                        border = BorderStroke(1.5.dp, GoldStreak),
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Image(
                                            painter = painterResource(id = R.drawable.img_study_mascot_1797894054382),
                                            contentDescription = "Sorani English mascot",
                                            contentScale = ContentScale.Crop
                                        )
                                    }
                                    Text(
                                        text = "Sorani English",
                                        style = MaterialTheme.typography.titleMedium,
                                        maxLines = 1
                                    )
                                }
                            },
                            actions = {
                                HeaderStatPill(
                                    icon = Icons.Filled.LocalFireDepartment,
                                    tint = Color(0xFFF97316),
                                    value = "${profile?.streakDays ?: 1L}",
                                    contentDescription = "Study streak days"
                                )
                                HeaderStatPill(
                                    icon = Icons.Filled.Bolt,
                                    tint = GoldStreak,
                                    value = "${profile?.totalXp ?: 0L}",
                                    contentDescription = "Total XP",
                                    modifier = Modifier.padding(start = 6.dp)
                                )
                                IconButton(
                                    onClick = { showSettingsDialog = true },
                                    modifier = Modifier.testTag("open_settings_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.AccountCircle,
                                        contentDescription = "Profile and audio settings",
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                            }
                        )
                    },
                    bottomBar = {
                        if (!useRail) {
                            NavigationBar {
                                tabs.forEachIndexed { index, tab ->
                                    val selected = selectedTab == index
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { selectedTab = index },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                contentDescription = tab.label
                                            )
                                        },
                                        label = { Text(tab.label, maxLines = 1) },
                                        modifier = Modifier.testTag(tab.testTag)
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        if (useRail) {
                            NavigationRail(modifier = Modifier.fillMaxHeight()) {
                                tabs.forEachIndexed { index, tab ->
                                    val selected = selectedTab == index
                                    NavigationRailItem(
                                        selected = selected,
                                        onClick = { selectedTab = index },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                contentDescription = tab.label
                                            )
                                        },
                                        label = { Text(tab.label) },
                                        modifier = Modifier.testTag(tab.testTag)
                                    )
                                }
                            }
                        }

                        Box(modifier = Modifier.weight(1f)) {
                            val savedCardsCount = (savedCardsState as? UiState.Success)?.data?.size ?: 0
                            when (selectedTab) {
                                0 -> DuolingoPathScreen(
                                    userProfileState = userProfileState,
                                    lessonProgressState = lessonProgressState,
                                    savedCardsCount = savedCardsCount,
                                    selectedLevel = selectedLevel,
                                    onSelectLevel = viewModel::selectLevel,
                                    onStartDuolingoLesson = { lessonId ->
                                        navController.navigate("duolingo_session/$lessonId")
                                    },
                                    onOpenGuidebook = { lessonId ->
                                        navController.navigate("lesson_detail/$lessonId")
                                    },
                                    onOpenStory = { storyId ->
                                        navController.navigate("story_reader/$storyId")
                                    },
                                    onSpeakPhrase = { text -> audioManager.speak(text, false) },
                                    onSaveSparkCard = { phrase ->
                                        viewModel.saveCustomCard(
                                            english = phrase.english,
                                            sorani = phrase.sorani,
                                            ipa = "",
                                            soraniPhonetic = phrase.pronunciationKu,
                                            notes = phrase.usageTipKu
                                        )
                                    }
                                )
                                1 -> AudioLabTabScreen(
                                    accent = activeAccent,
                                    ttsReady = ttsReady,
                                    speakingText = speakingText,
                                    onChangeAccent = { newAccent ->
                                        viewModel.updateAudioPreferences(newAccent, activeSpeechRate.toDouble())
                                    },
                                    onSpeak = { text, slow -> audioManager.speak(text, slow) }
                                )
                                2 -> QuizHubTabScreen(
                                    lessonProgressState = lessonProgressState,
                                    onStartWordBlitz = {
                                        navController.navigate(ROUTE_WORD_BLITZ)
                                    },
                                    onOpenStory = { storyId ->
                                        navController.navigate("story_reader/$storyId")
                                    },
                                    onStartMixedChallenge = {
                                        navController.navigate(ROUTE_MIXED_QUIZ)
                                    },
                                    onStartLessonQuiz = { lessonId ->
                                        navController.navigate("duolingo_session/$lessonId")
                                    },
                                    onSpeakPhrase = { text -> audioManager.speak(text, false) },
                                    onSaveFunPhrase = { phrase ->
                                        viewModel.saveCustomCard(
                                            english = phrase.english,
                                            sorani = phrase.sorani,
                                            ipa = "",
                                            soraniPhonetic = phrase.pronunciationKu,
                                            notes = phrase.usageTipKu
                                        )
                                    }
                                )
                                3 -> FlashcardsTabScreen(
                                    savedCardsState = savedCardsState,
                                    accent = activeAccent,
                                    speakingText = speakingText,
                                    onSpeak = { text, slow -> audioManager.speak(text, slow) },
                                    onAddCustomCard = viewModel::saveCustomCard,
                                    onToggleMastered = viewModel::toggleCardMastered,
                                    onDeleteCard = viewModel::deleteCard
                                )
                            }
                        }
                    }
                }
            }
        }

        composable(
            route = ROUTE_DUOLINGO_SESSION,
            arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
        ) { backStackEntry ->
            val lessonId = backStackEntry.arguments?.getString("lessonId") ?: ""
            val lesson = CurriculumRepository.getLessonById(lessonId)
            if (lesson == null) {
                LaunchedEffect(Unit) { navController.popBackStack() }
            } else {
                DuolingoSessionScreen(
                    lesson = lesson,
                    accent = activeAccent,
                    speakingText = speakingText,
                    onSpeak = { text, slow -> audioManager.speak(text, slow) },
                    onBookmarkVocab = { vocab ->
                        viewModel.saveVocabAsCard(vocab, lesson.level.code)
                    },
                    onSessionFinished = { scorePercent, earnedXp ->
                        viewModel.recordQuizResult(
                            lessonId = lesson.id,
                            levelId = lesson.level.code,
                            scorePercent = scorePercent,
                            xpEarned = earnedXp
                        )
                    },
                    onExit = {
                        audioManager.stop()
                        navController.popBackStack()
                    }
                )
            }
        }

        composable(
            route = ROUTE_LESSON_DETAIL,
            arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
        ) { backStackEntry ->
            val lessonId = backStackEntry.arguments?.getString("lessonId") ?: ""
            val lesson = CurriculumRepository.getLessonById(lessonId)
            val progressList = (lessonProgressState as? UiState.Success)?.data ?: emptyList()
            val progress = progressList.find { it.lessonId == lessonId }

            if (lesson == null) {
                LaunchedEffect(Unit) { navController.popBackStack() }
            } else {
                LessonDetailScreen(
                    lesson = lesson,
                    progress = progress,
                    accent = activeAccent,
                    speakingText = speakingText,
                    onSpeak = { text, slow -> audioManager.speak(text, slow) },
                    onSaveVocabCard = { vocab ->
                        viewModel.saveVocabAsCard(vocab, lesson.level.code)
                    },
                    onStartQuiz = {
                        navController.navigate("duolingo_session/${lesson.id}")
                    },
                    onBack = {
                        audioManager.stop()
                        navController.popBackStack()
                    }
                )
            }
        }

        composable(
            route = ROUTE_LESSON_QUIZ,
            arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
        ) { backStackEntry ->
            val lessonId = backStackEntry.arguments?.getString("lessonId") ?: ""
            val lesson = CurriculumRepository.getLessonById(lessonId)
            if (lesson == null) {
                LaunchedEffect(Unit) { navController.popBackStack() }
            } else {
                QuizScreen(
                    titleEn = "${lesson.titleEn} Quiz",
                    titleKu = lesson.titleKu,
                    questions = lesson.quiz,
                    xpReward = lesson.xpReward,
                    accent = activeAccent,
                    speakingText = speakingText,
                    onSpeak = { text, slow -> audioManager.speak(text, slow) },
                    onQuizCompleted = { scorePercent, earnedXp ->
                        viewModel.recordQuizResult(
                            lessonId = lesson.id,
                            levelId = lesson.level.code,
                            scorePercent = scorePercent,
                            xpEarned = earnedXp
                        )
                    },
                    onExit = {
                        audioManager.stop()
                        navController.popBackStack()
                    }
                )
            }
        }

        composable(ROUTE_MIXED_QUIZ) {
            val mixedQuestions = remember { CurriculumRepository.buildMixedChallengeQuiz(null, 8) }
            QuizScreen(
                titleEn = "All-Levels Mastery Challenge",
                titleKu = "تاقیکردنەوەی گشتی A1–C2",
                questions = mixedQuestions,
                xpReward = 150,
                accent = activeAccent,
                speakingText = speakingText,
                onSpeak = { text, slow -> audioManager.speak(text, slow) },
                onQuizCompleted = { scorePercent, earnedXp ->
                    viewModel.recordQuizResult(
                        lessonId = "mixed_mastery_challenge",
                        levelId = CefrLevel.C2.code,
                        scorePercent = scorePercent,
                        xpEarned = earnedXp
                    )
                },
                onExit = {
                    audioManager.stop()
                    navController.popBackStack()
                }
            )
        }

        composable(ROUTE_WORD_BLITZ) {
            WordBlitzGameScreen(
                onSpeak = { text, slow -> audioManager.speak(text, slow) },
                onGameFinished = { scorePercent, earnedXp ->
                    viewModel.recordQuizResult(
                        lessonId = "word_blitz_arcade",
                        levelId = CefrLevel.A1.code,
                        scorePercent = scorePercent,
                        xpEarned = earnedXp
                    )
                },
                onExit = {
                    audioManager.stop()
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = ROUTE_STORY_READER,
            arguments = listOf(navArgument("storyId") { type = NavType.StringType })
        ) { backStackEntry ->
            val storyId = backStackEntry.arguments?.getString("storyId") ?: ""
            val story = CurriculumRepository.getStoryById(storyId)
            if (story == null) {
                LaunchedEffect(Unit) { navController.popBackStack() }
            } else {
                StoryReaderScreen(
                    story = story,
                    accent = activeAccent,
                    speakingText = speakingText,
                    onSpeak = { text, slow -> audioManager.speak(text, slow) },
                    onStoryFinished = { scorePercent, earnedXp ->
                        viewModel.recordQuizResult(
                            lessonId = story.id,
                            levelId = story.level.code,
                            scorePercent = scorePercent,
                            xpEarned = earnedXp
                        )
                    },
                    onBack = {
                        audioManager.stop()
                        navController.popBackStack()
                    }
                )
            }
        }
    }

    if (showSettingsDialog) {
        UserSettingsDialog(
            profile = profile,
            fallbackName = displayName,
            onDismiss = { showSettingsDialog = false },
            onSaveAudioSettings = { newAccent, newRate ->
                viewModel.updateAudioPreferences(newAccent, newRate)
            },
            onSignOut = {
                showSettingsDialog = false
                audioManager.stop()
                signOut(credentialManager = credentialManager, scope = scope)
            }
        )
    }
}
