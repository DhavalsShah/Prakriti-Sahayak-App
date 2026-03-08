package com.prakriti.sahayak.data.remote.bedrock.models

/**
 * Data classes for AWS Bedrock Converse API request
 * 
 * These models represent the structure required by the Bedrock Converse API
 * for sending messages to Claude models.
 */

data class ConverseRequest(
    val modelId: String,
    val messages: List<Message>,
    val inferenceConfig: InferenceConfig? = null
)

data class Message(
    val role: String, // "user" or "assistant"
    val content: List<ContentBlock>
)

data class ContentBlock(
    val text: String
)

data class InferenceConfig(
    val maxTokens: Int = 512,
    val temperature: Float = 0.7f
)
