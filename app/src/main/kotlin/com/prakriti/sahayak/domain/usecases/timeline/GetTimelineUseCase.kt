package com.prakriti.sahayak.domain.usecases.timeline

import com.prakriti.sahayak.domain.entities.Timeline
import com.prakriti.sahayak.domain.repositories.TimelineRepository
import java.time.LocalDate
import javax.inject.Inject

/**
 * Use case for retrieving the current timeline
 * 
 * This use case encapsulates the business logic for fetching the farmer's
 * organic farming transition timeline from the repository.
 * If no timeline exists, it automatically creates a default 3-year organic
 * transition timeline starting from today.
 * 
 * @property repository The timeline repository for data access
 */
class GetTimelineUseCase @Inject constructor(
    private val repository: TimelineRepository
) {
    /**
     * Retrieves the current timeline, creating a default one if none exists
     * 
     * @return Result containing Timeline on success, or error on failure
     */
    suspend operator fun invoke(): Result<Timeline> {
        val result = repository.getTimeline()
        
        return if (result.isFailure && result.exceptionOrNull()?.message?.contains("No timeline found") == true) {
            // Database is empty, create default timeline
            createDefaultTimeline()
        } else {
            result
        }
    }
    
    /**
     * Creates a default 3-year organic transition timeline
     * Phase 1 (Year 1): Soil Recovery - Focus on restoring soil health
     * Phase 2 (Year 2): Natural Fertilizers - Transitioning practices
     * Phase 3 (Year 3): Organic Certification - Ready for certification
     */
    private suspend fun createDefaultTimeline(): Result<Timeline> {
        val defaultTimeline = Timeline(
            currentYear = 1,
            startDate = LocalDate.now(),
            phaseLabel = "Soil Healing Phase"
        )
        
        return repository.saveTimeline(defaultTimeline)
            .map { defaultTimeline }
    }
}
