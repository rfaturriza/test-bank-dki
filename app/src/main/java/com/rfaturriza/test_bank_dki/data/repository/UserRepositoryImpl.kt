package com.rfaturriza.test_bank_dki.data.repository

import com.rfaturriza.test_bank_dki.data.remote.api.UserApi
import com.rfaturriza.test_bank_dki.data.remote.dto.toDomain
import com.rfaturriza.test_bank_dki.domain.model.User
import com.rfaturriza.test_bank_dki.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val api: UserApi
) : UserRepository {

    override fun getUsers(): Flow<Result<List<User>>> = flow {
        try {
            val users = api.getUsers().map { it.toDomain() }
            emit(Result.success(users))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    override fun getUserById(id: Int): Flow<Result<User>> = flow {
        try {
            val user = api.getUserById(id).toDomain()
            emit(Result.success(user))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
