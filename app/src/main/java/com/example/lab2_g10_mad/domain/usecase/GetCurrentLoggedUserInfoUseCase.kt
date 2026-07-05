package com.example.lab2_g10_mad.domain.usecase


import android.util.Log
import com.example.lab2_g10_mad.data.auth.AuthRepository
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.ui.viewmodel.CurrentLoggedUserInfo
import javax.inject.Inject

class GetCurrentLoggedUserInfoUseCase @Inject constructor(
    private val authRepository: AuthRepository,
    private val profileRepository: ProfileRepository
) {
    suspend operator fun invoke(): CurrentLoggedUserInfo {
        Log.d("GetCurrentLoggedUserInfoUseCase", "Invoking use case")
        val id = authRepository.currentUserId ?: return CurrentLoggedUserInfo()
        Log.d("GetCurrentLoggedUserInfoUseCase", "User ID: $id")
        val profile = profileRepository.getProfileById(id) ?: return CurrentLoggedUserInfo()
        Log.d("GetCurrentLoggedUserInfoUseCase", "Profile: $profile")
        return CurrentLoggedUserInfo(
            id = id,
            name = profile.name,
            surname = profile.surname,
            tag = profile.tag,
            imageURL = profile.imageURL
        )
    }
}