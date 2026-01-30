package com.rfaturriza.test_bank_dki.domain.usecase

import com.rfaturriza.test_bank_dki.domain.model.User
import com.rfaturriza.test_bank_dki.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserByIdUseCase @Inject constructor(
    private val repository: UserRepository
) {
    operator fun invoke(id: Int): Flow<Result<User>> {
        return repository.getUserById(id)
    }
}
