package com.prakriti.sahayak.data.local.database

import androidx.room.*
import com.prakriti.sahayak.data.local.entities.AIInsightEntity

@Dao
interface AIInsightDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInsight(insight: AIInsightEntity)
    
    @Query("SELECT * FROM ai_insights WHERE insightType = :type ORDER BY generatedAt DESC LIMIT 1")
    suspend fun getLatestInsight(type: String): AIInsightEntity?
    
    @Query("SELECT * FROM ai_insights WHERE insightType = :type AND language = :language ORDER BY generatedAt DESC LIMIT 1")
    suspend fun getLatestInsightForLanguage(type: String, language: String): AIInsightEntity?
    
    @Query("DELETE FROM ai_insights WHERE generatedAt < :cutoffTime")
    suspend fun deleteOldInsights(cutoffTime: Long)
}
