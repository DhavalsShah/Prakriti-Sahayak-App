package com.prakriti.sahayak.data.local.database

import androidx.room.*
import com.prakriti.sahayak.data.local.entities.FarmerProfileEntity

/**
 * DAO for farmer profile operations
 */
@Dao
interface FarmerProfileDao {
    
    @Query("SELECT * FROM farmer_profile LIMIT 1")
    suspend fun getFarmerProfile(): FarmerProfileEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFarmerProfile(profile: FarmerProfileEntity)
    
    @Update
    suspend fun updateFarmerProfile(profile: FarmerProfileEntity)
    
    @Query("SELECT onboardingCompleted FROM farmer_profile LIMIT 1")
    suspend fun isOnboardingCompleted(): Boolean?
    
    @Query("UPDATE farmer_profile SET onboardingCompleted = :completed WHERE id = (SELECT id FROM farmer_profile LIMIT 1)")
    suspend fun setOnboardingCompleted(completed: Boolean)
    
    @Query("DELETE FROM farmer_profile")
    suspend fun deleteAll()
}
