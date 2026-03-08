package com.prakriti.sahayak.domain.entities

import java.time.LocalDateTime

data class Achievement(
    val id: String,
    val title: String,
    val description: String,
    val iconRes: Int,
    val points: Int,
    val unlockedAt: LocalDateTime?,
    val requirement: AchievementRequirement
)

sealed class AchievementRequirement {
    data class CompleteConsecutiveDays(val days: Int) : AchievementRequirement()
    data class ReachPhase(val phase: TransitionPhase) : AchievementRequirement()
    data class EarnPoints(val points: Int) : AchievementRequirement()
    data class CompleteTasksInCategory(val category: TaskCategory, val count: Int) : AchievementRequirement()
}
