# Implementation Plan: Prakriti-Sahayak

## Overview

This implementation plan breaks down the Prakriti-Sahayak Android app into sequential, logical tasks following Clean Architecture principles. The tasks are organized into five phases: Project Scaffolding, Domain Layer, Data Layer (Local), Data Layer (Remote), and Presentation Layer. Each task builds incrementally on previous work, ensuring a smooth development flow from core architecture to UI.

## Tasks

### Phase 1: Project Scaffolding

- [x] 1. Set up Android project structure and build configuration
  - Create new Android project with Kotlin and Jetpack Compose
  - Configure build.gradle.kts with Version Catalog for dependency management
  - Add dependencies: Jetpack Compose (Material 3), Room, Hilt, Coroutines, AWS SDK for Kotlin (bedrockruntime)
  - Set up Hilt application class and dependency injection
  - Create base package structure: `com.prakriti.sahayak` with `presentation/`, `domain/`, `data/` folders
  - _Requirements: 8.1, 8.2_

- [x] 2. Configure AWS SDK and Android permissions
  - Add AWS SDK for Kotlin (bedrockruntime) dependency
  - Configure AndroidManifest.xml with required permissions (INTERNET, RECORD_AUDIO)
  - Set up AWS credentials configuration (placeholder for now)
  - _Requirements: 8.3_

### Phase 2: Domain Layer

- [x] 3. Create domain entities
  - [x] 3.1 Create `domain/entities/Timeline.kt` with Timeline data class
    - Include currentYear, startDate, phaseLabel fields
    - Add getPhaseDescription() method
    - _Requirements: 1.1, 1.2_
  
  - [x] 3.2 Create `domain/entities/JeevamrutRecipe.kt` with JeevamrutRecipe data class
    - Include all ingredient fields (cowDungKg, cowUrineLiters, jaggeryKg, pulseFlourKg, soilKg, waterLiters)
    - _Requirements: 2.3, 2.4_
  
  - [x] 3.3 Create `domain/entities/CalculationInput.kt` with CalculationInput data class
    - Include cowCount, buffaloCount, landSizeAcres, timestamp fields
    - _Requirements: 2.1, 9.3_

- [x] 4. Create repository interfaces in domain layer
  - [x] 4.1 Create `domain/repositories/TimelineRepository.kt` interface
    - Define getTimeline(), updateConversionYear(), getConversionStartDate() methods
    - _Requirements: 1.5, 9.5_
  
  - [x] 4.2 Create `domain/repositories/CalculatorRepository.kt` interface
    - Define calculateRecipe(), saveCalculation(), getCalculationHistory() methods
    - _Requirements: 2.3, 9.3, 9.4_
  
  - [x] 4.3 Create `domain/repositories/BedrockRepository.kt` interface
    - Define queryBedrock() method
    - _Requirements: 5.2, 8.4_

- [x] 5. Implement use cases with business logic
  - [x] 5.1 Create `domain/usecases/timeline/GetTimelineUseCase.kt`
    - Implement invoke() method that calls repository
    - _Requirements: 1.1, 1.5_
  
  - [x] 5.2 Create `domain/usecases/timeline/UpdateTimelineUseCase.kt`
    - Implement invoke() with year validation (1-3)
    - Return error for invalid years
    - _Requirements: 1.3, 1.4_
  
  - [x] 5.3 Create `domain/usecases/calculator/CalculateJeevamrutUseCase.kt`
    - Implement invoke() with input validation (non-negative)
    - Delegate calculation to repository
    - _Requirements: 2.2, 2.3, 2.6_
  
  - [x] 5.4 Create `domain/usecases/ai/QueryBedrockUseCase.kt`
    - Implement invoke() with query validation (non-empty)
    - Delegate to repository
    - _Requirements: 5.1, 5.2_

- [ ]* 5.5 Write property tests for use case validation logic
  - **Property 2: Input Validation Rejects Negative Values**
  - **Validates: Requirements 2.2, 2.6**

### Phase 3: Data Layer (Local)

