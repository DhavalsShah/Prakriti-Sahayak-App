package com.prakriti.sahayak

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.prakriti.sahayak.data.remote.speech.SpeechRecognitionService
import com.prakriti.sahayak.data.remote.speech.TextToSpeechService
import com.prakriti.sahayak.presentation.navigation.NavGraph
import com.prakriti.sahayak.presentation.theme.PrakritiSahayakTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    
    @Inject
    lateinit var speechRecognitionService: SpeechRecognitionService
    
    @Inject
    lateinit var textToSpeechService: TextToSpeechService
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PrakritiSahayakTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavGraph(
                        navController = navController,
                        speechRecognitionService = speechRecognitionService,
                        textToSpeechService = textToSpeechService
                    )
                }
            }
        }
    }
    
    override fun onDestroy() {
        super.onDestroy()
        // Clean up TTS resources
        textToSpeechService.shutdown()
    }
}
