# Requirements Document

## Introduction

Prakriti-Sahayak is an AI-powered transition assistant Android application designed to help farmers in India transition from chemical to organic farming practices. The application provides guidance through a 3-year conversion cycle, calculates organic fertilizer recipes based on farm resources, and offers voice-first accessibility for farmers with varying literacy levels.

## Glossary

- **System**: The Prakriti-Sahayak Android application
- **Farmer**: The end user of the application who is transitioning to organic farming
- **Transition_Timeline**: A visual dashboard showing progress through the 3-year organic conversion cycle
- **Jeevamrut**: An organic fertilizer made from cow dung, cow urine, jaggery, pulse flour, and soil
- **Input_Calculator**: A tool that calculates organic fertilizer recipes based on livestock and land size
- **Conversion_Cycle**: The 3-year period required to transition from chemical to organic farming (Year 1: Soil Healing, Year 2: Stabilization, Year 3: Certified)
- **Voice_Interface**: The speech recognition and text-to-speech system for hands-free interaction
- **Bedrock_Service**: AWS Bedrock AI service using Claude 3 Haiku model for farming queries
- **Room_Database**: Local SQLite database for offline data persistence
- **Speech_Recognizer**: Android's native voice-to-text service
- **TTS_Engine**: Android's native text-to-speech service
- **GPS_Service**: Android's location service for fetching device coordinates
- **Onboarding_Flow**: The initial setup process where farmers provide their profile information
- **Home_Screen**: The main dashboard screen (Transition_Timeline) displayed after onboarding

## Requirements

### Requirement 1: Transition Timeline Dashboard

**User Story:** As a farmer, I want to see where I am in the 3-year organic conversion cycle, so that I can track my progress and understand what phase I'm currently in.

#### Acceptance Criteria

1. THE System SHALL display a visual dashboard showing the current year of the conversion cycle (Year 1, Year 2, or Year 3)
2. WHEN displaying Year 1, THE System SHALL label it as "Soil Healing"
3. WHEN displaying Year 2, THE System SHALL label it as "Stabilization"
4. WHEN displaying Year 3, THE System SHALL label it as "Certified"
5. THE System SHALL persist the farmer's current conversion year in the Room_Database
6. WHEN the farmer opens the dashboard, THE System SHALL load the conversion year from the Room_Database within 500ms

### Requirement 2: Input Calculator for Jeevamrut

**User Story:** As a farmer, I want to input my livestock count and land size, so that I can get the exact recipe for Jeevamrut fertilizer needed for my farm.

#### Acceptance Criteria

1. THE System SHALL provide input fields for cow count, buffalo count, and land size in acres
2. WHEN the farmer enters livestock count and land size, THE System SHALL validate that all values are non-negative numbers
3. WHEN valid inputs are provided, THE System SHALL calculate the Jeevamrut recipe quantities (cow dung, cow urine, jaggery, pulse flour, and soil)
4. THE System SHALL display the calculated recipe with quantities in kilograms and liters
5. THE System SHALL store the calculation formula in JSON format for offline access
6. WHEN inputs are invalid or missing, THE System SHALL display an error message and prevent calculation

### Requirement 3: Voice Input Capability

**User Story:** As a farmer with limited literacy, I want to speak my inputs instead of typing, so that I can use the app without reading or writing.

#### Acceptance Criteria

1. THE System SHALL provide a voice input button on all input screens
2. WHEN the voice input button is pressed, THE System SHALL activate the Speech_Recognizer
3. WHEN the Speech_Recognizer captures audio, THE System SHALL convert it to text
4. THE System SHALL support Hindi and Gujarati language recognition
5. WHEN speech-to-text conversion completes, THE System SHALL populate the corresponding input field with the recognized text
6. IF the Speech_Recognizer fails or is unavailable, THEN THE System SHALL display an error message and allow manual text input

### Requirement 4: Voice Output Capability

**User Story:** As a farmer with limited literacy, I want the app to read information aloud to me, so that I can understand the guidance without reading text.

