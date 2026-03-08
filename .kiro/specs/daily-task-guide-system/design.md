# Design Document: Daily Task & Activity Guide System

## Overview

The Daily Task & Activity Guide System is a comprehensive feature that provides farmers with personalized daily tasks, progress tracking, and gamified motivation throughout their 36-month organic farming transition journey. The system pre-generates all 1,095 days of tasks during onboarding completion, ensuring seamless offline operation. It integrates AI-powered progress analysis to provide personalized recommendations and phase-specific guidance, with full multilingual support and robust error handling for unreliable network conditions.

## Architecture

### High-Level Architecture

```
┌─────────────────────────────────────────────────────────────────────┐
│                        Presentation Layer                            │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐              │
│  │ Home Screen  │  │ Daily Tasks  │  │   Progress   │              │
│  │  (Enhanced)  │  │    Screen    │  │    Screen    │              │
│  └──────────────┘  └──────────────┘  └──────────────┘              │
└─────────────────────────────────────────────────────────────────────┘
                                  │
┌─────────────────────────────────────────────────────────────────────┐
│                           Domain Layer                               │
│  ┌───────────────────────────────────────────────────────────────┐  │
│  │                        Use Cases                               │  │
│  │  • GenerateJourneyTasksUseCase                                │  │
│  │  • GetDailyTasksUseCase                                       │  │
│  │  • CompleteTaskUseCase                                        │  │
│  │  • GetProgressSummaryUseCase                                  │  │
│  │  • GenerateAIInsightsUseCase                                  │  │
│  │  • GetPhasePreparationTipsUseCase                             │  │
│  │  • GetTaskHistoryUseCase                                      │  │
│  │  • SyncTaskDataUseCase                                        │  │
│  └───────────────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────────────┘
                                  │
┌─────────────────────────────────────────────────────────────────────┐
│                          Data Layer                                  │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐              │
│  │   Local DB   │  │  Task Gen    │  │  AI Service  │              │
│  │   (Room)     │  │   Engine     │  │  (Bedrock)   │              │
│  └──────────────┘  └──────────────┘  └──────────────┘              │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐              │
│  │ Notification │  │ Sync Manager │  │  Language    │              │
│  │   Manager    │  │              │  │  Provider    │              │
│  └──────────────┘  └──────────────┘  └──────────────┘              │
└─────────────────────────────────────────────────────────────────────┘
```

### Component Interaction Flow

```
User Completes Onboarding
         │
         ▼
  Generate All 1,095 Tasks
  (Personalized by Profile)
         │
         ▼
  Store in Local Database
  with Date Indexing
         │
         ▼
  Notify User: Journey Ready
         │
         ▼
User Opens App Daily
         │
         ▼
  Load Today's Tasks
  from Local DB
         │
         ▼
   Display Home Screen
   with Daily Tasks Widget
         │
         ▼
   User Completes Task
         │
         ▼
   Update Local DB
   (Immediate Persistence)
         │
         ▼
   Award Points/Badges
         │
         ▼
   Update Streak Counter
         │
         ▼
   Check for Milestones
         │
    ┌────┴────┐
    │ Milestone│ No Milestone
    │ Reached? │
    └────┬────┘
         │ Yes
         ▼
   Generate AI Insights
   (if connectivity available)
         │
         ▼
   Store Insights Locally
         │
         ▼
   Background Sync
   (when online)
```

**Design Rationale**: This flow ensures offline-first operation by pre-generating all tasks and persisting all state changes immediately to local storage. AI insights are generated opportunistically when connectivity is available but are not required for core functionality.

## Components and Interfaces

### 1. Task Generation Engine

**Purpose**: Generate personalized tasks for the entire 36-month journey (1,095 days) based on farmer profile, ensuring offline-first operation.

**Interface**:
```kotlin
interface TaskGenerationEngine {
    suspend fun generateCompleteJourney(
        farmerProfile: FarmerProfile,
        language: String
    ): Result<List<DailyTask>>
    
    suspend fun regenerateFutureTasks(
        farmerProfile: FarmerProfile,
        fromDate: LocalDate,
        language: String
    ): Result<List<DailyTask>>
    
    suspend fun validateTaskGeneration(): Result<Boolean>
}
```

**Implementation Strategy**:
- Use rule-based system with phase-specific templates
- Consider farmer's crops, farm size, region, current month, and language
- Generate tasks for all 1,095 days (36 months × 30.42 avg days/month)
- Store tasks with indexed date access in Room database
- Support multilingual task generation with culturally appropriate terminology
- Preserve completed task history when regenerating future tasks

**Task Categories**:
1. **Soil Health**: Jeevamrut application, soil testing, composting, mulching
2. **Crop Management**: Planting, monitoring, organic inputs, pest management
3. **Documentation**: Record keeping, photo documentation, certification prep
4. **Learning**: Educational content, best practices, success stories

**Phase-Specific Focus** (Requirement 6):
- **Months 1-12 (Soil Healing)**: 60% Soil Health, 20% Crop Management, 10% Documentation, 10% Learning
- **Months 13-24 (Stabilization)**: 30% Soil Health, 50% Crop Management, 10% Documentation, 10% Learning
- **Months 25-36 (Certification Ready)**: 20% Soil Health, 30% Crop Management, 40% Documentation, 10% Learning

**Task Difficulty Distribution**:
- 50% Simple tasks (10 points)
- 35% Medium tasks (25 points)
- 15% Complex tasks (50 points)

**Design Rationale**: Pre-generating all tasks ensures seamless offline operation (Requirement 1, 11) and allows for instant task retrieval. The rule-based approach with phase-specific templates ensures relevant content for each stage of the journey (Requirement 6).

### 2. Task Repository

