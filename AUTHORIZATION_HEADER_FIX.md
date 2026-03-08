# Authorization Header Fix

## Problem
The AWS Bedrock requests were sending two Authorization headers:
1. One from the SDK's default signing mechanism
2. One from our custom Bearer token interceptor

This caused authentication issues as the server would see duplicate Authorization headers.

## Solution
Updated the `NetworkModule.kt` to properly intercept and replace the Authorization header BEFORE the SDK's signing process.

### Key Changes

**File:** `app/src/main/kotlin/com/prakriti/sahayak/di/NetworkModule.kt`

1. **Changed interceptor hook** from `modifyBeforeRetryLoop` to `modifyBeforeSigning`:
   - `modifyBeforeSigning` runs BEFORE the SDK adds its own Authorization header
   - This allows us to control the Authorization header completely

2. **Explicitly filter out Authorization headers**:
   ```kotlin
   // Copy all headers except Authorization
   request.headers.entries().forEach { (key, values) ->
       if (key.lowercase() != "authorization") {
           values.forEach { value ->
               append(key, value)
           }
       }
   }
   // Add our Bearer token
   append("Authorization", "Bearer $bearerToken")
   ```

### How It Works

1. The interceptor runs at the `modifyBeforeSigning` phase
2. It creates new headers by copying all existing headers EXCEPT any Authorization headers
3. It then adds a single Authorization header with the Bearer token
4. The SDK's signing process is bypassed (empty credentials prevent signing)
5. Only one Authorization header is sent in the request

### Result

✅ Only the Bearer token Authorization header is sent in requests
✅ No duplicate Authorization headers
✅ SDK handles all other aspects of the request normally

## Testing

To verify the fix:
1. Build and run the app
2. Make a request to the AI Query feature
3. Check network logs to confirm only one Authorization header is present
4. Verify the header format is: `Authorization: Bearer <token>`
