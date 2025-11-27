package br.lucashcl.turismo.ui.screens.timeline

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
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
import br.lucashcl.turismo.ui.composables.Error
import br.lucashcl.turismo.ui.composables.Loading
import br.lucashcl.turismo.ui.screens.plan.PlanScreen
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.koin.compose.koinInject

class TimelineScreen : Screen {
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val vm = koinInject<TimelineScreenViewModel>()
        val state by vm.uiState.collectAsState()
        val navigator = LocalNavigator.currentOrThrow

        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text("Linha do Tempo", fontWeight = FontWeight.SemiBold) },
                )
            },
            bottomBar = {
                NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
                    NavigationBarItem(
                        selected = false,
                        onClick = { navigator.replace(PlanScreen()) },
                        icon = { Icon(Icons.Default.LocationOn, null) },
                        label = { Text("Planejamento") }
                    )
                    NavigationBarItem(
                        selected = true,
                        onClick = { },
                        icon = { Icon(Icons.Default.AccessTime, null) },
                        label = { Text("Linha do Tempo") }
                    )
                }
            }
        ) { paddingValues ->
            state.timeline.DisplayResult(
                onIdle = { Loading() },
                onLoading = { Loading() },
                onSuccess = {
                    val timeline = state.timeline.getSuccessData()
                    LazyColumn(modifier = Modifier.padding(paddingValues)) {
                        items(timeline) {
                            TimelineItem(it, isLast = it == timeline.last())
                        }
                    }
                },
                onError = {
                    val errorMessage = state.timeline.getErrorMessage()
                    Error(errorMessage)
                }
            )
        }
    }
}