package com.example.lab2_g10_mad.domain.usecase

import com.example.lab2_g10_mad.data.auth.AuthRepository
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import javax.inject.Inject


class HasUserCompletedRecipeUseCase @Inject constructor(
    private val profileRepository: ProfileRepository,
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(recipeId: String): Boolean {
        val currentUserId = authRepository.currentUserId ?: return false
        val profile = profileRepository.getProfileById(currentUserId) ?: return false
        return recipeId in profile.doneRecipeIds
    }
}