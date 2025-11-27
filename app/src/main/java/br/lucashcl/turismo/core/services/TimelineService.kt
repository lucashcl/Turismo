package br.lucashcl.turismo.core.services

import br.lucashcl.turismo.core.data.EssentialLocation
import br.lucashcl.turismo.core.data.Timeline

class TimelineService {
    private var lastHour = 8
    private val _entries = mutableListOf<Timeline>()

    suspend fun addTimelineEntry(location: EssentialLocation) {
        _entries.add(
            Timeline(
                name = "Visitar ${location.name}",
                time = "${lastHour % 12}:00 ${if (lastHour < 12) "AM" else "PM"}",
                type = location.type
            )
        )
        lastHour++
    }

    suspend fun getTimelineEntries(): List<Timeline> {
        return _entries
    }
}