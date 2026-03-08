package com.prakriti.sahayak.data.progress

import com.prakriti.sahayak.data.local.database.AchievementDao
import com.prakriti.sahayak.data.local.database.DailyTaskDao
import com.prakriti.sahayak.data.local.database.FarmerProgressDao
import com.prakriti.sahayak.data.local.entities.FarmerProgressEntity
import com.prakriti.sahayak.data.mappers.AchievementMapper
import com.prakriti.sahayak.data.mappers.DailyTaskMapper
import com.prakriti.sahayak.domain.entities.*
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import javax.inject.Inject

class ProgressTrackerImpl @Inject constructor(
    private val farmerProgressDao: FarmerProgressDao,
    private val dailyTaskDao: DailyTaskDao,
    private val achievementDao: AchievementDao,
    private val achievementMapper: AchievementMapper,
    private val dailyTaskMapper: DailyTaskMapper
) : ProgressTracker {
    
    companion object {
        // Point bonuses
        private const val DAILY_COMPLETION_BONUS = 100
        private const val WEEKLY_STREAK_BONUS = 200
        
        // Streak milestones for bonus points
        private val STREAK_MILESTONES = listOf(7, 14, 21, 30)
    }
    
    override suspend fun recordTaskCompletion(
        taskId: String,
        points: Int,
        completionDate: LocalDate
    ): Result<Unit> {
        return try {
            // Add points
            farmerProgressDao.addPoints(points)
            
            // Increment tasks completed counter
            farmerProgressDao.incrementTasksCompleted()
            
            // Update streak
            updateStreak(completionDate)
            
            // Check if all tasks for the day are completed for bonus
            val epochDay = completionDate.toEpochDay()
            val completedCount = dailyTaskDao.getCompletedTasksCount(epochDay)
            val totalCount = dailyTaskDao.getTotalTasksCount(epochDay)
            
            if (completedCount == totalCount && totalCount > 0) {
                // Award daily completion bonus
                farmerProgressDao.addPoints(DAILY_COMPLETION_BONUS)
            }
            
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun checkAndUnlockAchievements(): Result<List<Achievement>> {
        return try {
            val progress = farmerProgressDao.getProgress()
                ?: return Result.success(emptyList())
            
            val lockedAchievements = achievementDao.getLockedAchievements()
            val newlyUnlocked = mutableListOf<Achievement>()
            
            for (achievementEntity in lockedAchievements) {
                val achievement = achievementMapper.toDomain(achievementEntity)
                val shouldUnlock = when (achievement.requirement) {
                    is AchievementRequirement.CompleteConsecutiveDays -> {
                        progress.currentStreak >= achievement.requirement.days
                    }
                    is AchievementRequirement.EarnPoints -> {
                        progress.totalPoints >= achievement.requirement.points
                    }
                    is AchievementRequirement.ReachPhase -> {
                        val currentPhase = TransitionPhase.valueOf(progress.currentPhase)
                        currentPhase.ordinal >= achievement.requirement.phase.ordinal
                    }
                    is AchievementRequirement.CompleteTasksInCategory -> {
                        // Count completed tasks in specific category
                        val startEpochDay = progress.journeyStartDate
                        val endEpochDay = LocalDate.now().toEpochDay()
                        val completedTasks = dailyTaskDao.getCompletedTasksInRange(startEpochDay, endEpochDay)
                        val categoryCount = completedTasks.count { 
                            it.category == achievement.requirement.category.name 
                        }
                        categoryCount >= achievement.requirement.count
                    }
                }
                
                if (shouldUnlock) {
                    val now = System.currentTimeMillis()
                    achievementDao.unlockAchievement(achievement.id, now)
                    farmerProgressDao.unlockAchievement(achievement.id)
                    farmerProgressDao.addPoints(achievement.points)
                    newlyUnlocked.add(achievement.copy(unlockedAt = java.time.LocalDateTime.now()))
                }
            }
            
            Result.success(newlyUnlocked)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getWeeklySummary(weekStartDate: LocalDate): Result<WeeklySummary> {
        return try {
            val weekEndDate = weekStartDate.plusDays(6)
            val startEpochDay = weekStartDate.toEpochDay()
            val endEpochDay = weekEndDate.toEpochDay()
            
            val allTasks = dailyTaskDao.getTasksInRange(startEpochDay, endEpochDay)
            val completedTasks = dailyTaskDao.getCompletedTasksInRange(startEpochDay, endEpochDay)
            
            val totalTasks = allTasks.size
            val tasksCompleted = completedTasks.size
            val completionRate = if (totalTasks > 0) {
                tasksCompleted.toFloat() / totalTasks.toFloat()
            } else {
                0f
            }
            
            // Calculate points earned
            val pointsEarned = completedTasks.sumOf { it.points }
            
            // Find top category
            val categoryCount = completedTasks.groupBy { it.category }
                .mapValues { it.value.size }
            val topCategory = categoryCount.maxByOrNull { it.value }?.key?.let { 
                TaskCategory.valueOf(it) 
            }
            
            Result.success(
                WeeklySummary(
                    weekStartDate = weekStartDate,
                    tasksCompleted = tasksCompleted,
                    totalTasks = totalTasks,
                    pointsEarned = pointsEarned,
                    topCategory = topCategory,
                    completionRate = completionRate
                )
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getMonthlySummary(month: Int, year: Int): Result<MonthlySummary> {
        return try {
            val monthStart = LocalDate.of(year, month, 1)
            val monthEnd = monthStart.plusMonths(1).minusDays(1)
            val startEpochDay = monthStart.toEpochDay()
            val endEpochDay = monthEnd.toEpochDay()
            
            val allTasks = dailyTaskDao.getTasksInRange(startEpochDay, endEpochDay)
            val completedTasks = dailyTaskDao.getCompletedTasksInRange(startEpochDay, endEpochDay)
            
            val totalTasks = allTasks.size
            val tasksCompleted = completedTasks.size
            val completionRate = if (totalTasks > 0) {
                tasksCompleted.toFloat() / totalTasks.toFloat()
            } else {
                0f
            }
            
            // Calculate points earned
            val pointsEarned = completedTasks.sumOf { it.points }
            
            // Category breakdown
            val categoryBreakdown = completedTasks.groupBy { it.category }
                .mapKeys { TaskCategory.valueOf(it.key) }
                .mapValues { it.value.size }
            
            // Get achievements unlocked in this month
            val unlockedAchievements = achievementDao.getUnlockedAchievements()
                .filter { entity ->
                    entity.unlockedAt?.let { timestamp ->
                        val unlockDate = java.time.Instant.ofEpochMilli(timestamp)
                            .atZone(java.time.ZoneId.systemDefault())
                            .toLocalDate()
                        unlockDate.year == year && unlockDate.monthValue == month
                    } ?: false
                }
                .map { achievementMapper.toDomain(it) }
            
            Result.success(
                MonthlySummary(
                    month = month,
                    year = year,
                    tasksCompleted = tasksCompleted,
                    totalTasks = totalTasks,
                    pointsEarned = pointsEarned,
                    achievementsUnlocked = unlockedAchievements,
                    completionRate = completionRate,
                    categoryBreakdown = categoryBreakdown
                )
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getCurrentStreak(): Result<Int> {
        return try {
            val progress = farmerProgressDao.getProgress()
            Result.success(progress?.currentStreak ?: 0)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun updateStreak(completionDate: LocalDate): Result<Int> {
        return try {
            val progress = farmerProgressDao.getProgress()
            
            if (progress == null) {
                // Initialize progress if it doesn't exist
                val newProgress = FarmerProgressEntity(
                    id = "singleton",
                    totalPoints = 0,
                    currentStreak = 1,
                    longestStreak = 1,
                    lastCompletionDate = completionDate.toEpochDay(),
                    currentPhase = TransitionPhase.SOIL_HEALING.name,
                    journeyStartDate = completionDate.toEpochDay(),
                    tasksCompleted = 0,
                    achievementsUnlocked = "[]"
                )
                farmerProgressDao.insertOrUpdate(newProgress)
                return Result.success(1)
            }
            
            val lastCompletionDate = progress.lastCompletionDate?.let { 
                LocalDate.ofEpochDay(it) 
            }
            
            val newStreak = if (lastCompletionDate == null) {
                // First completion
                1
            } else {
                val daysBetween = ChronoUnit.DAYS.between(lastCompletionDate, completionDate)
                when {
                    daysBetween == 1L -> {
                        // Consecutive day - increment streak
                        val newStreakValue = progress.currentStreak + 1
                        
                        // Award bonus points for streak milestones
                        if (newStreakValue in STREAK_MILESTONES) {
                            farmerProgressDao.addPoints(WEEKLY_STREAK_BONUS)
                        }
                        
                        newStreakValue
                    }
                    daysBetween == 0L -> {
                        // Same day - maintain streak
                        progress.currentStreak
                    }
                    else -> {
                        // Streak broken - reset to 1
                        1
                    }
                }
            }
            
            farmerProgressDao.updateStreak(newStreak, completionDate.toEpochDay())
            Result.success(newStreak)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getTotalPoints(): Result<Int> {
        return try {
            val progress = farmerProgressDao.getProgress()
            Result.success(progress?.totalPoints ?: 0)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getCompletionRate(
        startDate: LocalDate,
        endDate: LocalDate
    ): Result<Float> {
        return try {
            val startEpochDay = startDate.toEpochDay()
            val endEpochDay = endDate.toEpochDay()
            
            val allTasks = dailyTaskDao.getTasksInRange(startEpochDay, endEpochDay)
            val completedTasks = dailyTaskDao.getCompletedTasksInRange(startEpochDay, endEpochDay)
            
            val completionRate = if (allTasks.isNotEmpty()) {
                completedTasks.size.toFloat() / allTasks.size.toFloat()
            } else {
                0f
            }
            
            Result.success(completionRate)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
