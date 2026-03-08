package com.prakriti.sahayak.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.prakriti.sahayak.data.local.entities.TimelineEntity

@Dao
interface TimelineDao {
    @Query("SELECT * FROM timeline LIMIT 1")
    suspend fun getTimeline(): TimelineEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTimeline(timeline: TimelineEntity)
    
    @Update
    suspend fun updateTimeline(timeline: TimelineEntity)
}
