package com.prakriti.sahayak.domain.entities

import java.time.LocalDateTime

data class ProgressAnalysis(
    val generatedAt: LocalDateTime,
    val overallAssessment: String,
    val strengths: List<String>,
    val areasForImprovement: List<String>,
    val recommendations: List<String>,
    val completionRate: Float,
    val phaseProgress: Float
)

data class PhasePreparationTips(
    val nextPhase: TransitionPhase,
    val daysUntilTransition: Int,
    val keyActivities: List<String>,
    val expectedChallenges: List<String>,
    val successStrategies: List<String>
)
