package com.example.lab2_g10_mad.domain.usecase

import com.example.lab2_g10_mad.data.auth.AuthRepository
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.domain.util.OperationResult
import javax.inject.Inject

class RemoveRecipeFromShoppingListUseCase @Inject constructor(
    private val profileRepository: ProfileRepository,
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(recipeId: String): OperationResult<Boolean> {
        val currentUserId = authRepository.currentUserId
            ?: return OperationResult.Error("User not logged in")
        return profileRepository.removeShoppingListRecipe(currentUserId, recipeId)
    }
}
