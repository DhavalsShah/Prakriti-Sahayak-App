package com.prakriti.sahayak.data.mappers

import com.prakriti.sahayak.data.local.entities.ReminderEntity
import com.prakriti.sahayak.domain.entities.NotificationType
import com.prakriti.sahayak.domain.entities.Reminder
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import javax.inject.Inject

class ReminderMapper @Inject constructor() {
    
    fun toDomain(entity: ReminderEntity): Reminder {
        return Reminder(
            id = entity.id,
            taskId = entity.taskId,
            reminderTime = toLocalDateTime(entity.reminderTime),
            isDismissed = entity.isDismissed,
            notificationType = NotificationType.valueOf(entity.notificationType)
        )
    }
    
    fun toEntity(domain: Reminder): ReminderEntity {
        return ReminderEntity(
            id = domain.id,
            taskId = domain.taskId,
            reminderTime = toTimestamp(domain.reminderTime),
            isDismissed = domain.isDismissed,
            notificationType = domain.notificationType.name
        )
    }
    
    fun toDomainList(entities: List<ReminderEntity>): List<Reminder> {
        return entities.map { toDomain(it) }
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
