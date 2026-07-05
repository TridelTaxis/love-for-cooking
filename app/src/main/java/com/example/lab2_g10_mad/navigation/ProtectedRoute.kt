package com.example.lab2_g10_mad.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.lab2_g10_mad.data.auth.AuthState
import com.example.lab2_g10_mad.ui.components.authDialogs.AuthDialog
import com.example.lab2_g10_mad.ui.components.authDialogs.UnlockFeaturesCard
import com.example.lab2_g10_mad.ui.viewmodel.AuthUiEvent
import com.example.lab2_g10_mad.ui.viewmodel.AuthViewModel
import com.example.lab2_g10_mad.utils.helper.findActivity

@Composable
fun ProtectedRoute(
    authState: AuthState,
    showDialog: Boolean,
    uiEvent: AuthUiEvent,
    onDismissDialog: () -> Unit,
    onSignIn: () -> Unit,
    onRequestLogin: () -> Unit,
    content: @Composable () -> Unit
) {

    when (authState) {
        is AuthState.Authenticated -> content()
        else -> {
            val gradientBrush = Brush.horizontalGradient(
                colors = listOf(Color(0xFFF3AC96),Color(0xFFB65D49))
            )
            Column(
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .background(brush = gradientBrush)
            ) {
                Row(
                    modifier = Modifier.fillMaxHeight(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    UnlockFeaturesCard(
                        onClick = onRequestLogin,
                    )
                }

                if (showDialog) {
                    AuthDialog(
                        uiEvent = uiEvent,
                        onDismiss = onDismissDialog,//authVM::dismissAuthDialog,
                        onSignIn = onSignIn,//{ authVM.signIn(context.findActivity() ?: context) },
                        message = "You need to login to access this functionality"
                    )
                }
            }


        }
    }
}

