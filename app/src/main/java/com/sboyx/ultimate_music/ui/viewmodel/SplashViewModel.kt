package com.sboyx.ultimate_music.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class SplashViewModel @Inject constructor() : ViewModel() {
    
    private val _uiState = MutableStateFlow<SplashState>(SplashState.Loading)
    val uiState: StateFlow<SplashState> = _uiState.asStateFlow()
    
    fun checkAuthStatus() {
        viewModelScope.launch {
            // For now, always navigate to auth
            _uiState.value = SplashState.NavigateToAuth
        }
    }
    
    sealed class SplashState {
        object Loading : SplashState()
        object NavigateToAuth : SplashState()
        object NavigateToMain : SplashState()
    }
}