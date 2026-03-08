package com.prakriti.sahayak.data.remote.speech

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Service for speech recognition using Android's native SpeechRecognizer API.
 * Supports Hindi and Gujarati language recognition.
 */
@Singleton
class SpeechRecognitionService @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private var speechRecognizer: SpeechRecognizer? = null
    
    /**
     * Check if speech recognition is available on this device.
     */
    fun isAvailable(): Boolean {
        return SpeechRecognizer.isRecognitionAvailable(context)
    }
    
    /**
     * Start listening for speech input.
     * 
     * @param language Language code ("hi" for Hindi, "gu" for Gujarati)
     * @param onResult Callback invoked with recognized text
     * @param onError Callback invoked with error message
     */
    fun startListening(
        language: String,
        onResult: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        if (!isAvailable()) {
            onError("Voice input is not available on this device")
            return
        }
        
        // Clean up any existing recognizer
        stopListening()
        
        // Create new recognizer
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(context)
        
        // Set up recognition listener
        speechRecognizer?.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                // Ready to listen
            }
            
            override fun onBeginningOfSpeech() {
                // User started speaking
            }
            
            override fun onRmsChanged(rmsdB: Float) {
                // Audio level changed
            }
            
            override fun onBufferReceived(buffer: ByteArray?) {
                // Audio buffer received
            }
            
            override fun onEndOfSpeech() {
                // User stopped speaking
            }
            
            override fun onError(error: Int) {
                val errorMessage = when (error) {
                    SpeechRecognizer.ERROR_AUDIO -> "Audio recording error"
                    SpeechRecognizer.ERROR_CLIENT -> "Client error"
                    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Microphone permission required"
                    SpeechRecognizer.ERROR_NETWORK -> "Network error"
                    SpeechRecognizer.ERROR_NETWORK_TIMEOUT -> "Network timeout"
                    SpeechRecognizer.ERROR_NO_MATCH -> "No speech detected. Please speak clearly"
                    SpeechRecognizer.ERROR_RECOGNIZER_BUSY -> "Speech recognizer is busy"
                    SpeechRecognizer.ERROR_SERVER -> "Server error"
                    SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "No speech detected"
                    else -> "Could not recognize speech. Please try again"
                }
                onError(errorMessage)
                stopListening()
            }
            
            override fun onResults(results: Bundle?) {
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                if (!matches.isNullOrEmpty()) {
                    onResult(matches[0])
                } else {
                    onError("No speech detected. Please speak clearly")
                }
                stopListening()
            }
            
            override fun onPartialResults(partialResults: Bundle?) {
                // Partial results available
            }
            
            override fun onEvent(eventType: Int, params: Bundle?) {
                // Reserved for future events
            }
        })
        
        // Create recognition intent
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, getLocaleForLanguage(language).toString())
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, getLocaleForLanguage(language).toString())
            putExtra(RecognizerIntent.EXTRA_ONLY_RETURN_LANGUAGE_PREFERENCE, false)
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, false)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
        }
        
        // Start listening
        speechRecognizer?.startListening(intent)
    }
    
    /**
     * Start listening for speech input with Flow-based API.
     * 
     * @param language Language code ("hi" for Hindi, "gu" for Gujarati)
     * @return Flow emitting SpeechRecognitionResult
     */
    fun startListeningFlow(language: String): Flow<SpeechRecognitionResult> = callbackFlow {
        if (!isAvailable()) {
            trySend(SpeechRecognitionResult.Error("Voice input is not available on this device"))
            close()
            return@callbackFlow
        }
        
        // Clean up any existing recognizer
        stopListening()
        
        // Create new recognizer
        val recognizer = SpeechRecognizer.createSpeechRecognizer(context)
        speechRecognizer = recognizer
        
        // Set up recognition listener
        recognizer.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                trySend(SpeechRecognitionResult.Ready)
            }
            
            override fun onBeginningOfSpeech() {
                trySend(SpeechRecognitionResult.Speaking)
            }
            
            override fun onRmsChanged(rmsdB: Float) {
                // Audio level changed
            }
            
            override fun onBufferReceived(buffer: ByteArray?) {
                // Audio buffer received
            }
            
            override fun onEndOfSpeech() {
                trySend(SpeechRecognitionResult.Processing)
            }
            
            override fun onError(error: Int) {
                val errorMessage = when (error) {
                    SpeechRecognizer.ERROR_AUDIO -> "Audio recording error"
                    SpeechRecognizer.ERROR_CLIENT -> "Client error"
                    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Microphone permission required"
                    SpeechRecognizer.ERROR_NETWORK -> "Network error"
                    SpeechRecognizer.ERROR_NETWORK_TIMEOUT -> "Network timeout"
                    SpeechRecognizer.ERROR_NO_MATCH -> "No speech detected. Please speak clearly"
                    SpeechRecognizer.ERROR_RECOGNIZER_BUSY -> "Speech recognizer is busy"
                    SpeechRecognizer.ERROR_SERVER -> "Server error"
                    SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "No speech detected"
                    else -> "Could not recognize speech. Please try again"
                }
                trySend(SpeechRecognitionResult.Error(errorMessage))
                close()
            }
            
            override fun onResults(results: Bundle?) {
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                if (!matches.isNullOrEmpty()) {
                    trySend(SpeechRecognitionResult.Success(matches[0]))
                } else {
                    trySend(SpeechRecognitionResult.Error("No speech detected. Please speak clearly"))
                }
                close()
            }
            
            override fun onPartialResults(partialResults: Bundle?) {
                // Partial results available
            }
            
            override fun onEvent(eventType: Int, params: Bundle?) {
                // Reserved for future events
            }
        })
        
        // Create recognition intent
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, getLocaleForLanguage(language).toString())
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, getLocaleForLanguage(language).toString())
            putExtra(RecognizerIntent.EXTRA_ONLY_RETURN_LANGUAGE_PREFERENCE, false)
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, false)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
        }
        
        // Start listening
        recognizer.startListening(intent)
        
        awaitClose {
            recognizer.destroy()
        }
    }
    
    /**
     * Stop listening and clean up resources.
     */
    fun stopListening() {
        speechRecognizer?.stopListening()
        speechRecognizer?.destroy()
        speechRecognizer = null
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
 * Sealed class representing speech recognition results.
 */
sealed class SpeechRecognitionResult {
    object Ready : SpeechRecognitionResult()
    object Speaking : SpeechRecognitionResult()
    object Processing : SpeechRecognitionResult()
    data class Success(val text: String) : SpeechRecognitionResult()
    data class Error(val message: String) : SpeechRecognitionResult()
}