- [x] 6. Set up Room database and DAOs
  - [x] 6.1 Create `data/local/entities/TimelineEntity.kt`
    - Define Room entity with id, currentYear, startDate, lastUpdated fields
    - _Requirements: 1.5, 9.5_
  
  - [x] 6.2 Create `data/local/entities/CalculationEntity.kt`
    - Define Room entity with all calculation fields
    - _Requirements: 9.3_
  
  - [x] 6.3 Create `data/local/database/TimelineDao.kt`
    - Implement getTimeline(), insertTimeline(), updateTimeline() queries
    - _Requirements: 1.5_
  
  - [x] 6.4 Create `data/local/database/CalculationDao.kt`
    - Implement insertCalculation(), getAllCalculations(), getLatestCalculation() queries
    - _Requirements: 9.3, 9.4_
  
  - [x] 6.5 Create `data/local/database/AppDatabase.kt`
    - Configure Room database with both entities and DAOs
    - Set version to 1
    - _Requirements: 9.1, 9.2_

- [ ]* 6.6 Write property tests for Room database operations
  - **Property 1: Timeline Persistence Round Trip**
  - **Validates: Requirements 1.5**

- [x] 7. Create JSON formula provider for offline calculations
  - [x] 7.1 Create `assets/recipe_formulas.json` with Jeevamrut formula data
    - Include all formula coefficients (cowDungPerAnimalKg, cowUrinePerAnimalLiters, etc.)
    - _Requirements: 2.5, 6.4_
  
  - [x] 7.2 Create `data/local/json/RecipeFormulaProvider.kt`
    - Implement loadFormulas() to parse JSON from assets
    - Implement calculateRecipe() with formula logic
    - _Requirements: 2.3, 2.5_

- [ ]* 7.3 Write property tests for JSON formula provider
  - **Property 5: Recipe Formula JSON Round Trip**
  - **Validates: Requirements 2.5**
  - **Property 3: Recipe Calculation Completeness**
  - **Validates: Requirements 2.3**

- [x] 8. Create data mappers
  - [x] 8.1 Create `data/mappers/TimelineMapper.kt`
    - Implement toDomain() and toEntity() methods
    - Implement timestamp/LocalDate conversion helpers
    - _Requirements: 1.5_
  
  - [x] 8.2 Create `data/mappers/CalculationMapper.kt`
    - Implement toDomain() and toEntity() methods
    - _Requirements: 9.3_

### Phase 4: Data Layer (Remote)

- [x] 9. Implement AWS Bedrock integration
  - [x] 9.1 Create `data/remote/bedrock/models/ConverseRequest.kt`
    - Define data classes for Converse API request (Message, ContentBlock, InferenceConfig)
    - _Requirements: 5.3, 8.4_
  
  - [x] 9.2 Create `data/remote/bedrock/models/ConverseResponse.kt`
    - Define data classes for Converse API response (Output, Usage)
    - _Requirements: 8.5_
  
  - [x] 9.3 Create `data/remote/bedrock/BedrockService.kt`
    - Implement sendQuery() using BedrockRuntimeClient
    - Use model ID: "anthropic.claude-3-haiku-20240307-v1:0"
    - Handle authentication and error responses
    - _Requirements: 5.2, 5.3, 8.3, 8.4, 8.5_

- [ ]* 9.4 Write property tests for Bedrock service
  - **Property 7: Bedrock Query Transmission**
  - **Validates: Requirements 5.2**
  - **Property 8: Bedrock Model ID Consistency**
  - **Validates: Requirements 5.3**
  - **Property 15: Bedrock Response Parsing**
  - **Validates: Requirements 8.5**

- [x] 10. Implement Android speech services
  - [x] 10.1 Create `data/remote/speech/SpeechRecognitionService.kt`
    - Wrap Android SpeechRecognizer API
    - Implement startListening(), stopListening(), isAvailable()
    - Configure for Hindi/Gujarati language support
    - _Requirements: 3.1, 3.2, 10.6_
  
  - [x] 10.2 Create `data/remote/speech/TextToSpeechService.kt`
    - Wrap Android TextToSpeech API
    - Implement initialize(), speak(), stop(), shutdown(), isAvailable()
    - Configure for Hindi/Gujarati language support
    - _Requirements: 4.1, 4.2, 10.6_

- [ ]* 10.3 Write property tests for speech services
  - **Property 22: Voice Services Language Consistency**
  - **Validates: Requirements 10.6**

