package com.prakriti.sahayak.domain.usecases.onboarding

import com.prakriti.sahayak.domain.repositories.OnboardingRepository
import javax.inject.Inject

/**
 * Use case for checking if onboarding has been completed
 */
class CheckOnboardingStatusUseCase @Inject constructor(
    private val repository: OnboardingRepository
) {
    suspend operator fun invoke(): Result<Boolean> {
        return repository.isOnboardingCompleted()
    }
}
