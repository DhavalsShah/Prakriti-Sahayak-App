package com.prakriti.sahayak.domain.repositories

import com.prakriti.sahayak.domain.entities.FarmerProfile

/**
 * Repository interface for onboarding operations
 */
interface OnboardingRepository {
    suspend fun saveFarmerProfile(profile: FarmerProfile): Result<Unit>
    suspend fun getFarmerProfile(): Result<FarmerProfile?>
    suspend fun isOnboardingCompleted(): Result<Boolean>
    suspend fun setOnboardingCompleted(completed: Boolean): Result<Unit>
}