- [x] 11. Implement repository implementations
  - [x] 11.1 Create `data/repositories/TimelineRepositoryImpl.kt`
    - Implement TimelineRepository interface
    - Use TimelineDao for database operations
    - Use TimelineMapper for entity conversion
    - _Requirements: 1.5, 6.3_
  
  - [x] 11.2 Create `data/repositories/CalculatorRepositoryImpl.kt`
    - Implement CalculatorRepository interface
    - Use CalculationDao and RecipeFormulaProvider
    - Use CalculationMapper for entity conversion
    - _Requirements: 2.3, 6.4, 9.3, 9.4_
  
  - [x] 11.3 Create `data/repositories/BedrockRepositoryImpl.kt`
    - Implement BedrockRepository interface
    - Use BedrockService for API calls
    - _Requirements: 5.2, 8.4_

- [ ]* 11.4 Write property tests for repository implementations
  - **Property 9: Offline Timeline Access**
  - **Validates: Requirements 6.3**
  - **Property 10: Offline Calculator Access**
  - **Validates: Requirements 6.4**
  - **Property 17: Calculation History Persistence**
  - **Validates: Requirements 9.3**
  - **Property 18: Calculation History Ordering**
  - **Validates: Requirements 9.4**

- [ ] 12. Checkpoint - Ensure data layer tests pass
  - Ensure all tests pass, ask the user if questions arise.

### Phase 5: Presentation Layer

- [ ] 13. Implement ViewModels with StateFlows
  - [x] 13.1 Create `presentation/timeline/TimelineViewModel.kt`
    - Inject GetTimelineUseCase and UpdateTimelineUseCase
    - Expose timelineState as StateFlow
    - Implement loadTimeline() and updateConversionYear() methods
    - NO business logic - only call Use Cases
    - _Requirements: 1.1, 1.3_
  
  - [x] 13.2 Create `presentation/calculator/CalculatorViewModel.kt`
    - Inject CalculateJeevamrutUseCase
    - Expose calculatorState as StateFlow
    - Implement input update methods and calculateRecipe()
    - NO calculation logic - only call Use Case
    - _Requirements: 2.1, 2.2, 2.3_
  
  - [x] 13.3 Create `presentation/ai/AIQueryViewModel.kt`
    - Inject QueryBedrockUseCase
    - Expose queryState as StateFlow
    - Implement submitQuery() and clearResponse()
    - NO Bedrock logic - only call Use Case
    - _Requirements: 5.1, 5.2_

- [ ]* 13.4 Write unit tests for ViewModels
  - Test ViewModel state transitions
  - Test Use Case invocation
  - Use Turbine for Flow testing
  - _Requirements: 1.1, 2.1, 5.1_

- [x] 14. Create reusable voice UI components
  - [x] 14.1 Create `presentation/components/VoiceInputButton.kt`
    - Implement Composable with SpeechRecognitionService integration
    - Add visual feedback during recording
    - Handle errors gracefully
    - _Requirements: 3.2, 3.3, 3.5_
  
  - [x] 14.2 Create `presentation/components/VoiceOutputButton.kt`
    - Implement Composable with TextToSpeechService integration
    - Add play/pause controls
    - Handle TTS errors gracefully
    - _Requirements: 4.2, 4.3, 4.4_

- [ ]* 14.3 Write property tests for voice components
  - **Property 6: Voice Input End-to-End**
  - **Validates: Requirements 3.2, 3.3, 3.5**
  - **Property 23: TTS Output End-to-End**
  - **Validates: Requirements 4.2, 4.4**

- [ ] 15. Implement Timeline Dashboard screen
  - [x] 15.1 Create `presentation/timeline/TimelineDashboardScreen.kt`
    - Implement Composable observing TimelineViewModel
    - Display current year with visual progress indicator
    - Show phase labels (Soil Healing, Stabilization, Certified)
    - Add navigation buttons to Calculator and AI Query
    - Add voice output button for timeline status
    - Ensure touch targets are minimum 48dp
    - Ensure text size is minimum 16sp
    - _Requirements: 1.1, 1.2, 4.4, 7.1, 7.2, 7.5_

- [ ]* 15.2 Write UI tests for Timeline Dashboard
  - Test phase label display for each year
  - Test navigation functionality
  - _Requirements: 1.1, 1.2_

