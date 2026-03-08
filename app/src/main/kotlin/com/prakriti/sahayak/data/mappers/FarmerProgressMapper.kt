package com.prakriti.sahayak.data.mappers

import com.prakriti.sahayak.data.local.entities.FarmerProgressEntity
import com.prakriti.sahayak.domain.entities.TransitionPhase
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import javax.inject.Inject

class FarmerProgressMapper @Inject constructor() {
    
    fun toLocalDate(timestamp: Long?): LocalDate? {
        return timestamp?.let {
            Instant.ofEpochMilli(it)
                .atZone(ZoneId.systemDefault())
                .toLocalDate()
        }
    }
    
    fun toTimestamp(date: LocalDate?): Long? {
        return date?.atStartOfDay(ZoneId.systemDefault())
            ?.toInstant()
            ?.toEpochMilli()
    }
    
    fun parsePhase(phaseString: String): TransitionPhase {
        return TransitionPhase.valueOf(phaseString)
    }
    
    fun serializePhase(phase: TransitionPhase): String {
        return phase.name
    }
}