**Purpose**: Manage task data persistence, retrieval, and synchronization with robust error handling.

**Interface**:
```kotlin
interface TaskRepository {
    suspend fun insertTasks(tasks: List<DailyTask>): Result<Unit>
    suspend fun getTasksForDate(date: LocalDate): Result<List<DailyTask>>
    suspend fun completeTask(taskId: String, completedAt: LocalDateTime): Result<Unit>
    suspend fun getTasksInDateRange(startDate: LocalDate, endDate: LocalDate): Result<List<DailyTask>>
    suspend fun getCompletionStats(startDate: LocalDate, endDate: LocalDate): Result<CompletionStats>
    suspend fun getTaskHistory(startDate: LocalDate, endDate: LocalDate): Result<List<DailyTask>>
    suspend fun syncWithCloud(): Result<SyncStatus>
    suspend fun hasTasksGenerated(): Result<Boolean>
}
```

**Error Handling Strategy** (Requirement 9):
- Implement retry logic with exponential backoff (3 attempts)
- Queue failed operations for later retry
- Maintain data consistency with transaction support
- Provide clear error messages to users
- Log errors for debugging

**Design Rationale**: The repository pattern abstracts data access and provides a clean interface for use cases. Robust error handling ensures data integrity even in unreliable network conditions (Requirement 9, 11).

### 3. Progress Tracker

**Purpose**: Track farmer progress, calculate points, manage achievements, and maintain streak counters.

**Interface**:
```kotlin
interface ProgressTracker {
    suspend fun recordTaskCompletion(taskId: String, points: Int): Result<Unit>
    suspend fun checkAndUnlockAchievements(): Result<List<Achievement>>
    suspend fun getWeeklySummary(weekStartDate: LocalDate): Result<WeeklySummary>
    suspend fun getMonthlySummary(month: Int, year: Int): Result<MonthlySummary>
    suspend fun getCurrentStreak(): Result<Int>
    suspend fun updateStreak(completionDate: LocalDate): Result<Int>
    suspend fun getTotalPoints(): Result<Int>
    suspend fun getCompletionRate(startDate: LocalDate, endDate: LocalDate): Result<Float>
}
```

**Point System** (Requirement 4, 5):
- Simple tasks: 10 points
- Medium tasks: 25 points
- Complex tasks: 50 points
- Daily completion bonus: 100 points (all tasks completed)
- Weekly streak bonus: 200 points (7 consecutive days)

**Achievement Milestones** (Requirement 5):
- **First Week Complete**: 7 consecutive days
- **Bronze**: 3-month milestone (Soil Healing progress)
- **Silver**: 6-month milestone (Mid-journey)
- **Gold**: 12-month milestone (Soil Healing complete)
- **Platinum**: 24-month milestone (Stabilization complete)
- **Diamond**: 36-month milestone (Journey complete, certification ready)
- **Category Master**: Complete 50 tasks in a specific category
- **Streak Champion**: Maintain 30-day streak

**Streak Calculation Logic**:
- Increment streak when tasks completed on consecutive days
- Reset streak to 0 if a day is missed
- Track longest streak separately for historical reference
- Award bonus points at 7, 14, 21, 30-day milestones

**Design Rationale**: The gamification system provides motivation through points, badges, and streaks (Requirement 4, 5). Achievements are tied to meaningful milestones in the organic transition journey.

### 4. AI Insights Generator

**Purpose**: Analyze farmer progress and generate personalized recommendations using AWS Bedrock, with offline caching support.

**Interface**:
```kotlin
interface AIInsightsGenerator {
    suspend fun generateProgressAnalysis(
        completionData: List<TaskCompletion>,
        farmerProfile: FarmerProfile,
        language: String
    ): Result<ProgressAnalysis>
    
    suspend fun generatePhasePreparationTips(
        currentPhase: TransitionPhase,
        nextPhase: TransitionPhase,
        performanceData: PerformanceData,
        language: String
    ): Result<PhasePreparationTips>
    
    suspend fun getCachedInsights(): Result<ProgressAnalysis?>
    
    suspend fun identifyChallenges(
        completionRate: Float,
        categoryPerformance: Map<TaskCategory, Float>
    ): Result<List<String>>
}
```

**AI Prompt Structure for Progress Analysis** (Requirement 7):
```
You are an organic farming advisor analyzing a farmer's progress in their transition to organic farming.

Farmer Profile:
- Current Month: {month}/36
- Current Phase: {phase}
- Farm Size: {size} acres
- Primary Crops: {crops}
- Region: {region}
- Language: {language}

Task Completion Data (Last 30 Days):
- Overall completion rate: {rate}%
- Soil Health tasks: {soilRate}% ({completed}/{total})
- Crop Management tasks: {cropRate}% ({completed}/{total})
- Documentation tasks: {docRate}% ({completed}/{total})
- Learning tasks: {learnRate}% ({completed}/{total})
- Current streak: {streak} days
- Total points earned: {points}

Provide in {language} language:
1. Overall Progress Assessment (2-3 sentences, encouraging tone)
2. Top 3 Strengths (specific categories or practices)
3. Top 2 Areas for Improvement (constructive feedback)
4. 3 Actionable Recommendations for next month (specific, practical)

Keep language simple, culturally appropriate, and encouraging. Focus on practical farming advice.
```

**AI Prompt Structure for Phase Preparation** (Requirement 8):
```
You are an organic farming advisor helping a farmer prepare for the next phase of their organic transition.

Farmer Profile:
- Current Month: {month}/36
- Current Phase: {currentPhase}
- Next Phase: {nextPhase}
- Days until transition: {days}
- Farm Size: {size} acres
- Primary Crops: {crops}
- Language: {language}

Current Performance:
- Overall completion rate: {rate}%
- Strong categories: {strongCategories}
- Weak categories: {weakCategories}
- Notable achievements: {achievements}

Provide in {language} language:
1. Phase Overview (2-3 sentences about what to expect)
2. 5 Key Activities to prepare for the new phase
3. 3 Expected Challenges and how to address them
4. 3 Success Strategies based on current performance

Keep advice practical, specific to their crops and region, and encouraging.
```

