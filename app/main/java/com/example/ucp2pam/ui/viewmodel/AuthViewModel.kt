package com.example.ucp2pam.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2pam.data.local.TokenManager
import com.example.ucp2pam.data.repository.ApiResult
import com.example.ucp2pam.data.repository.TernakRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoading: Boolean = false,
    val error: String? = null
)

class AuthViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = TernakRepository(TokenManager(app))

    private val _state = MutableStateFlow(AuthUiState())
    val state: StateFlow<AuthUiState> = _state.asStateFlow()

    fun clearError() = _state.update { it.copy(error = null) }

    fun login(email: String, password: String, onSuccess: () -> Unit) {
        if (email.isBlank() || password.isBlank()) {
            _state.update { it.copy(error = "Email dan password wajib diisi") }
            return
        }
        viewModelScope.launch {
            _state.update { AuthUiState(isLoading = true) }
            when (val r = repo.login(email.trim(), password)) {
                is ApiResult.Success -> {
                    _state.update { AuthUiState() }
                    onSuccess()
                }
                is ApiResult.Error -> _state.update { AuthUiState(error = r.message) }
            }
        }
    }

    fun register(username: String, email: String, password: String, onSuccess: () -> Unit) {
        when {
            username.isBlank() || email.isBlank() || password.isBlank() -> {
                _state.update { it.copy(error = "Semua kolom wajib diisi") }
                return
            }
            username.contains(" ") -> {
                _state.update { it.copy(error = "Username tidak boleh mengandung spasi") }
                return
            }
            password.length < 8 -> {
                _state.update { it.copy(error = "Password minimal 8 karakter") }
                return
            }
        }
        viewModelScope.launch {
            _state.update { AuthUiState(isLoading = true) }
            when (val r = repo.register(username.trim(), email.trim(), password)) {
                is ApiResult.Success -> {
                    _state.update { AuthUiState() }
                    onSuccess()
                }
                is ApiResult.Error -> _state.update { AuthUiState(error = r.message) }
            }
        }
    }
}