#### Acceptance Criteria

1. THE System SHALL provide a speaker button on all output screens
2. WHEN the speaker button is pressed, THE System SHALL activate the TTS_Engine
3. THE System SHALL configure the TTS_Engine for Hindi and Gujarati locales
4. WHEN the TTS_Engine is activated, THE System SHALL read the displayed content aloud
5. THE System SHALL allow the farmer to pause or stop the audio playback
6. IF the TTS_Engine fails or is unavailable, THEN THE System SHALL display an error message and show text content only

### Requirement 5: AI-Powered Farming Queries

**User Story:** As a farmer, I want to ask questions about organic farming practices, so that I can get expert guidance during my transition.

#### Acceptance Criteria

1. THE System SHALL provide a query input interface for farming questions
2. WHEN a farmer submits a query, THE System SHALL send it to the Bedrock_Service using the Converse API
3. THE System SHALL use the model ID "anthropic.claude-3-haiku-20240307-v1:0" for all Bedrock requests
4. WHEN the Bedrock_Service returns a response, THE System SHALL display it to the farmer within 3 seconds
5. THE System SHALL support voice input for queries using the Speech_Recognizer
6. THE System SHALL support voice output for responses using the TTS_Engine
7. IF the Bedrock_Service request fails, THEN THE System SHALL display an error message indicating network issues

### Requirement 6: Offline Data Support

**User Story:** As a farmer in a rural area with unreliable internet, I want to access basic features offline, so that I can use the app even without connectivity.

#### Acceptance Criteria

1. THE System SHALL store the farmer's conversion year data in the Room_Database
2. THE System SHALL store Jeevamrut recipe formulas in local JSON files
3. WHEN the app is offline, THE System SHALL allow access to the Transition_Timeline dashboard
4. WHEN the app is offline, THE System SHALL allow access to the Input_Calculator
5. WHEN the app is offline and the farmer attempts to use AI queries, THE System SHALL display a message indicating internet is required
6. WHEN the app regains connectivity, THE System SHALL sync any pending data automatically

### Requirement 7: Material Design 3 UI

**User Story:** As a farmer, I want a modern and intuitive interface, so that I can easily navigate and use the app features.

#### Acceptance Criteria

1. THE System SHALL implement all UI components using Jetpack Compose with Material 3 design
2. THE System SHALL use large, touch-friendly buttons with minimum 48dp touch targets
3. THE System SHALL provide clear visual feedback for all user interactions
4. THE System SHALL use high-contrast colors for readability in outdoor lighting conditions
5. THE System SHALL display text in Hindi and Gujarati fonts with minimum 16sp size
6. THE System SHALL organize features in a bottom navigation bar or navigation drawer

### Requirement 8: AWS Bedrock Integration

**User Story:** As a system administrator, I want the app to use AWS Bedrock for AI capabilities, so that farmers receive accurate and reliable farming guidance.

#### Acceptance Criteria

1. THE System SHALL integrate the AWS SDK for Kotlin (aws.sdk.kotlin:bedrockruntime)
2. WHEN making Bedrock requests, THE System SHALL use the Converse API
3. THE System SHALL authenticate with AWS using appropriate credentials
4. THE System SHALL handle Bedrock API rate limits gracefully
5. WHEN Bedrock responses are received, THE System SHALL parse and display them in user-friendly format
6. THE System SHALL log all Bedrock interactions for debugging purposes

### Requirement 9: Data Persistence

**User Story:** As a farmer, I want my progress and inputs to be saved automatically, so that I don't lose my data when I close the app.

#### Acceptance Criteria

1. THE System SHALL use Room Database for local data persistence
2. WHEN the farmer updates their conversion year, THE System SHALL save it to the Room_Database immediately
3. WHEN the farmer calculates a Jeevamrut recipe, THE System SHALL save the inputs and results to the Room_Database
4. THE System SHALL maintain a history of past calculations in the Room_Database
5. WHEN the app is reopened, THE System SHALL restore the farmer's last known state from the Room_Database
6. THE System SHALL handle database migration gracefully when the schema changes

