package com.example.lab2_g10_mad.domain.usecase

import com.example.lab2_g10_mad.domain.util.OperationResult
import javax.inject.Inject

class CanUserReviewRecipeUseCase @Inject constructor(
    private val isUserAuthenticatedUseCase: IsUserAuthenticatedUseCase,
    private val hasUserCompletedRecipeUseCase: HasUserCompletedRecipeUseCase
) {
    suspend operator fun invoke(recipeId: String): OperationResult<Boolean> {
        val userId = isUserAuthenticatedUseCase.currentUserIdOrNull()
            ?: return OperationResult.Error("User not authenticated")
        if (!hasUserCompletedRecipeUseCase(recipeId)) {
            return OperationResult.Error("User has not completed the recipe")
        }
        return OperationResult.Success(true)
    }
}