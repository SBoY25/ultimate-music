package com.sboyx.ultimate_music.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sboyx.ultimate_music.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()
    
    fun updateEmail(email: String) {
        _uiState.value = _uiState.value.copy(
            email = email,
            emailError = null,
            errorMessage = null
        )
    }
    
    fun updatePassword(password: String) {
        _uiState.value = _uiState.value.copy(
            password = password,
            passwordError = null,
            errorMessage = null
        )
    }
    
    fun updateDisplayName(displayName: String) {
        _uiState.value = _uiState.value.copy(
            displayName = displayName,
            displayNameError = null,
            errorMessage = null
        )
    }
    
    fun updateConfirmPassword(confirmPassword: String) {
        _uiState.value = _uiState.value.copy(
            confirmPassword = confirmPassword,
            confirmPasswordError = null,
            errorMessage = null
        )
    }
    
    fun login() {
        val currentState = _uiState.value
        
        // Validation
        val emailError = if (currentState.email.isBlank()) "Email is required" else null
        val passwordError = if (currentState.password.isBlank()) "Password is required" else null
        
        if (emailError != null || passwordError != null) {
            _uiState.value = currentState.copy(
                emailError = emailError,
                passwordError = passwordError
            )
            return
        }
        
        _uiState.value = currentState.copy(isLoading = true, errorMessage = null)
        
        viewModelScope.launch {
            authRepository.signIn(currentState.email, currentState.password)
                .onSuccess {
                    _uiState.value = currentState.copy(
                        isLoading = false,
                        isLoggedIn = true
                    )
                }
                .onFailure { exception ->
                    _uiState.value = currentState.copy(
                        isLoading = false,
                        errorMessage = exception.message ?: "Login failed"
                    )
                }
        }
    }
    
    fun register() {
        val currentState = _uiState.value
        
        // Validation
        val displayNameError = if (currentState.displayName.isBlank()) "Display name is required" else null
        val emailError = if (currentState.email.isBlank()) "Email is required" else null
        val passwordError = if (currentState.password.isBlank()) "Password is required" 
            else if (currentState.password.length < 6) "Password must be at least 6 characters" else null
        val confirmPasswordError = if (currentState.confirmPassword != currentState.password) "Passwords do not match" else null
        
        if (displayNameError != null || emailError != null || passwordError != null || confirmPasswordError != null) {
            _uiState.value = currentState.copy(
                displayNameError = displayNameError,
                emailError = emailError,
                passwordError = passwordError,
                confirmPasswordError = confirmPasswordError
            )
            return
        }
        
        _uiState.value = currentState.copy(isLoading = true, errorMessage = null)
        
        viewModelScope.launch {
            authRepository.signUp(currentState.email, currentState.password, currentState.displayName)
                .onSuccess {
                    _uiState.value = currentState.copy(
                        isLoading = false,
                        isLoggedIn = true
                    )
                }
                .onFailure { exception ->
                    _uiState.value = currentState.copy(
                        isLoading = false,
                        errorMessage = exception.message ?: "Registration failed"
                    )
                }
        }
    }
    
    fun resetPassword() {
        val currentState = _uiState.value
        
        if (currentState.email.isBlank()) {
            _uiState.value = currentState.copy(
                emailError = "Email is required for password reset"
            )
            return
        }
        
        viewModelScope.launch {
            authRepository.resetPassword(currentState.email)
                .onSuccess {
                    _uiState.value = currentState.copy(
                        errorMessage = "Password reset email sent"
                    )
                }
                .onFailure { exception ->
                    _uiState.value = currentState.copy(
                        errorMessage = exception.message ?: "Failed to send reset email"
                    )
                }
        }
    }
    
    data class AuthUiState(
        val email: String = "",
        val password: String = "",
        val displayName: String = "",
        val confirmPassword: String = "",
        val isLoading: Boolean = false,
        val isLoggedIn: Boolean = false,
        val emailError: String? = null,
        val passwordError: String? = null,
        val displayNameError: String? = null,
        val confirmPasswordError: String? = null,
        val errorMessage: String? = null
    )
}