**Offline Caching Strategy** (Requirement 7, 11):
- Cache AI insights locally after generation
- Serve cached insights when offline
- Refresh insights when connectivity available
- Store insights with timestamp for freshness tracking
- Fall back to generic tips if no cached insights available

**Challenge Detection Logic** (Requirement 7):
- Trigger when completion rate drops below 60%
- Analyze category-specific performance
- Identify patterns in missed tasks
- Generate targeted recommendations

**Design Rationale**: AI insights provide personalized guidance (Requirement 7, 8) while maintaining offline functionality through caching (Requirement 11). The multilingual support ensures accessibility (Requirement 10).

### 5. Notification Manager

**Purpose**: Schedule and display reminders for important activities with smart timing logic.

**Interface**:
```kotlin
interface NotificationManager {
    suspend fun scheduleTaskReminder(task: DailyTask, reminderTime: LocalDateTime): Result<Unit>
    suspend fun cancelReminder(taskId: String): Result<Unit>
    suspend fun schedulePhaseTransitionNotification(phase: TransitionPhase, date: LocalDate): Result<Unit>
    suspend fun scheduleSoilTestingReminder(dueDate: LocalDate): Result<Unit>
    suspend fun scheduleOrganicInputReminder(applicationDate: LocalDate): Result<Unit>
    suspend fun scheduleCertificationReminder(deadline: LocalDate): Result<Unit>
    suspend fun dismissReminder(taskId: String): Result<Unit>
}
```

**Reminder Timing Logic** (Requirement 3):
- **General tasks**: 24 hours before due time
- **Soil testing**: 3 days advance notice
- **Organic input application**: Same day, optimal timing (morning)
- **Crop rotation planning**: 7 days advance notice
- **Certification documentation**: 14 days advance notice, with follow-ups at 7 days and 1 day

**Notification Content**:
- Task title and description
- Recommended timing (e.g., "Best applied in morning")
- Points value
- Deep link to task screen

**Dismissal Logic** (Requirement 3):
- Track dismissed reminders per task
- Don't show same reminder again for that specific task
- Allow snooze option (1 hour, 3 hours, tomorrow)

**Design Rationale**: Smart reminder timing ensures farmers don't miss critical activities (Requirement 3). The dismissal tracking prevents notification fatigue.

### 6. Language Provider

**Purpose**: Manage multilingual content generation and localization with cultural adaptation.

**Interface**:
```kotlin
interface LanguageProvider {
    suspend fun getTaskContent(
        taskTemplate: TaskTemplate,
        language: String,
        region: String
    ): Result<TaskContent>
    
    suspend fun translateTaskBatch(
        tasks: List<DailyTask>,
        targetLanguage: String
    ): Result<List<DailyTask>>
    
    suspend fun getCulturallyAdaptedTerminology(
        term: String,
        language: String,
        region: String
    ): Result<String>
    
    suspend fun getSupportedLanguages(): List<String>
    
    suspend fun getFallbackLanguage(): String
}
```

**Supported Languages** (Requirement 10):
- Hindi (default fallback)
- English
- Marathi
- Gujarati
- Punjabi
- Tamil
- Telugu
- Kannada
- Bengali

**Cultural Adaptation** (Requirement 10):
- Use region-specific farming terminology
- Adapt measurement units (acres vs hectares)
- Consider local crop calendars
- Respect cultural practices and festivals

**Fallback Strategy** (Requirement 10):
- Primary: User's selected language
- Secondary: Hindi (default)
- Tertiary: English (if Hindi unavailable)

**Voice Integration** (Requirement 10):
- Support voice output in selected language
- Recognize voice commands in selected language
- Use Android TTS for text-to-speech
- Use Android Speech Recognition for voice input

**Design Rationale**: Comprehensive multilingual support ensures accessibility for farmers across India (Requirement 10). Cultural adaptation makes content more relevant and actionable.

### 7. Sync Manager

**Purpose**: Handle background synchronization of task completion data with cloud storage.

**Interface**:
```kotlin
interface SyncManager {
    suspend fun syncTaskCompletions(): Result<SyncStatus>
    suspend fun syncProgressData(): Result<SyncStatus>
    suspend fun syncAIInsights(): Result<SyncStatus>
    suspend fun queueSyncOperation(operation: SyncOperation): Result<Unit>
    suspend fun processSyncQueue(): Result<List<SyncResult>>
    suspend fun getLastSyncTime(): Result<LocalDateTime?>
}
```

**Sync Strategy** (Requirement 9, 11):
- Sync in background when connectivity available
- Queue operations when offline
- Use exponential backoff for retries
- Prioritize critical data (task completions, progress)
- Batch operations for efficiency
- Don't block UI during sync

**Conflict Resolution**:
- Local data takes precedence (offline-first)
- Use timestamps for conflict detection
- Merge non-conflicting changes
- Log conflicts for manual review

**Design Rationale**: Background sync ensures data backup without impacting offline functionality (Requirement 9, 11). The queue-based approach handles intermittent connectivity gracefully.

## Data Models

### Core Entities

