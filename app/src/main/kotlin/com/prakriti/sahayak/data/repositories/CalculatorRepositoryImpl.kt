package com.prakriti.sahayak.data.repositories

import com.prakriti.sahayak.data.local.database.CalculationDao
import com.prakriti.sahayak.data.local.json.RecipeFormulaProvider
import com.prakriti.sahayak.data.mappers.CalculationMapper
import com.prakriti.sahayak.domain.entities.CalculationInput
import com.prakriti.sahayak.domain.entities.JeevamrutRecipe
import com.prakriti.sahayak.domain.repositories.CalculatorRepository
import javax.inject.Inject

/**
 * Implementation of CalculatorRepository interface
 * 
 * This repository implementation uses Room DAO for calculation history,
 * RecipeFormulaProvider for formula data, and CalculationMapper for entity conversion.
 */
class CalculatorRepositoryImpl @Inject constructor(
    private val calculationDao: CalculationDao,
    private val recipeFormulaProvider: RecipeFormulaProvider,
    private val calculationMapper: CalculationMapper
) : CalculatorRepository {
    
    override suspend fun calculateRecipe(
        cowCount: Int,
        buffaloCount: Int,
        landSizeAcres: Double
    ): Result<JeevamrutRecipe> {
        return try {
            val recipe = recipeFormulaProvider.calculateRecipe(
                cowCount, 
                buffaloCount, 
                landSizeAcres
            )
            Result.success(recipe)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun saveCalculation(
        input: CalculationInput,
        recipe: JeevamrutRecipe
    ): Result<Unit> {
        return try {
            val entity = calculationMapper.toEntity(input, recipe)
            calculationDao.insertCalculation(entity)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getCalculationHistory(): Result<List<CalculationInput>> {
        return try {
            val entities = calculationDao.getAllCalculations()
            val inputs = entities.map { calculationMapper.toDomain(it) }
            Result.success(inputs)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
