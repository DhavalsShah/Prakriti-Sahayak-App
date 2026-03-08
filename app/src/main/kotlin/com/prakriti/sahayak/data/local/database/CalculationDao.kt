package com.prakriti.sahayak.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.prakriti.sahayak.data.local.entities.CalculationEntity

@Dao
interface CalculationDao {
    @Insert
    suspend fun insertCalculation(calculation: CalculationEntity)
    
    @Query("SELECT * FROM calculations ORDER BY timestamp DESC")
    suspend fun getAllCalculations(): List<CalculationEntity>
    
    @Query("SELECT * FROM calculations ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatestCalculation(): CalculationEntity?
}
