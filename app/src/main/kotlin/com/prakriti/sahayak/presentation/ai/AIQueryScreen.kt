package com.prakriti.sahayak.presentation.ai

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.prakriti.sahayak.data.remote.speech.SpeechRecognitionService
import com.prakriti.sahayak.data.remote.speech.TextToSpeechService
import com.prakriti.sahayak.presentation.components.VoiceInputButton
import com.prakriti.sahayak.presentation.components.CompactVoiceOutputButton
import com.prakriti.sahayak.presentation.components.MarkdownText
import kotlinx.coroutines.launch

private val DarkGreen = Color(0xFF1B3A1B)
private val AccentGreen = Color(0xFF8BC34A)
private val UserBubbleColor = Color(0xFF4CAF50)
private val AiBubbleColor = Color(0xFF2E2E2E)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AIQueryScreen(
    onNavigateBack: () -> Unit,
    viewModel: AIQueryViewModel = hiltViewModel(),
    speechRecognitionService: SpeechRecognitionService,
    textToSpeechService: TextToSpeechService
) {
    val messages by viewModel.messages.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    var queryText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    
    // Default language (can be made configurable later)
    val currentLanguage = remember { "hi" } // Hindi

    // Auto-scroll to bottom when new messages arrive
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            coroutineScope.launch {
                listState.animateScrollToItem(messages.size - 1)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Column {
                        Text("AI Co-Pilot", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text(
                            text = "Organic Farming Assistant",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                actions = {
                    if (messages.isNotEmpty()) {
                        IconButton(onClick = { viewModel.clearConversation() }) {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = "Clear conversation",
                                tint = Color.White
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkGreen,
                    titleContentColor = Color.White
                )
            )
        },
        containerColor = Color(0xFFF5F5F5)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Messages List
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                if (messages.isEmpty()) {
                    // Welcome Screen
                    WelcomeScreen()
                } else {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(messages) { message ->
                            ChatBubble(
                                message = message,
                                textToSpeechService = textToSpeechService,
                                currentLanguage = currentLanguage
                            )
                        }
                        
                        // Loading indicator
                        if (isLoading) {
                            item {
                                TypingIndicator()
                            }
                        }
                    }
                }
            }

            // Input Area
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = 8.dp,
                color = Color.White
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Voice Input Button
                    VoiceInputButton(
                        onTextRecognized = { recognizedText ->
                            queryText = recognizedText
                        },
                        language = currentLanguage,
                        speechRecognitionService = speechRecognitionService,
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )
                    
                    OutlinedTextField(
                        value = queryText,
                        onValueChange = { queryText = it },
                        modifier = Modifier
                            .weight(1f),
                        placeholder = { Text("Ask about organic farming...") },
                        maxLines = 4,
                        shape = RoundedCornerShape(24.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AccentGreen,
                            unfocusedBorderColor = Color.Gray.copy(alpha = 0.3f)
                        )
                    )

                    FloatingActionButton(
                        onClick = {
                            if (queryText.isNotBlank() && !isLoading) {
                                viewModel.submitQuery(queryText)
                                queryText = ""
                            }
                        },
                        containerColor = if (queryText.isBlank() || isLoading) 
                            Color.Gray.copy(alpha = 0.3f) else AccentGreen,
                        modifier = Modifier.size(56.dp)
                    ) {
                        Icon(
                            Icons.Default.Send,
                            contentDescription = "Send",
                            tint = if (queryText.isBlank() || isLoading) 
                                Color.Gray else DarkGreen
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WelcomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🌱",
            fontSize = 64.sp
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Welcome to AI Co-Pilot",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = DarkGreen
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = "Your organic farming assistant",
            fontSize = 16.sp,
            color = Color.Gray
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Try asking:",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGreen
                )
                
                SuggestedQuestion("How do I prepare Jeevamrut?")
                SuggestedQuestion("What are the benefits of organic farming?")
                SuggestedQuestion("How to control pests naturally?")
                SuggestedQuestion("Best crops for organic farming?")
            }
        }
    }
}

@Composable
private fun SuggestedQuestion(text: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "•",
            fontSize = 16.sp,
            color = AccentGreen,
            modifier = Modifier.padding(end = 8.dp)
        )
        Text(
            text = text,
            fontSize = 14.sp,
            color = Color.Gray
        )
    }
}

@Composable
private fun ChatBubble(
    message: ChatMessage,
    textToSpeechService: TextToSpeechService,
    currentLanguage: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isFromUser) 
            Arrangement.End else Arrangement.Start
    ) {
        Card(
            modifier = Modifier
                .widthIn(max = 280.dp),
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = if (message.isFromUser) 16.dp else 4.dp,
                bottomEnd = if (message.isFromUser) 4.dp else 16.dp
            ),
            colors = CardDefaults.cardColors(
                containerColor = when {
                    message.isError -> Color(0xFFFFEBEE)
                    message.isFromUser -> UserBubbleColor
                    else -> AiBubbleColor
                }
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (!message.isFromUser) {
                        Text(
                            text = if (message.isError) "Error" else "AI Assistant",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (message.isError) 
                                Color(0xFFC62828) else AccentGreen,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                        
                        // Add voice output button for AI responses
                        if (!message.isError) {
                            CompactVoiceOutputButton(
                                text = message.text,
                                language = currentLanguage,
                                textToSpeechService = textToSpeechService,
                                modifier = Modifier.padding(start = 4.dp)
                            )
                        }
                    }
                }
                
                // Use MarkdownText for AI responses, regular Text for user messages
                if (message.isFromUser || message.isError) {
                    Text(
                        text = message.text,
                        fontSize = 15.sp,
                        color = when {
                            message.isError -> Color(0xFFC62828)
                            message.isFromUser -> Color.White
                            else -> Color.White
                        },
                        lineHeight = 20.sp
                    )
                } else {
                    MarkdownText(
                        markdown = message.text,
                        color = Color.White,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = 15.sp,
                            lineHeight = 20.sp
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun TypingIndicator() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = AiBubbleColor
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(3) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(
                                color = AccentGreen.copy(alpha = 0.6f),
                                shape = RoundedCornerShape(4.dp)
                            )
                    )
                }
            }
        }
    }
}
