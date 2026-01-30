package com.rfaturriza.test_bank_dki.presentation.userlist

import com.rfaturriza.test_bank_dki.domain.model.User

sealed class UserListState {
    data object Loading : UserListState()
    data class Success(val users: List<User>) : UserListState()
    data class Error(val message: String) : UserListState()
}
