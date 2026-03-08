# Pest AI Authentication Fix

## Issue
The Pest & Disease AI feature was failing with error: "failed to parse response restJSON1 error"

## Root Cause
The HTTP interceptor in `NetworkModule` was using `modifyBeforeSigning()` which runs before AWS signature authentication. Since we're using Bearer token authentication and bypassing AWS signatures with empty credentials, the interceptor wasn't being applied at the correct stage of the request lifecycle.

## Solution

### 1. Fixed HTTP Interceptor Timing
**File:** `app/src/main/kotlin/com/prakriti/sahayak/di/NetworkModule.kt`

Changed from:
```kotlin
override suspend fun modifyBeforeSigning(...)
```

To:
```kotlin
override suspend fun modifyBeforeTransmit(...)
```

**Why this works:**
- `modifyBeforeSigning` runs before AWS signature authentication
- `modifyBeforeTransmit` runs after all SDK processing, right before sending the HTTP request
- Since we're bypassing AWS signatures, we need to inject the Bearer token at the final stage

### 2. Enhanced Error Messages
**File:** `app/src/main/kotlin/com/prakriti/sahayak/data/remote/bedrock/BedrockService.kt`

Added detailed error handling to help diagnose authentication issues:
```kotlin
val errorMessage = when {
    e.message?.contains("restJSON1", ignoreCase = true) == true -> 
        "Authentication error: Please check your Bearer token in local.properties"
    e.message?.contains("UnauthorizedException", ignoreCase = true) == true -> 
        "Unauthorized: Invalid or expired Bearer token"
    e.message?.contains("AccessDeniedException", ignoreCase = true) == true -> 
        "Access denied: Check your AWS permissions"
    else -> e.message ?: "Unknown error occurred"
}
```

## Testing

To verify the fix:

1. **Ensure Bearer token is configured:**
   Check `local.properties` has valid credentials:
   ```properties
   BEDROCK_BEARER_TOKEN=your_token_here
   AWS_REGION=us-east-1
   ```

2. **Rebuild the app:**
   ```bash
   ./gradlew clean build
   ```

3. **Test Pest AI feature:**
   - Navigate to Pest & Disease Manager
   - Either upload an image or describe an issue
   - Verify AI analysis completes successfully

## Additional Notes

- The fix applies to all Bedrock API calls (AI Query, Pest AI, etc.)
- If you still see authentication errors, verify your Bearer token is valid and not expired
- The error messages now provide clearer guidance on what to check

## Status
✅ Code changes applied
✅ Compilation successful
⏳ Awaiting runtime testing
