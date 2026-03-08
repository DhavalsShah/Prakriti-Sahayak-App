package com.prakriti.sahayak.data.task

import com.prakriti.sahayak.domain.entities.*
import java.time.LocalDate
import java.util.UUID
import javax.inject.Inject
import kotlin.random.Random

class TaskGenerationEngineImpl @Inject constructor() : TaskGenerationEngine {
    
    companion object {
        private const val TOTAL_DAYS = 1095 // 36 months × 30.42 avg days/month
        private const val MONTHS_IN_JOURNEY = 36
        private const val DAYS_PER_MONTH = 30 // Approximate for phase calculation
        
        // Phase-specific task distribution percentages (from design doc)
        private val SOIL_HEALING_DISTRIBUTION = mapOf(
            TaskCategory.SOIL_HEALTH to 0.60f,
            TaskCategory.CROP_MANAGEMENT to 0.20f,
            TaskCategory.DOCUMENTATION to 0.10f,
            TaskCategory.LEARNING to 0.10f
        )
        
        private val STABILIZATION_DISTRIBUTION = mapOf(
            TaskCategory.SOIL_HEALTH to 0.30f,
            TaskCategory.CROP_MANAGEMENT to 0.50f,
            TaskCategory.DOCUMENTATION to 0.10f,
            TaskCategory.LEARNING to 0.10f
        )
        
        private val CERTIFICATION_READY_DISTRIBUTION = mapOf(
            TaskCategory.SOIL_HEALTH to 0.20f,
            TaskCategory.CROP_MANAGEMENT to 0.30f,
            TaskCategory.DOCUMENTATION to 0.40f,
            TaskCategory.LEARNING to 0.10f
        )
        
        // Task difficulty distribution (from design doc)
        private const val SIMPLE_TASK_PERCENTAGE = 0.50f
        private const val MEDIUM_TASK_PERCENTAGE = 0.35f
        private const val COMPLEX_TASK_PERCENTAGE = 0.15f
        
        // Points by difficulty
        private const val SIMPLE_TASK_POINTS = 10
        private const val MEDIUM_TASK_POINTS = 25
        private const val COMPLEX_TASK_POINTS = 50
    }
    
