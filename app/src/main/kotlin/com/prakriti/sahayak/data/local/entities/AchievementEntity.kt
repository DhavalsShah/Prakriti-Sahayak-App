package com.prakriti.sahayak.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "achievements")
data class AchievementEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val iconName: String,
    val points: Int,
    val unlockedAt: Long?,
    val requirementType: String,
    val requirementValue: String // JSON for requirement data
)
