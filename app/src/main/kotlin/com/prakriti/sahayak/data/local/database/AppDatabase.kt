package com.prakriti.sahayak.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.prakriti.sahayak.data.local.entities.*

@Database(
    entities = [
        TimelineEntity::class,
        CalculationEntity::class,
        DailyTaskEntity::class,
        AchievementEntity::class,
        FarmerProgressEntity::class,
        FarmerProfileEntity::class,
        AIInsightEntity::class,
        ReminderEntity::class
    ],
    version = 4, // Incremented version for schema changes
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun timelineDao(): TimelineDao
    abstract fun calculationDao(): CalculationDao
    abstract fun dailyTaskDao(): DailyTaskDao
    abstract fun achievementDao(): AchievementDao
    abstract fun farmerProgressDao(): FarmerProgressDao
    abstract fun farmerProfileDao(): FarmerProfileDao
    abstract fun aiInsightDao(): AIInsightDao
    abstract fun reminderDao(): ReminderDao
}
