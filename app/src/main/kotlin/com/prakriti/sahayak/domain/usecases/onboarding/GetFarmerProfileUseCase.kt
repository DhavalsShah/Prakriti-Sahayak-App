package com.prakriti.sahayak.domain.usecases.onboarding

import com.prakriti.sahayak.domain.entities.FarmerProfile
import com.prakriti.sahayak.domain.repositories.OnboardingRepository
import javax.inject.Inject

/**
 * Use case for retrieving farmer profile
 */
class GetFarmerProfileUseCase @Inject constructor(
    private val repository: OnboardingRepository
) {
    suspend operator fun invoke(): Result<FarmerProfile?> {
        return repository.getFarmerProfile()
    }
}