```kotlin
// Domain Entity
data class DailyTask(
    val id: String,
    val date: LocalDate,
    val title: String,
    val description: String,
    val category: TaskCategory,
    val phase: TransitionPhase,
    val points: Int,
    val isCompleted: Boolean,
    val completedAt: LocalDateTime?,
    val priority: TaskPriority,
    val language: String
)

enum class TaskCategory {
    SOIL_HEALTH,
    CROP_MANAGEMENT,
    DOCUMENTATION,
    LEARNING
}

enum class TransitionPhase {
    SOIL_HEALING,      // Months 1-12
    STABILIZATION,     // Months 13-24
    CERTIFICATION_READY // Months 25-36
}

enum class TaskPriority {
    LOW,
    MEDIUM,
    HIGH
}

// Database Entity
@Entity(
    tableName = "daily_tasks",
    indices = [Index(value = ["date"]), Index(value = ["isCompleted"])]
)
data class DailyTaskEntity(
    @PrimaryKey val id: String,
    val date: Long, // Epoch day for efficient indexing
    val title: String,
    val description: String,
    val category: String,
    val phase: String,
    val points: Int,
    val isCompleted: Boolean,
    val completedAt: Long?,
    val priority: String,
    val language: String
)

// Progress Tracking
@Entity(tableName = "farmer_progress")
data class FarmerProgressEntity(
    @PrimaryKey val id: String = "singleton",
    val totalPoints: Int,
    val currentStreak: Int,
    val longestStreak: Int,
    val lastCompletionDate: Long?,
    val currentPhase: String,
    val journeyStartDate: Long,
    val tasksCompleted: Int,
    val achievementsUnlocked: String // JSON array of achievement IDs
)

// Achievement
@Entity(tableName = "achievements")
data class AchievementEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val iconName: String,
    val points: Int,
    val unlockedAt: Long?,
    val requirementType: String,
    val requirementValue: String // JSON for requirement data
)

data class Achievement(
    val id: String,
    val title: String,
    val description: String,
    val iconRes: Int,
    val points: Int,
    val unlockedAt: LocalDateTime?,
    val requirement: AchievementRequirement
)

sealed class AchievementRequirement {
    data class CompleteConsecutiveDays(val days: Int) : AchievementRequirement()
    data class ReachPhase(val phase: TransitionPhase) : AchievementRequirement()
    data class EarnPoints(val points: Int) : AchievementRequirement()
    data class CompleteTasksInCategory(val category: TaskCategory, val count: Int) : AchievementRequirement()
}

// AI Insights
@Entity(tableName = "ai_insights")
data class AIInsightEntity(
    @PrimaryKey val id: String,
    val generatedAt: Long,
    val insightType: String, // "progress" or "phase_prep"
    val content: String, // JSON serialized insight
    val language: String
)

data class ProgressAnalysis(
    val generatedAt: LocalDateTime,
    val overallAssessment: String,
    val strengths: List<String>,
    val areasForImprovement: List<String>,
    val recommendations: List<String>,
    val completionRate: Float,
    val phaseProgress: Float
)

data class PhasePreparationTips(
    val nextPhase: TransitionPhase,
    val daysUntilTransition: Int,
    val keyActivities: List<String>,
    val expectedChallenges: List<String>,
    val successStrategies: List<String>
)

// Summary Models
data class WeeklySummary(
    val weekStartDate: LocalDate,
    val tasksCompleted: Int,
    val totalTasks: Int,
    val pointsEarned: Int,
    val topCategory: TaskCategory,
    val completionRate: Float
)

data class MonthlySummary(
    val month: Int,
    val year: Int,
    val tasksCompleted: Int,
    val totalTasks: Int,
    val pointsEarned: Int,
    val achievementsUnlocked: List<Achievement>,
    val completionRate: Float,
    val categoryBreakdown: Map<TaskCategory, Int>
)

// Task History
data class TaskCompletion(
    val taskId: String,
    val completedAt: LocalDateTime,
    val category: TaskCategory,
    val points: Int
)

// Sync Models
data class SyncStatus(
    val success: Boolean,
    val lastSyncTime: LocalDateTime,
    val pendingOperations: Int,
    val failedOperations: Int
)

data class SyncOperation(
    val id: String,
    val type: SyncOperationType,
    val data: String, // JSON serialized data
    val timestamp: LocalDateTime,
    val retryCount: Int
)

enum class SyncOperationType {
    TASK_COMPLETION,
    PROGRESS_UPDATE,
    ACHIEVEMENT_UNLOCK,
    AI_INSIGHT
}

// Notification Models
@Entity(tableName = "scheduled_reminders")
data class ReminderEntity(
    @PrimaryKey val id: String,
    val taskId: String,
    val reminderTime: Long,
    val isDismissed: Boolean,
    val notificationType: String
)

enum class NotificationType {
    TASK_REMINDER,
    SOIL_TESTING,
    ORGANIC_INPUT,
    CROP_ROTATION,
    CERTIFICATION,
    PHASE_TRANSITION
}
```

**Design Rationale**: 
- Indexed date field enables fast task retrieval (Requirement 1, 2)
- Language field supports multilingual content (Requirement 10)
- Separate entities for achievements and insights enable offline caching (Requirement 7, 11)
- Sync models support background synchronization (Requirement 9)
- Reminder entities track dismissal state (Requirement 3)

### Database Schema

```kotlin
@Database(
    entities = [
        DailyTaskEntity::class,
        FarmerProgressEntity::class,
        AchievementEntity::class,
        AIInsightEntity::class,
        ReminderEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dailyTaskDao(): DailyTaskDao
    abstract fun farmerProgressDao(): FarmerProgressDao
    abstract fun achievementDao(): AchievementDao
    abstract fun aiInsightDao(): AIInsightDao
    abstract fun reminderDao(): ReminderDao
}
```

**Database Design Decisions**:
- Use Room for type-safe database access
- Index date field for fast task queries (Requirement 1, 2)
- Singleton pattern for farmer progress (one farmer per device)
- JSON serialization for complex nested data
- Export schema for version control and migrations

