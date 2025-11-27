//package br.lucashcl.turismo.ui.screens.mapOld
//
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import br.lucashcl.turismo.core.data.EssentialLocation
//import br.lucashcl.turismo.core.services.LocationService
//import br.lucashcl.turismo.core.services.PermissionManagerService
//import br.lucashcl.turismo.core.utils.RequestState
//import com.google.android.gms.maps.model.CameraPosition
//import kotlinx.coroutines.flow.MutableStateFlow
//import kotlinx.coroutines.flow.asStateFlow
//import kotlinx.coroutines.flow.update
//import kotlinx.coroutines.launch
//
//data class MapScreenUiState(
//    val essentialLocations: RequestState<List<EssentialLocation>> = RequestState.Idle,
//    val locationPermissionGranted: Boolean = false,
//    val cameraPosition: RequestState<CameraPosition> = RequestState.Idle
//)
//
//class MapScreenViewmodel(
//    private val locationService: LocationService,
//    private val permissionManagerService: PermissionManagerService
//) : ViewModel() {
//    private val _uiState = MutableStateFlow(
//        MapScreenUiState(
//            locationPermissionGranted = permissionManagerService.hasLocationPermission()
//        )
//    )
//    val uiState = _uiState.asStateFlow()
//
//    init {
//        loadCurrentLocation()
//    }
//
//    fun loadEssentialLocations() {
//        viewModelScope.launch {
//            _uiState.value = _uiState.value.copy(essentialLocations = RequestState.Loading)
//            try {
//                val currentLocation = locationService.getCurrentLocation()
//                val locations = locationService.searchEssentialLocations(currentLocation)
//                _uiState.value = _uiState.value.copy(
//                    essentialLocations = RequestState.Success(locations)
//                )
//            } catch (e: Exception) {
//                _uiState.value = _uiState.value.copy(
//                    essentialLocations = RequestState.Error(e.message ?: "Unknown error")
//                )
//            }
//        }
//    }
//
//    fun requestLocationPermission() {
//        permissionManagerService.requestLocationPermission()
//        _uiState.value = _uiState.value.copy(
//            locationPermissionGranted = permissionManagerService.hasLocationPermission()
//        )
//    }
//
//    fun loadCurrentLocation() {
//        viewModelScope.launch {
//            try {
//                val currentLocation = locationService.getCurrentLocation()
//                val cameraPosition = CameraPosition.fromLatLngZoom(currentLocation, 12f)
//                _uiState.update {
//                    it.copy(
//                        cameraPosition = RequestState.Success(cameraPosition)
//                    )
//                }
//            } catch (e: Exception) {
//                _uiState.update {
//                    it.copy(
//                        cameraPosition = RequestState.Error(e.message ?: "Unknown error")
//                    )
//                }
//            }
//        }
//    }
//}