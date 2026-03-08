# AWS Bedrock Converse API Update

## Summary
Updated the Prakriti Sahayak app to use the AWS Bedrock Converse API instead of InvokeModel API, with AWS SDK for Kotlin version 1.3.77 and upgraded Kotlin to 2.1.0.

## Changes Made

### 1. Updated Kotlin Version
**File:** `settings.gradle.kts`
- Upgraded Kotlin from `1.9.21` to `2.1.0`
- Updated KSP plugin to `2.1.0-1.0.29`
- Added Compose Compiler plugin for Kotlin 2.0+ compatibility
```kotlin
version("kotlin", "2.1.0")
plugin("compose-compiler", "org.jetbrains.kotlin.plugin.compose").versionRef("kotlin")
plugin("ksp", "com.google.devtools.ksp").version("2.1.0-1.0.29")
```

### 2. Updated Dependencies
**File:** `settings.gradle.kts`
- AWS SDK version: `1.3.77` (compatible with Kotlin 2.1.0 and includes Converse API)
- Hilt version: `2.54` (compatible with Kotlin 2.1.0)
- Hilt Navigation Compose: `1.2.0`

### 3. Updated Build Configuration
**File:** `app/build.gradle.kts`
- Added Compose Compiler plugin
- Removed manual `composeOptions` block (now handled by plugin)
```kotlin
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.compose.compiler)  // New
    alias(libs.plugins.hilt)
    alias(libs.plugins.ksp)
}
```

### 4. Migrated to Converse API
**File:** `app/src/main/kotlin/com/prakriti/sahayak/data/remote/bedrock/BedrockService.kt`

**Before (InvokeModel API):**
- Used `client.invokeModel { }` with manual JSON payload construction
- Required manual JSON parsing of response
- Used raw byte arrays for request/response bodies

**After (Converse API):**
- Uses `client.converse { }` with type-safe Kotlin DSL
- Leverages SDK's built-in model classes:
  - `InferenceConfiguration` for inference parameters
  - `Message` for conversation messages
  - `ContentBlock.Text` for text content
  - `ConversationRole.User` for message roles
- Type-safe response handling with sealed classes
- No manual JSON serialization/deserialization needed

### Key Benefits of Converse API

1. **Type Safety**: Uses Kotlin data classes instead of raw JSON
2. **Cleaner Code**: DSL-based API is more readable and maintainable
3. **Better Error Handling**: Compile-time checks for required fields
4. **SDK Support**: Official AWS SDK models with proper documentation
5. **Future-Proof**: Converse API is the recommended approach for conversational AI

### API Comparison

#### InvokeModel (Old):
```kotlin
val requestBody = JSONObject().apply {
    put("inferenceConfig", JSONObject().apply {
        put("maxTokens", 1000)
        put("temperature", 0.7)
    })
    // ... more JSON construction
}
val response = client.invokeModel {
    modelId = MODEL_ID
    body = requestBody.toString().toByteArray()
}
```

#### Converse (New):
```kotlin
val response = client.converse {
    modelId = MODEL_ID
    inferenceConfig = InferenceConfiguration {
        maxTokens = 1000
        temperature = 0.7f
    }
    messages = listOf(
        Message {
            role = ConversationRole.User
            content = listOf(ContentBlock.Text(query))
        }
    )
}
```

## Testing

To verify the changes work correctly:

1. **Build the project:**
   ```bash
   ./gradlew clean build
   ```

2. **Run the app** and test the AI Query feature to ensure Bedrock integration works

3. **Verify the API calls** are using Converse API (check logs for any errors)

## Notes

- The model ID remains `amazon.nova-lite-v1:0`
- Inference configuration (maxTokens: 1000, temperature: 0.7) is unchanged
- The repository and use case layers remain unchanged - only the service layer was updated
- No changes to authentication mechanism (still uses bearer token from local.properties)

## Final Dependencies

The app now uses:
- `aws.sdk.kotlin:bedrockruntime:1.3.77`
- Kotlin: `2.1.0`
- Hilt: `2.54`
- KSP: `2.1.0-1.0.29`
- Compose Compiler Plugin (built-in with Kotlin 2.1.0)

This version includes full support for the Converse API with all necessary model classes and is compatible with Kotlin 2.1.0.

## Build Status

✅ Build successful - all tasks completed without errors
