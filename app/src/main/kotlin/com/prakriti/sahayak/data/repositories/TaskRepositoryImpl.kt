package com.prakriti.sahayak.data.repositories

import com.prakriti.sahayak.data.local.database.DailyTaskDao
import com.prakriti.sahayak.data.mappers.DailyTaskMapper
import com.prakriti.sahayak.domain.entities.DailyTask
import com.prakriti.sahayak.domain.repositories.CompletionStats
import com.prakriti.sahayak.domain.repositories.TaskRepository
import kotlinx.coroutines.delay
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import javax.inject.Inject
import kotlin.math.pow

class TaskRepositoryImpl @Inject constructor(
    private val dailyTaskDao: DailyTaskDao,
    private val mapper: DailyTaskMapper
) : TaskRepository {
    
    companion object {
        private const val MAX_RETRY_ATTEMPTS = 3
        private const val INITIAL_RETRY_DELAY_MS = 100L
        private const val BATCH_SIZE = 500
    }
    
    override suspend fun insertTasks(tasks: List<DailyTask>): Result<Unit> {
        return executeWithRetry {
            // Batch insert for better performance
            tasks.chunked(BATCH_SIZE).forEach { batch ->
                val entities = mapper.toEntityList(batch)
                dailyTaskDao.insertTasks(entities)
            }
        }
    }
    
    override suspend fun getTasksForDate(date: LocalDate): Result<List<DailyTask>> {
        return executeWithRetry {
            val epochDay = date.toEpochDay()
            val entities = dailyTaskDao.getTasksForDate(epochDay)
            mapper.toDomainList(entities)
        }
    }
    
    override suspend fun completeTask(taskId: String, completedAt: LocalDateTime): Result<Unit> {
        return executeWithRetry {
            val timestamp = completedAt.atZone(ZoneId.systemDefault())
                .toInstant()
                .toEpochMilli()
            dailyTaskDao.completeTask(taskId, timestamp)
        }
    }
    
    override suspend fun getTasksInDateRange(
        startDate: LocalDate,
        endDate: LocalDate
    ): Result<List<DailyTask>> {
        return executeWithRetry {
            val startEpochDay = startDate.toEpochDay()
            val endEpochDay = endDate.toEpochDay()
            val entities = dailyTaskDao.getTasksInRange(startEpochDay, endEpochDay)
            mapper.toDomainList(entities)
        }
    }
    
    override suspend fun getCompletionStats(
        startDate: LocalDate,
        endDate: LocalDate
    ): Result<CompletionStats> {
        return executeWithRetry {
            val startEpochDay = startDate.toEpochDay()
            val endEpochDay = endDate.toEpochDay()
            
            val completedTasks = dailyTaskDao.getCompletedTasksInRange(startEpochDay, endEpochDay).size
            val totalTasks = dailyTaskDao.getTasksInRange(startEpochDay, endEpochDay).size
            
            val completionRate = if (totalTasks > 0) {
                completedTasks.toFloat() / totalTasks.toFloat()
            } else {
                0f
            }
            
            CompletionStats(
                totalTasks = totalTasks,
                completedTasks = completedTasks,
                completionRate = completionRate
            )
        }
    }
    
    override suspend fun getTaskHistory(
        startDate: LocalDate,
        endDate: LocalDate
    ): Result<List<DailyTask>> {
        return executeWithRetry {
            val startEpochDay = startDate.toEpochDay()
            val endEpochDay = endDate.toEpochDay()
            val entities = dailyTaskDao.getCompletedTasksInRange(startEpochDay, endEpochDay)
            mapper.toDomainList(entities)
        }
    }
    
    override suspend fun hasTasksGenerated(): Result<Boolean> {
        return executeWithRetry {
            dailyTaskDao.hasTasksGenerated()
        }
    }
    
    /**
     * Execute a database operation with retry logic and exponential backoff.
     * Retries up to MAX_RETRY_ATTEMPTS times with exponentially increasing delays.
     */
    private suspend fun <T> executeWithRetry(operation: suspend () -> T): Result<T> {
        var lastException: Exception? = null
        
        repeat(MAX_RETRY_ATTEMPTS) { attempt ->
            try {
                val result = operation()
                return Result.success(result)
            } catch (e: Exception) {
                lastException = e
                
                // Don't delay on the last attempt
                if (attempt < MAX_RETRY_ATTEMPTS - 1) {
                    // Exponential backoff: 100ms, 200ms, 400ms
                    val delayMs = INITIAL_RETRY_DELAY_MS * (2.0.pow(attempt.toDouble())).toLong()
                    delay(delayMs)
                }
            }
        }
        
        return Result.failure(
            lastException ?: Exception("Operation failed after $MAX_RETRY_ATTEMPTS attempts")
        )
    }
}
