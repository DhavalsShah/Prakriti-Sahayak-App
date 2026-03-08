package com.prakriti.sahayak.data.local.database

import androidx.room.*
import com.prakriti.sahayak.data.local.entities.ReminderEntity

@Dao
interface ReminderDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReminder(reminder: ReminderEntity)
    
    @Query("SELECT * FROM scheduled_reminders WHERE taskId = :taskId AND isDismissed = 0")
    suspend fun getActiveRemindersForTask(taskId: String): List<ReminderEntity>
    
    @Query("UPDATE scheduled_reminders SET isDismissed = 1 WHERE taskId = :taskId")
    suspend fun dismissReminder(taskId: String)
    
    @Query("DELETE FROM scheduled_reminders WHERE taskId = :taskId")
    suspend fun cancelReminder(taskId: String)
    
    @Query("SELECT * FROM scheduled_reminders WHERE reminderTime <= :currentTime AND isDismissed = 0")
    suspend fun getDueReminders(currentTime: Long): List<ReminderEntity>
}
