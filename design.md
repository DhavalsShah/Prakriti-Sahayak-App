# Design Document: Prakriti-Sahayak

## Overview

Prakriti-Sahayak is an Android application built with Kotlin and Jetpack Compose that assists farmers in transitioning from chemical to organic farming. The app provides a voice-first, offline-capable experience with AI-powered guidance through AWS Bedrock. The architecture follows Android best practices with MVVM pattern, Room database for persistence, and Material 3 design system.

The application consists of three main features:
1. A transition timeline dashboard tracking the 3-year conversion cycle
2. An input calculator for Jeevamrut organic fertilizer recipes
3. An AI-powered query system for farming guidance with voice interaction

## Architecture

### High-Level Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                     Presentation Layer                       │
│              (Jetpack Compose + ViewModels)                  │
├─────────────────────────────────────────────────────────────┤
│                      Domain Layer                            │
│                  (Use Cases + Entities)                      │
├─────────────────────────────────────────────────────────────┤
│                       Data Layer                             │
│         (Repositories + Room DB + JSON + AWS SDK)            │
├─────────────────────────────────────────────────────────────┤
│                    External Services                         │
│  Room DB │ JSON Files │ AWS Bedrock │ Android Speech APIs   │
└─────────────────────────────────────────────────────────────┘
```

### Architecture Pattern

The app follows Clean Architecture principles with MVVM (Model-View-ViewModel) pattern:

- **Presentation Layer**: Jetpack Compose UI components and ViewModels
- **Domain Layer**: Business logic, use cases, and domain entities
- **Data Layer**: Repositories, data sources (Room, JSON, AWS), and data models

### Key Architectural Decisions

1. **Offline-First Design**: All core features (timeline, calculator) work offline using Room DB and local JSON
2. **Voice-First Interface**: Android native Speech APIs (SpeechRecognizer, TextToSpeech) for fast implementation
3. **AWS Bedrock for AI**: Claude 3 Haiku model via Converse API for farming queries
4. **Material 3 Design**: Modern, accessible UI with large touch targets for outdoor use
5. **Kotlin Coroutines**: For asynchronous operations (DB, network, speech)

## Components and Interfaces

### 1. Presentation Layer Components

#### TimelineDashboardScreen (Composable)
- Displays the current conversion year with visual progress indicator
- Shows phase labels (Soil Healing, Stabilization, Certified)
- Provides navigation to other features
- Supports voice output for reading timeline status

**Interface:**
```kotlin
@Composable
fun TimelineDashboardScreen(
    viewModel: TimelineViewModel,
    onNavigateToCalculator: () -> Unit,
    onNavigateToAIQuery: () -> Unit
)
```

#### CalculatorScreen (Composable)
- Input fields for livestock count (cows, buffaloes) and land size
- Voice input buttons for each field
- Calculate button to generate Jeevamrut recipe
- Results display with voice output capability

**Interface:**
```kotlin
@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel,
    onNavigateBack: () -> Unit
)
```

#### AIQueryScreen (Composable)
- Text input field for farming questions
- Voice input button for speech-to-text
- Submit button to send query to Bedrock
- Response display area with voice output
- Loading indicator during API calls

**Interface:**
```kotlin
@Composable
fun AIQueryScreen(
    viewModel: AIQueryViewModel,
    onNavigateBack: () -> Unit
)
```

#### VoiceInputButton (Composable)
- Reusable component for voice input across screens
- Visual feedback during recording
- Error handling for speech recognition failures

**Interface:**
```kotlin
@Composable
fun VoiceInputButton(
    onTextRecognized: (String) -> Unit,
    language: String
)
```

#### VoiceOutputButton (Composable)
- Reusable component for text-to-speech output
- Play/pause controls
- Error handling for TTS failures

**Interface:**
```kotlin
@Composable
fun VoiceOutputButton(
    text: String,
    language: String
)
```

### 2. ViewModel Components

#### TimelineViewModel
- Manages timeline dashboard state
- Loads current conversion year from repository
- Handles year progression logic

**Interface:**
```kotlin
class TimelineViewModel(
    private val timelineRepository: TimelineRepository
) : ViewModel() {
    val timelineState: StateFlow<TimelineState>
    fun loadTimeline()
    fun updateConversionYear(year: Int)
}

data class TimelineState(
    val currentYear: Int,
    val phaseLabel: String,
    val isLoading: Boolean,
    val error: String?
)
```

#### CalculatorViewModel
- Manages calculator input state
- Validates inputs (non-negative numbers)
- Calculates Jeevamrut recipe using formula
- Saves calculation history

**Interface:**
```kotlin
class CalculatorViewModel(
    private val calculatorRepository: CalculatorRepository
) : ViewModel() {
    val calculatorState: StateFlow<CalculatorState>
    fun updateCowCount(count: Int)
    fun updateBuffaloCount(count: Int)
    fun updateLandSize(acres: Double)
    fun calculateRecipe()
    fun clearInputs()
}

