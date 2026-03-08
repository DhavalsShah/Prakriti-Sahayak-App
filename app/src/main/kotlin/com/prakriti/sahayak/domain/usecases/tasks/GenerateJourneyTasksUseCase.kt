package com.prakriti.sahayak.domain.usecases.tasks

import com.prakriti.sahayak.data.task.TaskGenerationEngine
import com.prakriti.sahayak.domain.entities.FarmerProfile
import com.prakriti.sahayak.domain.repositories.TaskRepository
import javax.inject.Inject

/**
 * Use case for generating the complete 3-year journey of daily tasks
 * 
 * This use case orchestrates:
 * 1. Task generation via TaskGenerationEngine
 * 2. Batch insertion into the database via TaskRepository
 * 3. Error handling and user feedback
 * 
 * Requirements: 1.1, 1.5
 */
class GenerateJourneyTasksUseCase @Inject constructor(
    private val taskGenerationEngine: TaskGenerationEngine,
    private val taskRepository: TaskRepository
) {
    /**
     * Generate and persist all tasks for the farmer's 3-year journey
     * 
     * @param farmerProfile The farmer's profile containing farm details and preferences
     * @param language The language code for task content (e.g., "hi", "en", "mr")
     * @return Result containing Unit on success, or error on failure
     */
    suspend operator fun invoke(
        farmerProfile: FarmerProfile,
        language: String
    ): Result<Unit> {
        // Generate all 1,095 tasks for the 3-year journey
        val tasksResult = taskGenerationEngine.generateCompleteJourney(
            farmerProfile = farmerProfile,
            language = language
        )
        
        // Check if generation was successful
        if (tasksResult.isFailure) {
            return Result.failure(
                tasksResult.exceptionOrNull() 
                    ?: Exception("Failed to generate tasks")
            )
        }
        
        val tasks = tasksResult.getOrNull() ?: emptyList()
        
        // Validate that we have the expected number of tasks
        if (tasks.isEmpty()) {
            return Result.failure(
                Exception("Task generation produced no tasks")
            )
        }
        
        // Insert tasks in batches to the database
        // The repository handles batch insertion internally
        return taskRepository.insertTasks(tasks)
    }
}
