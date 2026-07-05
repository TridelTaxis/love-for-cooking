package com.example.lab2_g10_mad.ui.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab2_g10_mad.data.auth.AuthRepository
import com.example.lab2_g10_mad.data.auth.AuthState
import com.example.lab2_g10_mad.domain.usecase.CheckAndCreateProfileUseCase
import com.example.lab2_g10_mad.domain.usecase.GetCurrentLoggedUserInfoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface AuthUiEvent {
    object Idle : AuthUiEvent
    data class Success(val isNewUser: Boolean) : AuthUiEvent
    data class Error(val message: String) : AuthUiEvent
    object Loading : AuthUiEvent
}

data class CurrentLoggedUserInfo(
    val id: String = "",
    val name: String = "",
    val surname: String = "",
    val tag: String = "",
    val imageURL: String = ""
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val checkAndCreateProfile: CheckAndCreateProfileUseCase,
    private val getCurrentLoggedUserInfoUseCase: GetCurrentLoggedUserInfoUseCase
) : ViewModel() {

    // State for authentication events (success, error, loading)
    private val _uiEvent = MutableStateFlow<AuthUiEvent>(AuthUiEvent.Idle)
    val uiEvent: StateFlow<AuthUiEvent> = _uiEvent.asStateFlow()

    // State for showing the authentication dialog
    private val _showAuthDialog = MutableStateFlow(false)
    val showAuthDialog: StateFlow<Boolean> = _showAuthDialog.asStateFlow()

    // State for showing the logout confirmation dialog
    private val _showLogoutDialog = MutableStateFlow(false)
    val showLogoutDialog: StateFlow<Boolean> = _showLogoutDialog.asStateFlow()

    // Expose the sessionState from the repository
    val sessionState: StateFlow<AuthState> = authRepository.sessionState
    val currentUserId = authRepository.currentUserId
    private val _currentLoggedUserInfo = MutableStateFlow(CurrentLoggedUserInfo())
    val currentLoggedUserInfo: StateFlow<CurrentLoggedUserInfo> = _currentLoggedUserInfo.asStateFlow()

    fun requestLogin() {
        _showAuthDialog.value = true
    }

    fun dismissAuthDialog() {
        _showAuthDialog.value = false
        _uiEvent.value = AuthUiEvent.Idle
    }

    fun requestLogout() {
        _showLogoutDialog.value = true
    }

    fun dismissLogoutDialog() {
        _showLogoutDialog.value = false
    }

    fun signIn(context: Context) {
        viewModelScope.launch {
            _uiEvent.value = AuthUiEvent.Loading
            val result = authRepository.signIn(context)
            if (result.isSuccess) {
                val id = authRepository.currentUserId
                val isNew = checkAndCreateProfile(id ?: "") //TODO fix this when the user is null
                
                _showAuthDialog.value = false
                _currentLoggedUserInfo.value = getCurrentLoggedUserInfoUseCase()
                _uiEvent.value = AuthUiEvent.Success(isNewUser = isNew)
                Log.d("AuthViewModel", "User logged in successfully with ID: $id, isNew: $isNew, currentLoggedUserInfo: ${_currentLoggedUserInfo.value}")
            } else {
                _uiEvent.value = AuthUiEvent.Error(
                    result.exceptionOrNull()?.message ?: "Access error"
                )
            }
        }
    }

    fun signInAsGuest(context: Context) {
        viewModelScope.launch {
            _uiEvent.value = AuthUiEvent.Loading
            val result = authRepository.signInAnonymous(context)
            if (result.isSuccess) {
                _showAuthDialog.value = false
                _uiEvent.value = AuthUiEvent.Success(isNewUser = false)
            } else {
                _uiEvent.value = AuthUiEvent.Error(
                    result.exceptionOrNull()?.message ?: "Guest error"
                )
            }
        }
    }

    fun logOut() {
        viewModelScope.launch {
            authRepository.logOut()
            _uiEvent.value = AuthUiEvent.Idle
        }
    }

    fun resetEvent() {
        _uiEvent.value = AuthUiEvent.Idle
    }

    // could be called when the user updates the profile
    fun updateCurrentLoggedUserInfo() {
        viewModelScope.launch {
            _currentLoggedUserInfo.value = getCurrentLoggedUserInfoUseCase()
        }
    }
}
