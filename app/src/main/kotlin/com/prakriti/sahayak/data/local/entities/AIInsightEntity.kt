package com.prakriti.sahayak.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ai_insights")
data class AIInsightEntity(
    @PrimaryKey val id: String,
    val generatedAt: Long,
    val insightType: String, // "progress" or "phase_prep"
    val content: String, // JSON serialized insight
    val language: String
)
