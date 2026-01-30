package com.rfaturriza.test_bank_dki.presentation.userdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rfaturriza.test_bank_dki.domain.usecase.GetUserByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserDetailViewModel @Inject constructor(
    private val getUserByIdUseCase: GetUserByIdUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val userId: Int = savedStateHandle.get<Int>("userId") ?: -1

    private val _state = MutableStateFlow<UserDetailState>(UserDetailState.Loading)
    val state: StateFlow<UserDetailState> = _state.asStateFlow()

    init {
        loadUser()
    }

    private fun loadUser() {
        if (userId == -1) {
            _state.value = UserDetailState.Error("Invalid user ID")
            return
        }
        
        viewModelScope.launch {
            _state.value = UserDetailState.Loading
            getUserByIdUseCase(userId).collect { result ->
                _state.value = result.fold(
                    onSuccess = { user -> UserDetailState.Success(user) },
                    onFailure = { error ->
                        UserDetailState.Error(error.message ?: "Unknown error occurred")
                    }
                )
            }
        }
    }

    fun retry() {
        loadUser()
    }
}
