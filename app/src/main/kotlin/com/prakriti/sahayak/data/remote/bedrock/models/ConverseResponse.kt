package com.prakriti.sahayak.data.remote.bedrock.models

/**
 * Data classes for AWS Bedrock Converse API response
 * 
 * These models represent the structure returned by the Bedrock Converse API
 * when receiving responses from Claude models.
 */

data class ConverseResponse(
    val output: Output,
    val stopReason: String,
    val usage: Usage
)

data class Output(
    val message: Message
)

data class Usage(
    val inputTokens: Int,
    val outputTokens: Int
)
