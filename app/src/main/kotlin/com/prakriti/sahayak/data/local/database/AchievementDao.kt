package com.prakriti.sahayak.data.local.database

import androidx.room.*
import com.prakriti.sahayak.data.local.entities.AchievementEntity

@Dao
interface AchievementDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAchievements(achievements: List<AchievementEntity>)
    
    @Query("SELECT * FROM achievements ORDER BY unlockedAt DESC")
    suspend fun getAllAchievements(): List<AchievementEntity>
    
    @Query("SELECT * FROM achievements WHERE unlockedAt IS NOT NULL ORDER BY unlockedAt DESC")
    suspend fun getUnlockedAchievements(): List<AchievementEntity>
    
    @Query("SELECT * FROM achievements WHERE unlockedAt IS NULL")
    suspend fun getLockedAchievements(): List<AchievementEntity>
    
    @Query("UPDATE achievements SET unlockedAt = :unlockedAt WHERE id = :achievementId")
    suspend fun unlockAchievement(achievementId: String, unlockedAt: Long)
}
