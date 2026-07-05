package com.example.lab2_g10_mad.navigation

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
// AuthDialog is now shown centrally in AppNavGraph
import com.example.lab2_g10_mad.ui.screens.onboarding.LoginScreen
import com.example.lab2_g10_mad.ui.screens.onboarding.RegisterScreen
import com.example.lab2_g10_mad.ui.viewmodel.AuthUiEvent
import com.example.lab2_g10_mad.ui.viewmodel.AuthViewModel
import com.example.lab2_g10_mad.utils.helper.findActivity
import dagger.hilt.android.qualifiers.ActivityContext

fun NavGraphBuilder.authGraph(
    navController: NavController,
    authVM: AuthViewModel) {
    navigation<AuthGraph> (startDestination = LoginScreen) {
        composable<LoginScreen> {
            val context = LocalContext.current
            val uiEvent by authVM.uiEvent.collectAsStateWithLifecycle()
            val showDialog by authVM.showAuthDialog.collectAsStateWithLifecycle()

            LaunchedEffect(uiEvent) {
                when (val event = uiEvent) {
                    is AuthUiEvent.Success -> {
                        if (event.isNewUser) {
                            navController.navigate(
                                route = EditProfileRoute(EditProfileContext.REGISTRATION)
                            )
                        } else {
                            navController.navigate(HomeScreen)
                        }
                        authVM.resetEvent()
                    }
                    else -> {}
                }
            }

            LoginScreen(
                showDialog = showDialog,
                uiEvent = uiEvent,
                onLoginClick = { authVM.requestLogin() },
                onContinueAsGuestClick = { authVM.signInAsGuest(context.findActivity() ?: context) },
                onSignIn = { authVM.signIn(context.findActivity() ?: context) },
                onDismissDialog = authVM::dismissAuthDialog
            )
        }

        composable<RegisterScreen> {
            RegisterScreen(
                onStartCooking = {
                    navController.navigate(HomeScreen)
                }
            )
        }
        
        // AuthenticationDialogRoute removed: dialog is centralized in AppNavGraph

    }
}