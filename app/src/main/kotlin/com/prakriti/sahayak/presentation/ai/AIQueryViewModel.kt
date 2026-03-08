package com.prakriti.sahayak.presentation.ai

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prakriti.sahayak.domain.usecases.ai.QueryBedrockUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AIQueryViewModel @Inject constructor(
    private val queryBedrockUseCase: QueryBedrockUseCase
) : ViewModel() {

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun submitQuery(query: String) {
        if (query.isBlank()) return
        
        viewModelScope.launch {
            // Add user message
            val userMessage = ChatMessage(
                text = query,
                isFromUser = true,
                timestamp = System.currentTimeMillis()
            )
            _messages.value = _messages.value + userMessage
            
            // Show loading
            _isLoading.value = true
            
            // Query AI
            queryBedrockUseCase(query)
                .onSuccess { response ->
                    val aiMessage = ChatMessage(
                        text = response,
                        isFromUser = false,
                        timestamp = System.currentTimeMillis()
                    )
                    _messages.value = _messages.value + aiMessage
                }
                .onFailure { error ->
                    val errorMessage = ChatMessage(
                        text = "Sorry, I encountered an error: ${error.message ?: "Unknown error"}. Please check your internet connection and try again.",
                        isFromUser = false,
                        isError = true,
                        timestamp = System.currentTimeMillis()
                    )
                    _messages.value = _messages.value + errorMessage
                }
            
            _isLoading.value = false
        }
    }

    fun clearConversation() {
        _messages.value = emptyList()
    }
}

data class ChatMessage(
    val text: String,
    val isFromUser: Boolean,
    val isError: Boolean = false,
    val timestamp: Long
)

sealed class AIQueryState {
    object Initial : AIQueryState()
    object Loading : AIQueryState()
    data class Success(val response: String) : AIQueryState()
    data class Error(val message: String) : AIQueryState()
}
