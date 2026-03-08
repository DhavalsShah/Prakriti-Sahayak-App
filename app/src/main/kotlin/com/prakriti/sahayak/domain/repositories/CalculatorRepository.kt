package com.prakriti.sahayak.domain.repositories

import com.prakriti.sahayak.domain.entities.CalculationInput
import com.prakriti.sahayak.domain.entities.JeevamrutRecipe

/**
 * Repository interface for Jeevamrut calculator operations
 * 
 * This interface defines the contract for calculating Jeevamrut recipes
 * and managing calculation history. Implementation is in the data layer.
 */
interface CalculatorRepository {
    /**
     * Calculates a Jeevamrut recipe based on livestock and land size
     * 
     * @param cowCount Number of cows (must be non-negative)
     * @param buffaloCount Number of buffaloes (must be non-negative)
     * @param landSizeAcres Size of farmland in acres (must be positive)
     * @return Result containing JeevamrutRecipe on success, or error on failure
     */
    suspend fun calculateRecipe(
        cowCount: Int,
        buffaloCount: Int,
        landSizeAcres: Double
    ): Result<JeevamrutRecipe>
    
    /**
     * Saves a calculation to history for future reference
     * 
     * @param input The input parameters used for the calculation
     * @param recipe The calculated recipe result
     * @return Result containing Unit on success, or error on failure
     */
    suspend fun saveCalculation(
        input: CalculationInput,
        recipe: JeevamrutRecipe
    ): Result<Unit>
    
    /**
     * Retrieves the history of all past calculations
     * 
     * @return Result containing list of CalculationInput on success, or error on failure
     */
    suspend fun getCalculationHistory(): Result<List<CalculationInput>>
}
