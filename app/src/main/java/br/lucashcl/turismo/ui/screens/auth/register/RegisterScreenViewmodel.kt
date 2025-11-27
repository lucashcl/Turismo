package br.lucashcl.turismo.ui.screens.auth.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.lucashcl.turismo.core.services.AuthenticationService
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RegisterScreenUiState(
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class RegisterScreenViewmodel(private val authenticationService: AuthenticationService) :
    ViewModel() {
    private val _uiState = MutableStateFlow(RegisterScreenUiState())
    val uiState = _uiState.asStateFlow()

    fun updateEmail(newEmail: String) {
        _uiState.update { it.copy(email = newEmail) }
    }

    fun updatePassword(newPassword: String) {
        _uiState.update { it.copy(password = newPassword) }
    }

    fun updateConfirmPassword(newConfirm: String) {
        _uiState.update { it.copy(confirmPassword = newConfirm) }
    }

    /**
     * Submit registration using current state values.
     * Replace placeholder logic with an actual registration call in AuthenticationService.
     */
    fun submitRegister(onSuccess: () -> Unit) {
        val email = _uiState.value.email
        val password = _uiState.value.password
        val confirm = _uiState.value.confirmPassword

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            try {
                // Small artificial delay to simulate network
                delay(2000)

                if (email.isBlank()) {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = "Email is required"
                        )
                    }
                    return@launch
                }
                if (password.isBlank()) {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = "Password is required"
                        )
                    }
                    return@launch
                }
                if (password != confirm) {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = "Passwords do not match"
                        )
                    }
                    return@launch
                }

                // AuthenticationService.register() has no args and returns Unit in current implementation.
                // Call it and consider registration successful unless an exception is thrown.
                authenticationService.register(email, password)

                _uiState.update { it.copy(isLoading = false, errorMessage = null) }
                onSuccess()
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, errorMessage = e.message) }
            }
        }
    }

    fun reset() {
        _uiState.value = RegisterScreenUiState()
    }
}
