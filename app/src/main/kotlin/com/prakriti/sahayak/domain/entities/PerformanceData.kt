package com.prakriti.sahayak.domain.entities

data class PerformanceData(
    val completionRate: Float,
    val categoryPerformance: Map<TaskCategory, Float>,
    val currentStreak: Int,
    val totalPoints: Int,
    val strongCategories: List<TaskCategory>,
    val weakCategories: List<TaskCategory>,
    val achievements: List<Achievement>
)
