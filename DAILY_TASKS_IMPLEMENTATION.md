# Daily Tasks & Gamification Implementation

## Summary
Implemented the foundation for daily tasks, achievements, and farmer progress tracking system following Clean Architecture principles.

## What's Been Implemented

### 1. Domain Layer ✅

**Entities Created:**
- `DailyTask.kt` - Represents a daily task with category, points, and priority
- `Achievement.kt` - Represents achievements/badges with unlock status
- `FarmerProgress.kt` - Tracks overall progress, streaks, and level

**Repository Interface:**
- `TaskRepository.kt` - Interface for task and achievement operations

**Enums:**
- `TaskCategory` - SOIL_CARE, PEST_MANAGEMENT, CROP_MONITORING, ORGANIC_INPUT, DOCUMENTATION, LEARNING, CERTIFICATION
- `AchievementCategory` - MILESTONE, CONSISTENCY, LEARNING, SOIL_HEALTH, CERTIFICATION

### 2. Data Layer ✅

**Room Entities:**
- `DailyTaskEntity.kt` - Database entity for tasks
- `AchievementEntity.kt` - Database entity for achievements
- `FarmerProgressEntity.kt` - Database entity for progress tracking

**DAOs:**
- `DailyTaskDao.kt` - CRUD operations for tasks
  - Get tasks by date
  - Mark tasks as completed
  - Track completion count
  
- `AchievementDao.kt` - CRUD operations for achievements
  - Get locked/unlocked achievements
  - Update unlock status
  
- `FarmerProgressDao.kt` - Progress tracking operations
  - Update points, streaks, task counts
  - Track activity dates

**Mappers:**
- `TaskMapper.kt` - Maps between DailyTask and DailyTaskEntity
- `AchievementMapper.kt` - Maps between Achievement and AchievementEntity
- `ProgressMapper.kt` - Maps between FarmerProgress and FarmerProgressEntity

**Database Update:**
- Updated `AppDatabase.kt` to version 2
- Added new entities and DAOs

### 3. Task Templates ✅

**Created:** `daily_tasks_template.json`
- Month-wise task templates (1-3, 4-6, 7-12, 13-24, 25-36)
- Phase-appropriate tasks for each stage
- Categorized by task type
- Points and priority assigned

**Sample Tasks by Phase:**

**Months 1-3 (Soil Healing):**
- Apply Jeevamrut (15 points)
- Document Chemical Usage (10 points)
- Soil Sample Collection (15 points)
- Learn about Soil Microbes (5 points)

**Months 13-24 (Stabilization):**
- Crop Rotation Planning (15 points)
- Organic Input Application (15 points)
- Pest Monitoring (10 points)
- Documentation Update (10 points)

**Months 25-36 (Certification Ready):**
- Certification Documents (20 points)
- Final Soil Assessment (20 points)
- Organic Input Optimization (15 points)
- Knowledge Sharing (10 points)

---

## Next Steps to Complete Implementation

### 4. Repository Implementation (TODO)
Create `TaskRepositoryImpl.kt`:
- Load task templates from JSON
- Generate daily tasks based on current month
- Handle task completion logic
- Update farmer progress
- Check and unlock achievements

### 5. Use Cases (TODO)
- `GetTodaysTasksUseCase.kt` - Fetch today's tasks
- `CompleteTaskUseCase.kt` - Mark task complete, award points
- `GetFarmerProgressUseCase.kt` - Get current progress
- `GetAchievementsUseCase.kt` - Get all achievements

### 6. ViewModel Enhancement (TODO)
Update `TimelineViewModel.kt` to include:
- Daily tasks state
- Farmer progress state
- Achievement notifications

### 7. UI Components (TODO)
Enhance `TimelineDashboardScreen.kt` with:
- Daily tasks widget (expandable list)
- Progress bar showing level progress
- Streak counter with fire emoji
- Quick task completion checkboxes
- Achievement notification toasts

### 8. Dependency Injection (TODO)
Update Hilt modules:
- Provide TaskRepository
- Provide Use Cases
- Provide Mappers

---

## Gamification Features

### Points System
- Task completion: 5-20 points based on importance
- Level up every 100 points
- Higher levels unlock special achievements

