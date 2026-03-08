package com.prakriti.sahayak.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scheduled_reminders")
data class ReminderEntity(
    @PrimaryKey val id: String,
    val taskId: String,
    val reminderTime: Long,
    val isDismissed: Boolean,
    val notificationType: String
)