### DAOs

```kotlin
@Dao
interface DailyTaskDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTasks(tasks: List<DailyTaskEntity>)
    
    @Query("SELECT * FROM daily_tasks WHERE date = :epochDay ORDER BY priority DESC, category ASC")
    suspend fun getTasksForDate(epochDay: Long): List<DailyTaskEntity>
    
    @Transaction
    suspend fun completeTask(taskId: String, completedAt: Long) {
        updateTaskCompletion(taskId, completedAt)
    }
    
    @Query("UPDATE daily_tasks SET isCompleted = 1, completedAt = :completedAt WHERE id = :taskId")
    suspend fun updateTaskCompletion(taskId: String, completedAt: Long)
    
    @Query("SELECT * FROM daily_tasks WHERE date BETWEEN :startEpochDay AND :endEpochDay ORDER BY date ASC")
    suspend fun getTasksInRange(startEpochDay: Long, endEpochDay: Long): List<DailyTaskEntity>
    
    @Query("SELECT COUNT(*) FROM daily_tasks WHERE date = :epochDay AND isCompleted = 1")
    suspend fun getCompletedTasksCount(epochDay: Long): Int
    
    @Query("SELECT COUNT(*) FROM daily_tasks WHERE date = :epochDay")
    suspend fun getTotalTasksCount(epochDay: Long): Int
    
    @Query("SELECT * FROM daily_tasks WHERE isCompleted = 1 AND date BETWEEN :startEpochDay AND :endEpochDay ORDER BY completedAt DESC")
    suspend fun getCompletedTasksInRange(startEpochDay: Long, endEpochDay: Long): List<DailyTaskEntity>
    
    @Query("SELECT COUNT(*) FROM daily_tasks")
    suspend fun getTotalTaskCount(): Int
    
    @Query("SELECT EXISTS(SELECT 1 FROM daily_tasks LIMIT 1)")
    suspend fun hasTasksGenerated(): Boolean
}

@Dao
interface FarmerProgressDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(progress: FarmerProgressEntity)
    
    @Query("SELECT * FROM farmer_progress WHERE id = 'singleton'")
    suspend fun getProgress(): FarmerProgressEntity?
    
    @Transaction
    suspend fun addPoints(points: Int) {
        val current = getProgress()
        if (current != null) {
            insertOrUpdate(current.copy(totalPoints = current.totalPoints + points))
        }
    }
    
    @Transaction
    suspend fun updateStreak(streak: Int, date: Long) {
        val current = getProgress()
        if (current != null) {
            val longestStreak = maxOf(current.longestStreak, streak)
            insertOrUpdate(
                current.copy(
                    currentStreak = streak,
                    lastCompletionDate = date,
                    longestStreak = longestStreak
                )
            )
        }
    }
    
    @Transaction
    suspend fun incrementTasksCompleted() {
        val current = getProgress()
        if (current != null) {
            insertOrUpdate(current.copy(tasksCompleted = current.tasksCompleted + 1))
        }
    }
    
    @Transaction
    suspend fun unlockAchievement(achievementId: String) {
        val current = getProgress()
        if (current != null) {
            val achievements = parseAchievementIds(current.achievementsUnlocked).toMutableSet()
            achievements.add(achievementId)
            insertOrUpdate(current.copy(achievementsUnlocked = serializeAchievementIds(achievements)))
        }
    }
    
    private fun parseAchievementIds(json: String): Set<String> {
        // Parse JSON array to Set
        return emptySet() // Implementation detail
    }
    
    private fun serializeAchievementIds(ids: Set<String>): String {
        // Serialize Set to JSON array
        return "[]" // Implementation detail
    }
}

@Dao
interface AchievementDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAchievements(achievements: List<AchievementEntity>)
    
    @Query("SELECT * FROM achievements ORDER BY unlockedAt DESC")
    suspend fun getAllAchievements(): List<AchievementEntity>
    
    @Query("SELECT * FROM achievements WHERE unlockedAt IS NOT NULL ORDER BY unlockedAt DESC")
    suspend fun getUnlockedAchievements(): List<AchievementEntity>
    
    @Query("SELECT * FROM achievements WHERE unlockedAt IS NULL")
    suspend fun getLockedAchievements(): List<AchievementEntity>
    
    @Query("UPDATE achievements SET unlockedAt = :unlockedAt WHERE id = :achievementId")
    suspend fun unlockAchievement(achievementId: String, unlockedAt: Long)
}

@Dao
interface AIInsightDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInsight(insight: AIInsightEntity)
    
    @Query("SELECT * FROM ai_insights WHERE insightType = :type ORDER BY generatedAt DESC LIMIT 1")
    suspend fun getLatestInsight(type: String): AIInsightEntity?
    
    @Query("SELECT * FROM ai_insights WHERE insightType = :type AND language = :language ORDER BY generatedAt DESC LIMIT 1")
    suspend fun getLatestInsightForLanguage(type: String, language: String): AIInsightEntity?
    
    @Query("DELETE FROM ai_insights WHERE generatedAt < :cutoffTime")
    suspend fun deleteOldInsights(cutoffTime: Long)
}

@Dao
interface ReminderDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReminder(reminder: ReminderEntity)
    
    @Query("SELECT * FROM scheduled_reminders WHERE taskId = :taskId AND isDismissed = 0")
    suspend fun getActiveRemindersForTask(taskId: String): List<ReminderEntity>
    
    @Query("UPDATE scheduled_reminders SET isDismissed = 1 WHERE taskId = :taskId")
    suspend fun dismissReminder(taskId: String)
    
    @Query("DELETE FROM scheduled_reminders WHERE taskId = :taskId")
    suspend fun cancelReminder(taskId: String)
    
    @Query("SELECT * FROM scheduled_reminders WHERE reminderTime <= :currentTime AND isDismissed = 0")
    suspend fun getDueReminders(currentTime: Long): List<ReminderEntity>
}
```

