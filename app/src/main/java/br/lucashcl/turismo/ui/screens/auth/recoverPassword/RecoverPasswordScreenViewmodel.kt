package br.lucashcl.turismo.ui.screens.auth.recoverPassword

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class RecoverPasswordScreenUIState(
    val email: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class RecoverPasswordScreenViewmodel : ViewModel() {
    private val _uiState = MutableStateFlow(RecoverPasswordScreenUIState())
    val uiState = _uiState.asStateFlow()

    fun updateEmail(newEmail: String) {
        _uiState.update { it.copy(email = newEmail) }
    }

    fun submitRecoverPassword(onSuccess: () -> Unit) {
        val email = _uiState.value.email

        // Placeholder logic for password recovery
        if (email.isBlank()) {
            _uiState.update {
                it.copy(
                    errorMessage = "Email is required"
                )
            }
            return
        }

        // Simulate successful password recovery
        onSuccess()
    }
}