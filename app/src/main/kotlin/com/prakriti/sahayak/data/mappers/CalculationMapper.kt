package com.prakriti.sahayak.data.mappers

import com.prakriti.sahayak.data.local.entities.CalculationEntity
import com.prakriti.sahayak.domain.entities.CalculationInput
import com.prakriti.sahayak.domain.entities.JeevamrutRecipe
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import javax.inject.Inject

class CalculationMapper @Inject constructor() {
    
    fun toEntity(input: CalculationInput, recipe: JeevamrutRecipe): CalculationEntity {
        return CalculationEntity(
            cowCount = input.cowCount,
            buffaloCount = input.buffaloCount,
            landSizeAcres = input.landSizeAcres,
            cowDungKg = recipe.cowDungKg,
            cowUrineLiters = recipe.cowUrineLiters,
            jaggeryKg = recipe.jaggeryKg,
            pulseFlourKg = recipe.pulseFlourKg,
            soilKg = recipe.soilKg,
            waterLiters = recipe.waterLiters,
            timestamp = toTimestamp(input.timestamp)
        )
    }
    
    fun toDomain(entity: CalculationEntity): CalculationInput {
        return CalculationInput(
            cowCount = entity.cowCount,
            buffaloCount = entity.buffaloCount,
            landSizeAcres = entity.landSizeAcres,
            timestamp = toLocalDateTime(entity.timestamp)
        )
    }
    
    private fun toTimestamp(dateTime: LocalDateTime): Long {
        return dateTime.atZone(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()
    }
    
    private fun toLocalDateTime(timestamp: Long): LocalDateTime {
        return Instant.ofEpochMilli(timestamp)
            .atZone(ZoneId.systemDefault())
            .toLocalDateTime()
    }
}
