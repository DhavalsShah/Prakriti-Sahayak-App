package com.prakriti.sahayak.domain.entities

import java.time.LocalDateTime

enum class NotificationType {
    TASK_REMINDER,
    SOIL_TESTING,
    ORGANIC_INPUT,
    CROP_ROTATION,
    CERTIFICATION,
    PHASE_TRANSITION
}

data class Reminder(
    val id: String,
    val taskId: String,
    val reminderTime: LocalDateTime,
    val isDismissed: Boolean,
    val notificationType: NotificationType
)