    override suspend fun generateCompleteJourney(
        farmerProfile: FarmerProfile,
        language: String
    ): Result<List<DailyTask>> {
        return try {
            val tasks = mutableListOf<DailyTask>()
            val startDate = farmerProfile.transitionStartDate
            
            // Generate tasks for all 1,095 days
            for (dayOffset in 0 until TOTAL_DAYS) {
                val currentDate = startDate.plusDays(dayOffset.toLong())
                val monthNumber = (dayOffset / DAYS_PER_MONTH) + 1 // Approximate month
                val phase = getPhaseForMonth(monthNumber)
                
                // Generate 2-4 tasks per day based on phase and farmer profile
                val dailyTaskCount = getDailyTaskCount(phase, farmerProfile)
                val dailyTasks = generateTasksForDay(
                    date = currentDate,
                    phase = phase,
                    monthNumber = monthNumber,
                    farmerProfile = farmerProfile,
                    language = language,
                    taskCount = dailyTaskCount
                )
                
                tasks.addAll(dailyTasks)
            }
            
            Result.success(tasks)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun regenerateFutureTasks(
        farmerProfile: FarmerProfile,
        fromDate: LocalDate,
        language: String
    ): Result<List<DailyTask>> {
        return try {
            val tasks = mutableListOf<DailyTask>()
            val startDate = farmerProfile.transitionStartDate
            val daysSinceStart = java.time.temporal.ChronoUnit.DAYS.between(startDate, fromDate).toInt()
            
            // Generate tasks from fromDate to end of journey
            for (dayOffset in daysSinceStart until TOTAL_DAYS) {
                val currentDate = startDate.plusDays(dayOffset.toLong())
                val monthNumber = (dayOffset / DAYS_PER_MONTH) + 1
                val phase = getPhaseForMonth(monthNumber)
                
                val dailyTaskCount = getDailyTaskCount(phase, farmerProfile)
                val dailyTasks = generateTasksForDay(
                    date = currentDate,
                    phase = phase,
                    monthNumber = monthNumber,
                    farmerProfile = farmerProfile,
                    language = language,
                    taskCount = dailyTaskCount
                )
                
                tasks.addAll(dailyTasks)
            }
            
            Result.success(tasks)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun validateTaskGeneration(): Result<Boolean> {
        return Result.success(true)
    }
    
    private fun generateTasksForDay(
        date: LocalDate,
        phase: TransitionPhase,
        monthNumber: Int,
        farmerProfile: FarmerProfile,
        language: String,
        taskCount: Int
    ): List<DailyTask> {
        val tasks = mutableListOf<DailyTask>()
        val distribution = getDistributionForPhase(phase)
        
        // Determine categories for today's tasks based on distribution
        val categories = selectCategoriesForDay(distribution, taskCount)
        
        categories.forEach { category ->
            val task = createTask(
                date = date,
                category = category,
                phase = phase,
                monthNumber = monthNumber,
                farmerProfile = farmerProfile,
                language = language
            )
            tasks.add(task)
        }
        
        return tasks
    }
    
    private fun createTask(
        date: LocalDate,
        category: TaskCategory,
        phase: TransitionPhase,
        monthNumber: Int,
        farmerProfile: FarmerProfile,
        language: String
    ): DailyTask {
        val template = selectTaskTemplate(category, phase, monthNumber, farmerProfile)
        val priority = assignPriority()
        val points = assignPoints(priority)
        
        return DailyTask(
            id = UUID.randomUUID().toString(),
            date = date,
            title = template.title,
            description = template.description,
            category = category,
            phase = phase,
            points = points,
            isCompleted = false,
            completedAt = null,
            priority = priority,
            language = language
        )
    }
    
    private fun selectTaskTemplate(
        category: TaskCategory,
        phase: TransitionPhase,
        monthNumber: Int,
        farmerProfile: FarmerProfile
    ): TaskTemplate {
        val templates = getTemplatesForCategory(category, phase, farmerProfile)
        return templates.random()
    }
    
    private fun getTemplatesForCategory(
        category: TaskCategory,
        phase: TransitionPhase,
        farmerProfile: FarmerProfile
    ): List<TaskTemplate> {
        return when (category) {
            TaskCategory.SOIL_HEALTH -> getSoilHealthTemplates(phase, farmerProfile)
            TaskCategory.CROP_MANAGEMENT -> getCropManagementTemplates(phase, farmerProfile)
            TaskCategory.DOCUMENTATION -> getDocumentationTemplates(phase)
            TaskCategory.LEARNING -> getLearningTemplates(phase)
        }
    }
    
    private fun getSoilHealthTemplates(phase: TransitionPhase, profile: FarmerProfile): List<TaskTemplate> {
        val templates = mutableListOf<TaskTemplate>()
        
        // Jeevamrut application
        if (profile.hasLivestock) {
            templates.add(TaskTemplate(
                "Apply Jeevamrut to Field",
                "Prepare and apply Jeevamrut solution to ${profile.totalLandAcres} acres. Mix cow dung, cow urine, jaggery, pulse flour, and soil with water."
            ))
        }
        
        // Composting
        templates.add(TaskTemplate(
            "Turn Compost Pile",
            "Turn your compost pile to ensure proper aeration and decomposition. Check moisture levels."
        ))
        
        templates.add(TaskTemplate(
            "Collect Organic Matter for Composting",
            "Gather crop residues, kitchen waste, and green matter for composting. Aim for a good carbon-nitrogen balance."
        ))
        
        // Mulching
        templates.add(TaskTemplate(
            "Apply Mulch to Crop Rows",
            "Spread organic mulch around crop plants to conserve moisture and suppress weeds. Use crop residues or dried leaves."
        ))
        
        // Soil testing
        if (phase == TransitionPhase.SOIL_HEALING) {
            templates.add(TaskTemplate(
                "Conduct Soil Health Assessment",
                "Test soil pH, organic matter content, and nutrient levels. Document findings for tracking improvement."
            ))
        }
        
        return templates
    }
    
    private fun getCropManagementTemplates(phase: TransitionPhase, profile: FarmerProfile): List<TaskTemplate> {
        val templates = mutableListOf<TaskTemplate>()
        
        // Monitoring
        templates.add(TaskTemplate(
            "Inspect Crops for Pests",
            "Walk through fields and check plants for pest damage. Look for beneficial insects as well."
        ))
        
        templates.add(TaskTemplate(
            "Monitor Crop Growth",
            "Observe crop development stage, plant health, and any stress symptoms. Note any issues."
        ))
        
        // Organic inputs
        templates.add(TaskTemplate(
            "Prepare Neem Solution",
            "Prepare neem-based organic pesticide for pest management. Soak neem leaves or use neem oil."
        ))
        
        templates.add(TaskTemplate(
            "Apply Organic Fertilizer",
            "Apply compost or vermicompost to crops. Ensure even distribution around plant roots."
        ))
        
        // Irrigation
        if (profile.hasIrrigation) {
            templates.add(TaskTemplate(
                "Check Irrigation System",
                "Inspect irrigation channels, pipes, or drip system. Ensure water reaches all areas efficiently."
            ))
        }
        
        // Weeding
        templates.add(TaskTemplate(
            "Manual Weeding",
            "Remove weeds manually from crop rows. Use weeds as mulch or add to compost."
        ))
        
        return templates
    }
    
    private fun getDocumentationTemplates(phase: TransitionPhase): List<TaskTemplate> {
        val templates = mutableListOf<TaskTemplate>()
        
        templates.add(TaskTemplate(
            "Record Daily Farm Activities",
            "Document today's farming activities, inputs used, and observations in your farm diary."
        ))
        
        templates.add(TaskTemplate(
            "Take Field Photos",
            "Photograph crop growth, soil condition, and any issues. Maintain visual records for certification."
        ))
        
        if (phase == TransitionPhase.CERTIFICATION_READY) {
            templates.add(TaskTemplate(
                "Update Certification Documents",
                "Review and update organic certification paperwork. Ensure all records are complete and accurate."
            ))
            
            templates.add(TaskTemplate(
                "Prepare Input Purchase Records",
                "Organize receipts and records of all organic inputs purchased. Required for certification audit."
            ))
        }
        
        templates.add(TaskTemplate(
            "Log Weather Conditions",
            "Record today's weather - temperature, rainfall, humidity. Helps correlate with crop performance."
        ))
        
        return templates
    }
    
    private fun getLearningTemplates(phase: TransitionPhase): List<TaskTemplate> {
        val templates = mutableListOf<TaskTemplate>()
        
        when (phase) {
            TransitionPhase.SOIL_HEALING -> {
                templates.add(TaskTemplate(
                    "Learn About Soil Microorganisms",
                    "Read about beneficial soil bacteria and fungi. Understand their role in organic farming."
                ))
                templates.add(TaskTemplate(
                    "Study Composting Techniques",
                    "Learn different composting methods - hot composting, vermicomposting, and sheet composting."
                ))
            }
            TransitionPhase.STABILIZATION -> {
                templates.add(TaskTemplate(
                    "Learn Integrated Pest Management",
                    "Study IPM principles for organic farming. Understand pest life cycles and natural predators."
                ))
                templates.add(TaskTemplate(
                    "Research Crop Rotation Benefits",
                    "Learn about crop rotation patterns and their benefits for soil health and pest management."
                ))
            }
            TransitionPhase.CERTIFICATION_READY -> {
                templates.add(TaskTemplate(
                    "Understand Organic Certification Standards",
                    "Review organic certification requirements and documentation needed for your region."
                ))
                templates.add(TaskTemplate(
                    "Learn About Organic Marketing",
                    "Research organic produce markets, pricing, and direct marketing opportunities."
                ))
            }
        }
        
        return templates
    }
    
    private fun getPhaseForMonth(monthNumber: Int): TransitionPhase {
        return when {
            monthNumber <= 12 -> TransitionPhase.SOIL_HEALING
            monthNumber <= 24 -> TransitionPhase.STABILIZATION
            else -> TransitionPhase.CERTIFICATION_READY
        }
    }
    
    private fun getDistributionForPhase(phase: TransitionPhase): Map<TaskCategory, Float> {
        return when (phase) {
            TransitionPhase.SOIL_HEALING -> SOIL_HEALING_DISTRIBUTION
            TransitionPhase.STABILIZATION -> STABILIZATION_DISTRIBUTION
            TransitionPhase.CERTIFICATION_READY -> CERTIFICATION_READY_DISTRIBUTION
        }
    }
    
    private fun selectCategoriesForDay(
        distribution: Map<TaskCategory, Float>,
        taskCount: Int
    ): List<TaskCategory> {
        val categories = mutableListOf<TaskCategory>()
        val random = Random.Default
        
        repeat(taskCount) {
            val randomValue = random.nextFloat()
            var cumulative = 0f
            
            for ((category, percentage) in distribution) {
                cumulative += percentage
                if (randomValue <= cumulative) {
                    categories.add(category)
                    break
                }
            }
        }
        
        return categories
    }
    
    private fun getDailyTaskCount(phase: TransitionPhase, profile: FarmerProfile): Int {
        // More tasks in early phase, fewer as farmer gains experience
        return when (phase) {
            TransitionPhase.SOIL_HEALING -> if (profile.totalLandAcres > 5) 4 else 3
            TransitionPhase.STABILIZATION -> 3
            TransitionPhase.CERTIFICATION_READY -> if (profile.totalLandAcres > 5) 4 else 3
        }
    }
    
    private fun assignPriority(): TaskPriority {
        val random = Random.Default.nextFloat()
        return when {
            random < 0.20f -> TaskPriority.HIGH
            random < 0.50f -> TaskPriority.MEDIUM
            else -> TaskPriority.LOW
        }
    }
    
    private fun assignPoints(priority: TaskPriority): Int {
        val random = Random.Default.nextFloat()
        
        // Assign points based on difficulty distribution
        return when {
            random < SIMPLE_TASK_PERCENTAGE -> SIMPLE_TASK_POINTS
            random < SIMPLE_TASK_PERCENTAGE + MEDIUM_TASK_PERCENTAGE -> MEDIUM_TASK_POINTS
            else -> COMPLEX_TASK_POINTS
        }
    }
}

data class TaskTemplate(
    val title: String,
    val description: String
)
