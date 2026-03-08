package com.prakriti.sahayak.domain.usecases.tasks

import com.prakriti.sahayak.domain.entities.DailyTask
import com.prakriti.sahayak.domain.entities.TaskCategory
import com.prakriti.sahayak.domain.repositories.TaskRepository
import java.time.LocalDate
import javax.inject.Inject

/**
 * Use case for retrieving daily tasks for a specific date
 * 
 * This use case:
 * 1. Retrieves tasks for the specified date from the repository
 * 2. Groups tasks by category for organized display
 * 3. Returns tasks in a structured format
 * 
 * Requirements: 2.1, 2.5
 */
class GetDailyTasksUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    /**
     * Get tasks for a specific date, grouped by category
     * 
     * @param date The date to retrieve tasks for
     * @return Result containing a map of TaskCategory to List of DailyTask, or error on failure
     */
    suspend operator fun invoke(date: LocalDate): Result<Map<TaskCategory, List<DailyTask>>> {
        // Retrieve tasks for the specified date
        val tasksResult = taskRepository.getTasksForDate(date)
        
        // Check if retrieval was successful
        if (tasksResult.isFailure) {
            return Result.failure(
                tasksResult.exceptionOrNull() 
                    ?: Exception("Failed to retrieve tasks for date: $date")
            )
        }
        
        val tasks = tasksResult.getOrNull() ?: emptyList()
        
        // Group tasks by category for organized display
        val groupedTasks = tasks.groupBy { it.category }
        
        return Result.success(groupedTasks)
    }
    
    /**
     * Get tasks for a specific date as a flat list (ungrouped)
     * 
     * @param date The date to retrieve tasks for
     * @return Result containing a list of DailyTask, or error on failure
     */
    suspend fun getTasksList(date: LocalDate): Result<List<DailyTask>> {
        return taskRepository.getTasksForDate(date)
    }
}
