package com.prakriti.sahayak.data.repositories

import com.prakriti.sahayak.data.local.database.TimelineDao
import com.prakriti.sahayak.data.mappers.TimelineMapper
import com.prakriti.sahayak.domain.entities.Timeline
import com.prakriti.sahayak.domain.repositories.TimelineRepository
import java.time.LocalDate
import javax.inject.Inject

/**
 * Implementation of TimelineRepository interface
 * 
 * This repository implementation uses Room DAO for local storage
 * and TimelineMapper for entity conversion between data and domain layers.
 */
class TimelineRepositoryImpl @Inject constructor(
    private val timelineDao: TimelineDao,
    private val timelineMapper: TimelineMapper
) : TimelineRepository {
    
    override suspend fun getTimeline(): Result<Timeline> {
        return try {
            val entity = timelineDao.getTimeline()
            if (entity != null) {
                Result.success(timelineMapper.toDomain(entity))
            } else {
                Result.failure(Exception("No timeline found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun saveTimeline(timeline: Timeline): Result<Unit> {
        return try {
            val entity = timelineMapper.toEntity(timeline)
            timelineDao.insertTimeline(entity)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun updateConversionYear(year: Int): Result<Unit> {
        return try {
            val entity = timelineDao.getTimeline()
            if (entity != null) {
                val updated = entity.copy(
                    currentYear = year,
                    lastUpdated = System.currentTimeMillis()
                )
                timelineDao.updateTimeline(updated)
                Result.success(Unit)
            } else {
                Result.failure(Exception("No timeline to update"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getConversionStartDate(): Result<LocalDate> {
        return try {
            val entity = timelineDao.getTimeline()
            if (entity != null) {
                Result.success(timelineMapper.toLocalDate(entity.startDate))
            } else {
                Result.failure(Exception("No timeline found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
