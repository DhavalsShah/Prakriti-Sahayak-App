package com.prakriti.sahayak.presentation.onboarding

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prakriti.sahayak.data.remote.location.LocationService
import com.prakriti.sahayak.domain.entities.FarmerProfile
import com.prakriti.sahayak.domain.usecases.onboarding.SaveFarmerProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for onboarding flow
 * Handles GPS location fetching and farmer profile saving
 */
@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val locationService: LocationService,
    private val saveFarmerProfileUseCase: SaveFarmerProfileUseCase
) : ViewModel() {
    
    private val _locationState = MutableStateFlow<LocationState>(LocationState.Idle)
    val locationState: StateFlow<LocationState> = _locationState.asStateFlow()
    
    /**
     * Fetch current GPS location
     */
    fun fetchCurrentLocation() {
        viewModelScope.launch {
            _locationState.value = LocationState.Loading
            
            val result = locationService.getCurrentLocation()
            
            result.fold(
                onSuccess = { locationData ->
                    _locationState.value = LocationState.Success(locationData)
                },
                onFailure = { error ->
                    _locationState.value = LocationState.Error(
                        error.message ?: "Failed to fetch location"
                    )
                }
            )
        }
    }
    
    /**
     * Check if location permissions are granted
     */
    fun hasLocationPermission(): Boolean {
        return locationService.hasLocationPermission()
    }
    
    /**
     * Request location permissions
     */
    fun requestLocationPermission(activity: Activity) {
        locationService.requestLocationPermission(activity)
    }
    
    /**
     * Reset location state
     */
    fun resetLocationState() {
        _locationState.value = LocationState.Idle
    }
    
    /**
     * Save farmer profile after onboarding completion
     */
    fun saveFarmerProfile(profile: FarmerProfile, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            val result = saveFarmerProfileUseCase(profile)
            
            result.fold(
                onSuccess = { onSuccess() },
                onFailure = { error ->
                    onError(error.message ?: "Failed to save profile")
                }
            )
        }
    }
}

/**
 * State for location fetching
 */
sealed class LocationState {
    object Idle : LocationState()
    object Loading : LocationState()
    data class Success(val locationData: com.prakriti.sahayak.data.remote.location.LocationData) : LocationState()
    data class Error(val message: String) : LocationState()
}
