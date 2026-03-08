package com.prakriti.sahayak.data.task

import com.prakriti.sahayak.domain.entities.DailyTask
import com.prakriti.sahayak.domain.entities.FarmerProfile
import java.time.LocalDate

interface TaskGenerationEngine {
    suspend fun generateCompleteJourney(
        farmerProfile: FarmerProfile,
        language: String
    ): Result<List<DailyTask>>
    
    suspend fun regenerateFutureTasks(
        farmerProfile: FarmerProfile,
        fromDate: LocalDate,
        language: String
    ): Result<List<DailyTask>>
    
    suspend fun validateTaskGeneration(): Result<Boolean>
}
