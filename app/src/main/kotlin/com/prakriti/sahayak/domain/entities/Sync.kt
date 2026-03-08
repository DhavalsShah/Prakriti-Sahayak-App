package com.prakriti.sahayak.domain.entities

import java.time.LocalDateTime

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

data class SyncResult(
    val operationId: String,
    val success: Boolean,
    val error: String?
)
