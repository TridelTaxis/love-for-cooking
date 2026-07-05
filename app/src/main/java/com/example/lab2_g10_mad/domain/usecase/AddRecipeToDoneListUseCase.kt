package com.example.lab2_g10_mad.domain.usecase

import com.example.lab2_g10_mad.data.auth.AuthRepository
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.domain.util.OperationResult
import javax.inject.Inject

class AddRecipeToDoneListUseCase @Inject constructor(
    private val profileRepository: ProfileRepository,
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(recipeId: String) : OperationResult<Boolean> {
        val currentUserId = authRepository.currentUserId ?: return OperationResult.Error("User not logged in")
        return when (val result = profileRepository.addDoneRecipeId(currentUserId, recipeId)) {
            is OperationResult.Success -> OperationResult.Success(true)
            is OperationResult.Error -> OperationResult.Error(result.message)
        }
    }
}