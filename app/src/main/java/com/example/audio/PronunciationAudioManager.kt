package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

class PronunciationAudioManager(context: Context) {

    private var tts: TextToSpeech? = null
    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady.asStateFlow()

    private val _speakingText = MutableStateFlow<String?>(null)
    val speakingText: StateFlow<String?> = _speakingText.asStateFlow()

    private var currentAccent: String = "US"
    private var defaultSpeechRate: Float = 1.0f

    init {
        val appContext = context.applicationContext
        tts = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                applyLocale(currentAccent)
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) = Unit

                    override fun onDone(utteranceId: String?) {
                        _speakingText.value = null
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _speakingText.value = null
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        _speakingText.value = null
                    }
                })
                _isReady.value = true
            }
        }
    }

    fun updatePreferences(accent: String, rate: Float) {
        currentAccent = if (accent == "UK") "UK" else "US"
        defaultSpeechRate = rate.coerceIn(0.5f, 1.5f)
        if (_isReady.value) {
            applyLocale(currentAccent)
        }
    }

    private fun applyLocale(accent: String) {
        val targetLocale = if (accent == "UK") Locale.UK else Locale.US
        val result = tts?.setLanguage(targetLocale)
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            tts?.setLanguage(Locale.ENGLISH)
        }
    }

    fun speak(text: String, slowMode: Boolean = false) {
        val engine = tts ?: return
        if (!_isReady.value || text.isBlank()) return
        applyLocale(currentAccent)
        val rate = if (slowMode) 0.62f else defaultSpeechRate
        engine.setSpeechRate(rate)
        _speakingText.value = text
        val utteranceId = UUID.randomUUID().toString()
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
    }

    fun stop() {
        tts?.stop()
        _speakingText.value = null
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        _isReady.value = false
        _speakingText.value = null
    }
}
