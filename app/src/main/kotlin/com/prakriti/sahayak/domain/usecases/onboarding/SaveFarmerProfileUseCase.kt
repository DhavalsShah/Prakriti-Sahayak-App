package com.prakriti.sahayak.domain.usecases.onboarding

import com.prakriti.sahayak.domain.entities.FarmerProfile
import com.prakriti.sahayak.domain.repositories.OnboardingRepository
import javax.inject.Inject

/**
 * Use case for saving farmer profile after onboarding
 */
class SaveFarmerProfileUseCase @Inject constructor(
    private val repository: OnboardingRepository
) {
    suspend operator fun invoke(profile: FarmerProfile): Result<Unit> {
        return repository.saveFarmerProfile(profile)
    }
}
