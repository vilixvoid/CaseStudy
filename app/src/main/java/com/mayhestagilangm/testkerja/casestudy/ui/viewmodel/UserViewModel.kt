package com.mayhestagilangm.testkerja.casestudy.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mayhestagilangm.testkerja.casestudy.domain.model.User
import com.mayhestagilangm.testkerja.casestudy.domain.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UiState {
    object Idle: UiState()
    object Loading: UiState()
    data class Success(val users: List<User>): UiState()
    data class Error(val message: String): UiState()
}

data class UserListUiState(
    val uiState: UiState = UiState.Idle,
    val query: String = "",
    val sortMode: SortMode = SortMode.NONE,
)

enum class SortMode { NONE, ASC, DESC }

class UserViewModel(private val repo: UserRepository): ViewModel() {

    private val _state = MutableStateFlow(UserListUiState())
    val state: StateFlow<UserListUiState> = _state

    init {
        fetchUsers()
    }

    fun fetchUsers() {
        viewModelScope.launch {
            _state.value = _state.value.copy(uiState = UiState.Loading)
            val result = repo.getUsers()
            if (result.isSuccess) {
                _state.value = _state.value.copy(uiState = UiState.Success(result.getOrThrow()))
            } else {
                _state.value = _state.value.copy(uiState = UiState.Error(result.exceptionOrNull()?.message ?: "Unknown Error"))
            }
        }
    }

    fun onSearch(query: String) {
        _state.value = _state.value.copy(query = query)
    }

    fun onSort(mode: SortMode) {
        _state.value = _state.value.copy(sortMode = mode)
    }

    // helper: compute filtered & sorted list
    fun getFilteredUsers(): List<User> {
        val ui = _state.value
        val users = when (ui.uiState) {
            is UiState.Success -> (ui.uiState as UiState.Success).users
            else -> emptyList()
        }
        val filtered = if (ui.query.isBlank()) users else users.filter {
            "${it.firstName} ${it.lastName}".contains(ui.query, ignoreCase = true)
        }
        return when (ui.sortMode) {
            SortMode.ASC -> filtered.sortedBy { "${it.firstName} ${it.lastName}" }
            SortMode.DESC -> filtered.sortedByDescending { "${it.firstName} ${it.lastName}" }
            else -> filtered
        }
    }
}
