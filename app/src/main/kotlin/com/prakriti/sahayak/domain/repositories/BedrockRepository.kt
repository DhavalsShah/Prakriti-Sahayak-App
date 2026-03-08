package com.prakriti.sahayak.domain.repositories

/**
 * Repository interface for AWS Bedrock AI operations
 * 
 * This interface defines the contract for querying the AWS Bedrock AI service
 * to get farming advice and guidance. Implementation is in the data layer.
 */
interface BedrockRepository {
    /**
     * Sends a query to AWS Bedrock and retrieves the AI response
     * 
     * @param query The farming question or query from the user (must be non-empty)
     * @return Result containing the AI response text on success, or error on failure
     */
    suspend fun queryBedrock(query: String): Result<String>
}
