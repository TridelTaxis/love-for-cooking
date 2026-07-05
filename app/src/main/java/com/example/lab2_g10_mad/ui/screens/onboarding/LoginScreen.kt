package com.example.lab2_g10_mad.ui.screens.onboarding

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.lab2_g10_mad.R
import com.example.lab2_g10_mad.ui.components.authDialogs.AuthDialog
import com.example.lab2_g10_mad.ui.theme.BackgroundPink
import com.example.lab2_g10_mad.ui.viewmodel.AuthUiEvent

// ─── Colors ───────────────────────────────────────────────────────────────────

private val ColorBrown       = Color(0xFF3B1A10)
private val ColorOrangeStart = Color(0xFFD94F2B)
private val ColorOrangeEnd   = Color(0xFFB03A1A)
private val ColorFieldBg     = Color(0xFFF9ECEA)
private val ColorHint        = Color(0xFFBDA09A)
private val ColorDivider     = Color(0xFFDDD0CE)
private val ColorGuestText   = Color(0xFFB04030)
private val ColorIconTint    = Color(0xFFC27060)

private val GradientOrange = Brush.horizontalGradient(
    colors = listOf(ColorOrangeStart, ColorOrangeEnd)
)

// ─── Hero section ─────────────────────────────────────────────────────────────

@Composable
private fun HeroSection(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxWidth()) {

        // Background food photo
        AsyncImage(
            model = R.drawable.bg_login,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
        )

        // Gradient overlay: transparent on top → full white at bottom
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
                .background(
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to Color.Transparent,
                            0.55f to Color.Transparent,
                            1.0f to BackgroundPink
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 24.dp, bottom = 24.dp)
        ) {
            // App badge
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Color(0xFFF5D5C8))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_cutlery), // fork & knife icon
                    contentDescription = null,
                    tint = ColorOrangeStart,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "Love 4 cooking",
                    color = ColorBrown,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Headline
            Text(
                text = "Find your\nnext\nfavorite dish",
                color = ColorBrown,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 40.sp,
                lineHeight = 46.sp
            )
        }
    }
}

// ─── Buttons ──────────────────────────────────────────────────────────────────

@Composable
private fun LoginButton(onLogin: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(50.dp))
            .background(if (enabled) GradientOrange else Brush.horizontalGradient(listOf(Color.Gray, Color.Gray))),
        contentAlignment = Alignment.Center
    ) {
        TextButton(
            onClick = onLogin,
            enabled = enabled,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = "Sign in with Google  →",
                color = Color.White,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )
        }
    }
}

@Composable
private fun OrDivider(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        HorizontalDivider(modifier = Modifier.weight(1f), color = ColorDivider)
        Text(
            text = "OR",
            color = ColorHint,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
        HorizontalDivider(modifier = Modifier.weight(1f), color = ColorDivider)
    }
}

@Composable
private fun ContinueAsGuestButton(onContinueAsAGuest: () -> Unit, modifier: Modifier = Modifier) {
    TextButton(
        onClick = onContinueAsAGuest,
        modifier = modifier
    ) {
        Text(
            text = "Continue as Guest",
            color = ColorGuestText,
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp
        )
    }
}

// ─── Screen ───────────────────────────────────────────────────────────────────

@Composable
fun LoginScreen(
    showDialog: Boolean,
    uiEvent: AuthUiEvent,
    onLoginClick: () -> Unit,
    onContinueAsGuestClick: () -> Unit,
    onSignIn: () -> Unit,
    onDismissDialog: () -> Unit
) {
    if (showDialog) {
        AuthDialog(
            uiEvent = uiEvent,
            onDismiss = onDismissDialog,
            onSignIn = onSignIn
        )
    }

    LoginScreenContent(
        uiEvent = uiEvent,
        onLogin = onLoginClick,
        onContinueAsAGuest = onContinueAsGuestClick
    )
}

@Composable
private fun LoginScreenContent(
    uiEvent: AuthUiEvent,
    onLogin: () -> Unit,
    onContinueAsAGuest: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundPink)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HeroSection()

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(4.dp))

            if (uiEvent is AuthUiEvent.Error) {
                Text(
                    text = uiEvent.message,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 14.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 17.dp)
                )
            }

            if (uiEvent is AuthUiEvent.Loading) {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(),
                    color = ColorOrangeStart
                )
            }

            LoginButton(
                onLogin = onLogin,
                enabled = uiEvent !is AuthUiEvent.Loading
            )

            OrDivider(modifier = Modifier.padding(vertical = 4.dp))

            ContinueAsGuestButton(
                onContinueAsAGuest = onContinueAsAGuest,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun LoginScreenPreview() {
    MaterialTheme {
        LoginScreen(
            showDialog = false,
            uiEvent = AuthUiEvent.Idle,
            onLoginClick = {},
            onContinueAsGuestClick = {},
            onSignIn = {},
            onDismissDialog = {}
        )
    }
}