**DAO Design Decisions**:
- Use @Transaction for multi-step operations to ensure atomicity
- Provide specialized queries for common use cases (Requirement 2, 12)
- Support date range queries for history and analytics (Requirement 12)
- Include helper methods for complex updates (streak, achievements)
- Efficient indexing for fast retrieval (Requirement 1, 11)

## UI Design

### 1. Enhanced Home Screen

**Layout Structure**:
```
┌─────────────────────────────────────┐
│  Top App Bar                        │
│  "Prakriti Sahayak" + Profile Icon │
├─────────────────────────────────────┤
│                                     │
│  ┌───────────────────────────────┐ │
│  │   Journey Progress Card       │ │
│  │   Month 4/36 • Soil Healing   │ │
│  │   [Progress Ring: 11%]        │ │
│  │   Points: 1,250 • Streak: 7🔥 │ │
│  └───────────────────────────────┘ │
│                                     │
│  ┌───────────────────────────────┐ │
│  │   Today's Tasks (3/5)         │ │
│  │   ☑ Apply Jeevamrut           │ │
│  │   ☑ Document soil photos      │ │
│  │   ☐ Read: Soil Microbes       │ │
│  │   [View All →]                │ │
│  └───────────────────────────────┘ │
│                                     │
│  ┌───────────────────────────────┐ │
│  │   Quick Actions               │ │
│  │   [Calculator] [AI Chat]      │ │
│  │   [Timeline]   [My Farm]      │ │
│  └───────────────────────────────┘ │
│                                     │
│  ┌───────────────────────────────┐ │
│  │   Tip of the Day              │ │
│  │   "Jeevamrut works best..."   │ │
│  │   [🔊 Listen]                 │ │
│  └───────────────────────────────┘ │
│                                     │
└─────────────────────────────────────┘
│  Bottom Navigation Bar              │
└─────────────────────────────────────┘
```

**Components**:

1. **Journey Progress Card**:
   - Circular progress indicator showing month/36
   - Current phase badge with color coding
   - Total points and current streak with fire emoji
   - Tap to view detailed progress screen

2. **Today's Tasks Widget** (Requirement 2):
   - Shows up to 3 tasks with completion checkboxes
   - Quick complete action with single tap
   - "View All" button to open full task screen
   - Progress indicator (3/5 completed)
   - Category icons for visual identification

3. **Quick Actions Grid**:
   - 2x2 grid of primary features
   - Large touch targets (minimum 72dp for accessibility)
   - Icon + label for each action
   - Consistent with existing app navigation

4. **Tip of the Day Card**:
   - AI-generated or curated farming tip
   - Relevant to current phase
   - Voice playback button (Requirement 10)
   - Swipe to see next tip

### 2. Daily Tasks Screen

**Layout Structure**:
```
┌─────────────────────────────────────┐
│  ← Daily Tasks        [Calendar 📅] │
├─────────────────────────────────────┤
│  Today • March 8, 2026              │
│  5 tasks • 3 completed              │
│                                     │
│  ┌─ Soil Health ──────────────────┐│
│  │ ☑ Apply Jeevamrut to Field 1   ││
│  │   +25 points • Completed 9:30   ││
│  │                                 ││
│  │ ☑ Document soil photos          ││
│  │   +10 points • Completed 11:00  ││
│  └─────────────────────────────────┘│
│                                     │
│  ┌─ Crop Management ───────────────┐│
│  │ ☑ Monitor pest activity         ││
│  │   +10 points • Completed 14:00  ││
│  └─────────────────────────────────┘│
│                                     │
│  ┌─ Learning ──────────────────────┐│
│  │ ☐ Read: Understanding Microbes  ││
│  │   +10 points • 15 min read      ││
│  │                                 ││
│  │ ☐ Watch: Composting Basics      ││
│  │   +10 points • 10 min video     ││
│  └─────────────────────────────────┘│
│                                     │
│  [Complete All Remaining] Button    │
└─────────────────────────────────────┘
```

**Features** (Requirement 2):
- Date selector (calendar icon) to view past/future tasks
- Category grouping with collapsible sections
- Task cards with:
  - Checkbox for completion (single tap)
  - Title and description
  - Points value
  - Priority indicator (color-coded)
  - Completion timestamp (if completed)
- Swipe actions: Complete, Snooze, View Details
- Empty state message when no tasks (Requirement 2)
- Voice command support for task completion (Requirement 10)

### 3. Progress Screen

**Layout Structure**:
```
┌─────────────────────────────────────┐
│  ← Progress          [Share 📤]     │
├─────────────────────────────────────┤
│  ┌───────────────────────────────┐ │
│  │   [Circular Progress Ring]    │ │
│  │         Month 4/36            │ │
│  │      11% Complete             │ │
│  └───────────────────────────────┘ │
│                                     │
│  ┌─ Stats ────────────────────────┐│
│  │ 1,250 Points  │  7 Day Streak  ││
│  │ 45 Tasks Done │  3 Achievements││
│  └─────────────────────────────────┘│
│                                     │
│  ┌─ This Week ────────────────────┐│
│  │ Mon Tue Wed Thu Fri Sat Sun    ││
│  │  ✓   ✓   ✓   ✓   ✓   ✓   ✓   ││
│  │ Completion Rate: 85%           ││
│  └─────────────────────────────────┘│
│                                     │
│  ┌─ Achievements ─────────────────┐│
│  │ 🏆 First Week Complete         ││
│  │ 🥉 Bronze: 3 Months            ││
│  │ [View All →]                   ││
│  └─────────────────────────────────┘│
│                                     │
│  ┌─ AI Insights ──────────────────┐│
│  │ "Great progress! Focus on...   ││
│  │ [Read More →]                  ││
│  └─────────────────────────────────┘│
└─────────────────────────────────────┘
```

