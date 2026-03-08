package com.prakriti.sahayak.di

import com.prakriti.sahayak.data.repositories.BedrockRepositoryImpl
import com.prakriti.sahayak.data.repositories.CalculatorRepositoryImpl
import com.prakriti.sahayak.data.repositories.OnboardingRepositoryImpl
import com.prakriti.sahayak.data.repositories.TaskRepositoryImpl
import com.prakriti.sahayak.data.repositories.TimelineRepositoryImpl
import com.prakriti.sahayak.domain.repositories.BedrockRepository
import com.prakriti.sahayak.domain.repositories.CalculatorRepository
import com.prakriti.sahayak.domain.repositories.OnboardingRepository
import com.prakriti.sahayak.domain.repositories.TaskRepository
import com.prakriti.sahayak.domain.repositories.TimelineRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for binding repository interfaces to implementations
 * 
 * This module ensures that when domain layer requests a repository interface,
 * Hilt provides the corresponding data layer implementation.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    
    @Binds
    @Singleton
    abstract fun bindTimelineRepository(
        impl: TimelineRepositoryImpl
    ): TimelineRepository
    
    @Binds
    @Singleton
    abstract fun bindCalculatorRepository(
        impl: CalculatorRepositoryImpl
    ): CalculatorRepository
    
    @Binds
    @Singleton
    abstract fun bindBedrockRepository(
        impl: BedrockRepositoryImpl
    ): BedrockRepository
    
    @Binds
    @Singleton
    abstract fun bindOnboardingRepository(
        impl: OnboardingRepositoryImpl
    ): OnboardingRepository
    
    @Binds
    @Singleton
    abstract fun bindTaskRepository(
        impl: TaskRepositoryImpl
    ): TaskRepository
}
