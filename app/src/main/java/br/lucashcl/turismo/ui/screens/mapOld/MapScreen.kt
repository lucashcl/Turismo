//package br.lucashcl.turismo.ui.screens.mapOld
//
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.layout.width
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Close
//import androidx.compose.material3.CircularProgressIndicator
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.ExtendedFloatingActionButton
//import androidx.compose.material3.Icon
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.ModalBottomSheet
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.rememberModalBottomSheetState
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.collectAsState
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.style.TextOverflow
//import androidx.compose.ui.unit.dp
//import br.lucashcl.turismo.core.data.Destiny
//import br.lucashcl.turismo.core.data.EssentialLocation
//import br.lucashcl.turismo.core.utils.RequestState
//import br.lucashcl.turismo.core.utils.distance
//import br.lucashcl.turismo.ui.icons.Local_hospital
//import br.lucashcl.turismo.ui.icons.Location_on
//import br.lucashcl.turismo.ui.icons.Restaurant
//import br.lucashcl.turismo.ui.icons.Star
//import br.lucashcl.turismo.ui.icons.Store
//import cafe.adriel.voyager.core.screen.Screen
//import com.google.android.gms.maps.model.LatLng
//import com.google.maps.android.compose.CameraPositionState
//import com.google.maps.android.compose.GoogleMap
//import com.google.maps.android.compose.Marker
//import com.google.maps.android.compose.MarkerState
//import org.koin.compose.koinInject
//
//data class MapScreen(val destiny: Destiny) : Screen {
//    @OptIn(ExperimentalMaterial3Api::class)
//    @Composable
//    override fun Content() {
//        val vm = koinInject<MapScreenViewmodel>()
//        val state by vm.uiState.collectAsState()
//        val sheetState = rememberModalBottomSheetState()
//        var expandOptions by remember { mutableStateOf(false) }
//        var showLocations by remember { mutableStateOf(false) }
//        LaunchedEffect(Unit) {
//            vm.requestLocationPermission()
////        if (!state.locationPermissionGranted) {
////        }
//        }
//
//        /*
//        * TODO:
//        * - Mostrar localização atual na tela
//        * - Mostrar serviços essenciais no mapa
//        * - Mostrar a distancia de cada item
//        * */
//
//        Scaffold(
//            modifier = Modifier.fillMaxSize(),
//            floatingActionButton = {
//                // on click, show useful locations nearby
//                if (expandOptions) {
//                    Column(
//                        verticalArrangement = Arrangement.spacedBy(8.dp),
//                        horizontalAlignment = Alignment.End
//                    ) {
//                        ExtendedFloatingActionButton(
//                            onClick = {
//                                showLocations = true
//                                vm.loadEssentialLocations()
//                            },
//                            icon = {},
//                            text = { Text("Importantes") }
//                        )
//                        ExtendedFloatingActionButton(
//                            onClick = {},
//                            icon = {},
//                            text = { Text("Outra coisa ai") }
//                        )
//                        ExtendedFloatingActionButton(
//                            onClick = { expandOptions = false },
//                            icon = { Icon(Icons.Default.Close, "Fechar") },
//                            text = { Text("Fechar") }
//                        )
//                    }
//                } else {
//                    ExtendedFloatingActionButton(
//                        onClick = { expandOptions = true },
//                        icon = {},
//                        text = { Text("Mais opções") }
//                    )
//                }
//            }
//        ) { _ ->
//            if (showLocations) {
//                ModalBottomSheet(
//                    sheetState = sheetState,
//                    onDismissRequest = { showLocations = false }) {
//                    LazyColumn(
//                        modifier = Modifier.fillMaxSize(),
//                        horizontalAlignment = Alignment.CenterHorizontally
//
//                    ) {
//                        item {
//                            Box(Modifier.padding(16.dp), contentAlignment = Alignment.Center) {
//                                Text(
//                                    "Locais Essenciais Próximos",
//                                    style = MaterialTheme.typography.titleMedium,
//                                    fontWeight = FontWeight.SemiBold
//                                )
//                            }
//                        }
//                        when (state.essentialLocations) {
//                            is RequestState.Success -> {
//                                val locations = state.essentialLocations.getSuccessData()
//                                items(locations) {
//                                    EssentialLocationItem(
//                                        it,
//                                        state.cameraPosition.getDataOrNull()?.target ?: LatLng(
//                                            0.0,
//                                            0.0
//                                        )
//                                    )
//                                }
//                            }
//
//                            is RequestState.Error -> {
//                                val error = state.essentialLocations.getErrorMessage()
//                                item { Text(error) }
//                            }
//
//                            else -> item { CircularProgressIndicator() }
//                        }
//                    }
//                }
//            }
//            when (state.cameraPosition) {
//                is RequestState.Success -> {
//                    val cameraPosition =
//                        remember { CameraPositionState(state.cameraPosition.getSuccessData()) }
//                    GoogleMap(
//                        modifier = Modifier.fillMaxSize(),
//                        cameraPositionState = cameraPosition
//                    ) {
//                        Marker(
//                            state = MarkerState(position = cameraPosition.position.target),
//                            title = "Sua localização"
//
//                        )
//                        // Add your map content (markers, camera, etc.) here
//                    }
//                }
//
//                is RequestState.Error -> {
//                    val error = state.cameraPosition.getErrorMessage()
//                    Box(
//                        modifier = Modifier.fillMaxSize(),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        Text("Erro ao carregar o mapa: $error")
//                    }
//                }
//
//                else -> Box(
//                    modifier = Modifier.fillMaxSize(),
//                    contentAlignment = Alignment.Center
//                ) {
//                    CircularProgressIndicator()
//                }
//            }
//        }
//
//    }
//}