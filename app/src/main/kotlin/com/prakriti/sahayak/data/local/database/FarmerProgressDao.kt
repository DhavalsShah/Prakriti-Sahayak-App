package com.prakriti.sahayak.data.local.database

import androidx.room.*
import com.prakriti.sahayak.data.local.entities.FarmerProgressEntity
import org.json.JSONArray

@Dao
interface FarmerProgressDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(progress: FarmerProgressEntity)
    
    @Query("SELECT * FROM farmer_progress WHERE id = 'singleton'")
    suspend fun getProgress(): FarmerProgressEntity?
    
    @Transaction
    suspend fun addPoints(points: Int) {
        val current = getProgress()
        if (current != null) {
            insertOrUpdate(current.copy(totalPoints = current.totalPoints + points))
        }
    }
    
    @Transaction
    suspend fun updateStreak(streak: Int, date: Long) {
        val current = getProgress()
        if (current != null) {
            val longestStreak = maxOf(current.longestStreak, streak)
            insertOrUpdate(
                current.copy(
                    currentStreak = streak,
                    lastCompletionDate = date,
                    longestStreak = longestStreak
                )
            )
        }
    }
    
    @Transaction
    suspend fun incrementTasksCompleted() {
        val current = getProgress()
        if (current != null) {
            insertOrUpdate(current.copy(tasksCompleted = current.tasksCompleted + 1))
        }
    }
    
    @Transaction
    suspend fun unlockAchievement(achievementId: String) {
        val current = getProgress()
        if (current != null) {
            val achievements = parseAchievementIds(current.achievementsUnlocked).toMutableSet()
            achievements.add(achievementId)
            insertOrUpdate(current.copy(achievementsUnlocked = serializeAchievementIds(achievements)))
        }
    }
    
    private fun parseAchievementIds(json: String): Set<String> {
        return try {
            val jsonArray = JSONArray(json)
            (0 until jsonArray.length()).map { jsonArray.getString(it) }.toSet()
        } catch (e: Exception) {
            emptySet()
        }
    }
    
    private fun serializeAchievementIds(ids: Set<String>): String {
        return JSONArray(ids.toList()).toString()
    }
}
