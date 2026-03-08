package com.prakriti.sahayak.domain.repositories

import com.prakriti.sahayak.domain.entities.DailyTask
import java.time.LocalDate
import java.time.LocalDateTime

interface TaskRepository {
    suspend fun insertTasks(tasks: List<DailyTask>): Result<Unit>
    suspend fun getTasksForDate(date: LocalDate): Result<List<DailyTask>>
    suspend fun completeTask(taskId: String, completedAt: LocalDateTime): Result<Unit>
    suspend fun getTasksInDateRange(startDate: LocalDate, endDate: LocalDate): Result<List<DailyTask>>
    suspend fun getCompletionStats(startDate: LocalDate, endDate: LocalDate): Result<CompletionStats>
    suspend fun getTaskHistory(startDate: LocalDate, endDate: LocalDate): Result<List<DailyTask>>
    suspend fun hasTasksGenerated(): Result<Boolean>
}

data class CompletionStats(
    val totalTasks: Int,
    val completedTasks: Int,
    val completionRate: Float
)
