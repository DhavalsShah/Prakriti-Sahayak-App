package com.prakriti.sahayak.domain.usecases.timeline

import com.prakriti.sahayak.domain.repositories.TimelineRepository
import javax.inject.Inject

/**
 * Use case for updating the conversion year in the timeline
 * 
 * This use case encapsulates the business logic for updating the farmer's
 * current year in the 3-year organic farming conversion cycle.
 * It includes validation to ensure the year is valid (1, 2, or 3).
 * 
 * @property repository The timeline repository for data access
 */
class UpdateTimelineUseCase @Inject constructor(
    private val repository: TimelineRepository
) {
    /**
     * Updates the conversion year with validation
     * 
     * Business Rule: Year must be 1, 2, or 3 representing the three phases
     * of organic farming conversion (Soil Healing, Stabilization, Certified)
     * 
     * @param year The new conversion year (must be 1, 2, or 3)
     * @return Result containing Unit on success, or error on failure
     */
    suspend operator fun invoke(year: Int): Result<Unit> {
        // Validation: Year must be in valid range
        if (year !in 1..3) {
            return Result.failure(
                IllegalArgumentException("Year must be 1, 2, or 3. Got: $year")
            )
        }
        
        return repository.updateConversionYear(year)
    }
}
