package com.prakriti.sahayak.data.progress

import com.prakriti.sahayak.domain.entities.Achievement
import com.prakriti.sahayak.domain.entities.MonthlySummary
import com.prakriti.sahayak.domain.entities.WeeklySummary
import java.time.LocalDate

interface ProgressTracker {
    suspend fun recordTaskCompletion(taskId: String, points: Int, completionDate: LocalDate): Result<Unit>
    suspend fun checkAndUnlockAchievements(): Result<List<Achievement>>
    suspend fun getWeeklySummary(weekStartDate: LocalDate): Result<WeeklySummary>
    suspend fun getMonthlySummary(month: Int, year: Int): Result<MonthlySummary>
    suspend fun getCurrentStreak(): Result<Int>
    suspend fun updateStreak(completionDate: LocalDate): Result<Int>
    suspend fun getTotalPoints(): Result<Int>
    suspend fun getCompletionRate(startDate: LocalDate, endDate: LocalDate): Result<Float>
}
