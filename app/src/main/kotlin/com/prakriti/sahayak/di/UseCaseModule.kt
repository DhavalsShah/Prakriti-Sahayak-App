package com.prakriti.sahayak.di

import android.content.Context
import com.prakriti.sahayak.data.local.json.RecipeFormulaProvider
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for providing use case and service dependencies
 * 
 * This module provides services and utilities needed by repositories and use cases.
 */
@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    
    @Provides
    @Singleton
    fun provideRecipeFormulaProvider(
        @ApplicationContext context: Context
    ): RecipeFormulaProvider {
        return RecipeFormulaProvider(context)
    }
}