**Features** (Requirement 4, 12):
- Large circular progress indicator
- Stats grid layout for key metrics
- Weekly calendar view with completion indicators
- Achievement showcase with unlock animations
- AI-generated insights card (Requirement 7)
- Share progress feature (social motivation)
- Tap sections to view detailed analytics

### 4. Task History Screen

**Layout Structure** (Requirement 12):
```
┌─────────────────────────────────────┐
│  ← Task History                     │
├─────────────────────────────────────┤
│  [Week] [Month] [Custom Range]     │
│                                     │
│  March 2026                         │
│  ┌─────────────────────────────────┐│
│  │ Week 1: 28/35 tasks (80%)       ││
│  │ Week 2: 32/35 tasks (91%)       ││
│  │ Week 3: 30/35 tasks (86%)       ││
│  │ Week 4: 25/35 tasks (71%)       ││
│  └─────────────────────────────────┘│
│                                     │
│  ┌─ Category Breakdown ────────────┐│
│  │ [Bar Chart]                     ││
│  │ Soil Health:     85%            ││
│  │ Crop Management: 78%            ││
│  │ Documentation:   65%            ││
│  │ Learning:        90%            ││
│  └─────────────────────────────────┘│
│                                     │
│  ┌─ Trends ────────────────────────┐│
│  │ [Line Graph: Completion Rate]   ││
│  └─────────────────────────────────┘│
└─────────────────────────────────────┘
```

**Features** (Requirement 12):
- Time range selector (week, month, custom)
- Weekly/monthly summaries with completion rates
- Category breakdown with visual charts
- Trend analysis with line graphs
- Export data option
- Minimum 7 days data message for new users

## Modern Design Guidelines

### Material Design Principles

