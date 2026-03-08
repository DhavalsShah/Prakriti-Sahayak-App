package com.prakriti.sahayak.presentation.calculator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prakriti.sahayak.domain.entities.JeevamrutRecipe
import com.prakriti.sahayak.domain.usecases.calculator.CalculateJeevamrutUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CalculatorViewModel @Inject constructor(
    private val calculateJeevamrutUseCase: CalculateJeevamrutUseCase
) : ViewModel() {

    private val _calculatorState = MutableStateFlow<CalculatorState>(CalculatorState.Initial)
    val calculatorState: StateFlow<CalculatorState> = _calculatorState.asStateFlow()

    private val _cowCount = MutableStateFlow(0)
    val cowCount: StateFlow<Int> = _cowCount.asStateFlow()

    private val _buffaloCount = MutableStateFlow(0)
    val buffaloCount: StateFlow<Int> = _buffaloCount.asStateFlow()

    private val _landSizeAcres = MutableStateFlow(0.0)
    val landSizeAcres: StateFlow<Double> = _landSizeAcres.asStateFlow()

    fun updateCowCount(count: Int) {
        _cowCount.value = count
    }

    fun updateBuffaloCount(count: Int) {
        _buffaloCount.value = count
    }

    fun updateLandSize(acres: Double) {
        _landSizeAcres.value = acres
    }

    fun calculateRecipe() {
        viewModelScope.launch {
            _calculatorState.value = CalculatorState.Loading

            calculateJeevamrutUseCase(
                cowCount = _cowCount.value,
                buffaloCount = _buffaloCount.value,
                landSizeAcres = _landSizeAcres.value
            )
                .onSuccess { recipe ->
                    _calculatorState.value = CalculatorState.Success(recipe)
                }
                .onFailure { error ->
                    _calculatorState.value = CalculatorState.Error(error.message ?: "Calculation failed")
                }
        }
    }
}

sealed class CalculatorState {
    object Initial : CalculatorState()
    object Loading : CalculatorState()
    data class Success(val recipe: JeevamrutRecipe) : CalculatorState()
    data class Error(val message: String) : CalculatorState()
}
