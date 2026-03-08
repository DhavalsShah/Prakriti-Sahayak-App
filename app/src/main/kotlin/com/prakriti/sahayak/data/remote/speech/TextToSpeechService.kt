package com.prakriti.sahayak.data.remote.speech

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.callbackFlow
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Service for text-to-speech using Android's native TextToSpeech API.
 * Supports Hindi and Gujarati language output.
 */
@Singleton
class TextToSpeechService @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private var tts: TextToSpeech? = null
    private var isInitialized = false
    private var currentLanguage: String = "hi"
    
    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()
    
    /**
     * Initialize the TTS engine with the specified language.
     * 
     * @param language Language code ("hi" for Hindi, "gu" for Gujarati)
     * @param onReady Callback invoked when TTS is ready
     * @param onError Callback invoked if initialization fails
     */
    fun initialize(
        language: String,
        onReady: () -> Unit = {},
        onError: (String) -> Unit = {}
    ) {
        currentLanguage = language
        
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val locale = getLocaleForLanguage(language)
                val result = tts?.setLanguage(locale)
                
                when (result) {
                    TextToSpeech.LANG_MISSING_DATA, TextToSpeech.LANG_NOT_SUPPORTED -> {
                        // Try falling back to Hindi
                        if (language != "hi") {
                            val fallbackResult = tts?.setLanguage(Locale("hi", "IN"))
                            if (fallbackResult == TextToSpeech.LANG_AVAILABLE ||
                                fallbackResult == TextToSpeech.LANG_COUNTRY_AVAILABLE ||
                                fallbackResult == TextToSpeech.LANG_COUNTRY_VAR_AVAILABLE) {
                                isInitialized = true
                                onReady()
                            } else {
                                onError("Voice output is not available")
                            }
                        } else {
                            onError("Voice output is not available")
                        }
                    }
                    else -> {
                        isInitialized = true
                        onReady()
                    }
                }
            } else {
                onError("Voice output is not available")
            }
        }
    }
    
    /**
     * Check if TTS is available and initialized.
     */
    fun isAvailable(): Boolean {
        return isInitialized && tts != null
    }
    
    /**
     * Speak the given text.
     * 
     * @param text Text to speak
     * @param utteranceId Optional ID for tracking this utterance
     */
    fun speak(text: String, utteranceId: String = "default") {
        if (!isAvailable()) {
            return
        }
        
        _isPlaying.value = true
        
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                _isPlaying.value = true
            }
            
            override fun onDone(utteranceId: String?) {
                _isPlaying.value = false
            }
            
            override fun onError(utteranceId: String?) {
                _isPlaying.value = false
            }
        })
        
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
    }
    
    /**
     * Speak the given text with Flow-based progress tracking.
     * 
     * @param text Text to speak
     * @return Flow emitting TTSResult
     */
    fun speakFlow(text: String): Flow<TTSResult> = callbackFlow {
        if (!isAvailable()) {
            trySend(TTSResult.Error("Voice output is not available"))
            close()
            return@callbackFlow
        }
        
        val utteranceId = "flow_${System.currentTimeMillis()}"
        
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                trySend(TTSResult.Speaking)
            }
            
            override fun onDone(utteranceId: String?) {
                trySend(TTSResult.Done)
                close()
            }
            
            override fun onError(utteranceId: String?) {
                trySend(TTSResult.Error("Text-to-speech error"))
                close()
            }
        })
        
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
        
        awaitClose {
            // Cleanup if needed
        }
    }
    
    /**
     * Stop speaking and clear the queue.
     */
    fun stop() {
        tts?.stop()
        _isPlaying.value = false
    }
    
    /**
     * Check if TTS is currently speaking.
     */
    fun isSpeaking(): Boolean {
        return tts?.isSpeaking == true
    }
    
    /**
     * Change the language for TTS.
     * 
     * @param language Language code ("hi" for Hindi, "gu" for Gujarati)
     * @return true if language was set successfully
     */
    fun setLanguage(language: String): Boolean {
        if (!isAvailable()) {
            return false
        }
        
        currentLanguage = language
        val locale = getLocaleForLanguage(language)
        val result = tts?.setLanguage(locale)
        
        return when (result) {
            TextToSpeech.LANG_AVAILABLE,
            TextToSpeech.LANG_COUNTRY_AVAILABLE,
            TextToSpeech.LANG_COUNTRY_VAR_AVAILABLE -> true
            else -> {
                // Try falling back to Hindi
                if (language != "hi") {
                    val fallbackResult = tts?.setLanguage(Locale("hi", "IN"))
                    fallbackResult == TextToSpeech.LANG_AVAILABLE ||
                    fallbackResult == TextToSpeech.LANG_COUNTRY_AVAILABLE ||
                    fallbackResult == TextToSpeech.LANG_COUNTRY_VAR_AVAILABLE
                } else {
                    false
                }
            }
        }
    }
    
    /**
     * Get the current language.
     */
    fun getCurrentLanguage(): String {
        return currentLanguage
    }
    
    /**
     * Shutdown the TTS engine and release resources.
     */
    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        isInitialized = false
        _isPlaying.value = false
    }
    
    /**
     * Get Locale for language code.
     */
    private fun getLocaleForLanguage(language: String): Locale {
        return when (language.lowercase()) {
            "hi" -> Locale("hi", "IN") // Hindi (India)
            "gu" -> Locale("gu", "IN") // Gujarati (India)
            else -> Locale("hi", "IN") // Default to Hindi
        }
    }
}

/**
 * Sealed class representing TTS results.
 */
sealed class TTSResult {
    object Speaking : TTSResult()
    object Done : TTSResult()
    data class Error(val message: String) : TTSResult()
}
