package com.example.lab2_g10_mad.data.auth

import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import com.example.lab2_g10_mad.R
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.tasks.await

// Define UI Auth States
sealed interface AuthState {
    object Registering : AuthState
    object Authenticated : AuthState
    object AuthAsGuest : AuthState
    object Unauthenticated : AuthState
}


// domain/AuthRepository.kt
interface AuthRepository {
    val currentUserId: String?
    val currentUserState: Flow<String?>
    val currentUserStateFlow: StateFlow<String?>
    val sessionState: StateFlow<AuthState>
    suspend fun signIn(context: Context): Result<Unit>
    suspend fun signInAnonymous(context: Context): Result<Unit>
    val isLoggedIn: Boolean
    suspend fun logOut()
}
//
//class FirebaseAuthRepository(
//    private val auth: FirebaseAuth,
//    private val credentialManager: CredentialManager
//) : AuthRepository {
//    private val _currentUser = MutableStateFlow(auth.currentUser?.uid)
//    override val currentUserStateFlow: StateFlow<String?> = _currentUser.asStateFlow()
//
//    private val _sessionState = MutableStateFlow<AuthState>(
//        auth.currentUser?.let { if (it.isAnonymous) AuthState.AuthAsGuest else AuthState.Authenticated }
//            ?: AuthState.Unauthenticated
//    )
//    override val sessionState: StateFlow<AuthState> = _sessionState.asStateFlow()
//
//    override val currentUserState: StateFlow<String?> = _currentUser.asStateFlow()
//
//    init {
//        auth.addAuthStateListener { firebaseAuth ->
//            _currentUser.value = firebaseAuth.currentUser?.uid
//            val user = firebaseAuth.currentUser
//            _sessionState.value = when {
//                user == null -> AuthState.Unauthenticated
//                user.isAnonymous -> AuthState.AuthAsGuest
//                else -> AuthState.Authenticated
//            }
//        }
//    }
//
//    override val currentUserId: String?
//        get() = currentUserState.value
//
//    override suspend fun signIn(context: Context): Result<Unit> {
//        return try {
//            val googleIdOption = GetGoogleIdOption.Builder()
//                .setFilterByAuthorizedAccounts(false)
//                .setServerClientId(context.getString(R.string.default_web_client_id))
//                .build()
//
//            val request = GetCredentialRequest.Builder()
//                .addCredentialOption(googleIdOption)
//                .build()
//
//            val result = credentialManager.getCredential(context, request)
//            val googleIdTokenCredential =
//                GoogleIdTokenCredential.createFrom(result.credential.data)
//            val firebaseCredential =
//                GoogleAuthProvider.getCredential(googleIdTokenCredential.idToken, null)
//
//            auth.signInWithCredential(firebaseCredential).await()
//            Result.success(Unit)
//        } catch (e: Exception) {
//            Result.failure(e)
//        }
//    }
//
//    override suspend fun signInAnonymous(context: Context): Result<Unit> {
//        return try {
//            auth.signInAnonymously().await()
//            Result.success(Unit)
//        } catch (e: Exception) {
//            Result.failure(e)
//        }
//    }
//
//    override val isLoggedIn: Boolean
//        get() = _currentUser.value != null
//
//    override suspend fun logOut() {
//        auth.signOut()
//    }
//}