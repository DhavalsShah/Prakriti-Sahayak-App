package com.prakriti.sahayak.presentation.timeline

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prakriti.sahayak.domain.entities.Timeline
import com.prakriti.sahayak.domain.usecases.timeline.GetTimelineUseCase
import com.prakriti.sahayak.domain.usecases.timeline.UpdateTimelineUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TimelineViewModel @Inject constructor(
    private val getTimelineUseCase: GetTimelineUseCase,
    private val updateTimelineUseCase: UpdateTimelineUseCase
) : ViewModel() {

    private val _timelineState = MutableStateFlow<TimelineState>(TimelineState.Loading)
    val timelineState: StateFlow<TimelineState> = _timelineState.asStateFlow()

    init {
        loadTimeline()
    }

    fun loadTimeline() {
        viewModelScope.launch {
            _timelineState.value = TimelineState.Loading
            getTimelineUseCase()
                .onSuccess { timeline ->
                    _timelineState.value = TimelineState.Success(timeline)
                }
                .onFailure { error ->
                    _timelineState.value = TimelineState.Error(error.message ?: "Unknown error")
                }
        }
    }

    fun updateConversionYear(year: Int) {
        viewModelScope.launch {
            _timelineState.value = TimelineState.Loading
            updateTimelineUseCase(year)
                .onSuccess {
                    // Reload timeline after successful update
                    loadTimeline()
                }
                .onFailure { error ->
                    _timelineState.value = TimelineState.Error(error.message ?: "Invalid year")
                }
        }
    }
}

sealed class TimelineState {
    object Loading : TimelineState()
    data class Success(val timeline: Timeline) : TimelineState()
    data class Error(val message: String) : TimelineState()
}
