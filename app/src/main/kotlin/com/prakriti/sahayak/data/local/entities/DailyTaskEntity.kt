package com.prakriti.sahayak.data.local.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "daily_tasks",
    indices = [Index(value = ["date"]), Index(value = ["isCompleted"])]
)
data class DailyTaskEntity(
    @PrimaryKey val id: String,
    val date: Long, // Epoch day for efficient indexing
    val title: String,
    val description: String,
    val category: String,
    val phase: String,
    val points: Int,
    val isCompleted: Boolean,
    val completedAt: Long?,
    val priority: String,
    val language: String
)
