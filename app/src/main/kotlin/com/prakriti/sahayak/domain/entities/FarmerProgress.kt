package com.prakriti.sahayak.domain.entities

/**
 * Domain entity representing the farmer's overall progress
 * 
 * @property totalPoints Total points earned
 * @property currentStreak Current daily task completion streak
 * @property longestStreak Longest streak achieved
 * @property tasksCompleted Total tasks completed
 * @property achievementsUnlocked Number of achievements unlocked
 * @property level Current level based on points
 */
data class FarmerProgress(
    val totalPoints: Int = 0,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val tasksCompleted: Int = 0,
    val achievementsUnlocked: Int = 0
) {
    val level: Int
        get() = (totalPoints / 100) + 1  // Level up every 100 points
    
    val pointsToNextLevel: Int
        get() = ((level * 100) - totalPoints).coerceAtLeast(0)
}