- [ ] 16. Implement Calculator screen
  - [x] 16.1 Create `presentation/calculator/CalculatorScreen.kt`
    - Implement Composable observing CalculatorViewModel
    - Add input fields for cow count, buffalo count, land size
    - Add VoiceInputButton for each input field
    - Add Calculate button
    - Display recipe results with all ingredients and units
    - Add VoiceOutputButton for recipe results
    - Ensure touch targets are minimum 48dp
    - Ensure text size is minimum 16sp
    - _Requirements: 2.1, 2.3, 2.4, 3.3, 4.4, 7.2, 7.5_

- [ ]* 16.2 Write property tests for Calculator screen
  - **Property 4: Recipe Display Units**
  - **Validates: Requirements 2.4**

- [ ]* 16.3 Write UI tests for Calculator screen
  - Test input field validation
  - Test recipe display
  - _Requirements: 2.1, 2.3_

- [ ] 17. Implement AI Query screen
  - [x] 17.1 Create `presentation/ai/AIQueryScreen.kt`
    - Implement Composable observing AIQueryViewModel
    - Add text input field for farming questions
    - Add VoiceInputButton for speech-to-text
    - Add Submit button
    - Display response area with loading indicator
    - Add VoiceOutputButton for AI response
    - Handle network errors gracefully
    - Ensure touch targets are minimum 48dp
    - Ensure text size is minimum 16sp
    - _Requirements: 5.1, 5.2, 3.3, 4.4, 7.2, 7.5_

- [ ]* 17.2 Write UI tests for AI Query screen
  - Test query submission
  - Test loading states
  - Test error handling
  - _Requirements: 5.1, 5.2_

- [ ] 18. Implement navigation and app structure
  - [x] 18.1 Create `presentation/navigation/NavGraph.kt`
    - Define Screen sealed class with routes
    - Implement NavHost with all three screens
    - Set Timeline as start destination
    - _Requirements: 7.1_
  
  - [x] 18.2 Create MainActivity with navigation setup
    - Set up Compose theme (Material 3)
    - Initialize NavController
    - Configure Hilt for ViewModels
    - _Requirements: 7.1, 7.3_

- [ ] 19. Implement language selection and persistence
  - [ ] 19.1 Create language preference storage
    - Add language field to Room database or SharedPreferences
    - Implement save/load language preference
    - _Requirements: 10.1, 10.4_
  
  - [ ] 19.2 Create Settings screen for language selection
    - Add UI for Hindi/Gujarati selection
    - Update voice services when language changes
    - _Requirements: 10.2, 10.3, 10.5_

- [ ]* 19.3 Write property tests for language features
  - **Property 20: Language Selection UI Update**
  - **Validates: Requirements 10.3**
  - **Property 21: Language Preference Persistence Round Trip**
  - **Validates: Requirements 10.4**

- [ ] 20. Implement Hilt dependency injection modules
  - [ ] 20.1 Create database module
    - Provide AppDatabase singleton
    - Provide DAOs
    - _Requirements: 9.1_
  
  - [ ] 20.2 Create repository module
    - Bind repository interfaces to implementations
    - _Requirements: 1.5, 2.3, 5.2_
  
  - [ ] 20.3 Create service module
    - Provide BedrockRuntimeClient
    - Provide SpeechRecognitionService
    - Provide TextToSpeechService
    - Provide RecipeFormulaProvider
    - _Requirements: 3.1, 4.1, 5.3, 8.3_

