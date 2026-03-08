package com.prakriti.sahayak.data.repositories

import com.prakriti.sahayak.data.remote.bedrock.BedrockService
import com.prakriti.sahayak.domain.repositories.BedrockRepository
import javax.inject.Inject

/**
 * Implementation of BedrockRepository interface
 * 
 * This repository implementation delegates to BedrockService for AWS API calls
 * and handles the mapping between data layer and domain layer.
 */
class BedrockRepositoryImpl @Inject constructor(
    private val bedrockService: BedrockService
) : BedrockRepository {
    
    override suspend fun queryBedrock(query: String): Result<String> {
        return bedrockService.sendQuery(query)
    }
}
