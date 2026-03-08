package com.prakriti.sahayak.domain.usecases.tasks

import com.prakriti.sahayak.domain.entities.DailyTask
import com.prakriti.sahayak.domain.entities.TaskCategory
import com.prakriti.sahayak.domain.repositories.CompletionStats
import com.prakriti.sahayak.domain.repositories.TaskRepository
import java.time.LocalDate
import javax.inject.Inject

/**
 * Use case for retrieving task history and analytics
 * 
 * This use case:
 * 1. Retrieves completed tasks for a date range
 * 2. Calculates analytics and trends
 * 3. Provides insights into task completion patterns
 * 
 * Requirements: 12.1, 12.4
 */
class GetTaskHistoryUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    /**
     * Get task history with analytics for a date range
     * 
     * @param startDate The start date of the range
     * @param endDate The end date of the range
     * @return Result containing TaskHistory with analytics, or error on failure
     */
    suspend operator fun invoke(
        startDate: LocalDate,
        endDate: LocalDate
    ): Result<TaskHistory> {
        // Validate date range
        if (startDate.isAfter(endDate)) {
            return Result.failure(
                IllegalArgumentException("Start date must be before or equal to end date")
            )
        }
        
        // Get tasks in date range
        val tasksResult = taskRepository.getTasksInDateRange(startDate, endDate)
        if (tasksResult.isFailure) {
            return Result.failure(
                tasksResult.exceptionOrNull() 
                    ?: Exception("Failed to retrieve task history")
            )
        }
        
        val tasks = tasksResult.getOrNull() ?: emptyList()
        
        // Get completion stats
        val statsResult = taskRepository.getCompletionStats(startDate, endDate)
        if (statsResult.isFailure) {
            return Result.failure(
                statsResult.exceptionOrNull() 
                    ?: Exception("Failed to retrieve completion stats")
            )
        }
        
        val stats = statsResult.getOrThrow()
        
        // Calculate category breakdown
        val categoryBreakdown = calculateCategoryBreakdown(tasks)
        
        // Calculate daily completion trend
        val dailyTrend = calculateDailyTrend(tasks, startDate, endDate)
        
        // Calculate productive days
        val productiveDays = identifyProductiveDays(tasks)
        
        return Result.success(
            TaskHistory(
                tasks = tasks,
                completionStats = stats,
                categoryBreakdown = categoryBreakdown,
                dailyCompletionTrend = dailyTrend,
                productiveDays = productiveDays,
                dateRange = DateRange(startDate, endDate)
            )
        )
    }
    
    /**
     * Get only completed tasks for a date range
     */
    suspend fun getCompletedTasks(
        startDate: LocalDate,
        endDate: LocalDate
    ): Result<List<DailyTask>> {
        return taskRepository.getTaskHistory(startDate, endDate)
    }
    
    /**
     * Calculate category breakdown from tasks
     */
    private fun calculateCategoryBreakdown(tasks: List<DailyTask>): Map<TaskCategory, CategoryStats> {
        val completedTasks = tasks.filter { it.isCompleted }
        
        return TaskCategory.values().associateWith { category ->
            val categoryTasks = tasks.filter { it.category == category }
            val completedCount = categoryTasks.count { it.isCompleted }
            val totalCount = categoryTasks.size
            val completionRate = if (totalCount > 0) {
                completedCount.toFloat() / totalCount.toFloat()
            } else {
                0f
            }
            
            CategoryStats(
                totalTasks = totalCount,
                completedTasks = completedCount,
                completionRate = completionRate,
                pointsEarned = categoryTasks.filter { it.isCompleted }.sumOf { it.points }
            )
        }
    }
    
    /**
     * Calculate daily completion trend
     */
    private fun calculateDailyTrend(
        tasks: List<DailyTask>,
        startDate: LocalDate,
        endDate: LocalDate
    ): List<DailyCompletionData> {
        val tasksByDate = tasks.groupBy { it.date }
        val trend = mutableListOf<DailyCompletionData>()
        
        var currentDate = startDate
        while (!currentDate.isAfter(endDate)) {
            val dayTasks = tasksByDate[currentDate] ?: emptyList()
            val completedCount = dayTasks.count { it.isCompleted }
            val totalCount = dayTasks.size
            val completionRate = if (totalCount > 0) {
                completedCount.toFloat() / totalCount.toFloat()
            } else {
                0f
            }
            
            trend.add(
                DailyCompletionData(
                    date = currentDate,
                    completedTasks = completedCount,
                    totalTasks = totalCount,
                    completionRate = completionRate
                )
            )
            
            currentDate = currentDate.plusDays(1)
        }
        
        return trend
    }
    
    /**
     * Identify productive days (days with high completion rates)
     */
    private fun identifyProductiveDays(tasks: List<DailyTask>): List<LocalDate> {
        val tasksByDate = tasks.groupBy { it.date }
        
        return tasksByDate
            .filter { (_, dayTasks) ->
                val completedCount = dayTasks.count { it.isCompleted }
                val totalCount = dayTasks.size
                totalCount > 0 && (completedCount.toFloat() / totalCount.toFloat()) >= 0.8f
            }
            .keys
            .sorted()
    }
}

/**
 * Task history with analytics
 */
data class TaskHistory(
    val tasks: List<DailyTask>,
    val completionStats: CompletionStats,
    val categoryBreakdown: Map<TaskCategory, CategoryStats>,
    val dailyCompletionTrend: List<DailyCompletionData>,
    val productiveDays: List<LocalDate>,
    val dateRange: DateRange
)

/**
 * Statistics for a specific category
 */
data class CategoryStats(
    val totalTasks: Int,
    val completedTasks: Int,
    val completionRate: Float,
    val pointsEarned: Int
)

/**
 * Daily completion data for trend analysis
 */
data class DailyCompletionData(
    val date: LocalDate,
    val completedTasks: Int,
    val totalTasks: Int,
    val completionRate: Float
)

/**
 * Date range for history queries
 */
data class DateRange(
    val startDate: LocalDate,
    val endDate: LocalDate
)
