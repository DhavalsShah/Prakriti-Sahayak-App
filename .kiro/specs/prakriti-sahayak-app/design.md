# Design Document: Prakriti-Sahayak

## Overview

Prakriti-Sahayak is an Android application built with Kotlin and Jetpack Compose that assists farmers in transitioning from chemical to organic farming. The app provides a voice-first, offline-capable experience with AI-powered guidance through AWS Bedrock. The architecture follows Android best practices with MVVM pattern, Room database for persistence, and Material 3 design system.

The application consists of three main features:
1. A transition timeline dashboard tracking the 3-year conversion cycle
2. An input calculator for Jeevamrut organic fertilizer recipes
3. An AI-powered query system for farming guidance with voice interaction

## Architecture

### High-Level Architecture

The application strictly follows **Clean Architecture** principles with **MVVM** pattern, organized into three distinct layers with clear separation of concerns:

```
┌─────────────────────────────────────────────────────────────┐
│                   PRESENTATION LAYER                         │
│                                                              │
│  ┌──────────────┐         ┌──────────────┐                 │
│  │   Compose    │ observe │  ViewModels  │                 │
│  │      UI      │────────>│  (StateFlow) │                 │
│  └──────────────┘         └──────┬───────┘                 │
│                                   │                          │
│                                   │ call                     │
├───────────────────────────────────┼──────────────────────────┤
│                   DOMAIN LAYER    │                          │
│                                   ▼                          │
│                          ┌─────────────────┐                │
│                          │   Use Cases     │                │
│                          │  (Interactors)  │                │
│                          └────────┬────────┘                │
│                                   │                          │
│                                   │ call                     │
├───────────────────────────────────┼──────────────────────────┤
│                    DATA LAYER     │                          │
│                                   ▼                          │
│                          ┌─────────────────┐                │
│                          │  Repositories   │                │
│                          │  (Interfaces)   │                │
│                          └────────┬────────┘                │
│                                   │                          │
│                          ┌────────┴────────┐                │
│                          ▼                 ▼                 │
│                   ┌──────────┐      ┌──────────┐            │
│                   │ Room DAO │      │ AWS SDK  │            │
│                   │  (Local) │      │ (Remote) │            │
│                   └──────────┘      └──────────┘            │
└─────────────────────────────────────────────────────────────┘
```

### Architecture Pattern: Clean Architecture with MVVM

The app enforces strict layer separation with the following rules:

**PRESENTATION LAYER** (`presentation/`)
- **Responsibility**: UI rendering and user interaction
- **Components**: Jetpack Compose screens, ViewModels
- **Rules**:
  - ViewModels expose StateFlow for UI observation
  - ViewModels MUST NOT contain business logic or data fetching
  - ViewModels ONLY call Use Cases from Domain Layer
  - UI components ONLY observe ViewModels, never call repositories directly

**DOMAIN LAYER** (`domain/`)
- **Responsibility**: Business logic and use cases
- **Components**: Use Cases (Interactors), Domain Entities, Repository Interfaces
- **Rules**:
  - Use Cases contain ALL business logic
  - Use Cases orchestrate data operations via Repository interfaces
  - Domain layer has NO dependencies on Android framework or external libraries
  - Repository interfaces are defined here, implemented in Data Layer

**DATA LAYER** (`data/`)
- **Responsibility**: Data access and external service integration
- **Components**: Repository implementations, Room DAOs, AWS SDK clients, Data models
- **Rules**:
  - Repositories implement interfaces from Domain Layer
  - Repositories handle data source coordination (local + remote)
  - Room DAOs provide local database access
  - AWS SDK clients provide remote API access
  - Data models map to/from domain entities

### Directory Structure

```
app/src/main/kotlin/com/prakriti/sahayak/
├── presentation/
│   ├── timeline/
│   │   ├── TimelineDashboardScreen.kt
│   │   └── TimelineViewModel.kt
│   ├── calculator/
│   │   ├── CalculatorScreen.kt
│   │   └── CalculatorViewModel.kt
│   ├── ai/
│   │   ├── AIQueryScreen.kt
│   │   └── AIQueryViewModel.kt
│   ├── components/
│   │   ├── VoiceInputButton.kt
│   │   └── VoiceOutputButton.kt
│   └── navigation/
│       └── NavGraph.kt
│
├── domain/
│   ├── usecases/
│   │   ├── timeline/
│   │   │   ├── GetTimelineUseCase.kt
│   │   │   └── UpdateTimelineUseCase.kt
│   │   ├── calculator/
│   │   │   └── CalculateJeevamrutUseCase.kt
│   │   └── ai/
│   │       └── QueryBedrockUseCase.kt
│   ├── entities/
│   │   ├── Timeline.kt
│   │   ├── JeevamrutRecipe.kt
│   │   └── CalculationInput.kt
│   └── repositories/
│       ├── TimelineRepository.kt
│       ├── CalculatorRepository.kt
│       └── BedrockRepository.kt
│
└── data/
    ├── repositories/
    │   ├── TimelineRepositoryImpl.kt
    │   ├── CalculatorRepositoryImpl.kt
    │   └── BedrockRepositoryImpl.kt
    ├── local/
    │   ├── database/
    │   │   ├── AppDatabase.kt
    │   │   ├── TimelineDao.kt
    │   │   └── CalculationDao.kt
    │   ├── entities/
    │   │   ├── TimelineEntity.kt
    │   │   └── CalculationEntity.kt
    │   └── json/
    │       └── RecipeFormulaProvider.kt
    ├── remote/
    │   ├── bedrock/
    │   │   ├── BedrockService.kt
    │   │   └── models/
    │   │       ├── ConverseRequest.kt
    │   │       └── ConverseResponse.kt
    │   └── speech/
    │       ├── SpeechRecognitionService.kt
    │       └── TextToSpeechService.kt
    └── mappers/
        ├── TimelineMapper.kt
        ├── CalculationMapper.kt
        └── RecipeMapper.kt
```

