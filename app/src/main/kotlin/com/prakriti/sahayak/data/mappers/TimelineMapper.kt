package com.prakriti.sahayak.data.mappers

import com.prakriti.sahayak.data.local.entities.TimelineEntity
import com.prakriti.sahayak.domain.entities.Timeline
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import javax.inject.Inject

class TimelineMapper @Inject constructor() {
    
    fun toDomain(entity: TimelineEntity): Timeline {
        return Timeline(
            currentYear = entity.currentYear,
            startDate = toLocalDate(entity.startDate),
            phaseLabel = getPhaseLabelForYear(entity.currentYear)
        )
    }
    
    fun toEntity(domain: Timeline): TimelineEntity {
        return TimelineEntity(
            currentYear = domain.currentYear,
            startDate = toTimestamp(domain.startDate),
            lastUpdated = System.currentTimeMillis()
        )
    }
    
    fun toLocalDate(timestamp: Long): LocalDate {
        return Instant.ofEpochMilli(timestamp)
            .atZone(ZoneId.systemDefault())
            .toLocalDate()
    }
    
    fun toTimestamp(date: LocalDate): Long {
        return date.atStartOfDay(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()
    }
    
    private fun getPhaseLabelForYear(year: Int): String {
        return when (year) {
            1 -> "Soil Healing Phase"
            2 -> "Stabilization Phase"
            3 -> "Certified Organic"
            else -> "Unknown Phase"
        }
    }
}
