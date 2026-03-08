package com.prakriti.sahayak.domain.usecases.calculator

import com.prakriti.sahayak.domain.entities.JeevamrutRecipe
import com.prakriti.sahayak.domain.repositories.CalculatorRepository
import javax.inject.Inject

/**
 * Use case for calculating Jeevamrut organic fertilizer recipe
 * 
 * This use case encapsulates the business logic for calculating the exact
 * quantities of ingredients needed for Jeevamrut based on the farmer's
 * livestock count and land size. It includes input validation to ensure
 * all values are valid before delegating to the repository.
 * 
 * @property repository The calculator repository for data access
 */
class CalculateJeevamrutUseCase @Inject constructor(
    private val repository: CalculatorRepository
) {
    /**
     * Calculates a Jeevamrut recipe with input validation
     * 
     * Business Rules:
     * - Cow count must be non-negative (0 or more)
     * - Buffalo count must be non-negative (0 or more)
     * - Land size must be positive (greater than 0)
     * 
     * @param cowCount Number of cows (must be >= 0)
     * @param buffaloCount Number of buffaloes (must be >= 0)
     * @param landSizeAcres Size of farmland in acres (must be > 0)
     * @return Result containing JeevamrutRecipe on success, or error on failure
     */
    suspend operator fun invoke(
        cowCount: Int,
        buffaloCount: Int,
        landSizeAcres: Double
    ): Result<JeevamrutRecipe> {
        // Validation: Livestock counts must be non-negative
        if (cowCount < 0) {
            return Result.failure(
                IllegalArgumentException("Cow count cannot be negative. Got: $cowCount")
            )
        }
        
        if (buffaloCount < 0) {
            return Result.failure(
                IllegalArgumentException("Buffalo count cannot be negative. Got: $buffaloCount")
            )
        }
        
        // Validation: Land size must be positive
        if (landSizeAcres <= 0) {
            return Result.failure(
                IllegalArgumentException("Land size must be positive. Got: $landSizeAcres")
            )
        }
        
        // Delegate to repository for calculation
        return repository.calculateRecipe(cowCount, buffaloCount, landSizeAcres)
    }
}
