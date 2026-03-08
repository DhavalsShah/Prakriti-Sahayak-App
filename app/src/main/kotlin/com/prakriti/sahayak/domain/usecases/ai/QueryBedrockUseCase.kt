package com.prakriti.sahayak.domain.usecases.ai

import com.prakriti.sahayak.domain.repositories.BedrockRepository
import javax.inject.Inject

/**
 * Use case for querying AWS Bedrock AI service
 * 
 * This use case encapsulates the business logic for sending farming queries
 * to the AWS Bedrock AI service and receiving responses. It includes input
 * validation to ensure queries are not empty before sending.
 * 
 * @property repository The Bedrock repository for AI service access
 */
class QueryBedrockUseCase @Inject constructor(
    private val repository: BedrockRepository
) {
    /**
     * Sends a query to AWS Bedrock with validation
     * 
     * Business Rule: Query must not be empty or blank
     * 
     * @param query The farming question or query from the user (must be non-empty)
     * @return Result containing the AI response text on success, or error on failure
     */
    suspend operator fun invoke(query: String): Result<String> {
        // Validation: Query must not be blank
        if (query.isBlank()) {
            return Result.failure(
                IllegalArgumentException("Query cannot be empty")
            )
        }
        
        return repository.queryBedrock(query)
    }
}