- [ ] 21. Implement onboarding enhancements
  - [x] 21.1 Add GPS location service
    - Create `data/remote/location/LocationService.kt`
    - Implement getCurrentLocation() with FusedLocationProviderClient
    - Implement reverseGeocode() using Android Geocoder
    - Handle location permissions (ACCESS_FINE_LOCATION, ACCESS_COARSE_LOCATION)
    - Implement 10-second timeout for location fetch
    - _Requirements: 11.1, 11.2, 11.3, 11.4, 11.8_
  
  - [x] 21.2 Update FarmerProfile entity for onboarding data
    - Add onboardingCompleted boolean field to FarmerProfileEntity
    - Add latitude and longitude fields for GPS coordinates
    - Create FarmerProfileDao with insert, update, and query methods
    - _Requirements: 12.1, 14.2_
  
  - [x] 21.3 Create onboarding repository and use cases
    - Create `domain/repositories/OnboardingRepository.kt` interface
    - Create `data/repositories/OnboardingRepositoryImpl.kt`
    - Create `domain/usecases/onboarding/SaveFarmerProfileUseCase.kt`
    - Create `domain/usecases/onboarding/GetFarmerProfileUseCase.kt`
    - Create `domain/usecases/onboarding/CheckOnboardingStatusUseCase.kt`
    - _Requirements: 12.1, 12.2, 14.2, 14.3_
  
  - [x] 21.4 Update LocationStep with GPS fetch button
    - Add "Fetch My Location" button to LocationStep
    - Integrate LocationService for GPS fetch
    - Show loading indicator during location fetch
    - Auto-populate village, district, state fields on success
    - Allow manual editing of auto-populated fields
    - Show error message on GPS failure with manual entry fallback
    - _Requirements: 11.1, 11.5, 11.6, 11.7_
  
  - [ ] 21.5 Update TimelineDashboardScreen with personalized greeting
    - Inject GetFarmerProfileUseCase into TimelineViewModel
    - Load farmer name from database on screen load
    - Display "Namaste [Name]" when name is available
    - Display only "Namaste" when name is empty or null
    - Handle name updates dynamically
    - _Requirements: 12.2, 12.3, 12.4, 12.5_
  
  - [ ] 21.6 Implement first-time onboarding check
    - Update MainActivity to check onboarding status on launch
    - Use CheckOnboardingStatusUseCase to query database
    - Navigate to Onboarding screen if flag is false/missing
    - Navigate to Timeline screen if flag is true
    - Update OnboardingScreen to set completion flag on finish
    - _Requirements: 14.1, 14.2, 14.3, 14.4, 14.5_
  
  - [ ] 21.7 Add onboarding reset option in settings
    - Add "Reset Onboarding" option in Settings screen
    - Clear onboarding completion flag when reset
    - Show confirmation dialog before reset
    - _Requirements: 14.6_

- [ ]* 21.8 Write property tests for onboarding features
  - **Property 24: GPS Location Fetch Timeout**
  - **Validates: Requirements 11.8**
  - **Property 25: Location Auto-Population**
  - **Validates: Requirements 11.5**
  - **Property 26: Manual Location Edit Preservation**
  - **Validates: Requirements 11.6**
  - **Property 27: Farmer Name Greeting Display**
  - **Validates: Requirements 12.3**
  - **Property 28: Empty Name Greeting Fallback**
  - **Validates: Requirements 12.4**
  - **Property 29: Farmer Name Persistence Round Trip**
  - **Validates: Requirements 12.1, 12.2**
  - **Property 30: Onboarding Completion Flag Persistence**
  - **Validates: Requirements 14.2**
  - **Property 31: First Launch Shows Onboarding**
  - **Validates: Requirements 14.1, 14.5**
  - **Property 32: Subsequent Launch Skips Onboarding**
  - **Validates: Requirements 14.4**

- [x] 22. Update AndroidManifest with location permissions
  - Add ACCESS_FINE_LOCATION permission
  - Add ACCESS_COARSE_LOCATION permission
  - _Requirements: 11.2_

- [ ] 23. Final checkpoint - Integration and end-to-end validation
  - Ensure all tests pass, ask the user if questions arise.

- [ ]* 24. Write remaining property tests for app state and accessibility
  - **Property 12: Touch Target Minimum Size**
  - **Validates: Requirements 7.2**
  - **Property 13: Text Minimum Size**
  - **Validates: Requirements 7.5**
  - **Property 19: App State Restoration Round Trip**
  - **Validates: Requirements 9.5**

## Notes

- Tasks marked with `*` are optional and can be skipped for faster MVP
- Each task references specific requirements for traceability
- Checkpoints ensure incremental validation at key milestones
- Property tests validate universal correctness properties across all inputs
- Unit tests validate specific examples, edge cases, and integration points
- The implementation strictly follows Clean Architecture: Presentation → Domain → Data
- ViewModels contain NO business logic - all logic is in Use Cases
- Repository interfaces are defined in Domain Layer, implemented in Data Layer
