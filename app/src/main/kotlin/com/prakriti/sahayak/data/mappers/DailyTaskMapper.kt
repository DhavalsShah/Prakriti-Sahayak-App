package com.prakriti.sahayak.data.mappers

import com.prakriti.sahayak.data.local.entities.DailyTaskEntity
import com.prakriti.sahayak.domain.entities.DailyTask
import com.prakriti.sahayak.domain.entities.TaskCategory
import com.prakriti.sahayak.domain.entities.TaskPriority
import com.prakriti.sahayak.domain.entities.TransitionPhase
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import javax.inject.Inject

class DailyTaskMapper @Inject constructor() {
    
    fun toDomain(entity: DailyTaskEntity): DailyTask {
        return DailyTask(
            id = entity.id,
            date = LocalDate.ofEpochDay(entity.date),
            title = entity.title,
            description = entity.description,
            category = TaskCategory.valueOf(entity.category),
            phase = TransitionPhase.valueOf(entity.phase),
            points = entity.points,
            isCompleted = entity.isCompleted,
            completedAt = entity.completedAt?.let { toLocalDateTime(it) },
            priority = TaskPriority.valueOf(entity.priority),
            language = entity.language
        )
    }
    
    fun toEntity(domain: DailyTask): DailyTaskEntity {
        return DailyTaskEntity(
            id = domain.id,
            date = domain.date.toEpochDay(),
            title = domain.title,
            description = domain.description,
            category = domain.category.name,
            phase = domain.phase.name,
            points = domain.points,
            isCompleted = domain.isCompleted,
            completedAt = domain.completedAt?.let { toTimestamp(it) },
            priority = domain.priority.name,
            language = domain.language
        )
    }
    
    fun toDomainList(entities: List<DailyTaskEntity>): List<DailyTask> {
        return entities.map { toDomain(it) }
    }
    
    fun toEntityList(domains: List<DailyTask>): List<DailyTaskEntity> {
        return domains.map { toEntity(it) }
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