### Key Architectural Decisions

1. **Strict Layer Separation**: Each layer has clear boundaries and dependencies flow inward (Presentation → Domain → Data)
2. **Use Cases for All Logic**: ALL business logic resides in Use Cases, not ViewModels or Repositories
3. **Repository Pattern**: Repositories abstract data sources, ViewModels never know about Room or AWS SDK
4. **Offline-First Design**: All core features (timeline, calculator) work offline using Room DB and local JSON
5. **Voice-First Interface**: Android native Speech APIs (SpeechRecognizer, TextToSpeech) for fast implementation
6. **AWS Bedrock for AI**: Claude 3 Haiku model via Converse API for farming queries
7. **Material 3 Design**: Modern, accessible UI with large touch targets for outdoor use
8. **Kotlin Coroutines**: For asynchronous operations (DB, network, speech)
9. **Dependency Injection**: Use Hilt for dependency injection to enforce layer separation

## Components and Interfaces

### 1. Presentation Layer

The Presentation Layer contains UI components and ViewModels. ViewModels MUST NOT contain business logic or data fetching - they only coordinate between UI and Use Cases.

#### UI Components (Jetpack Compose)

**TimelineDashboardScreen**
- Displays the current conversion year with visual progress indicator
- Shows phase labels (Soil Healing, Stabilization, Certified)
- Provides navigation to other features
- Supports voice output for reading timeline status

```kotlin
@Composable
fun TimelineDashboardScreen(
    viewModel: TimelineViewModel = hiltViewModel(),
    onNavigateToCalculator: () -> Unit,
    onNavigateToAIQuery: () -> Unit
)
```

**CalculatorScreen**
- Input fields for livestock count (cows, buffaloes) and land size
- Voice input buttons for each field
- Calculate button to generate Jeevamrut recipe
- Results display with voice output capability

```kotlin
@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
)
```

**AIQueryScreen**
- Text input field for farming questions
- Voice input button for speech-to-text
- Submit button to send query to Bedrock
- Response display area with voice output
- Loading indicator during API calls

```kotlin
@Composable
fun AIQueryScreen(
    viewModel: AIQueryViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
)
```

**VoiceInputButton** (Reusable Component)
- Reusable component for voice input across screens
- Visual feedback during recording
- Error handling for speech recognition failures

```kotlin
@Composable
fun VoiceInputButton(
    onTextRecognized: (String) -> Unit,
    language: String,
    modifier: Modifier = Modifier
)
```

**VoiceOutputButton** (Reusable Component)
- Reusable component for text-to-speech output
- Play/pause controls
- Error handling for TTS failures

```kotlin
@Composable
fun VoiceOutputButton(
    text: String,
    language: String,
    modifier: Modifier = Modifier
)
```

#### ViewModels

ViewModels expose StateFlow for UI observation and delegate ALL business logic to Use Cases.

**TimelineViewModel**
- Observes timeline state from Use Cases
- Exposes StateFlow for UI
- Delegates timeline operations to Use Cases
- NO business logic or data fetching

```kotlin
@HiltViewModel
class TimelineViewModel @Inject constructor(
    private val getTimelineUseCase: GetTimelineUseCase,
    private val updateTimelineUseCase: UpdateTimelineUseCase
) : ViewModel() {
    
    private val _timelineState = MutableStateFlow<TimelineState>(TimelineState.Loading)
    val timelineState: StateFlow<TimelineState> = _timelineState.asStateFlow()
    
    fun loadTimeline()
    fun updateConversionYear(year: Int)
}

sealed class TimelineState {
    object Loading : TimelineState()
    data class Success(
        val currentYear: Int,
        val phaseLabel: String,
        val startDate: LocalDate
    ) : TimelineState()
    data class Error(val message: String) : TimelineState()
}
```

