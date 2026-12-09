package com.example.ucp2pam.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2pam.data.local.TokenManager
import com.example.ucp2pam.data.model.Hewan
import com.example.ucp2pam.data.model.HewanRequest
import com.example.ucp2pam.data.repository.ApiResult
import com.example.ucp2pam.data.repository.TernakRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HewanUiState(
    val isLoading: Boolean = false,
    val items: List<Hewan> = emptyList(),
    val query: String = "",
    val error: String? = null,
    val selected: Hewan? = null,
    val detailLoading: Boolean = false,
    val actionLoading: Boolean = false,
    val actionError: String? = null,
    val sessionExpired: Boolean = false
)

class HewanViewModel(app: Application) : AndroidViewModel(app) {

    private val tokenManager = TokenManager(app)
    private val repo = TernakRepository(tokenManager)

    private val _state = MutableStateFlow(HewanUiState())
    val state: StateFlow<HewanUiState> = _state.asStateFlow()

    private var searchJob: Job? = null

    private suspend fun handleUnauthorized() {
        tokenManager.clear()
        _state.update { HewanUiState(sessionExpired = true) }
    }

    fun consumeSessionExpired() = _state.update { it.copy(sessionExpired = false) }

    fun clearActionError() = _state.update { it.copy(actionError = null) }

    // READ (list) + SEARCH
    fun load() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            when (val r = repo.getHewan(_state.value.query.trim().ifBlank { null })) {
                is ApiResult.Success -> _state.update {
                    it.copy(isLoading = false, items = r.data.data ?: emptyList())
                }
                is ApiResult.Error -> {
                    if (r.unauthorized) handleUnauthorized()
                    else _state.update { it.copy(isLoading = false, error = r.message) }
                }
            }
        }
    }

    fun onQueryChange(q: String) {
        _state.update { it.copy(query = q) }
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(400)
            load()
        }
    }

    // READ (detail)
    fun loadDetail(id: Int) {
        viewModelScope.launch {
            _state.update { it.copy(detailLoading = true, actionError = null) }
            when (val r = repo.getHewanById(id)) {
                is ApiResult.Success -> _state.update {
                    it.copy(detailLoading = false, selected = r.data.data)
                }
                is ApiResult.Error -> {
                    if (r.unauthorized) handleUnauthorized()
                    else _state.update { it.copy(detailLoading = false, actionError = r.message) }
                }
            }
        }
    }

    // CREATE dan UPDATE (id == null berarti tambah baru)
    fun save(id: Int?, req: HewanRequest, onDone: () -> Unit) {
        viewModelScope.launch {
            _state.update { it.copy(actionLoading = true, actionError = null) }
            val r = if (id == null) repo.createHewan(req) else repo.updateHewan(id, req)
            when (r) {
                is ApiResult.Success -> {
                    _state.update { it.copy(actionLoading = false, selected = null) }
                    onDone()
                }
                is ApiResult.Error -> {
                    if (r.unauthorized) handleUnauthorized()
                    else _state.update { it.copy(actionLoading = false, actionError = r.message) }
                }
            }
        }
    }

    // DELETE
    fun delete(id: Int, onDone: () -> Unit) {
        viewModelScope.launch {
            _state.update { it.copy(actionLoading = true, actionError = null) }
            when (val r = repo.deleteHewan(id)) {
                is ApiResult.Success -> {
                    _state.update { it.copy(actionLoading = false, selected = null) }
                    onDone()
                }
                is ApiResult.Error -> {
                    if (r.unauthorized) handleUnauthorized()
                    else _state.update { it.copy(actionLoading = false, actionError = r.message) }
                }
            }
        }
    }

    fun logout(onDone: () -> Unit) {
        viewModelScope.launch {
            tokenManager.clear()
            _state.update { HewanUiState() }
            onDone()
        }
    }
}

