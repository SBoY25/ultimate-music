package com.sboyx.ultimate_music.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.sboyx.ultimate_music.data.model.User
import com.sboyx.ultimate_music.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val firebaseAuth: FirebaseAuth
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()
    
    init {
        loadUserData()
    }
    
    private fun loadUserData() {
        val currentUser = firebaseAuth.currentUser
        if (currentUser != null) {
            val user = User(
                uid = currentUser.uid,
                email = currentUser.email ?: "",
                displayName = currentUser.displayName,
                photoUrl = currentUser.photoUrl?.toString(),
                language = "en"
            )
            _uiState.value = _uiState.value.copy(user = user)
        }
    }
    
    fun updateLanguage(language: String) {
        val currentUser = _uiState.value.user
        if (currentUser != null) {
            val updatedUser = currentUser.copy(language = language)
            _uiState.value = _uiState.value.copy(user = updatedUser)
            
            viewModelScope.launch {
                authRepository.updateUserData(updatedUser)
            }
        }
    }
    
    fun rateApp() {
        // This would typically open the Play Store rating page
        // For now, we'll just show a message
        _uiState.value = _uiState.value.copy(
            message = "Thank you for rating our app!"
        )
    }
    
    fun logout() {
        _uiState.value = _uiState.value.copy(isLoading = true)
        
        viewModelScope.launch {
            authRepository.signOut()
                .onSuccess {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isLoggedOut = true
                    )
                }
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = exception.message ?: "Logout failed"
                    )
                }
        }
    }
    
    data class ProfileUiState(
        val user: User? = null,
        val isLoading: Boolean = false,
        val isLoggedOut: Boolean = false,
        val errorMessage: String? = null,
        val message: String? = null
    )
}