1. **Color Scheme**:
   - Primary: Green (#4CAF50) - represents organic farming
   - Secondary: Brown (#795548) - represents soil
   - Tertiary: Orange (#FF9800) - represents energy/sun
   - Surface: Light background with subtle elevation
   - Use Material 3 dynamic color for Android 12+

2. **Typography**:
   - Headline: Roboto Bold, 24sp
   - Title: Roboto Medium, 20sp
   - Body: Roboto Regular, 16sp
   - Caption: Roboto Regular, 14sp
   - Minimum text size: 14sp for accessibility

3. **Spacing**:
   - Base unit: 8dp
   - Card padding: 16dp
   - Section spacing: 24dp
   - Icon size: 24dp

4. **Elevation & Shadows**:
   - Cards: 2dp elevation
   - FAB: 6dp elevation
   - Bottom sheet: 8dp elevation
   - Use shadows for depth perception

5. **Animations**:
   - Task completion: Check animation with haptic feedback
   - Achievement unlock: Celebration animation with confetti
   - Points earned: Counter animation
   - Screen transitions: Shared element transitions

6. **Accessibility**:
   - Minimum touch target: 48dp × 48dp
   - Large touch targets for primary actions (72dp)
   - Screen reader support (TalkBack)
   - Voice navigation (Requirement 10)
   - Haptic feedback for actions
   - High contrast mode support
   - Text scaling support

### Component Styling

```kotlin
// Card Style
Card(
    modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    colors = CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surface
    )
) { /* Content */ }

// Task Row Style
Row(
    modifier = Modifier
        .fillMaxWidth()
        .clickable { /* Action */ }
        .padding(16.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    Checkbox(checked = task.isCompleted, onCheckedChange = { /* ... */ })
    Column(modifier = Modifier.weight(1f)) {
        Text(
            text = task.title,
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            text = task.description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
    Text(
        text = "+${task.points}",
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary
    )
}

// Progress Ring
CircularProgressIndicator(
    progress = progress,
    modifier = Modifier.size(200.dp),
    strokeWidth = 12.dp,
    color = MaterialTheme.colorScheme.primary,
    trackColor = MaterialTheme.colorScheme.surfaceVariant
)
```

## Error Handling

### Error Scenarios (Requirement 9)

1. **Task Generation Failure**:
   - Retry generation up to 3 times with exponential backoff
   - If all retries fail, show error message with retry button
   - Log error for debugging
   - Preserve any partially generated tasks

2. **Database Write Failure**:
   - Retry operation up to 3 times
   - Queue for later retry if all attempts fail
   - Show user-friendly error message
   - Maintain data consistency with transactions

3. **AI Insights Generation Failure**:
   - Fall back to cached insights
   - Show generic tips if no cache available
   - Retry in background when connectivity improves
   - Don't block core functionality

4. **Offline Operation**:
   - All core features work offline (Requirement 11)
   - Queue sync operations for when online
   - Show offline indicator in status bar
   - Sync automatically when connectivity restored

### Error Types

```kotlin
sealed class TaskError {
    object NetworkError : TaskError()
    object DatabaseError : TaskError()
    object AIServiceError : TaskError()
    data class ValidationError(val message: String) : TaskError()
}

fun TaskError.toUserMessage(): String {
    return when (this) {
        is NetworkError -> "No internet connection. Your data is saved locally."
        is DatabaseError -> "Failed to save data. Please try again."
        is AIServiceError -> "AI insights unavailable. Showing cached recommendations."
        is ValidationError -> message
    }
}
```

## Correctness Properties

A property is a characteristic or behavior that should hold true across all valid executions of a system—essentially, a formal statement about what the system should do. Properties serve as the bridge between human-readable specifications and machine-verifiable correctness guarantees.

### Property 1: Task Generation Completeness
*For any* farmer profile, when task generation completes successfully, the system should have exactly 1,095 tasks stored in the database (36 months × 30.42 avg days/month).
**Validates: Requirements 1.1**

### Property 2: Task Date Uniqueness
*For any* generated task set, no two tasks should have the same task ID, and all dates from journey start to journey end should have at least one task assigned.
**Validates: Requirements 1.3**

### Property 3: Task Completion Persistence
*For any* task marked as completed, after persisting to the database and retrieving it again, the task should still be marked as completed with the same completion timestamp.
**Validates: Requirements 2.3, 9.1**

### Property 4: Points Accumulation Consistency
*For any* sequence of task completions, the total points should equal the sum of individual task points plus any bonus points awarded.
**Validates: Requirements 4.1, 5.1**

### Property 5: Streak Calculation Correctness
*For any* sequence of consecutive daily completions, the streak counter should increment by 1 for each consecutive day and reset to 0 when a day is missed.
**Validates: Requirements 5.5**

### Property 6: Phase-Specific Task Distribution
*For any* generated task set, tasks in months 1-12 should have at least 50% Soil Health tasks, months 13-24 should have at least 40% Crop Management tasks, and months 25-36 should have at least 30% Documentation tasks.
**Validates: Requirements 6.1, 6.2, 6.3**

### Property 7: Offline Data Consistency
*For any* task completion performed offline, when the app is closed and reopened, the task should remain marked as completed with the correct timestamp.
**Validates: Requirements 9.2, 11.2**

### Property 8: Language Regeneration Consistency
*For any* farmer profile, when language preference changes, all future tasks (not yet completed) should be regenerated in the new language while preserving all completed task history.
**Validates: Requirements 1.4, 10.2**

### Property 9: Achievement Unlock Idempotence
*For any* achievement, unlocking it multiple times should result in only one unlock record with the earliest unlock timestamp preserved.
**Validates: Requirements 5.3**

### Property 10: Date Range Query Completeness
*For any* date range query, the returned tasks should include all and only tasks with dates within that range, ordered by date.
**Validates: Requirements 12.1**

## Testing Strategy

### Dual Testing Approach

This feature will use both unit tests and property-based tests:

- **Unit tests**: Verify specific examples, edge cases, and error conditions
- **Property-based tests**: Verify universal properties across all inputs using randomized test data
- Both approaches are complementary and necessary for comprehensive coverage

### Property-Based Testing Configuration

- **Library**: Kotest Property Testing for Kotlin
- **Iterations**: Minimum 100 iterations per property test
- **Tagging**: Each property test must reference its design document property
- **Tag format**: `// Feature: daily-task-guide-system, Property {number}: {property_text}`

### Unit Tests

1. **Task Generation Logic**:
   - Test phase-specific task distribution
   - Test date range generation (1,095 days)
   - Test farmer profile personalization
   - Test task priority assignment
   - Test edge cases (leap years, month boundaries)

2. **Progress Calculation**:
   - Test point accumulation for various task types
   - Test streak calculation with consecutive days
   - Test streak reset on missed days
   - Test achievement unlock conditions
   - Test weekly/monthly summary generation

3. **Data Mappers**:
   - Test entity to domain mapping
   - Test domain to entity mapping
   - Test null handling
   - Test edge cases

### Integration Tests

1. **Database Operations**:
   - Test task insertion and retrieval
   - Test completion updates
   - Test date range queries
   - Test transaction handling

2. **Repository Layer**:
   - Test data flow from DAO to repository
   - Test error handling
   - Test caching behavior

### UI Tests

1. **Home Screen**:
   - Test task widget display
   - Test quick complete action
   - Test navigation to full task screen

2. **Daily Tasks Screen**:
   - Test task list rendering
   - Test completion interaction
   - Test date navigation
   - Test category filtering

3. **Progress Screen**:
   - Test progress visualization
   - Test achievement display
   - Test analytics showcase

### Property-Based Tests

Each correctness property listed above should be implemented as a property-based test with minimum 100 iterations.

## Implementation Notes

### 1. Dependency Injection

- Use Hilt for DI
- Provide singleton repositories
- Scope ViewModels to navigation graph

### 2. Coroutines

- Use viewModelScope for UI operations
- Use Dispatchers.IO for database operations
- Use Dispatchers.Default for computation

### 3. State Management

- Use StateFlow for reactive UI updates
- Use sealed classes for UI state
- Implement proper error handling

### 4. Navigation

- Add new routes to NavGraph
- Use shared element transitions
- Handle deep links for notifications

## Performance Considerations

### 1. Task Generation

- Estimated time: 10-15 seconds for 1,095 tasks
- Generate in background thread
- Show progress indicator
- Batch insert to database (500 tasks per batch)

### 2. Database Queries

- Index on date column for fast retrieval
- Use pagination for large date ranges
- Cache current day's tasks in memory

### 3. UI Rendering

- Use LazyColumn for task lists
- Implement item recycling
- Optimize recomposition with remember and derivedStateOf

### 4. Memory Management

- Limit in-memory task cache to 7 days
- Clean old AI insights (keep last 30 days)
- Use Flow for reactive updates

## Future Enhancements

### 1. Cloud Sync (Deferred)

- Sync task completion to AWS
- Multi-device support
- Backup and restore

### 2. Social Features

- Compare progress with peers
- Share achievements
- Community challenges

### 3. Advanced AI

- Predictive task recommendations
- Weather-based task adjustments
- Yield prediction

### 4. Customization

- Custom task creation
- Task scheduling preferences
- Notification customization 