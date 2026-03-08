package com.prakriti.sahayak.di

import android.content.Context
import androidx.room.Room
import com.prakriti.sahayak.data.local.database.AppDatabase
import com.prakriti.sahayak.data.local.database.CalculationDao
import com.prakriti.sahayak.data.local.database.FarmerProfileDao
import com.prakriti.sahayak.data.local.database.TimelineDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for providing database-related dependencies
 * 
 * This module provides the Room database instance and DAOs
 * as singletons throughout the application.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "prakriti_sahayak_db"
        ).build()
    }
    
    @Provides
    @Singleton
    fun provideTimelineDao(database: AppDatabase): TimelineDao {
        return database.timelineDao()
    }
    
    @Provides
    @Singleton
    fun provideCalculationDao(database: AppDatabase): CalculationDao {
        return database.calculationDao()
    }
    
    @Provides
    @Singleton
    fun provideFarmerProfileDao(database: AppDatabase): FarmerProfileDao {
        return database.farmerProfileDao()
    }
}