**CalculatorViewModel**
- Manages calculator input state
- Delegates calculation to Use Case
- NO calculation logic (that's in Use Case)
- Exposes StateFlow for UI

```kotlin
@HiltViewModel
class CalculatorViewModel @Inject constructor(
    private val calculateJeevamrutUseCase: CalculateJeevamrutUseCase
) : ViewModel() {
    
    private val _calculatorState = MutableStateFlow(CalculatorState())
    val calculatorState: StateFlow<CalculatorState> = _calculatorState.asStateFlow()
    
    fun updateCowCount(count: Int)
    fun updateBuffaloCount(count: Int)
    fun updateLandSize(acres: Double)
    fun calculateRecipe() // Calls Use Case
    fun clearInputs()
}

data class CalculatorState(
    val cowCount: Int = 0,
    val buffaloCount: Int = 0,
    val landSize: Double = 0.0,
    val recipe: JeevamrutRecipe? = null,
    val isCalculating: Boolean = false,
    val error: String? = null
)
```

**AIQueryViewModel**
- Manages AI query state
- Delegates query to Use Case
- NO Bedrock API logic (that's in Data Layer)
- Exposes StateFlow for UI

```kotlin
@HiltViewModel
class AIQueryViewModel @Inject constructor(
    private val queryBedrockUseCase: QueryBedrockUseCase
) : ViewModel() {
    
    private val _queryState = MutableStateFlow(QueryState())
    val queryState: StateFlow<QueryState> = _queryState.asStateFlow()
    
    fun submitQuery(query: String) // Calls Use Case
    fun clearResponse()
}

data class QueryState(
    val query: String = "",
    val response: String? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
```

### 2. Domain Layer

The Domain Layer contains business logic, use cases, and domain entities. It has NO dependencies on Android framework or external libraries.

#### Use Cases (Interactors)

Use Cases contain ALL business logic and orchestrate data operations via Repository interfaces.

**GetTimelineUseCase**
- Retrieves current timeline from repository
- Calculates phase label based on year
- Returns domain entity

```kotlin
class GetTimelineUseCase @Inject constructor(
    private val repository: TimelineRepository
) {
    suspend operator fun invoke(): Result<Timeline> {
        return repository.getTimeline()
    }
}
```

**UpdateTimelineUseCase**
- Validates year input (1-3)
- Updates timeline via repository
- Business rule: Year must be sequential

```kotlin
class UpdateTimelineUseCase @Inject constructor(
    private val repository: TimelineRepository
) {
    suspend operator fun invoke(year: Int): Result<Unit> {
        // Validation logic
        if (year !in 1..3) {
            return Result.failure(IllegalArgumentException("Year must be 1, 2, or 3"))
        }
        return repository.updateConversionYear(year)
    }
}
```

**CalculateJeevamrutUseCase**
- Contains Jeevamrut calculation business logic
- Validates inputs (non-negative)
- Calculates recipe based on formulas
- Saves calculation history

```kotlin
class CalculateJeevamrutUseCase @Inject constructor(
    private val repository: CalculatorRepository
) {
    suspend operator fun invoke(
        cowCount: Int,
        buffaloCount: Int,
        landSizeAcres: Double
    ): Result<JeevamrutRecipe> {
        // Input validation
        if (cowCount < 0 || buffaloCount < 0 || landSizeAcres <= 0) {
            return Result.failure(IllegalArgumentException("Invalid inputs"))
        }
        
        // Delegate to repository for calculation
        return repository.calculateRecipe(cowCount, buffaloCount, landSizeAcres)
    }
}
```

**QueryBedrockUseCase**
- Validates query input (non-empty)
- Sends query to Bedrock via repository
- Handles response formatting

```kotlin
class QueryBedrockUseCase @Inject constructor(
    private val repository: BedrockRepository
) {
    suspend operator fun invoke(query: String): Result<String> {
        // Input validation
        if (query.isBlank()) {
            return Result.failure(IllegalArgumentException("Query cannot be empty"))
        }
        
        return repository.queryBedrock(query)
    }
}
```

#### Domain Entities

Domain entities are pure Kotlin data classes with no Android dependencies.

**Timeline**
```kotlin
data class Timeline(
    val currentYear: Int, // 1, 2, or 3
    val startDate: LocalDate,
    val phaseLabel: String
) {
    fun getPhaseDescription(): String = when (currentYear) {
        1 -> "Soil Healing Phase"
        2 -> "Stabilization Phase"
        3 -> "Certified Organic"
        else -> "Unknown Phase"
    }
}
```

**JeevamrutRecipe**
```kotlin
data class JeevamrutRecipe(
    val cowDungKg: Double,
    val cowUrineLiters: Double,
    val jaggeryKg: Double,
    val pulseFlourKg: Double,
    val soilKg: Double,
    val waterLiters: Double
)
```

**CalculationInput**
```kotlin
data class CalculationInput(
    val cowCount: Int,
    val buffaloCount: Int,
    val landSizeAcres: Double,
    val timestamp: LocalDateTime
)
```

#### Repository Interfaces

Repository interfaces are defined in Domain Layer, implemented in Data Layer.

**TimelineRepository**
```kotlin
interface TimelineRepository {
    suspend fun getTimeline(): Result<Timeline>
    suspend fun updateConversionYear(year: Int): Result<Unit>
    suspend fun getConversionStartDate(): Result<LocalDate>
}
```

**CalculatorRepository**
```kotlin
interface CalculatorRepository {
    suspend fun calculateRecipe(
        cowCount: Int,
        buffaloCount: Int,
        landSizeAcres: Double
    ): Result<JeevamrutRecipe>
    suspend fun saveCalculation(
        input: CalculationInput,
        recipe: JeevamrutRecipe
    ): Result<Unit>
    suspend fun getCalculationHistory(): Result<List<CalculationInput>>
}
```

**BedrockRepository**
```kotlin
interface BedrockRepository {
    suspend fun queryBedrock(query: String): Result<String>
}
```

### 3. Data Layer

The Data Layer implements repository interfaces and handles all data source coordination (local + remote).

#### Repository Implementations

**TimelineRepositoryImpl**
- Implements TimelineRepository interface
- Uses Room DAO for local storage
- Maps between data entities and domain entities

```kotlin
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
```

**CalculatorRepositoryImpl**
- Implements CalculatorRepository interface
- Uses Room DAO for calculation history
- Uses RecipeFormulaProvider for formula data

```kotlin
class CalculatorRepositoryImpl @Inject constructor(
    private val calculationDao: CalculationDao,
    private val recipeFormulaProvider: RecipeFormulaProvider,
    private val calculationMapper: CalculationMapper
) : CalculatorRepository {
    
    override suspend fun calculateRecipe(
        cowCount: Int,
        buffaloCount: Int,
        landSizeAcres: Double
    ): Result<JeevamrutRecipe> {
        return try {
            val recipe = recipeFormulaProvider.calculateRecipe(
                cowCount, buffaloCount, landSizeAcres
            )
            Result.success(recipe)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun saveCalculation(
        input: CalculationInput,
        recipe: JeevamrutRecipe
    ): Result<Unit> {
        return try {
            val entity = calculationMapper.toEntity(input, recipe)
            calculationDao.insertCalculation(entity)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getCalculationHistory(): Result<List<CalculationInput>> {
        return try {
            val entities = calculationDao.getAllCalculations()
            val inputs = entities.map { calculationMapper.toDomain(it) }
            Result.success(inputs)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
```

**BedrockRepositoryImpl**
- Implements BedrockRepository interface
- Uses BedrockService for AWS API calls
- Handles network errors and response parsing

```kotlin
class BedrockRepositoryImpl @Inject constructor(
    private val bedrockService: BedrockService
) : BedrockRepository {
    
    override suspend fun queryBedrock(query: String): Result<String> {
        return bedrockService.sendQuery(query)
    }
}
```

#### Local Data Sources

**AppDatabase**
```kotlin
@Database(
    entities = [
        TimelineEntity::class,
        CalculationEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun timelineDao(): TimelineDao
    abstract fun calculationDao(): CalculationDao
}
```

**TimelineDao**
```kotlin
@Dao
interface TimelineDao {
    @Query("SELECT * FROM timeline LIMIT 1")
    suspend fun getTimeline(): TimelineEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTimeline(timeline: TimelineEntity)
    
    @Update
    suspend fun updateTimeline(timeline: TimelineEntity)
}
```

**CalculationDao**
```kotlin
@Dao
interface CalculationDao {
    @Insert
    suspend fun insertCalculation(calculation: CalculationEntity)
    
    @Query("SELECT * FROM calculations ORDER BY timestamp DESC")
    suspend fun getAllCalculations(): List<CalculationEntity>
    
    @Query("SELECT * FROM calculations ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatestCalculation(): CalculationEntity?
}
```

**Data Entities**

```kotlin
@Entity(tableName = "timeline")
data class TimelineEntity(
    @PrimaryKey val id: Int = 1,
    val currentYear: Int,
    val startDate: Long, // Unix timestamp
    val lastUpdated: Long
)

@Entity(tableName = "calculations")
data class CalculationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val cowCount: Int,
    val buffaloCount: Int,
    val landSizeAcres: Double,
    val cowDungKg: Double,
    val cowUrineLiters: Double,
    val jaggeryKg: Double,
    val pulseFlourKg: Double,
    val soilKg: Double,
    val waterLiters: Double,
    val timestamp: Long
)
```

#### Remote Data Sources

**BedrockService**
- Wraps AWS Bedrock Runtime Client
- Implements Converse API calls
- Handles authentication and error responses

```kotlin
class BedrockService @Inject constructor(
    private val client: BedrockRuntimeClient
) {
    suspend fun sendQuery(query: String): Result<String> {
        return try {
            val request = ConverseRequest(
                modelId = MODEL_ID,
                messages = listOf(
                    Message(
                        role = "user",
                        content = listOf(ContentBlock(text = query))
                    )
                ),
                inferenceConfig = InferenceConfig(
                    maxTokens = 512,
                    temperature = 0.7f
                )
            )
            
            val response = client.converse(request)
            val responseText = response.output.message.content.first().text
            Result.success(responseText)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    companion object {
        const val MODEL_ID = "anthropic.claude-3-haiku-20240307-v1:0"
    }
}
```

**SpeechRecognitionService**
- Wraps Android SpeechRecognizer API
- Handles language configuration (Hindi/Gujarati)
- Provides error handling and callbacks

```kotlin
class SpeechRecognitionService @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun startListening(
        language: String,
        onResult: (String) -> Unit,
        onError: (String) -> Unit
    )
    fun stopListening()
    fun isAvailable(): Boolean
}
```

**TextToSpeechService**
- Wraps Android TextToSpeech API
- Handles language configuration (Hindi/Gujarati)
- Provides playback controls

```kotlin
class TextToSpeechService @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun initialize(language: String, onReady: () -> Unit)
    fun speak(text: String)
    fun stop()
    fun shutdown()
    fun isAvailable(): Boolean
}
```

**RecipeFormulaProvider**
- Loads Jeevamrut formulas from local JSON
- Provides calculation logic based on inputs

```kotlin
class RecipeFormulaProvider @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun loadFormulas(): RecipeFormulas
    fun calculateRecipe(
        cowCount: Int,
        buffaloCount: Int,
        landSizeAcres: Double
    ): JeevamrutRecipe
}

data class RecipeFormulas(
    val cowDungPerAnimalKg: Double,
    val cowUrinePerAnimalLiters: Double,
    val jaggeryPerAcreKg: Double,
    val pulseFlourPerAcreKg: Double,
    val soilPerAcreKg: Double,
    val waterPerAcreLiters: Double
)
```

#### Data Mappers

Mappers convert between data entities and domain entities.

**TimelineMapper**
```kotlin
class TimelineMapper @Inject constructor() {
    fun toDomain(entity: TimelineEntity): Timeline {
        return Timeline(
            currentYear = entity.currentYear,
            startDate = toLocalDate(entity.startDate),
            phaseLabel = getPhaseLabelForYear(entity.currentYear)
        )
    }
    
    fun toEntity(domain: Timeline): TimelineEntity {
        return TimelineEntity(
            currentYear = domain.currentYear,
            startDate = toTimestamp(domain.startDate),
            lastUpdated = System.currentTimeMillis()
        )
    }
    
    fun toLocalDate(timestamp: Long): LocalDate
    fun toTimestamp(date: LocalDate): Long
    private fun getPhaseLabelForYear(year: Int): String
}
```

**CalculationMapper**
```kotlin
class CalculationMapper @Inject constructor() {
    fun toEntity(input: CalculationInput, recipe: JeevamrutRecipe): CalculationEntity
    fun toDomain(entity: CalculationEntity): CalculationInput
}
```

## Data Models

### JSON Structure for Recipe Formulas

**File: assets/recipe_formulas.json**
```json
{
  "jeevamrut": {
    "cowDungPerAnimalKg": 10,
    "cowUrinePerAnimalLiters": 5,
    "jaggeryPerAcreKg": 1,
    "pulseFlourPerAcreKg": 1,
    "soilPerAcreKg": 5,
    "waterPerAcreLiters": 200,
    "description": "Traditional Jeevamrut formula for organic farming"
  }
}
```

### Room Database Schema

**Timeline Table:**
```sql
CREATE TABLE timeline (
    id INTEGER PRIMARY KEY,
    currentYear INTEGER NOT NULL,
    startDate INTEGER NOT NULL,
    lastUpdated INTEGER NOT NULL
);
```

**Calculations Table:**
```sql
CREATE TABLE calculations (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    cowCount INTEGER NOT NULL,
    buffaloCount INTEGER NOT NULL,
    landSizeAcres REAL NOT NULL,
    cowDungKg REAL NOT NULL,
    cowUrineLiters REAL NOT NULL,
    jaggeryKg REAL NOT NULL,
    pulseFlourKg REAL NOT NULL,
    soilKg REAL NOT NULL,
    waterLiters REAL NOT NULL,
    timestamp INTEGER NOT NULL
);
```

### AWS Bedrock Request/Response Models

**Converse API Request:**
```kotlin
data class ConverseRequest(
    val modelId: String,
    val messages: List<Message>,
    val inferenceConfig: InferenceConfig?
)

data class Message(
    val role: String, // "user" or "assistant"
    val content: List<ContentBlock>
)

data class ContentBlock(
    val text: String
)

data class InferenceConfig(
    val maxTokens: Int = 512,
    val temperature: Float = 0.7
)
```

**Converse API Response:**
```kotlin
data class ConverseResponse(
    val output: Output,
    val stopReason: String,
    val usage: Usage
)

data class Output(
    val message: Message
)

data class Usage(
    val inputTokens: Int,
    val outputTokens: Int
)
```

### Navigation Graph

```kotlin
sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Timeline : Screen("timeline")
    object Calculator : Screen("calculator")
    object AIQuery : Screen("ai_query")
    object Settings : Screen("settings")
}
```

### Onboarding Data Models

**FarmerProfile Entity**
```kotlin
@Entity(tableName = "farmer_profile")
data class FarmerProfileEntity(
    @PrimaryKey val id: String,
    val name: String,
    val language: String,
    val village: String,
    val district: String,
    val state: String,
    val latitude: Double?,
    val longitude: Double?,
    val totalLandAcres: Double,
    val cowCount: Int,
    val buffaloCount: Int,
    val transitionStartDate: Long,
    val onboardingCompleted: Boolean,
    val createdAt: Long,
    val updatedAt: Long
)
```

**Location Data**
```kotlin
data class LocationData(
    val latitude: Double,
    val longitude: Double,
    val village: String,
    val district: String,
    val state: String,
    val accuracy: Float
)
```

### GPS and Geocoding Services

**LocationService**
- Wraps Android FusedLocationProviderClient
- Handles location permissions
- Provides GPS coordinates with timeout

```kotlin
class LocationService @Inject constructor(
    @ApplicationContext private val context: Context
) {
    suspend fun getCurrentLocation(): Result<LocationData>
    suspend fun reverseGeocode(lat: Double, lon: Double): Result<LocationData>
    fun hasLocationPermission(): Boolean
    fun requestLocationPermission(activity: Activity)
}
```

## Correctness Properties

*A property is a characteristic or behavior that should hold true across all valid executions of a system—essentially, a formal statement about what the system should do. Properties serve as the bridge between human-readable specifications and machine-verifiable correctness guarantees.*


### Property 1: Timeline Persistence Round Trip
*For any* valid conversion year (1, 2, or 3), saving the year to the database and then loading it should return the same year value.
**Validates: Requirements 1.5**

### Property 2: Input Validation Rejects Negative Values
*For any* negative number input for cow count, buffalo count, or land size, the system should reject the input and display an error message.
**Validates: Requirements 2.2, 2.6**

### Property 3: Recipe Calculation Completeness
*For any* valid input combination (non-negative cow count, buffalo count, and land size), the calculated Jeevamrut recipe should contain all required fields: cow dung, cow urine, jaggery, pulse flour, soil, and water with positive quantities.
**Validates: Requirements 2.3**

### Property 4: Recipe Display Units
*For any* calculated Jeevamrut recipe, the displayed output should include units (kilograms or liters) for each ingredient.
**Validates: Requirements 2.4**

### Property 5: Recipe Formula JSON Round Trip
*For any* valid RecipeFormulas object, serializing it to JSON and then deserializing should produce an equivalent object with the same formula values.
**Validates: Requirements 2.5**

### Property 6: Voice Input End-to-End
*For any* input screen with voice capability, when the voice button is pressed and the Speech_Recognizer returns text, that text should populate the corresponding input field.
**Validates: Requirements 3.2, 3.3, 3.5**

### Property 7: Bedrock Query Transmission
*For any* non-empty query string, submitting it should result in a request being sent to the Bedrock service with the query content.
**Validates: Requirements 5.2**

### Property 8: Bedrock Model ID Consistency
*For all* Bedrock API requests, the model ID should be "anthropic.claude-3-haiku-20240307-v1:0".
**Validates: Requirements 5.3**

### Property 9: Offline Timeline Access
*For any* stored timeline data, the dashboard should be accessible and display the timeline even when the device has no network connectivity.
**Validates: Requirements 6.3**

### Property 10: Offline Calculator Access
*For any* valid calculator inputs, the Jeevamrut recipe calculation should work correctly even when the device has no network connectivity.
**Validates: Requirements 6.4**

### Property 11: Connectivity Restoration Triggers Sync
*For any* app state where connectivity transitions from offline to online, the system should automatically trigger a data synchronization operation.
**Validates: Requirements 6.6**

### Property 12: Touch Target Minimum Size
*For all* interactive buttons in the UI, the touch target size should be at least 48dp to ensure accessibility.
**Validates: Requirements 7.2**

### Property 13: Text Minimum Size
*For all* text elements displayed in the UI, the font size should be at least 16sp for readability.
**Validates: Requirements 7.5**

### Property 14: Bedrock API Authentication
*For all* Bedrock API requests, the request should include valid AWS authentication credentials.
**Validates: Requirements 8.3**

### Property 15: Bedrock Response Parsing
*For any* valid Bedrock API response, the system should successfully parse the response and extract the text content without errors.
**Validates: Requirements 8.5**

### Property 16: Bedrock Interaction Logging
*For all* Bedrock API interactions (requests and responses), the system should create a log entry with timestamp and content.
**Validates: Requirements 8.6**

### Property 17: Calculation History Persistence
*For any* completed Jeevamrut calculation, the inputs and results should be saved to the database and retrievable from the calculation history.
**Validates: Requirements 9.3**

### Property 18: Calculation History Ordering
*For any* set of saved calculations, retrieving the history should return them in reverse chronological order (most recent first).
**Validates: Requirements 9.4**

### Property 19: App State Restoration Round Trip
*For any* app state (timeline year, last calculation, language preference), closing and reopening the app should restore the same state from the database.
**Validates: Requirements 9.5**

### Property 20: Language Selection UI Update
*For any* supported language (Hindi or Gujarati), selecting that language should update all UI text to display in the selected language.
**Validates: Requirements 10.3**

### Property 21: Language Preference Persistence Round Trip
*For any* supported language selection, saving the preference and then loading it should return the same language.
**Validates: Requirements 10.4**

### Property 22: Voice Services Language Consistency
*For any* selected language (Hindi or Gujarati), both the Speech_Recognizer and TTS_Engine should be configured to use that same language locale.
**Validates: Requirements 10.6**

### Property 23: TTS Output End-to-End
*For any* text content on an output screen, when the speaker button is pressed, the TTS_Engine should be activated and speak the text content.
**Validates: Requirements 4.2, 4.4**

### Property 24: GPS Location Fetch Timeout
*For any* location fetch request, if GPS coordinates are not obtained within 10 seconds, the system should timeout and display an error message.
**Validates: Requirements 11.8**

### Property 25: Location Auto-Population
*For any* valid GPS coordinates with successful reverse geocoding, the location fields (village, district, state) should be auto-populated with the geocoded values.
**Validates: Requirements 11.5**

### Property 26: Manual Location Edit Preservation
*For any* auto-populated location field, manual edits by the user should override the auto-populated value and be preserved.
**Validates: Requirements 11.6**

### Property 27: Farmer Name Greeting Display
*For any* non-empty farmer name stored in the database, the home screen greeting should display "Namaste [Name]".
**Validates: Requirements 12.3**

### Property 28: Empty Name Greeting Fallback
*For any* empty or null farmer name, the home screen greeting should display only "Namaste" without a name.
**Validates: Requirements 12.4**

### Property 29: Farmer Name Persistence Round Trip
*For any* farmer name entered during onboarding, storing it in the database and then retrieving it should return the same name value.
**Validates: Requirements 12.1, 12.2**

### Property 30: Onboarding Completion Flag Persistence
*For any* completed onboarding flow, the onboarding completion flag should be stored in the database and persist across app restarts.
**Validates: Requirements 14.2**

### Property 31: First Launch Shows Onboarding
*For any* app launch where the onboarding completion flag is false or missing, the system should navigate to the onboarding screen.
**Validates: Requirements 14.1, 14.5**

### Property 32: Subsequent Launch Skips Onboarding
*For any* app launch where the onboarding completion flag is true, the system should navigate directly to the home screen.
**Validates: Requirements 14.4**
*For any* app state where connectivity transitions from offline to online, the system should automatically trigger a data synchronization operation.
**Validates: Requirements 6.6**

### Property 12: Touch Target Minimum Size
*For all* interactive buttons in the UI, the touch target size should be at least 48dp to ensure accessibility.
**Validates: Requirements 7.2**

### Property 13: Text Minimum Size
*For all* text elements displayed in the UI, the font size should be at least 16sp for readability.
**Validates: Requirements 7.5**

### Property 14: Bedrock API Authentication
*For all* Bedrock API requests, the request should include valid AWS authentication credentials.
**Validates: Requirements 8.3**

### Property 15: Bedrock Response Parsing
*For any* valid Bedrock API response, the system should successfully parse the response and extract the text content without errors.
**Validates: Requirements 8.5**

### Property 16: Bedrock Interaction Logging
*For all* Bedrock API interactions (requests and responses), the system should create a log entry with timestamp and content.
**Validates: Requirements 8.6**

### Property 17: Calculation History Persistence
*For any* completed Jeevamrut calculation, the inputs and results should be saved to the database and retrievable from the calculation history.
**Validates: Requirements 9.3**

### Property 18: Calculation History Ordering
*For any* set of saved calculations, retrieving the history should return them in reverse chronological order (most recent first).
**Validates: Requirements 9.4**

### Property 19: App State Restoration Round Trip
*For any* app state (timeline year, last calculation, language preference), closing and reopening the app should restore the same state from the database.
**Validates: Requirements 9.5**

### Property 20: Language Selection UI Update
*For any* supported language (Hindi or Gujarati), selecting that language should update all UI text to display in the selected language.
**Validates: Requirements 10.3**

### Property 21: Language Preference Persistence Round Trip
*For any* supported language selection, saving the preference and then loading it should return the same language.
**Validates: Requirements 10.4**

### Property 22: Voice Services Language Consistency
*For any* selected language (Hindi or Gujarati), both the Speech_Recognizer and TTS_Engine should be configured to use that same language locale.
**Validates: Requirements 10.6**

### Property 23: TTS Output End-to-End
*For any* text content on an output screen, when the speaker button is pressed, the TTS_Engine should be activated and speak the text content.
**Validates: Requirements 4.2, 4.4**

## Error Handling

### Voice Recognition Errors
- **Speech_Recognizer Unavailable**: Display error message "Voice input is not available on this device" and keep text input enabled
- **Speech_Recognizer Failure**: Display error message "Could not recognize speech. Please try again" and allow retry
- **No Speech Detected**: Display message "No speech detected. Please speak clearly" and allow retry
- **Language Not Supported**: Fall back to default language (Hindi) and notify user

### Text-to-Speech Errors
- **TTS_Engine Unavailable**: Display error message "Voice output is not available" and show text content only
- **TTS_Engine Initialization Failure**: Log error, disable speaker buttons, show text content
- **Language Not Supported**: Fall back to default language (Hindi) and notify user

### Bedrock API Errors
- **Network Unavailable**: Display "Internet connection required for AI queries. Please check your connection."
- **Authentication Failure**: Display "Unable to connect to AI service. Please check app configuration."
- **Rate Limit Exceeded**: Display "Too many requests. Please wait a moment and try again."
- **API Timeout**: Display "Request timed out. Please try again."
- **Invalid Response**: Log error details, display "Unable to process response. Please try again."

### Database Errors
- **Database Unavailable**: Display "Unable to access local storage. Please restart the app."
- **Write Failure**: Retry once, then display "Unable to save data. Please try again."
- **Read Failure**: Display "Unable to load data. Please restart the app."
- **Corruption Detected**: Attempt recovery, or display "Data corruption detected. App may need to be reinstalled."

### Input Validation Errors
- **Negative Numbers**: Display "Please enter a positive number"
- **Invalid Format**: Display "Please enter a valid number"
- **Missing Required Field**: Display "This field is required"
- **Out of Range**: Display "Value is too large. Please enter a reasonable number"

### JSON Parsing Errors
- **Invalid JSON Format**: Log error, use default formula values, notify user "Using default recipe formulas"
- **Missing Required Fields**: Log error, use default values for missing fields

## Testing Strategy

### Overview
The testing strategy employs a dual approach combining unit tests for specific examples and edge cases with property-based tests for universal correctness properties. This ensures both concrete behavior validation and comprehensive input coverage.

### Property-Based Testing

**Framework**: We will use [Kotest Property Testing](https://kotest.io/docs/proptest/property-based-testing.html) for Kotlin, which provides excellent integration with Android and Jetpack Compose.

**Configuration**:
- Minimum 100 iterations per property test
- Each test tagged with format: **Feature: prakriti-sahayak-app, Property {number}: {property_text}**
- Tests organized by component (Timeline, Calculator, Voice, Bedrock, Database)

**Property Test Coverage**:
- Property 1: Timeline persistence round trip
- Property 2: Input validation rejects negative values
- Property 3: Recipe calculation completeness
- Property 4: Recipe display units
- Property 5: Recipe formula JSON round trip
- Property 6: Voice input end-to-end
- Property 7: Bedrock query transmission
- Property 8: Bedrock model ID consistency
- Property 9: Offline timeline access
- Property 10: Offline calculator access
- Property 11: Connectivity restoration triggers sync
- Property 12: Touch target minimum size
- Property 13: Text minimum size
- Property 14: Bedrock API authentication
- Property 15: Bedrock response parsing
- Property 16: Bedrock interaction logging
- Property 17: Calculation history persistence
- Property 18: Calculation history ordering
- Property 19: App state restoration round trip
- Property 20: Language selection UI update
- Property 21: Language preference persistence round trip
- Property 22: Voice services language consistency
- Property 23: TTS output end-to-end

### Unit Testing

**Framework**: JUnit 5 with MockK for mocking and Turbine for Flow testing

**Unit Test Focus Areas**:
1. **Specific Examples**:
   - Year 1 displays "Soil Healing" label
   - Year 2 displays "Stabilization" label
   - Year 3 displays "Certified" label
   - Calculator UI has all required input fields
   - Voice input button exists on input screens
   - Speaker button exists on output screens
   - Hindi and Gujarati languages are supported
   - Navigation structure (bottom bar or drawer)

2. **Edge Cases**:
   - Speech_Recognizer unavailable or fails
   - TTS_Engine unavailable or fails
   - Bedrock service network failure
   - Bedrock API rate limit exceeded
   - App offline when attempting AI query
   - Empty or null inputs to calculator
   - Database write/read failures

3. **Integration Points**:
   - ViewModel to Repository interactions
   - Repository to DAO interactions
   - Repository to Bedrock service interactions
   - UI state updates from ViewModel
   - Navigation between screens

### Test Organization

```
app/src/test/kotlin/
├── timeline/
│   ├── TimelineViewModelTest.kt
│   ├── TimelineRepositoryTest.kt
│   └── TimelinePropertiesTest.kt (Property tests)
├── calculator/
│   ├── CalculatorViewModelTest.kt
│   ├── CalculatorRepositoryTest.kt
│   ├── RecipeFormulaProviderTest.kt
│   └── CalculatorPropertiesTest.kt (Property tests)
├── ai/
│   ├── AIQueryViewModelTest.kt
│   ├── BedrockRepositoryTest.kt
│   ├── BedrockServiceTest.kt
│   └── BedrockPropertiesTest.kt (Property tests)
├── voice/
│   ├── SpeechRecognitionServiceTest.kt
│   ├── TextToSpeechServiceTest.kt
│   └── VoicePropertiesTest.kt (Property tests)
├── database/
│   ├── TimelineDaoTest.kt
│   ├── CalculationDaoTest.kt
│   └── DatabasePropertiesTest.kt (Property tests)
└── ui/
    ├── TimelineDashboardScreenTest.kt
    ├── CalculatorScreenTest.kt
    ├── AIQueryScreenTest.kt
    └── UIPropertiesTest.kt (Property tests)
```

### Mocking Strategy

- **Room Database**: Use in-memory database for tests
- **AWS Bedrock**: Mock BedrockRuntimeClient with predefined responses
- **Speech APIs**: Mock SpeechRecognizer and TextToSpeech with test callbacks
- **Network State**: Mock connectivity manager for offline/online tests
- **Time**: Use fake clock for timestamp testing

### Test Data Generators (for Property Tests)

```kotlin
// Generator for valid conversion years
val yearGen = Arb.int(1..3)

// Generator for valid livestock counts
val livestockGen = Arb.int(0..1000)

// Generator for valid land sizes
val landSizeGen = Arb.double(0.1..1000.0)

// Generator for negative numbers (invalid inputs)
val negativeGen = Arb.int(-1000..-1)

// Generator for query strings
val queryGen = Arb.string(1..500)

// Generator for language codes
val languageGen = Arb.of("hi", "gu") // Hindi, Gujarati

// Generator for recipe formulas
val recipeFormulaGen = Arb.bind(
    Arb.double(1.0..50.0),
    Arb.double(1.0..50.0),
    Arb.double(0.1..10.0),
    Arb.double(0.1..10.0),
    Arb.double(1.0..20.0),
    Arb.double(50.0..500.0)
) { cowDung, cowUrine, jaggery, flour, soil, water ->
    RecipeFormulas(cowDung, cowUrine, jaggery, flour, soil, water)
}
```

### Continuous Integration

- Run all unit tests on every commit
- Run property tests (100 iterations) on every pull request
- Run extended property tests (1000 iterations) nightly
- Measure code coverage (target: 80% for business logic)
- Run UI tests on emulator for critical paths

### Manual Testing Checklist

Due to the nature of voice and AI features, some manual testing is required:
- Voice input accuracy in Hindi and Gujarati
- TTS pronunciation quality in Hindi and Gujarati
- UI readability in outdoor lighting conditions
- Touch target usability on different device sizes
- Bedrock response quality and relevance
- End-to-end user flows for each persona
- Performance on low-end Android devices
- Battery consumption during extended use
