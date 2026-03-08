package com.prakriti.sahayak.data.mappers

import com.prakriti.sahayak.data.local.entities.FarmerProfileEntity
import com.prakriti.sahayak.domain.entities.FarmLocation
import com.prakriti.sahayak.domain.entities.FarmerProfile
import com.prakriti.sahayak.domain.entities.KnowledgeLevel
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import javax.inject.Inject

/**
 * Mapper for converting between FarmerProfile domain entity and FarmerProfileEntity data entity
 */
class FarmerProfileMapper @Inject constructor() {
    
    fun toDomain(entity: FarmerProfileEntity): FarmerProfile {
        return FarmerProfile(
            id = entity.id,
            name = entity.name,
            language = entity.language,
            location = FarmLocation(
                village = entity.village,
                district = entity.district,
                state = entity.state
            ),
            totalLandAcres = entity.totalLandAcres,
            cowCount = entity.cowCount,
            buffaloCount = entity.buffaloCount,
            transitionStartDate = toLocalDate(entity.transitionStartDate),
            organicKnowledgeLevel = KnowledgeLevel.BEGINNER
        )
    }
    
    fun toEntity(domain: FarmerProfile, onboardingCompleted: Boolean = false): FarmerProfileEntity {
        val now = System.currentTimeMillis()
        return FarmerProfileEntity(
            id = domain.id,
            name = domain.name,
            language = domain.language,
            village = domain.location.village,
            district = domain.location.district,
            state = domain.location.state,
            latitude = null, // Will be set separately if GPS is used
            longitude = null,
            totalLandAcres = domain.totalLandAcres,
            cowCount = domain.cowCount,
            buffaloCount = domain.buffaloCount,
            transitionStartDate = toTimestamp(domain.transitionStartDate),
            onboardingCompleted = onboardingCompleted,
            createdAt = now,
            updatedAt = now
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
}
