package com.prakriti.sahayak.data.mappers

import com.prakriti.sahayak.data.local.entities.AIInsightEntity
import com.prakriti.sahayak.domain.entities.PhasePreparationTips
import com.prakriti.sahayak.domain.entities.ProgressAnalysis
import com.prakriti.sahayak.domain.entities.TransitionPhase
import org.json.JSONArray
import org.json.JSONObject
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import javax.inject.Inject

class AIInsightMapper @Inject constructor() {
    
    fun progressAnalysisToDomain(entity: AIInsightEntity): ProgressAnalysis {
        val json = JSONObject(entity.content)
        return ProgressAnalysis(
            generatedAt = toLocalDateTime(entity.generatedAt),
            overallAssessment = json.getString("overallAssessment"),
            strengths = jsonArrayToList(json.getJSONArray("strengths")),
            areasForImprovement = jsonArrayToList(json.getJSONArray("areasForImprovement")),
            recommendations = jsonArrayToList(json.getJSONArray("recommendations")),
            completionRate = json.getDouble("completionRate").toFloat(),
            phaseProgress = json.getDouble("phaseProgress").toFloat()
        )
    }
    
    fun progressAnalysisToEntity(
        id: String,
        domain: ProgressAnalysis,
        language: String
    ): AIInsightEntity {
        val json = JSONObject().apply {
            put("overallAssessment", domain.overallAssessment)
            put("strengths", JSONArray(domain.strengths))
            put("areasForImprovement", JSONArray(domain.areasForImprovement))
            put("recommendations", JSONArray(domain.recommendations))
            put("completionRate", domain.completionRate)
            put("phaseProgress", domain.phaseProgress)
        }
        
        return AIInsightEntity(
            id = id,
            generatedAt = toTimestamp(domain.generatedAt),
            insightType = "progress",
            content = json.toString(),
            language = language
        )
    }
    
    fun phasePreparationTipsToDomain(entity: AIInsightEntity): PhasePreparationTips {
        val json = JSONObject(entity.content)
        return PhasePreparationTips(
            nextPhase = TransitionPhase.valueOf(json.getString("nextPhase")),
            daysUntilTransition = json.getInt("daysUntilTransition"),
            keyActivities = jsonArrayToList(json.getJSONArray("keyActivities")),
            expectedChallenges = jsonArrayToList(json.getJSONArray("expectedChallenges")),
            successStrategies = jsonArrayToList(json.getJSONArray("successStrategies"))
        )
    }
    
    fun phasePreparationTipsToEntity(
        id: String,
        domain: PhasePreparationTips,
        language: String
    ): AIInsightEntity {
        val json = JSONObject().apply {
            put("nextPhase", domain.nextPhase.name)
            put("daysUntilTransition", domain.daysUntilTransition)
            put("keyActivities", JSONArray(domain.keyActivities))
            put("expectedChallenges", JSONArray(domain.expectedChallenges))
            put("successStrategies", JSONArray(domain.successStrategies))
        }
        
        return AIInsightEntity(
            id = id,
            generatedAt = System.currentTimeMillis(),
            insightType = "phase_prep",
            content = json.toString(),
            language = language
        )
    }
    
    private fun jsonArrayToList(jsonArray: JSONArray): List<String> {
        return (0 until jsonArray.length()).map { jsonArray.getString(it) }
    }
    
    private fun toLocalDateTime(timestamp: Long): LocalDateTime {
        return Instant.ofEpochMilli(timestamp)
            .atZone(ZoneId.systemDefault())
            .toLocalDateTime()
    }
    
    private fun toTimestamp(dateTime: LocalDateTime): Long {
        return dateTime.atZone(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()
    }
}
