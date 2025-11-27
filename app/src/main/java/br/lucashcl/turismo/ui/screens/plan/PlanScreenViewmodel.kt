package br.lucashcl.turismo.ui.screens.plan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.lucashcl.turismo.core.data.Destiny
import br.lucashcl.turismo.core.services.DestinyService
import br.lucashcl.turismo.core.utils.RequestState
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

data class PlanScreenUiState(
    val destinies: RequestState<List<Destiny>> = RequestState.Idle
)

class PlanScreenViewmodel(private val destinyService: DestinyService) : ViewModel() {
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    private val _uiState = MutableStateFlow(PlanScreenUiState())

    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<PlanScreenUiState> = _searchQuery
        .onEach {
            _uiState.update { it.copy(destinies = RequestState.Loading) }
        }
        .debounce(250L)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            if (query.isBlank()) {
                val popularDestinies = fetchPopularDestinies()
                flow { emit(PlanScreenUiState(destinies = popularDestinies)) }
            } else {
                val results = searchDestinies(query)
                flow { emit(PlanScreenUiState(results)) }
            }
        }
        .catch { error ->
            emit(
                PlanScreenUiState(RequestState.Error(error.message ?: "Unknown error"))
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = PlanScreenUiState(destinies = RequestState.Loading)
        )

    fun updateSearchQuery(newQuery: String) {
        _searchQuery.value = newQuery
    }


    private suspend fun searchDestinies(query: String): RequestState<List<Destiny>> {
        return try {
            if (query.isBlank()) {
                fetchPopularDestinies()
            } else {
                val results = destinyService.searchDestinies(query)
                RequestState.Success(results)
            }
        } catch (e: Exception) {
            RequestState.Error(e.message ?: "Search failed")
        }
    }

    init {
        updateSearchQuery("")
    }

    suspend fun fetchPopularDestinies(): RequestState<List<Destiny>> {
        return try {
            val destinies = destinyService.getPopularDestinies()
            RequestState.Success(destinies)
        } catch (e: Exception) {
            RequestState.Error(e.message ?: "Failed to load popular destinies")
        }
    }
}