package com.prakriti.sahayak.domain.entities

import java.time.LocalDate

/**
 * Domain entity representing the farmer's organic farming transition timeline
 * 
 * @property currentYear The current year in the 3-year conversion cycle (1, 2, or 3)
 * @property startDate The date when the conversion process started
 * @property phaseLabel Human-readable label for the current phase
 */
data class Timeline(
    val currentYear: Int,
    val startDate: LocalDate,
    val phaseLabel: String
) {
    /**
     * Returns a detailed description of the current phase
     * 
     * Year 1: Soil Healing Phase - Focus on restoring soil health
     * Year 2: Stabilization Phase - Transitioning practices
     * Year 3: Certified Organic - Ready for organic certification
     */
    fun getPhaseDescription(): String = when (currentYear) {
        1 -> "Soil Healing Phase"
        2 -> "Stabilization Phase"
        3 -> "Certified Organic"
        else -> "Unknown Phase"
    }
}
