package com.prakriti.sahayak.presentation.components

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.prakriti.sahayak.data.remote.speech.SpeechRecognitionResult
import com.prakriti.sahayak.data.remote.speech.SpeechRecognitionService
import kotlinx.coroutines.launch

/**
 * Reusable voice input button component.
 * Handles microphone permissions, speech recognition, and visual feedback.
 * 
 * @param onTextRecognized Callback invoked with recognized text
 * @param language Language code ("hi" for Hindi, "gu" for Gujarati)
 * @param modifier Modifier for customization
 * @param speechRecognitionService Service for speech recognition
 */
@Composable
fun VoiceInputButton(
    onTextRecognized: (String) -> Unit,
    language: String,
    modifier: Modifier = Modifier,
    speechRecognitionService: SpeechRecognitionService
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    
    var isListening by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showError by remember { mutableStateOf(false) }
    
    // Permission launcher
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            // Permission granted, start listening
            startListening(
                speechRecognitionService = speechRecognitionService,
                language = language,
                onListeningChanged = { isListening = it },
                onTextRecognized = onTextRecognized,
                onError = { error ->
                    errorMessage = error
                    showError = true
                }
            )
        } else {
            errorMessage = "Microphone permission is required for voice input"
            showError = true
        }
    }
    
    // Animation for listening state
    val scale by animateFloatAsState(
        targetValue = if (isListening) 1.2f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(500),
            repeatMode = RepeatMode.Reverse
        ),
        label = "mic_scale"
    )
    
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        IconButton(
            onClick = {
                if (isListening) {
                    // Stop listening
                    speechRecognitionService.stopListening()
                    isListening = false
                } else {
                    // Check permission
                    when (PackageManager.PERMISSION_GRANTED) {
                        ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.RECORD_AUDIO
                        ) -> {
                            // Permission already granted
                            startListening(
                                speechRecognitionService = speechRecognitionService,
                                language = language,
                                onListeningChanged = { isListening = it },
                                onTextRecognized = onTextRecognized,
                                onError = { error ->
                                    errorMessage = error
                                    showError = true
                                }
                            )
                        }
                        else -> {
                            // Request permission
                            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    }
                }
            },
            modifier = Modifier
                .size(56.dp)
                .then(if (isListening) Modifier.scale(scale) else Modifier)
        ) {
            Icon(
                imageVector = Icons.Default.Mic,
                contentDescription = if (isListening) "Stop listening" else "Start voice input",
                tint = if (isListening) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(32.dp)
            )
        }
        
        if (isListening) {
            Text(
                text = "Listening...",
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
 * Start listening for speech input using Flow-based API.
 */
private fun startListening(
    speechRecognitionService: SpeechRecognitionService,
    language: String,
    onListeningChanged: (Boolean) -> Unit,
    onTextRecognized: (String) -> Unit,
    onError: (String) -> Unit
) {
    if (!speechRecognitionService.isAvailable()) {
        onError("Voice input is not available on this device")
        return
    }
    
    onListeningChanged(true)
    
    speechRecognitionService.startListening(
        language = language,
        onResult = { text ->
            onListeningChanged(false)
            onTextRecognized(text)
        },
        onError = { error ->
            onListeningChanged(false)
            onError(error)
        }
    )
}

/**
 * Alternative implementation using Flow-based API.
 * Can be used for more complex state management.
 */
@Composable
fun VoiceInputButtonFlow(
    onTextRecognized: (String) -> Unit,
    language: String,
    modifier: Modifier = Modifier,
    speechRecognitionService: SpeechRecognitionService
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    
    var recognitionState by remember { mutableStateOf<SpeechRecognitionResult?>(null) }
    var showError by remember { mutableStateOf(false) }
    
    // Permission launcher
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            // Permission granted, start listening
            scope.launch {
                speechRecognitionService.startListeningFlow(language).collect { result ->
                    recognitionState = result
                    when (result) {
                        is SpeechRecognitionResult.Success -> {
                            onTextRecognized(result.text)
                        }
                        is SpeechRecognitionResult.Error -> {
                            showError = true
                        }
                        else -> {}
                    }
                }
            }
        } else {
            recognitionState = SpeechRecognitionResult.Error("Microphone permission is required for voice input")
            showError = true
        }
    }
    
    val isListening = recognitionState is SpeechRecognitionResult.Ready ||
                      recognitionState is SpeechRecognitionResult.Speaking ||
                      recognitionState is SpeechRecognitionResult.Processing
    
    // Animation for listening state
    val scale by animateFloatAsState(
        targetValue = if (isListening) 1.2f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(500),
            repeatMode = RepeatMode.Reverse
        ),
        label = "mic_scale"
    )
    
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        IconButton(
            onClick = {
                if (isListening) {
                    // Stop listening
                    speechRecognitionService.stopListening()
                    recognitionState = null
                } else {
                    // Check permission
                    when (PackageManager.PERMISSION_GRANTED) {
                        ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.RECORD_AUDIO
                        ) -> {
                            // Permission already granted, start listening
                            scope.launch {
                                speechRecognitionService.startListeningFlow(language).collect { result ->
                                    recognitionState = result
                                    when (result) {
                                        is SpeechRecognitionResult.Success -> {
                                            onTextRecognized(result.text)
                                        }
                                        is SpeechRecognitionResult.Error -> {
                                            showError = true
                                        }
                                        else -> {}
                                    }
                                }
                            }
                        }
                        else -> {
                            // Request permission
                            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    }
                }
            },
            modifier = Modifier
                .size(56.dp)
                .then(if (isListening) Modifier.scale(scale) else Modifier)
        ) {
            Icon(
                imageVector = Icons.Default.Mic,
                contentDescription = if (isListening) "Stop listening" else "Start voice input",
                tint = if (isListening) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(32.dp)
            )
        }
        
        when (recognitionState) {
            is SpeechRecognitionResult.Ready -> {
                Text(
                    text = "Ready...",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            is SpeechRecognitionResult.Speaking -> {
                Text(
                    text = "Listening...",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
            is SpeechRecognitionResult.Processing -> {
                Text(
                    text = "Processing...",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
            else -> {}
        }
    }
    
    // Error snackbar
    if (showError && recognitionState is SpeechRecognitionResult.Error) {
        LaunchedEffect(showError) {
            kotlinx.coroutines.delay(3000)
            showError = false
        }
        
        Snackbar(
            modifier = Modifier.padding(16.dp),
            action = {
                TextButton(onClick = { showError = false }) {
                    Text("Dismiss")
                }
            }
        ) {
            Text((recognitionState as SpeechRecognitionResult.Error).message)
        }
    }
}