data class CalculatorState(
    val cowCount: Int,
    val buffaloCount: Int,
    val landSize: Double,
    val recipe: JeevamrutRecipe?,
    val isCalculating: Boolean,
    val error: String?
)
```

#### AIQueryViewModel
- Manages AI query state
- Sends queries to Bedrock service
- Handles loading and error states
- Maintains query history

**Interface:**
```kotlin
class AIQueryViewModel(
    private val bedrockRepository: BedrockRepository
) : ViewModel() {
    val queryState: StateFlow<QueryState>
    fun submitQuery(query: String)
    fun clearResponse()
}

data class QueryState(
    val query: String,
    val response: String?,
    val isLoading: Boolean,
    val error: String?
)
```

### 3. Domain Layer Components

#### Use Cases

**GetTimelineUseCase**
```kotlin
class GetTimelineUseCase(
    private val repository: TimelineRepository
) {
    suspend operator fun invoke(): Result<Timeline>
}
```

**UpdateTimelineUseCase**
```kotlin
class UpdateTimelineUseCase(
    private val repository: TimelineRepository
) {
    suspend operator fun invoke(year: Int): Result<Unit>
}
```

**CalculateJeevamrutUseCase**
```kotlin
class CalculateJeevamrutUseCase(
    private val repository: CalculatorRepository
) {
    suspend operator fun invoke(
        cowCount: Int,
        buffaloCount: Int,
        landSizeAcres: Double
    ): Result<JeevamrutRecipe>
}
```

**QueryBedrockUseCase**
```kotlin
class QueryBedrockUseCase(
    private val repository: BedrockRepository
) {
    suspend operator fun invoke(query: String): Result<String>
}
```

#### Domain Entities

**Timeline**
```kotlin
data class Timeline(
    val currentYear: Int, // 1, 2, or 3
    val startDate: LocalDate,
    val phaseLabel: String
)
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

### 4. Data Layer Components

#### Repositories

**TimelineRepository**
```kotlin
interface TimelineRepository {
    suspend fun getTimeline(): Result<Timeline>
    suspend fun updateConversionYear(year: Int): Result<Unit>
    suspend fun getConversionStartDate(): Result<LocalDate>
}

class TimelineRepositoryImpl(
    private val timelineDao: TimelineDao
) : TimelineRepository {
    // Implementation using Room DB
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

class CalculatorRepositoryImpl(
    private val calculationDao: CalculationDao,
    private val recipeFormulaProvider: RecipeFormulaProvider
) : CalculatorRepository {
    // Implementation using Room DB and JSON formulas
}
```

**BedrockRepository**
```kotlin
interface BedrockRepository {
    suspend fun queryBedrock(query: String): Result<String>
}

class BedrockRepositoryImpl(
    private val bedrockClient: BedrockRuntimeClient
) : BedrockRepository {
    // Implementation using AWS SDK
}
```

#### Room Database

**AppDatabase**
```kotlin
@Database(
    entities = [
        TimelineEntity::class,
        CalculationEntity::class
    ],
    version = 1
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

#### Data Entities

**TimelineEntity**
```kotlin
@Entity(tableName = "timeline")
data class TimelineEntity(
    @PrimaryKey val id: Int = 1,
    val currentYear: Int,
    val startDate: Long, // Unix timestamp
    val lastUpdated: Long
)
```

**CalculationEntity**
```kotlin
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

### 5. Service Components

#### SpeechRecognitionService
- Wraps Android SpeechRecognizer API
- Handles language configuration (Hindi/Gujarati)
- Provides error handling and callbacks

**Interface:**
```kotlin
class SpeechRecognitionService(
    private val context: Context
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

#### TextToSpeechService
- Wraps Android TextToSpeech API
- Handles language configuration (Hindi/Gujarati)
- Provides playback controls

**Interface:**
```kotlin
class TextToSpeechService(
    private val context: Context
) {
    fun initialize(language: String, onReady: () -> Unit)
    fun speak(text: String)
    fun stop()
    fun shutdown()
    fun isAvailable(): Boolean
}
```

#### BedrockService
- Wraps AWS Bedrock Runtime Client
- Implements Converse API calls
- Handles authentication and error responses

**Interface:**
```kotlin
class BedrockService(
    private val client: BedrockRuntimeClient
) {
    suspend fun sendQuery(query: String): Result<String>
    
    companion object {
        const val MODEL_ID = "anthropic.claude-3-haiku-20240307-v1:0"
    }
}
```

#### RecipeFormulaProvider
- Loads Jeevamrut formulas from local JSON
- Provides calculation logic based on inputs

**Interface:**
```kotlin
class RecipeFormulaProvider(
    private val context: Context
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
    object Timeline : Screen("timeline")
    object Calculator : Screen("calculator")
    object AIQuery : Screen("ai_query")
    object Settings : Screen("settings")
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
