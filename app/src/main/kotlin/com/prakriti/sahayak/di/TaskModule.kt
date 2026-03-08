package com.prakriti.sahayak.di

import com.prakriti.sahayak.data.progress.ProgressTracker
import com.prakriti.sahayak.data.progress.ProgressTrackerImpl
import com.prakriti.sahayak.data.task.TaskGenerationEngine
import com.prakriti.sahayak.data.task.TaskGenerationEngineImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for task-related dependencies
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class TaskModule {
    
    @Binds
    @Singleton
    abstract fun bindTaskGenerationEngine(
        impl: TaskGenerationEngineImpl
    ): TaskGenerationEngine
    
    @Binds
    @Singleton
    abstract fun bindProgressTracker(
        impl: ProgressTrackerImpl
    ): ProgressTracker
}
