package com.prakriti.sahayak.presentation.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prakriti.sahayak.domain.entities.DailyTask
import com.prakriti.sahayak.domain.entities.TaskCategory
import com.prakriti.sahayak.domain.entities.TaskPriority
import com.prakriti.sahayak.domain.entities.TransitionPhase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class DailyTasksViewModel @Inject constructor(
    // TODO: Inject real use cases when repository is implemented
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<DailyTasksUiState>(DailyTasksUiState.Loading)
    val uiState: StateFlow<DailyTasksUiState> = _uiState.asStateFlow()
    
    private val _selectedDate = MutableStateFlow(LocalDate.now())
    val selectedDate: StateFlow<LocalDate> = _selectedDate.asStateFlow()
    
    init {
        loadTasksForDate(LocalDate.now())
    }
    
    fun loadTasksForDate(date: LocalDate) {
        viewModelScope.launch {
            _selectedDate.value = date
            _uiState.value = DailyTasksUiState.Loading
            
            // Mock data for demo
            val mockTasks = generateMockTasks(date)
            val groupedTasks = mockTasks.groupBy { it.category }
            
            _uiState.value = DailyTasksUiState.Success(
                tasks = groupedTasks,
                totalTasks = mockTasks.size,
                completedTasks = mockTasks.count { it.isCompleted },
                pointsEarned = mockTasks.filter { it.isCompleted }.sumOf { it.points },
                currentStreak = 7
            )
        }
    }
    
    fun completeTask(taskId: String) {
        viewModelScope.launch {
            val currentState = _uiState.value
            if (currentState is DailyTasksUiState.Success) {
                val updatedTasks = currentState.tasks.mapValues { (_, tasks) ->
                    tasks.map { task ->
                        if (task.id == taskId) {
                            task.copy(
                                isCompleted = !task.isCompleted,
                                completedAt = if (!task.isCompleted) LocalDateTime.now() else null
                            )
                        } else task
                    }
                }
                
                val allTasks = updatedTasks.values.flatten()
                _uiState.value = currentState.copy(
                    tasks = updatedTasks,
                    completedTasks = allTasks.count { it.isCompleted },
                    pointsEarned = allTasks.filter { it.isCompleted }.sumOf { it.points }
                )
            }
        }
    }
    
    private fun generateMockTasks(date: LocalDate): List<DailyTask> {
        return listOf(
            DailyTask(
                id = UUID.randomUUID().toString(),
                date = date,
                title = "Test Soil pH Level",
                description = "Measure and record the pH level of your soil in different areas of the farm",
                category = TaskCategory.SOIL_HEALTH,
                phase = TransitionPhase.SOIL_HEALING,
                points = 25,
                isCompleted = false,
                completedAt = null,
                priority = TaskPriority.HIGH,
                language = "en"
            ),
            DailyTask(
                id = UUID.randomUUID().toString(),
                date = date,
                title = "Apply Organic Compost",
                description = "Spread 2 inches of organic compost across the designated field area",
                category = TaskCategory.SOIL_HEALTH,
                phase = TransitionPhase.SOIL_HEALING,
                points = 50,
                isCompleted = true,
                completedAt = LocalDateTime.now().minusHours(2),
                priority = TaskPriority.HIGH,
                language = "en"
            ),
            DailyTask(
                id = UUID.randomUUID().toString(),
                date = date,
                title = "Inspect Crop Growth",
                description = "Walk through fields and check for any signs of pest damage or disease",
                category = TaskCategory.CROP_MANAGEMENT,
                phase = TransitionPhase.SOIL_HEALING,
                points = 25,
                isCompleted = false,
                completedAt = null,
                priority = TaskPriority.MEDIUM,
                language = "en"
            ),
            DailyTask(
                id = UUID.randomUUID().toString(),
                date = date,
                title = "Water Management Check",
                description = "Verify irrigation system is working properly and adjust as needed",
                category = TaskCategory.CROP_MANAGEMENT,
                phase = TransitionPhase.SOIL_HEALING,
                points = 10,
                isCompleted = true,
                completedAt = LocalDateTime.now().minusHours(4),
                priority = TaskPriority.MEDIUM,
                language = "en"
            ),
            DailyTask(
                id = UUID.randomUUID().toString(),
                date = date,
                title = "Update Farm Journal",
                description = "Record today's activities, observations, and any issues encountered",
                category = TaskCategory.DOCUMENTATION,
                phase = TransitionPhase.SOIL_HEALING,
                points = 10,
                isCompleted = false,
                completedAt = null,
                priority = TaskPriority.LOW,
                language = "en"
            ),
            DailyTask(
                id = UUID.randomUUID().toString(),
                date = date,
                title = "Read: Organic Pest Control",
                description = "Study natural methods for controlling common farm pests without chemicals",
                category = TaskCategory.LEARNING,
                phase = TransitionPhase.SOIL_HEALING,
                points = 10,
                isCompleted = false,
                completedAt = null,
                priority = TaskPriority.LOW,
                language = "en"
            )
        )
    }
}

sealed class DailyTasksUiState {
    object Loading : DailyTasksUiState()
    data class Success(
        val tasks: Map<TaskCategory, List<DailyTask>>,
        val totalTasks: Int,
        val completedTasks: Int,
        val pointsEarned: Int,
        val currentStreak: Int
    ) : DailyTasksUiState()
    data class Error(val message: String) : DailyTasksUiState()
}
