package com.prakriti.sahayak.domain.entities

import java.time.LocalDate

/**
 * Domain entity representing the farmer's profile and farm details
 * Used to personalize daily tasks and recommendations
 * 
 * @property id Unique identifier
 * @property name Farmer's name
 * @property language Preferred language (Hindi, Gujarati, etc.)
 * @property phoneNumber Contact number
 * @property location Village/District/State
 * @property totalLandAcres Total farm land in acres
 * @property irrigatedLandAcres Irrigated land in acres
 * @property rainfedLandAcres Rainfed land in acres
 * @property cowCount Number of cows
 * @property buffaloCount Number of buffaloes
 * @property otherLivestock Other livestock details
 * @property currentCrops List of crops currently growing
 * @property soilType Type of soil (Black, Red, Alluvial, etc.)
 * @property waterSource Water source (Well, Borewell, Canal, etc.)
 * @property transitionStartDate Date when organic transition started
 * @property previousChemicalUsage Details of previous chemical usage
 * @property farmingExperience Years of farming experience
 * @property organicKnowledgeLevel Beginner/Intermediate/Advanced
 */
data class FarmerProfile(
    val id: String,
    val name: String,
    val language: String = "Hindi",
    val phoneNumber: String? = null,
    val location: FarmLocation,
    val totalLandAcres: Double,
    val irrigatedLandAcres: Double = 0.0,
    val rainfedLandAcres: Double = 0.0,
    val cowCount: Int = 0,
    val buffaloCount: Int = 0,
    val otherLivestock: String? = null,
    val currentCrops: List<CropInfo> = emptyList(),
    val soilType: SoilType = SoilType.UNKNOWN,
    val waterSource: WaterSource = WaterSource.UNKNOWN,
    val transitionStartDate: LocalDate,
    val previousChemicalUsage: ChemicalUsageHistory? = null,
    val farmingExperience: Int = 0, // years
    val organicKnowledgeLevel: KnowledgeLevel = KnowledgeLevel.BEGINNER
) {
    val hasLivestock: Boolean
        get() = cowCount > 0 || buffaloCount > 0
    
    val totalLivestock: Int
        get() = cowCount + buffaloCount
    
    val hasIrrigation: Boolean
        get() = irrigatedLandAcres > 0
}

data class FarmLocation(
    val village: String,
    val district: String,
    val state: String,
    val pincode: String? = null
)

data class CropInfo(
    val cropName: String,
    val variety: String? = null,
    val areaAcres: Double,
    val sowingDate: LocalDate,
    val expectedHarvestDate: LocalDate? = null,
    val cropStage: CropStage = CropStage.SOWING
)

enum class CropStage {
    SOWING,
    GERMINATION,
    VEGETATIVE,
    FLOWERING,
    FRUITING,
    MATURITY,
    HARVEST
}

data class ChemicalUsageHistory(
    val lastChemicalFertilizerDate: LocalDate? = null,
    val lastPesticideDate: LocalDate? = null,
    val chemicalFertilizersUsed: List<String> = emptyList(),
    val pesticidesUsed: List<String> = emptyList(),
    val averageChemicalCostPerYear: Double? = null
)

enum class SoilType {
    BLACK,
    RED,
    ALLUVIAL,
    LATERITE,
    SANDY,
    CLAY,
    LOAMY,
    UNKNOWN
}

enum class WaterSource {
    WELL,
    BOREWELL,
    CANAL,
    RIVER,
    POND,
    RAINWATER,
    MIXED,
    UNKNOWN
}

enum class KnowledgeLevel {
    BEGINNER,      // New to organic farming
    INTERMEDIATE,  // Some organic farming experience
    ADVANCED       // Experienced organic farmer
}
