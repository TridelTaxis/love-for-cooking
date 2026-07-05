package com.example.lab2_g10_mad.domain.usecase

import android.util.Log
import com.example.lab2_g10_mad.data.auth.AuthRepository
import com.example.lab2_g10_mad.data.db.entity.CookingRoleEntity
import com.example.lab2_g10_mad.data.db.entity.ProfileEntity
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import kotlin.String

class CheckAndCreateProfileUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) {
    suspend operator fun invoke(id: String): Boolean {
        if (id.isBlank()) return false

        val existing = profileRepository.getProfileById(id)

        Log.d("CheckAndCreateProfileUseCase", "profile founded: $existing")

        if (existing == null) {
            profileRepository.updateProfile(
                ProfileEntity(
                    id = id,
                    imageURL = "",
                    cookingRole = CookingRoleEntity(),
                    name = "",
                    surname = "",
                    tag = "",
                    description = "",
                    followersCount = 0,
                    recipesCount = 0,
                    preferredCuisineIds = emptyList(),
                    preferredIngredientIds = emptyList(),
                    preferredDietaryNeedIds = emptyList(),
                    postedRecipeIds = emptyList(),
                    doneRecipeIds = emptyList(),
                    savedRecipeIds = emptyList(),
                    isValid = false,
                )
            )
            Log.d("CheckAndCreateProfileUseCase", "Profile created for user with ID: $id")
            return true
        } else {
            if(!existing.isValid){
                Log.d("CheckAndCreateProfileUseCase", "profile founded is not valid!: $existing")
                return true
            }
            Log.d("CheckAndCreateProfileUseCase", "Profile already exists for user with ID: $id")
            return false
        }
    }
}