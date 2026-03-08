package com.prakriti.sahayak.presentation.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp
import com.prakriti.sahayak.data.remote.speech.TTSResult
import com.prakriti.sahayak.data.remote.speech.TextToSpeechService
import kotlinx.coroutines.launch
import com.prakriti.sahayak.R
import androidx.compose.ui.res.painterResource

/**
 * Reusable voice output button component.
 * Handles text-to-speech playback with play/pause controls.
 * 
 * @param text Text to speak
 * @param language Language code ("hi" for Hindi, "gu" for Gujarati)
 * @param modifier Modifier for customization
 * @param textToSpeechService Service for text-to-speech
 */
@Composable
fun VoiceOutputButton(
    text: String,
    language: String,
    modifier: Modifier = Modifier,
    textToSpeechService: TextToSpeechService
) {
    val scope = rememberCoroutineScope()
    
    var isInitialized by remember { mutableStateOf(false) }
    var isSpeaking by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showError by remember { mutableStateOf(false) }
    
    // Initialize TTS on first composition
    LaunchedEffect(Unit) {
        textToSpeechService.initialize(
            language = language,
            onReady = {
                isInitialized = true
            },
            onError = { error ->
                errorMessage = error
                showError = true
            }
        )
    }
    
    // Observe playing state
    val isPlayingState by textToSpeechService.isPlaying.collectAsState()
    
    LaunchedEffect(isPlayingState) {
        isSpeaking = isPlayingState
    }
    
    // Animation for speaking state
    val scale by animateFloatAsState(
        targetValue = if (isSpeaking) 1.2f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(500),
            repeatMode = RepeatMode.Reverse
        ),
        label = "speaker_scale"
    )
    
    // Cleanup on dispose
    DisposableEffect(Unit) {
        onDispose {
            textToSpeechService.stop()
        }
    }
    
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        IconButton(
            onClick = {
                if (!isInitialized) {
                    errorMessage = "Voice output is not available"
                    showError = true
                    return@IconButton
                }
                
                if (isSpeaking) {
                    // Stop speaking
                    textToSpeechService.stop()
                    isSpeaking = false
                } else {
                    // Start speaking
                    if (text.isNotBlank()) {
                        textToSpeechService.speak(text)
                        isSpeaking = true
                    } else {
                        errorMessage = "No text to speak"
                        showError = true
                    }
                }
            },
            modifier = Modifier
                .size(56.dp)
                .then(if (isSpeaking) Modifier.scale(scale) else Modifier),
            enabled = isInitialized && text.isNotBlank()
        ) {
            Icon(
                painter   = if (isSpeaking) painterResource(R.drawable.stop) else painterResource(id = R.drawable.volume_up),
                contentDescription = if (isSpeaking) "Stop speaking" else "Read aloud",
                tint = if (isSpeaking) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(32.dp)
            )
        }
        
        if (isSpeaking) {
            Text(
                text = "Speaking...",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
    
    // Error snackbar
    if (showError && errorMessage != null) {
        LaunchedEffect(showError) {
            kotlinx.coroutines.delay(3000)
            showError = false
            errorMessage = null
        }
        
        Snackbar(
            modifier = Modifier.padding(16.dp),
            action = {
                TextButton(onClick = { showError = false }) {
                    Text("Dismiss")
                }
            }
        ) {
            Text(errorMessage ?: "")
        }
    }
}

/**
 * Alternative implementation using Flow-based API.
 * Can be used for more complex state management.
 */
@Composable
fun VoiceOutputButtonFlow(
    text: String,
    language: String,
    modifier: Modifier = Modifier,
    textToSpeechService: TextToSpeechService
) {
    val scope = rememberCoroutineScope()
    
    var isInitialized by remember { mutableStateOf(false) }
    var ttsState by remember { mutableStateOf<TTSResult?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showError by remember { mutableStateOf(false) }
    
    // Initialize TTS on first composition
    LaunchedEffect(Unit) {
        textToSpeechService.initialize(
            language = language,
            onReady = {
                isInitialized = true
            },
            onError = { error ->
                errorMessage = error
                showError = true
            }
        )
    }
    
    val isSpeaking = ttsState is TTSResult.Speaking
    
    // Animation for speaking state
    val scale by animateFloatAsState(
        targetValue = if (isSpeaking) 1.2f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(500),
            repeatMode = RepeatMode.Reverse
        ),
        label = "speaker_scale"
    )
    
    // Cleanup on dispose
    DisposableEffect(Unit) {
        onDispose {
            textToSpeechService.stop()
        }
    }
    
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        IconButton(
            onClick = {
                if (!isInitialized) {
                    errorMessage = "Voice output is not available"
                    showError = true
                    return@IconButton
                }
                
                if (isSpeaking) {
                    // Stop speaking
                    textToSpeechService.stop()
                    ttsState = null
                } else {
                    // Start speaking
                    if (text.isNotBlank()) {
                        scope.launch {
                            textToSpeechService.speakFlow(text).collect { result ->
                                ttsState = result
                                when (result) {
                                    is TTSResult.Error -> {
                                        errorMessage = result.message
                                        showError = true
                                    }
                                    is TTSResult.Done -> {
                                        ttsState = null
                                    }
                                    else -> {}
                                }
                            }
                        }
                    } else {
                        errorMessage = "No text to speak"
                        showError = true
                    }
                }
            },
            modifier = Modifier
                .size(56.dp)
                .then(if (isSpeaking) Modifier.scale(scale) else Modifier),
            enabled = isInitialized && text.isNotBlank()
        ) {
            Icon(
                painter   = if (isSpeaking) painterResource(R.drawable.stop) else painterResource(id = R.drawable.volume_up),
                contentDescription = if (isSpeaking) "Stop speaking" else "Read aloud",
                tint = if (isSpeaking) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(32.dp)
            )
        }
        
        when (ttsState) {
            is TTSResult.Speaking -> {
                Text(
                    text = "Speaking...",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
            else -> {}
        }
    }
    
    // Error snackbar
    if (showError && errorMessage != null) {
        LaunchedEffect(showError) {
            kotlinx.coroutines.delay(3000)
            showError = false
            errorMessage = null
        }
        
        Snackbar(
            modifier = Modifier.padding(16.dp),
            action = {
                TextButton(onClick = { showError = false }) {
                    Text("Dismiss")
                }
            }
        ) {
            Text(errorMessage ?: "")
        }
    }
}

/**
 * Compact voice output button without text label.
 * Useful for inline placement in text areas.
 */
@Composable
fun CompactVoiceOutputButton(
    text: String,
    language: String,
    modifier: Modifier = Modifier,
    textToSpeechService: TextToSpeechService
) {
    val scope = rememberCoroutineScope()
    
    var isInitialized by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showError by remember { mutableStateOf(false) }
    
    // Initialize TTS on first composition
    LaunchedEffect(Unit) {
        textToSpeechService.initialize(
            language = language,
            onReady = {
                isInitialized = true
            },
            onError = { error ->
                errorMessage = error
                showError = true
            }
        )
    }
    
    // Observe playing state
    val isSpeaking by textToSpeechService.isPlaying.collectAsState()
    
    // Cleanup on dispose
    DisposableEffect(Unit) {
        onDispose {
            textToSpeechService.stop()
        }
    }
    
    IconButton(
        onClick = {
            if (!isInitialized) {
                errorMessage = "Voice output is not available"
                showError = true
                return@IconButton
            }
            
            if (isSpeaking) {
                textToSpeechService.stop()
            } else {
                if (text.isNotBlank()) {
                    textToSpeechService.speak(text)
                } else {
                    errorMessage = "No text to speak"
                    showError = true
                }
            }
        },
        modifier = modifier.size(40.dp),
        enabled = isInitialized && text.isNotBlank()
    ) {
        Icon(
            painter   = if (isSpeaking) painterResource(R.drawable.stop) else painterResource(id = R.drawable.volume_up),
            contentDescription = if (isSpeaking) "Stop speaking" else "Read aloud",
            tint = if (isSpeaking) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
    }
    
    // Error snackbar
    if (showError && errorMessage != null) {
        LaunchedEffect(showError) {
            kotlinx.coroutines.delay(3000)
            showError = false
            errorMessage = null
        }
        
        Snackbar(
            modifier = Modifier.padding(16.dp),
            action = {
                TextButton(onClick = { showError = false }) {
                    Text("Dismiss")
                }
            }
        ) {
            Text(errorMessage ?: "")
        }
    }
}
