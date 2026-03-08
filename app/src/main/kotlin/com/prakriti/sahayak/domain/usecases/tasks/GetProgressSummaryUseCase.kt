package com.prakriti.sahayak.domain.usecases.tasks

import com.prakriti.sahayak.data.progress.ProgressTracker
import com.prakriti.sahayak.domain.entities.Achievement
import com.prakriti.sahayak.domain.entities.MonthlySummary
import com.prakriti.sahayak.domain.entities.WeeklySummary
import java.time.LocalDate
import javax.inject.Inject

/**
 * Use case for retrieving progress summary data
 * 
 * This use case:
 * 1. Retrieves progress data from the tracker
 * 2. Calculates completion rates
 * 3. Returns formatted summary with all relevant metrics
 * 
 * Requirements: 4.6, 12.2, 12.3
 */
class GetProgressSummaryUseCase @Inject constructor(
    private val progressTracker: ProgressTracker
) {
    /**
     * Get comprehensive progress summary for display
     * 
     * @param weekStartDate The start date of the week for weekly summary
     * @param month The month for monthly summary (1-12)
     * @param year The year for monthly summary
     * @return Result containing ProgressSummary, or error on failure
     */
    suspend operator fun invoke(
        weekStartDate: LocalDate = LocalDate.now().minusDays(LocalDate.now().dayOfWeek.value.toLong() - 1),
        month: Int = LocalDate.now().monthValue,
        year: Int = LocalDate.now().year
    ): Result<ProgressSummary> {
        // Get weekly summary
        val weeklySummaryResult = progressTracker.getWeeklySummary(weekStartDate)
        if (weeklySummaryResult.isFailure) {
            return Result.failure(
                weeklySummaryResult.exceptionOrNull() 
                    ?: Exception("Failed to retrieve weekly summary")
            )
        }
        
        // Get monthly summary
        val monthlySummaryResult = progressTracker.getMonthlySummary(month, year)
        if (monthlySummaryResult.isFailure) {
            return Result.failure(
                monthlySummaryResult.exceptionOrNull() 
                    ?: Exception("Failed to retrieve monthly summary")
            )
        }
        
        // Get current streak
        val streakResult = progressTracker.getCurrentStreak()
        val currentStreak = streakResult.getOrElse { 0 }
        
        // Get total points
        val pointsResult = progressTracker.getTotalPoints()
        val totalPoints = pointsResult.getOrElse { 0 }
        
        // Get unlocked achievements
        val achievementsResult = progressTracker.checkAndUnlockAchievements()
        val achievements = achievementsResult.getOrElse { emptyList() }
        
        return Result.success(
            ProgressSummary(
                weeklySummary = weeklySummaryResult.getOrThrow(),
                monthlySummary = monthlySummaryResult.getOrThrow(),
                currentStreak = currentStreak,
                totalPoints = totalPoints,
                unlockedAchievements = achievements
            )
        )
    }
    
    /**
     * Get only weekly summary
     */
    suspend fun getWeeklySummary(weekStartDate: LocalDate): Result<WeeklySummary> {
        return progressTracker.getWeeklySummary(weekStartDate)
    }
    
    /**
     * Get only monthly summary
     */
    suspend fun getMonthlySummary(month: Int, year: Int): Result<MonthlySummary> {
        return progressTracker.getMonthlySummary(month, year)
    }
    
    /**
     * Get current streak count
     */
    suspend fun getCurrentStreak(): Result<Int> {
        return progressTracker.getCurrentStreak()
    }
    
    /**
     * Get total points accumulated
     */
    suspend fun getTotalPoints(): Result<Int> {
        return progressTracker.getTotalPoints()
    }
}

/**
 * Comprehensive progress summary for display
 * 
 * @property weeklySummary Summary of the current week's progress
 * @property monthlySummary Summary of the current month's progress
 * @property currentStreak The farmer's current daily completion streak
 * @property totalPoints Total points accumulated across all time
 * @property unlockedAchievements List of all unlocked achievements
 */
data class ProgressSummary(
    val weeklySummary: WeeklySummary,
    val monthlySummary: MonthlySummary,
    val currentStreak: Int,
    val totalPoints: Int,
    val unlockedAchievements: List<Achievement>
)
