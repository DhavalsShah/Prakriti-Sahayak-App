package com.prakriti.sahayak.domain.repositories

import com.prakriti.sahayak.domain.entities.Timeline
import java.time.LocalDate

/**
 * Repository interface for timeline data operations
 * 
 * This interface defines the contract for accessing and managing the farmer's
 * organic farming transition timeline. Implementation is in the data layer.
 */
interface TimelineRepository {
    /**
     * Retrieves the current timeline from storage
     * 
     * @return Result containing Timeline on success, or error on failure
     */
    suspend fun getTimeline(): Result<Timeline>
    
    /**
     * Saves a new timeline to storage
     * 
     * @param timeline The timeline to save
     * @return Result containing Unit on success, or error on failure
     */
    suspend fun saveTimeline(timeline: Timeline): Result<Unit>
    
    /**
     * Updates the current conversion year
     * 
     * @param year The new conversion year (must be 1, 2, or 3)
     * @return Result containing Unit on success, or error on failure
     */
    suspend fun updateConversionYear(year: Int): Result<Unit>
    
    /**
     * Retrieves the date when the conversion process started
     * 
     * @return Result containing LocalDate on success, or error on failure
     */
    suspend fun getConversionStartDate(): Result<LocalDate>
}
