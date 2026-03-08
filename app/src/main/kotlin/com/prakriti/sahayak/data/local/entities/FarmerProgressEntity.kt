package com.prakriti.sahayak.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "farmer_progress")
data class FarmerProgressEntity(
    @PrimaryKey val id: String = "singleton",
    val totalPoints: Int,
    val currentStreak: Int,
    val longestStreak: Int,
    val lastCompletionDate: Long?,
    val currentPhase: String,
    val journeyStartDate: Long,
    val tasksCompleted: Int,
    val achievementsUnlocked: String // JSON array of achievement IDs
)
