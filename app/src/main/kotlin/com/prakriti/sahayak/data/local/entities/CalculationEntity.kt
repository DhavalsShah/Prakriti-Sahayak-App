package com.prakriti.sahayak.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "calculations")
data class CalculationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val cowCount: Int,
    val buffaloCount: Int,
    val landSizeAcres: Double,
    val cowDungKg: Double,
    val cowUrineLiters: Double,
    val jaggeryKg: Double,
    val pulseFlourKg: Double,
    val soilKg: Double,
    val waterLiters: Double,
    val timestamp: Long
)
