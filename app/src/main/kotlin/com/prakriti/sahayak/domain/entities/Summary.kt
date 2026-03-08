package com.prakriti.sahayak.domain.entities

import java.time.LocalDate

data class WeeklySummary(
    val weekStartDate: LocalDate,
    val tasksCompleted: Int,
    val totalTasks: Int,
    val pointsEarned: Int,
    val topCategory: TaskCategory?,
    val completionRate: Float
)

data class MonthlySummary(
    val month: Int,
    val year: Int,
    val tasksCompleted: Int,
    val totalTasks: Int,
    val pointsEarned: Int,
    val achievementsUnlocked: List<Achievement>,
    val completionRate: Float,
    val categoryBreakdown: Map<TaskCategory, Int>
)

data class TaskCompletion(
    val taskId: String,
    val completedAt: java.time.LocalDateTime,
    val category: TaskCategory,
    val points: Int
)
