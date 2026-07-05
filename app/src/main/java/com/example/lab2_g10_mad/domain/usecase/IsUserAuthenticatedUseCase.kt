package com.example.lab2_g10_mad.domain.usecase

import com.example.lab2_g10_mad.data.auth.AuthState
import com.example.lab2_g10_mad.data.auth.SessionManager
import javax.inject.Inject

// TODO do we need this class? probably not
class IsUserAuthenticatedUseCase @Inject constructor() {
    operator fun invoke(): Boolean {
        return SessionManager.sessionState.value is AuthState.Authenticated
    }

    fun currentUserIdOrNull(): String? {
        return SessionManager.currentUserId
    }
}