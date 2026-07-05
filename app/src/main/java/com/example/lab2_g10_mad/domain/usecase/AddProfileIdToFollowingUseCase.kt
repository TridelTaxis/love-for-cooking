package com.example.lab2_g10_mad.domain.usecase

import com.example.lab2_g10_mad.data.repository.ProfileRepository
import javax.inject.Inject

class AddProfileIdToFollowingUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) {
    suspend operator fun invoke(loggedUserId: String, profileId: String) {
        profileRepository.pushProfileIdToFollowingList(loggedUserId, profileId)
        profileRepository.changeFollowerCount(profileId, 1)
    }
}