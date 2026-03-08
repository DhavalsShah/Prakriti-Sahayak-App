package com.prakriti.sahayak.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "timeline")
data class TimelineEntity(
    @PrimaryKey val id: Int = 1,
    val currentYear: Int,
    val startDate: Long, // Unix timestamp
    val lastUpdated: Long
)
