package com.prakriti.sahayak.data.local.database

import androidx.room.*
import com.prakriti.sahayak.data.local.entities.DailyTaskEntity

@Dao
interface DailyTaskDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTasks(tasks: List<DailyTaskEntity>)
    
    @Query("SELECT * FROM daily_tasks WHERE date = :epochDay ORDER BY priority DESC, category ASC")
    suspend fun getTasksForDate(epochDay: Long): List<DailyTaskEntity>
    
    @Transaction
    suspend fun completeTask(taskId: String, completedAt: Long) {
        updateTaskCompletion(taskId, completedAt)
    }
    
    @Query("UPDATE daily_tasks SET isCompleted = 1, completedAt = :completedAt WHERE id = :taskId")
    suspend fun updateTaskCompletion(taskId: String, completedAt: Long)
    
    @Query("SELECT * FROM daily_tasks WHERE date BETWEEN :startEpochDay AND :endEpochDay ORDER BY date ASC")
    suspend fun getTasksInRange(startEpochDay: Long, endEpochDay: Long): List<DailyTaskEntity>
    
    @Query("SELECT COUNT(*) FROM daily_tasks WHERE date = :epochDay AND isCompleted = 1")
    suspend fun getCompletedTasksCount(epochDay: Long): Int
    
    @Query("SELECT COUNT(*) FROM daily_tasks WHERE date = :epochDay")
    suspend fun getTotalTasksCount(epochDay: Long): Int
    
    @Query("SELECT * FROM daily_tasks WHERE isCompleted = 1 AND date BETWEEN :startEpochDay AND :endEpochDay ORDER BY completedAt DESC")
    suspend fun getCompletedTasksInRange(startEpochDay: Long, endEpochDay: Long): List<DailyTaskEntity>
    
    @Query("SELECT COUNT(*) FROM daily_tasks")
    suspend fun getTotalTaskCount(): Int
    
    @Query("SELECT EXISTS(SELECT 1 FROM daily_tasks LIMIT 1)")
    suspend fun hasTasksGenerated(): Boolean
}
