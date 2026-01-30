package com.rfaturriza.test_bank_dki.presentation.userlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rfaturriza.test_bank_dki.domain.usecase.GetUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserListViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UserListState>(UserListState.Loading)
    val state: StateFlow<UserListState> = _state.asStateFlow()

    init {
        loadUsers()
    }

    fun loadUsers() {
        viewModelScope.launch {
            _state.value = UserListState.Loading
            getUsersUseCase().collect { result ->
                _state.value = result.fold(
                    onSuccess = { users -> UserListState.Success(users) },
                    onFailure = { error -> 
                        UserListState.Error(error.message ?: "Unknown error occurred")
                    }
                )
            }
        }
    }

    fun retry() {
        loadUsers()
    }
}
