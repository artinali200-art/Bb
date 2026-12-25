package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.LearningProgressRepository
import com.example.model.CefrLevel
import com.example.model.LessonProgress
import com.example.model.SavedCard
import com.example.model.UiState
import com.example.model.UserProfile
import com.example.model.VocabItem
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LearningViewModel(
    private val repository: LearningProgressRepository,
    private val currentUserId: String,
    private val initialDisplayName: String
) : ViewModel() {

    private val _selectedLevel = MutableStateFlow<CefrLevel?>(null)
    val selectedLevel: StateFlow<CefrLevel?> = _selectedLevel.asStateFlow()

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    val userProfile: StateFlow<UiState<UserProfile?>> = repository.observeUserProfile(currentUserId)
        .map<UserProfile?, UiState<UserProfile?>> { UiState.Success(it) }
        .catch { error ->
            val firestoreError = unwrapFirestoreException(error)
            if (firestoreError == null && error is CancellationException) throw error
            val root = firestoreError ?: error
            Log.w(TAG, "Error observing user profile", root)
            emit(UiState.Error(root.message ?: "Failed to load profile"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
            initialValue = UiState.Loading
        )

    val lessonProgress: StateFlow<UiState<List<LessonProgress>>> =
        repository.observeLessonProgress(currentUserId)
            .map<List<LessonProgress>, UiState<List<LessonProgress>>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = unwrapFirestoreException(error)
                if (firestoreError == null && error is CancellationException) throw error
                val root = firestoreError ?: error
                Log.w(TAG, "Error observing lesson progress", root)
                emit(UiState.Error(root.message ?: "Failed to load lesson progress"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )

    val savedCards: StateFlow<UiState<List<SavedCard>>> =
        repository.observeSavedCards(currentUserId)
            .map<List<SavedCard>, UiState<List<SavedCard>>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = unwrapFirestoreException(error)
                if (firestoreError == null && error is CancellationException) throw error
                val root = firestoreError ?: error
                Log.w(TAG, "Error observing saved cards", root)
                emit(UiState.Error(root.message ?: "Failed to load flashcards"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )

    init {
        viewModelScope.launch {
            repository.ensureUserProfile(currentUserId, initialDisplayName)
        }
    }

    fun selectLevel(level: CefrLevel?) {
        _selectedLevel.value = level
    }

    fun clearStatusMessage() {
        _statusMessage.value = null
    }

    fun updateAudioPreferences(accent: String, rate: Double) {
        viewModelScope.launch {
            val result = repository.updateAudioPreferences(currentUserId, accent, rate)
            if (result.isFailure) {
                _statusMessage.value = "Could not save audio settings. Please try again."
            }
        }
    }

    fun recordQuizResult(
        lessonId: String,
        levelId: String,
        scorePercent: Int,
        xpEarned: Int
    ) {
        viewModelScope.launch {
            val result = repository.recordQuizResult(
                userId = currentUserId,
                lessonId = lessonId,
                levelId = levelId,
                scorePercent = scorePercent,
                xpEarned = xpEarned
            )
            if (result.isFailure) {
                _statusMessage.value = "Could not sync quiz score right now."
            }
        }
    }

    fun saveVocabAsCard(vocab: VocabItem, levelId: String) {
        viewModelScope.launch {
            val result = repository.saveFlashcard(
                userId = currentUserId,
                english = vocab.english,
                sorani = vocab.sorani,
                ipa = vocab.ipa,
                soraniPhonetic = vocab.soraniPhonetic,
                levelId = levelId,
                notes = vocab.exampleEn
            )
            _statusMessage.value = if (result.isSuccess) {
                "Saved \"${vocab.english}\" to Flashcards"
            } else {
                "Could not save flashcard."
            }
        }
    }

    fun saveCustomCard(
        english: String,
        sorani: String,
        ipa: String,
        soraniPhonetic: String,
        notes: String
    ) {
        viewModelScope.launch {
            val result = repository.saveFlashcard(
                userId = currentUserId,
                english = english,
                sorani = sorani,
                ipa = ipa,
                soraniPhonetic = soraniPhonetic,
                levelId = "CUSTOM",
                notes = notes
            )
            _statusMessage.value = if (result.isSuccess) {
                "Flashcard added!"
            } else {
                "Please fill in both English and Sorani text."
            }
        }
    }

    fun toggleCardMastered(cardId: String, mastered: Boolean) {
        viewModelScope.launch {
            val result = repository.toggleCardMastered(currentUserId, cardId, mastered)
            if (result.isFailure) {
                _statusMessage.value = "Could not update card mastery."
            }
        }
    }

    fun deleteCard(cardId: String) {
        viewModelScope.launch {
            val result = repository.deleteSavedCard(currentUserId, cardId)
            _statusMessage.value = if (result.isSuccess) {
                "Flashcard removed"
            } else {
                "Could not delete flashcard."
            }
        }
    }

    private fun unwrapFirestoreException(error: Throwable): FirebaseFirestoreException? {
        return generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
    }

    private companion object {
        const val TAG = "LearningVM"
        const val STOP_TIMEOUT_MILLIS = 5000L
    }
}
