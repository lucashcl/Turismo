package br.lucashcl.turismo.ui.screens.map

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.lucashcl.turismo.core.data.EssentialLocation
import br.lucashcl.turismo.core.data.LocationType
import br.lucashcl.turismo.core.services.LocationService
import br.lucashcl.turismo.core.utils.RequestState
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MapScreenUiState(
    val essentialLocations: RequestState<List<EssentialLocation>> = RequestState.Idle,
)

class MapScreenViewmodel(
    private val locationService: LocationService,
) : ViewModel() {
    private val _uiState = MutableStateFlow(MapScreenUiState())
    val uiState = _uiState.asStateFlow()

    fun loadEssentialLocations(location: LatLng, type: LocationType) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(essentialLocations = RequestState.Loading)
            try {
                val locations = locationService.searchLocation(location, type)
                _uiState.value = _uiState.value.copy(
                    essentialLocations = RequestState.Success(locations)
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    essentialLocations = RequestState.Error(e.message ?: "Unknown error")
                )
            }
        }
    }
}