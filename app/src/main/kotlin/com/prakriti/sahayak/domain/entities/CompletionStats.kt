package com.prakriti.sahayak.domain.entities

import java.time.LocalDate

data class CompletionStats(
    val startDate: LocalDate,
    val endDate: LocalDate,
    val totalTasks: Int,
    val completedTasks: Int,
    val completionRate: Float,
    val pointsEarned: Int,
    val categoryBreakdown: Map<TaskCategory, CategoryStats>
)

data class CategoryStats(
    val category: TaskCategory,
    val totalTasks: Int,
    val completedTasks: Int,
    val completionRate: Float
)
