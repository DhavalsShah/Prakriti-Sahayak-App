package com.prakriti.sahayak.data.repositories

import com.prakriti.sahayak.data.local.database.FarmerProfileDao
import com.prakriti.sahayak.data.mappers.FarmerProfileMapper
import com.prakriti.sahayak.domain.entities.FarmerProfile
import com.prakriti.sahayak.domain.repositories.OnboardingRepository
import javax.inject.Inject

/**
 * Implementation of OnboardingRepository
 * Handles farmer profile storage and onboarding status
 */
class OnboardingRepositoryImpl @Inject constructor(
    private val farmerProfileDao: FarmerProfileDao,
    private val mapper: FarmerProfileMapper
) : OnboardingRepository {
    
    override suspend fun saveFarmerProfile(profile: FarmerProfile): Result<Unit> {
        return try {
            val entity = mapper.toEntity(profile, onboardingCompleted = true)
            farmerProfileDao.insertFarmerProfile(entity)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getFarmerProfile(): Result<FarmerProfile?> {
        return try {
            val entity = farmerProfileDao.getFarmerProfile()
            if (entity != null) {
                Result.success(mapper.toDomain(entity))
            } else {
                Result.success(null)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun isOnboardingCompleted(): Result<Boolean> {
        return try {
            val completed = farmerProfileDao.isOnboardingCompleted() ?: false
            Result.success(completed)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun setOnboardingCompleted(completed: Boolean): Result<Unit> {
        return try {
            farmerProfileDao.setOnboardingCompleted(completed)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
