package com.prakriti.sahayak.data.mappers

import com.prakriti.sahayak.data.local.entities.AchievementEntity
import com.prakriti.sahayak.domain.entities.Achievement
import com.prakriti.sahayak.domain.entities.AchievementRequirement
import com.prakriti.sahayak.domain.entities.TaskCategory
import com.prakriti.sahayak.domain.entities.TransitionPhase
import org.json.JSONObject
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import javax.inject.Inject

class AchievementMapper @Inject constructor() {
    
    fun toDomain(entity: AchievementEntity): Achievement {
        return Achievement(
            id = entity.id,
            title = entity.title,
            description = entity.description,
            iconRes = getIconResource(entity.iconName),
            points = entity.points,
            unlockedAt = entity.unlockedAt?.let { toLocalDateTime(it) },
            requirement = parseRequirement(entity.requirementType, entity.requirementValue)
        )
    }
    
    fun toEntity(domain: Achievement, iconName: String): AchievementEntity {
        val (requirementType, requirementValue) = serializeRequirement(domain.requirement)
        return AchievementEntity(
            id = domain.id,
            title = domain.title,
            description = domain.description,
            iconName = iconName,
            points = domain.points,
            unlockedAt = domain.unlockedAt?.let { toTimestamp(it) },
            requirementType = requirementType,
            requirementValue = requirementValue
        )
    }
    
    fun toDomainList(entities: List<AchievementEntity>): List<Achievement> {
        return entities.map { toDomain(it) }
    }
    
    private fun parseRequirement(type: String, value: String): AchievementRequirement {
        return when (type) {
            "CONSECUTIVE_DAYS" -> {
                val days = value.toInt()
                AchievementRequirement.CompleteConsecutiveDays(days)
            }
            "REACH_PHASE" -> {
                val phase = TransitionPhase.valueOf(value)
                AchievementRequirement.ReachPhase(phase)
            }
            "EARN_POINTS" -> {
                val points = value.toInt()
                AchievementRequirement.EarnPoints(points)
            }
            "CATEGORY_TASKS" -> {
                val json = JSONObject(value)
                val category = TaskCategory.valueOf(json.getString("category"))
                val count = json.getInt("count")
                AchievementRequirement.CompleteTasksInCategory(category, count)
            }
            else -> throw IllegalArgumentException("Unknown requirement type: $type")
        }
    }
    
    private fun serializeRequirement(requirement: AchievementRequirement): Pair<String, String> {
        return when (requirement) {
            is AchievementRequirement.CompleteConsecutiveDays -> {
                "CONSECUTIVE_DAYS" to requirement.days.toString()
            }
            is AchievementRequirement.ReachPhase -> {
                "REACH_PHASE" to requirement.phase.name
            }
            is AchievementRequirement.EarnPoints -> {
                "EARN_POINTS" to requirement.points.toString()
            }
            is AchievementRequirement.CompleteTasksInCategory -> {
                val json = JSONObject().apply {
                    put("category", requirement.category.name)
                    put("count", requirement.count)
                }
                "CATEGORY_TASKS" to json.toString()
            }
        }
    }
    
    private fun getIconResource(iconName: String): Int {
        // This would map icon names to actual drawable resources
        // For now, return a placeholder value
        return android.R.drawable.star_on
    }
    
    private fun toLocalDateTime(timestamp: Long): LocalDateTime {
        return Instant.ofEpochMilli(timestamp)
            .atZone(ZoneId.systemDefault())
            .toLocalDateTime()
    }
    
    private fun toTimestamp(dateTime: LocalDateTime): Long {
        return dateTime.atZone(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()
    }
}
