package com.prakriti.sahayak.data.remote.location

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.location.Address
import android.location.Geocoder
import android.location.Location
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withTimeoutOrNull
import java.io.IOException
import java.util.Locale
import javax.inject.Inject
import kotlin.coroutines.resume

/**
 * Service for fetching device location using GPS and reverse geocoding
 * Handles location permissions and provides timeout for location fetch
 */
class LocationService @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val fusedLocationClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)
    
    private val geocoder: Geocoder = Geocoder(context, Locale.getDefault())
    
    companion object {
        const val LOCATION_TIMEOUT_MS = 10_000L // 10 seconds
        const val REQUEST_LOCATION_PERMISSION = 1001
    }
    
    /**
     * Get current device location with 10-second timeout
     * @return Result containing LocationData or error
     */
    suspend fun getCurrentLocation(): Result<LocationData> {
        // Check permissions first
        if (!hasLocationPermission()) {
            return Result.failure(SecurityException("Location permission not granted"))
        }
        
        return try {
            // Fetch location with timeout
            val location = withTimeoutOrNull(LOCATION_TIMEOUT_MS) {
                fetchLocation()
            }
            
            if (location == null) {
                Result.failure(Exception("Location fetch timed out after 10 seconds"))
            } else {
                // Reverse geocode to get address
                reverseGeocode(location.latitude, location.longitude)
            }
        } catch (e: SecurityException) {
            Result.failure(e)
        } catch (e: Exception) {
            Result.failure(Exception("Failed to fetch location: ${e.message}"))
        }
    }
    
    /**
     * Fetch location using FusedLocationProviderClient
     */
    private suspend fun fetchLocation(): Location? = suspendCancellableCoroutine { continuation ->
        if (!hasLocationPermission()) {
            continuation.resume(null)
            return@suspendCancellableCoroutine
        }
        
        val cancellationTokenSource = CancellationTokenSource()
        
        try {
            fusedLocationClient.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                cancellationTokenSource.token
            ).addOnSuccessListener { location ->
                continuation.resume(location)
            }.addOnFailureListener {
                continuation.resume(null)
            }
        } catch (e: SecurityException) {
            continuation.resume(null)
        }
        
        continuation.invokeOnCancellation {
            cancellationTokenSource.cancel()
        }
    }
    
    /**
     * Reverse geocode GPS coordinates to get address details
     * @param lat Latitude
     * @param lon Longitude
     * @return Result containing LocationData with address details
     */
    suspend fun reverseGeocode(lat: Double, lon: Double): Result<LocationData> {
        return try {
            val addresses: List<Address>? = geocoder.getFromLocation(lat, lon, 1)
            
            if (addresses.isNullOrEmpty()) {
                // Return coordinates without address details
                Result.success(
                    LocationData(
                        latitude = lat,
                        longitude = lon,
                        village = "",
                        district = "",
                        state = "",
                        accuracy = 0f
                    )
                )
            } else {
                val address = addresses[0]
                Result.success(
                    LocationData(
                        latitude = lat,
                        longitude = lon,
                        village = address.subLocality ?: address.locality ?: "",
                        district = address.subAdminArea ?: "",
                        state = address.adminArea ?: "",
                        accuracy = 0f
                    )
                )
            }
        } catch (e: IOException) {
            Result.failure(Exception("Geocoding failed: ${e.message}"))
        } catch (e: Exception) {
            Result.failure(Exception("Reverse geocoding error: ${e.message}"))
        }
    }
    
    /**
     * Check if location permissions are granted
     * @return true if both FINE and COARSE location permissions are granted
     */
    fun hasLocationPermission(): Boolean {
        val fineLocation = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        
        val coarseLocation = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        
        return fineLocation || coarseLocation
    }
    
    /**
     * Request location permissions from user
     * @param activity Activity context for permission request
     */
    fun requestLocationPermission(activity: Activity) {
        ActivityCompat.requestPermissions(
            activity,
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ),
            REQUEST_LOCATION_PERMISSION
        )
    }
}

/**
 * Data class representing location information
 */
data class LocationData(
    val latitude: Double,
    val longitude: Double,
    val village: String,
    val district: String,
    val state: String,
    val accuracy: Float
)
