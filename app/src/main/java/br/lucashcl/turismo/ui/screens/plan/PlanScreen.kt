package br.lucashcl.turismo.ui.screens.plan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import br.lucashcl.turismo.ui.composables.Error
import br.lucashcl.turismo.ui.composables.Loading
import br.lucashcl.turismo.ui.composables.TextInput
import br.lucashcl.turismo.ui.screens.map.MapScreen
import br.lucashcl.turismo.ui.screens.timeline.TimelineScreen
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.koin.compose.koinInject

class PlanScreen : Screen {
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val vm = koinInject<PlanScreenViewmodel>()
        val state by vm.uiState.collectAsState()
        val search by vm.searchQuery.collectAsState()
        val navigator = LocalNavigator.currentOrThrow
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            "Viagem",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = MaterialTheme.typography.titleMedium.fontSize
                        )
                    }
                )
            },
            bottomBar = {
                NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
                    NavigationBarItem(
                        selected = true,
                        onClick = {},
                        icon = { Icon(Icons.Default.LocationOn, null) },
                        label = { Text("Planejamento") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = { navigator.replace(TimelineScreen()) },
                        icon = { Icon(Icons.Default.AccessTime, null) },
                        label = { Text("Linha do Tempo") }
                    )
                }
            }
        ) { paddingValues ->
            state.destinies.DisplayResult(
                onIdle = { Loading() },
                onLoading = { Loading() },
                onSuccess = {
                    val destinies = state.destinies.getSuccessData()
                    Column(
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier
                            .padding(paddingValues)
                            .padding(16.dp)
                    ) {
                        Text(
                            "Para onde voce quer ir?",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = MaterialTheme.typography.headlineSmall.fontSize
                        )
                        TextInput("Pequisar", search, vm::updateSearchQuery)
                        Text(
                            if (search.isBlank()) "Destinos populares" else "Resultados",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = MaterialTheme.typography.titleLarge.fontSize
                        )
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            items(destinies) {
                                DestinyItem(it, onClick = {
                                    navigator.push(MapScreen(it))
                                })
                            }
                        }
                    }
                },
                onError = {
                    val errorMessage = state.destinies.getErrorMessage()
                    Error(errorMessage)
                }
            )
        }
    }
}