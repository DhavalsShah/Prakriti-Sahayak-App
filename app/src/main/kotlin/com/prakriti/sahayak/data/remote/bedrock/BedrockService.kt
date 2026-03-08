package com.prakriti.sahayak.data.remote.bedrock

import aws.sdk.kotlin.services.bedrockruntime.BedrockRuntimeClient
import aws.sdk.kotlin.services.bedrockruntime.converse
import aws.sdk.kotlin.services.bedrockruntime.model.ContentBlock
import aws.sdk.kotlin.services.bedrockruntime.model.ConversationRole
import aws.sdk.kotlin.services.bedrockruntime.model.InferenceConfiguration
import aws.sdk.kotlin.services.bedrockruntime.model.Message
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Service for interacting with AWS Bedrock Runtime API
 * 
 * This service wraps the AWS Bedrock Runtime Client and provides
 * a simplified interface for sending queries to Amazon Nova Lite model using the Converse API.
 */
@Singleton
class BedrockService @Inject constructor(
    private val client: BedrockRuntimeClient
) {
    suspend fun sendQuery(query: String): Result<String> = withContext(Dispatchers.IO) {
        try {
            // Build the Converse API request
            val response = client.converse {
                modelId = MODEL_ID
                
                // Configure inference parameters
                inferenceConfig = InferenceConfiguration {
                    maxTokens = 1000
                    temperature = 0.7f
                }
                
                // Build the message with user query
                messages = listOf(
                    Message {
                        role = ConversationRole.User
                        content = listOf(
                            ContentBlock.Text(query)
                        )
                    }
                )
            }

            // Extract text from the response
            val outputMessage = response.output
            val textContent = when (val output = outputMessage) {
                is aws.sdk.kotlin.services.bedrockruntime.model.ConverseOutput.Message -> {
                    output.value.content?.firstOrNull()?.let { contentBlock ->
                        when (contentBlock) {
                            is ContentBlock.Text -> contentBlock.value
                            else -> null
                        }
                    }
                }
                else -> null
            }

            if (textContent != null) {
                Result.success(textContent)
            } else {
                Result.failure(Exception("No text content in response"))
            }
        } catch (e: Exception) {
            // Provide more detailed error message
            val errorMessage = when {
                e.message?.contains("restJSON1", ignoreCase = true) == true -> 
                    "Authentication error: Please check your Bearer token in local.properties"
                e.message?.contains("UnauthorizedException", ignoreCase = true) == true -> 
                    "Unauthorized: Invalid or expired Bearer token"
                e.message?.contains("AccessDeniedException", ignoreCase = true) == true -> 
                    "Access denied: Check your AWS permissions"
                else -> e.message ?: "Unknown error occurred"
            }
            Result.failure(Exception(errorMessage, e))
        }
    }

    companion object {
        const val MODEL_ID = "amazon.nova-lite-v1:0"
    }
}
