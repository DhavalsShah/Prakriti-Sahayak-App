package com.prakriti.sahayak.presentation.farm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prakriti.sahayak.domain.entities.FarmerProfile
import com.prakriti.sahayak.domain.usecases.onboarding.GetFarmerProfileUseCase
import com.prakriti.sahayak.domain.usecases.onboarding.SaveFarmerProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for MyFarm screen
 * Manages farmer profile display and editing
 */
@HiltViewModel
class MyFarmViewModel @Inject constructor(
    private val getFarmerProfileUseCase: GetFarmerProfileUseCase,
    private val saveFarmerProfileUseCase: SaveFarmerProfileUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<MyFarmUiState>(MyFarmUiState.Loading)
    val uiState: StateFlow<MyFarmUiState> = _uiState.asStateFlow()
    
    private val _isEditing = MutableStateFlow(false)
    val isEditing: StateFlow<Boolean> = _isEditing.asStateFlow()
    
    init {
        loadFarmerProfile()
    }
    
    fun loadFarmerProfile() {
        viewModelScope.launch {
            _uiState.value = MyFarmUiState.Loading
            
            getFarmerProfileUseCase().fold(
                onSuccess = { profile ->
                    if (profile != null) {
                        _uiState.value = MyFarmUiState.Success(profile)
                    } else {
                        _uiState.value = MyFarmUiState.NoProfile
                    }
                },
                onFailure = { error ->
                    _uiState.value = MyFarmUiState.Error(
                        error.message ?: "Failed to load profile"
                    )
                }
            )
        }
    }
    
    fun startEditing() {
        _isEditing.value = true
    }
    
    fun cancelEditing() {
        _isEditing.value = false
        loadFarmerProfile() // Reload to discard changes
    }
    
    fun saveProfile(profile: FarmerProfile) {
        viewModelScope.launch {
            _uiState.value = MyFarmUiState.Saving
            
            saveFarmerProfileUseCase(profile).fold(
                onSuccess = {
                    _isEditing.value = false
                    _uiState.value = MyFarmUiState.Success(profile)
                },
                onFailure = { error ->
                    _uiState.value = MyFarmUiState.Error(
                        error.message ?: "Failed to save profile"
                    )
                }
            )
        }
    }
}

sealed class MyFarmUiState {
    object Loading : MyFarmUiState()
    object Saving : MyFarmUiState()
    object NoProfile : MyFarmUiState()
    data class Success(val profile: FarmerProfile) : MyFarmUiState()
    data class Error(val message: String) : MyFarmUiState()
}
