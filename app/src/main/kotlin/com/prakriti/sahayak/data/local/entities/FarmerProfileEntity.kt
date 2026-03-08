package com.prakriti.sahayak.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity for storing farmer profile data
 * Includes onboarding completion flag and GPS coordinates
 */
@Entity(tableName = "farmer_profile")
data class FarmerProfileEntity(
    @PrimaryKey val id: String,
    val name: String,
    val language: String,
    val village: String,
    val district: String,
    val state: String,
    val latitude: Double?,
    val longitude: Double?,
    val totalLandAcres: Double,
    val cowCount: Int,
    val buffaloCount: Int,
    val transitionStartDate: Long, // Unix timestamp
    val onboardingCompleted: Boolean,
    val createdAt: Long,
    val updatedAt: Long
)
