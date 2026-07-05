package com.example.lab2_g10_mad.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab2_g10_mad.data.auth.SessionManager
import com.example.lab2_g10_mad.domain.usecase.AddProfileIdToFollowingUseCase
import com.example.lab2_g10_mad.domain.usecase.GetCurrentLoggedUserInfoUseCase
import com.example.lab2_g10_mad.domain.usecase.GetProfileUseCase
import com.example.lab2_g10_mad.domain.usecase.RemoveProfileIdToFollowingUseCase
import com.example.lab2_g10_mad.ui.model.ProfileUI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserProfileViewModel @Inject constructor(
    private val getProfileUseCase: GetProfileUseCase,
    private val getCurrentLoggedUserInfoUseCase: GetCurrentLoggedUserInfoUseCase,
    private val removeProfileIdToFollowingUseCase: RemoveProfileIdToFollowingUseCase,
    private val addProfileIdToFollowingUseCase: AddProfileIdToFollowingUseCase
) : ViewModel() {
    private val _currentProfileId = MutableStateFlow("")

    private val _isProfileFollowed = MutableStateFlow(false)
    val isProfileFollowed: StateFlow<Boolean> = _isProfileFollowed.asStateFlow()
    private val _followersCount = MutableStateFlow(0)
    val followersCount: StateFlow<Int> = _followersCount.asStateFlow()

    //This is not a flow
    @OptIn(ExperimentalCoroutinesApi::class)
    val profile: StateFlow<ProfileUI?> = _currentProfileId
        .flatMapLatest { id ->
            flow {
                if (id != "") {
                    val result = getProfileUseCase(id)
                    emit(result)
                } else {
                    emit(null)
                }
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )
    fun loadProfile(profileId: String?){
        if (!profileId.isNullOrBlank()) {
            _currentProfileId.value = profileId
            checkIfProfileIsFollowed()
            getFollowersCount()
        }
    }

    fun checkIfProfileIsFollowed() {
        viewModelScope.launch {
            val currentUserId = SessionManager.currentUserId
            if (currentUserId.isBlank() || _currentProfileId.value.isBlank()) return@launch
            
            val loggedUser = getProfileUseCase(currentUserId)
            _isProfileFollowed.value = loggedUser?.followingList?.contains(_currentProfileId.value) ?: false
        }
    }

    fun toggleFollow() {
        viewModelScope.launch {
            val loggedUserId = SessionManager.currentUserId
            val loggedUser = getProfileUseCase(loggedUserId)

            if(_isProfileFollowed.value) {
                removeProfileIdToFollowingUseCase(loggedUserId, _currentProfileId.value)
                _isProfileFollowed.value = false
                _followersCount.value -= 1
            } else {
                addProfileIdToFollowingUseCase(loggedUserId, _currentProfileId.value)
                _isProfileFollowed.value = true
                _followersCount.value += 1
            }
        }
    }

    fun getFollowersCount() {
        viewModelScope.launch {
            val profileId = _currentProfileId.value
            if (profileId.isBlank()) return@launch

            val profile = getProfileUseCase(profileId)
            _followersCount.value = profile?.followersNumber ?: 0
        }
    }
}

