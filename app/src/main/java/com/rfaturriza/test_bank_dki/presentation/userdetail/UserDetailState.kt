package com.rfaturriza.test_bank_dki.presentation.userdetail

import com.rfaturriza.test_bank_dki.domain.model.User

sealed class UserDetailState {
    data object Loading : UserDetailState()
    data class Success(val user: User) : UserDetailState()
    data class Error(val message: String) : UserDetailState()
}
