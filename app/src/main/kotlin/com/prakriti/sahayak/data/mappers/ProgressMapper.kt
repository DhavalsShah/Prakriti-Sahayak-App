package com.prakriti.sahayak.data.mappers

import com.prakriti.sahayak.data.local.entities.FarmerProgressEntity
import com.prakriti.sahayak.domain.entities.FarmerProgress
import com.prakriti.sahayak.domain.entities.TransitionPhase
import org.json.JSONArray
import java.time.LocalDate
import javax.inject.Inject

class ProgressMapper @Inject constructor() {
    
    fun toDomain(entity: FarmerProgressEntity): FarmerProgress {
        val achievementCount = try {
            JSONArray(entity.achievementsUnlocked).length()
        } catch (e: Exception) {
            0
        }
        
        return FarmerProgress(
            totalPoints = entity.totalPoints,
            currentStreak = entity.currentStreak,
            longestStreak = entity.longestStreak,
            tasksCompleted = entity.tasksCompleted,
            achievementsUnlocked = achievementCount
        )
    }
    
    fun toEntity(
        domain: FarmerProgress,
        lastCompletionDate: Long?,
        currentPhase: TransitionPhase,
        journeyStartDate: LocalDate,
        achievementIds: List<String> = emptyList()
    ): FarmerProgressEntity {
        val achievementsJson = JSONArray(achievementIds).toString()
        
        return FarmerProgressEntity(
            id = "singleton",
            totalPoints = domain.totalPoints,
            currentStreak = domain.currentStreak,
            longestStreak = domain.longestStreak,
            lastCompletionDate = lastCompletionDate,
            currentPhase = currentPhase.name,
            journeyStartDate = journeyStartDate.toEpochDay(),
            tasksCompleted = domain.tasksCompleted,
            achievementsUnlocked = achievementsJson
        )
    }
}
