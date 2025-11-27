package br.lucashcl.turismo.ui.screens.timeline

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.lucashcl.turismo.core.data.Timeline
import br.lucashcl.turismo.core.services.TimelineService
import br.lucashcl.turismo.core.utils.RequestState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class TimelineScreenState(
    val timeline: RequestState<List<Timeline>> = RequestState.Idle
)

class TimelineScreenViewModel(
    private val timelineService: TimelineService
) : ViewModel() {
    private val _uiState = MutableStateFlow(TimelineScreenState())
    val uiState = _uiState.asStateFlow()

    init {
        fetchTimeline()
    }

    fun fetchTimeline() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(timeline = RequestState.Loading)
            try {
                val timelineData = timelineService.getTimelineEntries()
                _uiState.value = _uiState.value.copy(
                    timeline = RequestState.Success(timelineData)
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    timeline = RequestState.Error(e.message ?: "Unknown error")
                )
            }
        }
    }
}