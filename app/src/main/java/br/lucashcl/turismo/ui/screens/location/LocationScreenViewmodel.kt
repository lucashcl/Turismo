package br.lucashcl.turismo.ui.screens.location

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.lucashcl.turismo.core.data.EssentialLocation
import br.lucashcl.turismo.core.services.TimelineService
import kotlinx.coroutines.launch

class LocationScreenViewmodel(
    private val timelineService: TimelineService
) : ViewModel() {
    fun addToTimeline(location: EssentialLocation) {
        viewModelScope.launch {
            timelineService.addTimelineEntry(location)
        }
    }
}