package com.prakriti.sahayak.domain.entities

/**
 * Domain entity representing a Jeevamrut organic fertilizer recipe
 * 
 * Jeevamrut is a traditional organic fertilizer used in natural farming.
 * All quantities are calculated based on livestock count and land size.
 * 
 * @property cowDungKg Amount of cow dung required in kilograms
 * @property cowUrineLiters Amount of cow urine required in liters
 * @property jaggeryKg Amount of jaggery (unrefined sugar) required in kilograms
 * @property pulseFlourKg Amount of pulse flour required in kilograms
 * @property soilKg Amount of soil required in kilograms
 * @property waterLiters Amount of water required in liters
 */
data class JeevamrutRecipe(
    val cowDungKg: Double,
    val cowUrineLiters: Double,
    val jaggeryKg: Double,
    val pulseFlourKg: Double,
    val soilKg: Double,
    val waterLiters: Double
)
