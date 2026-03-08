package com.prakriti.sahayak.domain.entities

import java.time.LocalDate
import java.time.LocalDateTime

/**
 * Domain entity representing a daily task for the farmer
 */
data class DailyTask(
    val id: String,
    val date: LocalDate,
    val title: String,
    val description: String,
    val category: TaskCategory,
    val phase: TransitionPhase,
    val points: Int,
    val isCompleted: Boolean,
    val completedAt: LocalDateTime?,
    val priority: TaskPriority,
    val language: String
)

enum class TaskCategory {
    SOIL_HEALTH,
    CROP_MANAGEMENT,
    DOCUMENTATION,
    LEARNING
}

enum class TransitionPhase {
    SOIL_HEALING,      // Months 1-12
    STABILIZATION,     // Months 13-24
    CERTIFICATION_READY // Months 25-36
}

enum class TaskPriority {
    LOW,
    MEDIUM,
    HIGH
}