### Streak System
- Daily task completion streak
- Longest streak tracking
- Streak milestones (7, 30, 100 days)

### Achievements
Categories:
- **Milestone**: Month completion badges (1, 3, 6, 12, 24, 36)
- **Consistency**: Streak achievements (7-day, 30-day, 100-day)
- **Learning**: Knowledge articles read
- **Soil Health**: Soil improvement milestones
- **Certification**: Certification progress

---

## Database Schema

### daily_tasks Table
```sql
CREATE TABLE daily_tasks (
    id TEXT PRIMARY KEY,
    title TEXT NOT NULL,
    description TEXT NOT NULL,
    category TEXT NOT NULL,
    dueDate INTEGER NOT NULL,
    completed INTEGER NOT NULL DEFAULT 0,
    completedDate INTEGER,
    points INTEGER NOT NULL DEFAULT 10,
    priority INTEGER NOT NULL DEFAULT 2
);
```

### achievements Table
```sql
CREATE TABLE achievements (
    id TEXT PRIMARY KEY,
    title TEXT NOT NULL,
    description TEXT NOT NULL,
    icon TEXT NOT NULL,
    points INTEGER NOT NULL,
    unlockedDate INTEGER,
    category TEXT NOT NULL
);
```

### farmer_progress Table
```sql
CREATE TABLE farmer_progress (
    id INTEGER PRIMARY KEY DEFAULT 1,
    totalPoints INTEGER NOT NULL DEFAULT 0,
    currentStreak INTEGER NOT NULL DEFAULT 0,
    longestStreak INTEGER NOT NULL DEFAULT 0,
    tasksCompleted INTEGER NOT NULL DEFAULT 0,
    achievementsUnlocked INTEGER NOT NULL DEFAULT 0,
    lastActivityDate INTEGER
);
```

---

## UI Design Concepts

### Daily Tasks Widget
```
┌─────────────────────────────────────┐
│ Today's Tasks (3/5 completed) 🔥7   │
├─────────────────────────────────────┤
│ ✅ Apply Jeevamrut          +15pts  │
│ ✅ Monitor Soil Moisture     +10pts │
│ ✅ Document Activities       +10pts │
│ ⬜ Learn: Pest Management     +5pts │
│ ⬜ Crop Inspection           +10pts │
└─────────────────────────────────────┘
```

### Progress Bar
```
Level 5 ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━ 450/500 pts
```

### Achievement Notification
```
🎉 Achievement Unlocked!
"First Week Complete"
You completed tasks for 7 days straight!
+50 bonus points
```

---

## Benefits for Farmers

1. **Daily Guidance**: Clear tasks for each day
2. **Motivation**: Points and achievements keep farmers engaged
3. **Progress Tracking**: Visual progress through 36-month journey
4. **Knowledge Building**: Learning tasks integrated
5. **Certification Ready**: Documentation tasks ensure compliance

---

## Technical Notes

- **Clean Architecture**: Strict layer separation maintained
- **Offline First**: All tasks stored locally
- **Room Database**: Version 2 with migration support needed
- **Gamification**: Points, levels, streaks, achievements
- **Extensible**: Easy to add new task categories and achievements

---

## Files Created

### Domain Layer:
1. `domain/entities/DailyTask.kt`
2. `domain/entities/Achievement.kt`
3. `domain/entities/FarmerProgress.kt`
4. `domain/repositories/TaskRepository.kt`

### Data Layer:
5. `data/local/entities/DailyTaskEntity.kt`
6. `data/local/entities/AchievementEntity.kt`
7. `data/local/entities/FarmerProgressEntity.kt`
8. `data/local/database/DailyTaskDao.kt`
9. `data/local/database/AchievementDao.kt`
10. `data/local/database/FarmerProgressDao.kt`
11. `data/mappers/TaskMapper.kt`
12. `data/mappers/AchievementMapper.kt`
13. `data/mappers/ProgressMapper.kt`

### Assets:
14. `assets/daily_tasks_template.json`

### Modified:
15. `data/local/database/AppDatabase.kt` (version 2)

---

## Ready for Next Phase!

The foundation is complete. Next, we need to:
1. Implement the repository
2. Create use cases
3. Update the ViewModel
4. Enhance the UI

Would you like me to continue with the repository implementation and use cases?
