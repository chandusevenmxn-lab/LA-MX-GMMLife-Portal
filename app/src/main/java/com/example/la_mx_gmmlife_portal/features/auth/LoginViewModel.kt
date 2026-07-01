package com.example.la_mx_gmmlife_portal.features.auth

import androidx.lifecycle.ViewModel
import com.example.la_mx_gmmlife_portal.core.auth.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LoginViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onLoginClick(username: String, password: String) {
        _uiState.value = LoginUiState.Loading
        val success = AuthRepository.login(username, password)
        if (success) {
            _uiState.value = LoginUiState.Success
        } else {
            _uiState.value = LoginUiState.Error("Invalid credentials")
        }
    }
}

sealed class LoginUiState {
    object Idle : LoginUiState()
    object Loading : LoginUiState()
    object Success : LoginUiState()
    data class Error(val message: String) : LoginUiState()
}
