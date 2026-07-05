package com.example.lab2_g10_mad.data.auth

import android.content.Context
import android.util.Log
import com.example.lab2_g10_mad.R
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.tasks.await

object SessionManager : AuthRepository {
    private val auth = FirebaseAuth.getInstance()

    private val logTag = "SessionManager"

    // --- State Management ---
    private val _currentUser = MutableStateFlow(auth.currentUser?.uid)
    override val currentUserStateFlow: StateFlow<String?> = _currentUser.asStateFlow()

    // Espone lo StateFlow come un normale Flow (riduce la duplicazione del callbackFlow)
    override val currentUserState: Flow<String?> = currentUserStateFlow

    private val _sessionState = MutableStateFlow(calculateAuthState(auth.currentUser))
    override val sessionState: StateFlow<AuthState> = _sessionState.asStateFlow()

    // --- Getters ---
    override val currentUserId: String get() = _currentUser.value ?: ""
    override val isLoggedIn: Boolean get() = _currentUser.value != null

    init {
        auth.addAuthStateListener { firebaseAuth ->
            val user = firebaseAuth.currentUser
            _currentUser.value = user?.uid
            _sessionState.value = calculateAuthState(user)
        }
    }

    private fun calculateAuthState(user: FirebaseUser?): AuthState {
        return when {
            user == null -> AuthState.Unauthenticated
            user.isAnonymous -> AuthState.AuthAsGuest
            else -> AuthState.Authenticated
        }
    }

    // --- Authentication Methods ---
    override suspend fun signIn(context: Context): Result<Unit> {
        return try {
            val googleIdOption = GetGoogleIdOption.Builder()
                .setFilterByAuthorizedAccounts(false)
                .setServerClientId(context.getString(R.string.default_web_client_id))
                .setAutoSelectEnabled(false) // it always shows the list of account so it gives the credential manager time to load, should fix the "No credentials available" error"
                .build()


            Log.d(logTag, googleIdOption.toString())

            val request = GetCredentialRequest.Builder()
                .addCredentialOption(googleIdOption)
                .build()

            kotlinx.coroutines.delay(500) // small delay to give credential manager time to load
            Log.d(logTag, request.toString())

            val result = CredentialManager.create(context).getCredential(context, request)

            Log.d(logTag, result.toString())

            val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(result.credential.data)


            Log.d(logTag, googleIdTokenCredential.toString())

            val firebaseCredential = GoogleAuthProvider.getCredential(googleIdTokenCredential.idToken, null)

            Log.d(logTag, firebaseCredential.toString())


            FirebaseAuth.getInstance().signInWithCredential(firebaseCredential).await()


            Result.success(Unit)
        } catch (e: Exception) {
            Log.e(logTag,e.message ?: "Generic error")
            Result.failure(e)
        }
    }

    override suspend fun signInAnonymous(context: Context): Result<Unit> {
        return try {
            val result = FirebaseAuth.getInstance().signInAnonymously().await()
            Log.d(logTag, "Anonymous sign in successful: result = $result")
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun logOut() {
        FirebaseAuth.getInstance().signOut()
    }

}