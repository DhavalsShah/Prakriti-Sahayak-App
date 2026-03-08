package com.prakriti.sahayak.domain.entities

import java.time.LocalDateTime

/**
 * Domain entity representing the input parameters for a Jeevamrut calculation
 * 
 * This entity is used to store calculation history, allowing farmers to
 * review their past calculations and track their fertilizer usage over time.
 * 
 * @property cowCount Number of cows owned by the farmer
 * @property buffaloCount Number of buffaloes owned by the farmer
 * @property landSizeAcres Size of the farmland in acres
 * @property timestamp When this calculation was performed
 */
data class CalculationInput(
    val cowCount: Int,
    val buffaloCount: Int,
    val landSizeAcres: Double,
    val timestamp: LocalDateTime
)
