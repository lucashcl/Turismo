package br.lucashcl.turismo.ui.screens.map

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import br.lucashcl.turismo.core.data.Destiny
import br.lucashcl.turismo.core.data.LocationType
import br.lucashcl.turismo.ui.composables.Error
import br.lucashcl.turismo.ui.composables.EssentialLocationItem
import br.lucashcl.turismo.ui.composables.TextInput
import br.lucashcl.turismo.ui.screens.location.LocationScreen
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.google.android.gms.maps.model.CameraPosition
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.rememberCameraPositionState
import org.koin.compose.koinInject

data class MapScreen(val destiny: Destiny) : Screen {
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        // select place will show a pin
        // when clicking on the pin, go to details page
        val vm = koinInject<MapScreenViewmodel>()
        val state by vm.uiState.collectAsState()
        val navigator = LocalNavigator.currentOrThrow
        val cameraPositionState = rememberCameraPositionState {
            position = CameraPosition.fromLatLngZoom(destiny.location, 12f)
        }
        val locationType: MutableState<LocationType?> = remember { mutableStateOf(null) }

        LaunchedEffect(locationType.value) {
            if (locationType.value != null) {
                Log.d(
                    "MapScreen",
                    "Carregando locais essenciais para o tipo: ${locationType.value}"
                )
                vm.loadEssentialLocations(
                    destiny.location,
                    locationType.value!!
                )
            } else {
                Log.d("MapScreen", "locationType é nulo, não carregando locais essenciais")
            }
        }

        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            destiny.name,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = MaterialTheme.typography.titleMedium.fontSize
                        )
                    },
                    navigationIcon = {
                        IconButton({
                            val pop = navigator.pop()
                            Log.d("MapScreen", "Voltar pressionado, pop: $pop")
                        }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Voltar",
                                modifier = Modifier

                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            if (locationType.value != null) {
                ModalBottomSheet(onDismissRequest = { locationType.value = null }) {
                    state.essentialLocations.DisplayResult(
                        onIdle = {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Spacer(Modifier.height(16.dp))
                                CircularProgressIndicator()
                            }
                        },
                        onLoading = {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Spacer(Modifier.height(16.dp))
                                CircularProgressIndicator()
                            }
                        },
                        onError = {
                            val errorMessage = state.essentialLocations.getErrorMessage()
                            Error(errorMessage)
                        },
                        onSuccess = {
                            val locations = state.essentialLocations.getSuccessData()
                            LazyColumn {
                                items(locations) { location ->
                                    EssentialLocationItem(
                                        location,
                                        modifier = Modifier.clickable(
                                            onClick = { navigator.push(LocationScreen(location)) }
                                        )
                                    )
                                }
                            }
                        }
                    )
                }
            }
            Column(modifier = Modifier.padding(paddingValues)) {
                Text(
                    "Onde você deseja ficar?",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(16.dp)
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                ) {
                    OutlinedTextField(
                        value = "",
                        onValueChange = {},
                        label = { Text("Pesquisar em ${destiny.name}") },
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            disabledContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedBorderColor = Color.Transparent,
                            focusedBorderColor = Color.Transparent,
                            disabledBorderColor = Color.Transparent
                        ),
                        trailingIcon = {
                            IconButton(onClick = { /*TODO*/ }) {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Pesquisar"
                                )
                            }
                        },
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .fillMaxWidth()
                            .padding(16.dp)
                            .zIndex(999f)
                    )
                    GoogleMap(
                        cameraPositionState = cameraPositionState,
                    ) { }
                }
                Column(
                    modifier = Modifier
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TextInput("Quantos dias durará a viagem?", value = "", onValueChange = {})
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            onClick = { locationType.value = LocationType.Hotel },
                            label = { Text("Hotéis") },
                            selected = false
                        )
                        FilterChip(
                            onClick = { locationType.value = LocationType.Restaurant },
                            label = { Text("Restaurantes") },
                            selected = false
                        )
                        FilterChip(
                            onClick = { locationType.value = LocationType.Attraction },
                            label = { Text("Atrações") },
                            selected = false
                        )
                    }
                }
            }
        }
    }
}