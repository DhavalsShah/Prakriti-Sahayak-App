package com.prakriti.sahayak.domain.usecases.tasks

import com.prakriti.sahayak.data.progress.ProgressTracker
import com.prakriti.sahayak.domain.entities.Achievement
import com.prakriti.sahayak.domain.repositories.TaskRepository
import java.time.LocalDate
import java.time.LocalDateTime
import javax.inject.Inject

/**
 * Use case for completing a task
 * 
 * This use case orchestrates:
 * 1. Marking the task as complete in the repository
 * 2. Recording the completion in the progress tracker (points)
 * 3. Updating the streak counter
 * 4. Checking for newly unlocked achievements
 * 
 * Requirements: 2.2, 2.3, 4.1, 5.1
 */
class CompleteTaskUseCase @Inject constructor(
    private val taskRepository: TaskRepository,
    private val progressTracker: ProgressTracker
) {
    /**
     * Complete a task and update all related progress tracking
     * 
     * @param taskId The unique identifier of the task to complete
     * @param points The points value of the task
     * @param completedAt The timestamp when the task was completed
     * @return Result containing list of newly unlocked achievements, or error on failure
     */
    suspend operator fun invoke(
        taskId: String,
        points: Int,
        completedAt: LocalDateTime = LocalDateTime.now()
    ): Result<TaskCompletionResult> {
        // 1. Mark task as complete in repository
        val completeResult = taskRepository.completeTask(taskId, completedAt)
        if (completeResult.isFailure) {
            return Result.failure(
                completeResult.exceptionOrNull() 
                    ?: Exception("Failed to mark task as complete")
            )
        }
        
        val completionDate = completedAt.toLocalDate()
        
        // 2. Record task completion with points in progress tracker
        val recordResult = progressTracker.recordTaskCompletion(
            taskId = taskId,
            points = points,
            completionDate = completionDate
        )
        if (recordResult.isFailure) {
            return Result.failure(
                recordResult.exceptionOrNull() 
                    ?: Exception("Failed to record task completion in progress tracker")
            )
        }
        
        // 3. Update streak counter
        val streakResult = progressTracker.updateStreak(completionDate)
        val currentStreak = streakResult.getOrElse { 0 }
        
        // 4. Check for achievement unlocks
        val achievementsResult = progressTracker.checkAndUnlockAchievements()
        val newAchievements = achievementsResult.getOrElse { emptyList() }
        
        return Result.success(
            TaskCompletionResult(
                currentStreak = currentStreak,
                newAchievements = newAchievements,
                pointsEarned = points
            )
        )
    }
}

/**
 * Result of completing a task
 * 
 * @property currentStreak The farmer's current streak after this completion
 * @property newAchievements List of achievements unlocked by this completion
 * @property pointsEarned The points earned for completing this task
 */
data class TaskCompletionResult(
    val currentStreak: Int,
    val newAchievements: List<Achievement>,
    val pointsEarned: Int
)
