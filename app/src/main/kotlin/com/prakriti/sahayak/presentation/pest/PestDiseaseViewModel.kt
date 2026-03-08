package com.prakriti.sahayak.presentation.pest

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prakriti.sahayak.domain.repositories.BedrockRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PestDiseaseViewModel @Inject constructor(
    private val bedrockRepository: BedrockRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<PestDiseaseUiState>(PestDiseaseUiState.Initial)
    val uiState: StateFlow<PestDiseaseUiState> = _uiState.asStateFlow()
    
    private val _selectedImage = MutableStateFlow<Uri?>(null)
    val selectedImage: StateFlow<Uri?> = _selectedImage.asStateFlow()
    
    fun onImageSelected(uri: Uri) {
        _selectedImage.value = uri
        _uiState.value = PestDiseaseUiState.ImageSelected
    }
    
    fun analyzeImage(description: String = "") {
        viewModelScope.launch {
            _uiState.value = PestDiseaseUiState.Analyzing
            
            // Build AI prompt for pest/disease analysis
            val prompt = buildAnalysisPrompt(description)
            
            val result = bedrockRepository.queryBedrock(prompt)
            
            result.fold(
                onSuccess = { response ->
                    val analysis = parseAnalysisResponse(response)
                    _uiState.value = PestDiseaseUiState.Success(analysis)
                },
                onFailure = { error ->
                    _uiState.value = PestDiseaseUiState.Error(
                        error.message ?: "Failed to analyze image"
                    )
                }
            )
        }
    }
    
    fun analyzePestByDescription(description: String) {
        viewModelScope.launch {
            _uiState.value = PestDiseaseUiState.Analyzing
            
            val prompt = """
                As an agricultural expert specializing in organic farming, analyze the following pest or disease description:
                
                Description: $description
                
                Please provide:
                1. Likely pest or disease identification
                2. Severity assessment (Low/Medium/High)
                3. Organic treatment recommendations
                4. Prevention strategies for future
                5. Expected recovery timeline
                
                Format your response clearly with sections.
            """.trimIndent()
            
            val result = bedrockRepository.queryBedrock(prompt)
            
            result.fold(
                onSuccess = { response ->
                    val analysis = parseAnalysisResponse(response)
                    _uiState.value = PestDiseaseUiState.Success(analysis)
                },
                onFailure = { error ->
                    _uiState.value = PestDiseaseUiState.Error(
                        error.message ?: "Failed to analyze description"
                    )
                }
            )
        }
    }
    
    fun reset() {
        _uiState.value = PestDiseaseUiState.Initial
        _selectedImage.value = null
    }
    
    private fun buildAnalysisPrompt(userDescription: String): String {
        return """
            As an agricultural expert specializing in organic farming and pest management, analyze this crop issue.
            
            ${if (userDescription.isNotEmpty()) "Farmer's description: $userDescription" else ""}
            
            Please provide a comprehensive analysis including:
            
            1. **Identification**: What pest or disease is this likely to be?
            2. **Severity**: Rate the severity (Low/Medium/High) and explain why
            3. **Organic Treatment**: Recommend 3-4 organic/natural treatment methods
            4. **Prevention**: Suggest preventive measures for the future
            5. **Timeline**: Expected recovery time with proper treatment
            6. **Additional Notes**: Any other important information
            
            Keep recommendations practical for small-scale organic farmers in India.
            Format your response with clear sections and bullet points.
        """.trimIndent()
    }
    
    private fun parseAnalysisResponse(response: String): PestDiseaseAnalysis {
        // Simple parsing - in production, you'd want more sophisticated parsing
        val sections = response.split("\n\n")
        
        return PestDiseaseAnalysis(
            identification = extractSection(response, "Identification", "Severity"),
            severity = extractSeverity(response),
            organicTreatments = extractTreatments(response),
            prevention = extractSection(response, "Prevention", "Timeline"),
            timeline = extractSection(response, "Timeline", "Additional"),
            additionalNotes = extractSection(response, "Additional", ""),
            fullResponse = response
        )
    }
    
    private fun extractSection(text: String, startMarker: String, endMarker: String): String {
        val start = text.indexOf(startMarker, ignoreCase = true)
        if (start == -1) return ""
        
        val contentStart = text.indexOf(":", start) + 1
        val end = if (endMarker.isNotEmpty()) {
            text.indexOf(endMarker, contentStart, ignoreCase = true)
        } else {
            text.length
        }
        
        return if (end > contentStart) {
            text.substring(contentStart, if (end == -1) text.length else end).trim()
        } else {
            ""
        }
    }
    
    private fun extractSeverity(text: String): String {
        val severityPattern = Regex("severity[:\\s]*(low|medium|high)", RegexOption.IGNORE_CASE)
        val match = severityPattern.find(text)
        return match?.groupValues?.get(1)?.capitalize() ?: "Medium"
    }
    
    private fun extractTreatments(text: String): List<String> {
        val treatmentSection = extractSection(text, "Organic Treatment", "Prevention")
        return treatmentSection
            .split("\n")
            .filter { it.trim().isNotEmpty() && (it.contains("•") || it.contains("-") || it.matches(Regex("^\\d+\\..*"))) }
            .map { it.replace(Regex("^[•\\-\\d.]+\\s*"), "").trim() }
            .take(4)
    }
}

sealed class PestDiseaseUiState {
    object Initial : PestDiseaseUiState()
    object ImageSelected : PestDiseaseUiState()
    object Analyzing : PestDiseaseUiState()
    data class Success(val analysis: PestDiseaseAnalysis) : PestDiseaseUiState()
    data class Error(val message: String) : PestDiseaseUiState()
}

data class PestDiseaseAnalysis(
    val identification: String,
    val severity: String,
    val organicTreatments: List<String>,
    val prevention: String,
    val timeline: String,
    val additionalNotes: String,
    val fullResponse: String
)
