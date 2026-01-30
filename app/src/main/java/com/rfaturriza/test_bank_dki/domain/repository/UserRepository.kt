package com.rfaturriza.test_bank_dki.domain.repository

import com.rfaturriza.test_bank_dki.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUsers(): Flow<Result<List<User>>>
    fun getUserById(id: Int): Flow<Result<User>>
}