### Requirement 10: Localization Support

**User Story:** As a farmer who speaks Hindi or Gujarati, I want the app interface in my language, so that I can understand all features and instructions.

#### Acceptance Criteria

1. THE System SHALL support Hindi and Gujarati language interfaces
2. THE System SHALL allow the farmer to select their preferred language on first launch
3. WHEN a language is selected, THE System SHALL display all UI text in that language
4. THE System SHALL persist the language preference in the Room_Database
5. THE System SHALL allow the farmer to change the language from settings at any time
6. THE System SHALL use the selected language for both Speech_Recognizer and TTS_Engine

### Requirement 11: GPS Location Fetching for Onboarding

**User Story:** As a farmer, I want the app to automatically fetch my farm location using GPS, so that I don't have to manually type my location details.

#### Acceptance Criteria

1. THE System SHALL provide a button to fetch current location using GPS_Service during the Onboarding_Flow
2. WHEN the location fetch button is pressed, THE System SHALL request location permissions if not already granted
3. WHEN location permissions are granted, THE System SHALL retrieve the device's current GPS coordinates
4. WHEN GPS coordinates are retrieved, THE System SHALL reverse geocode them to obtain village, district, and state information
5. WHEN location data is obtained, THE System SHALL auto-populate the location fields in the Onboarding_Flow
6. THE System SHALL allow the farmer to manually edit auto-populated location fields
7. IF GPS_Service is unavailable or location fetch fails, THEN THE System SHALL display an error message and allow manual location entry
8. THE System SHALL complete location fetch within 10 seconds or timeout with an error message

### Requirement 12: Personalized Home Screen Greeting

**User Story:** As a farmer, I want to see my name in the home screen greeting, so that the app feels personalized and welcoming.

#### Acceptance Criteria

1. WHEN the farmer provides their name during Onboarding_Flow, THE System SHALL store it in the Room_Database
2. WHEN the Home_Screen is displayed, THE System SHALL retrieve the farmer's name from the Room_Database
3. WHEN the farmer's name is available, THE System SHALL display "Namaste [Name]" in the greeting section
4. WHEN the farmer's name is not available or empty, THE System SHALL display only "Namaste" without a name
5. THE System SHALL update the greeting immediately when the farmer's name is changed in settings
6. THE System SHALL handle names with special characters and multiple words correctly

### Requirement 13: Streamlined Onboarding Experience

**User Story:** As a farmer, I want a quick and easy onboarding process with minimal form filling, so that I can start using the app faster.

#### Acceptance Criteria

1. THE System SHALL hide the bottom navigation bar during the entire Onboarding_Flow
2. THE System SHALL allow farmers to skip optional fields during Onboarding_Flow
3. WHEN a farmer skips an optional field, THE System SHALL proceed to the next step without requiring input
4. THE System SHALL mark only essential fields as required (name and language)
5. THE System SHALL provide clear visual indicators for required vs optional fields
6. WHEN the Onboarding_Flow is complete, THE System SHALL show the bottom navigation bar on the Home_Screen

### Requirement 14: First-Time Onboarding

**User Story:** As a returning user, I want to skip the onboarding process after completing it once, so that I can access the app directly.

#### Acceptance Criteria

1. WHEN the app is launched for the first time, THE System SHALL display the Onboarding_Flow
2. WHEN the Onboarding_Flow is completed, THE System SHALL store an onboarding completion flag in the Room_Database
3. WHEN the app is launched on subsequent occasions, THE System SHALL check the onboarding completion flag
4. WHEN the onboarding completion flag is true, THE System SHALL navigate directly to the Home_Screen
5. WHEN the onboarding completion flag is false or missing, THE System SHALL display the Onboarding_Flow
6. THE System SHALL provide a way to reset onboarding status from settings for testing purposes
