package com.example.lab2_g10_mad.ui.screens.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.R
import com.example.lab2_g10_mad.ui.theme.BackgroundPink
import com.example.lab2_g10_mad.ui.theme.JakartaPlusSans
import com.example.lab2_g10_mad.ui.theme.Lab2_g10_madTheme

private val ColorBrown = Color(0xFF3E211D)
private val ColorOrangeStart = Color(0xFFD94F2B)
private val ColorOrangeEnd = Color(0xFFB03A1A)
private val ColorFieldBg = Color(0xFFF9ECEA)
private val ColorHint = Color(0xFFBDA09A)
private val ColorIconTint = Color(0xFFC27060)
private val ColorSectionLabel = Color(0xFFB04030)
private val ColorDivider = Color(0xFFD94F2B)
private val ColorBackground = Color(0xFFFDF0ED)

private val GradientOrange = Brush.horizontalGradient(
    colors = listOf(ColorOrangeStart, ColorOrangeEnd)
)

@Composable
private fun LabeledTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    leadingIconRes: Int? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    trailingIcon: @Composable (() -> Unit)? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = label,
            color = ColorBrown,
            fontFamily = JakartaPlusSans,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp
        )
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(
                    text = placeholder,
                    color = ColorHint,
                    fontFamily = JakartaPlusSans,
                    fontSize = 14.sp
                )
            },
            leadingIcon = leadingIconRes?.let {
                {
                    Icon(
                        painter = painterResource(id = it),
                        contentDescription = null,
                        tint = ColorIconTint,
                        modifier = Modifier.size(20.dp)
                    )
                }
            },
            trailingIcon = trailingIcon,
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            visualTransformation = visualTransformation,
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = ColorFieldBg,
                focusedContainerColor = ColorFieldBg,
                unfocusedIndicatorColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                cursorColor = ColorOrangeStart
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun RegisterHeader(modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .clip(CircleShape)
                .padding(end = 4.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_cutlery),
                contentDescription = null,
                tint = ColorOrangeStart,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "Love 4 cooking",
                color = ColorBrown,
                fontFamily = JakartaPlusSans,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp
            )
        }

        Text(
            text = "Tell us your\ntaste",
            color = ColorBrown,
            fontFamily = JakartaPlusSans,
            fontWeight = FontWeight.Bold,
            fontSize = 42.sp,
            lineHeight = 48.sp
        )

        Text(
            text = "Customize your culinary feed. We'll curate recipes, creators, and ingredients tailored to your unique kitchen identity.",
            color = ColorBrown.copy(alpha = 0.75f),
            fontFamily = JakartaPlusSans,
            fontSize = 15.sp,
            lineHeight = 22.sp
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .width(28.dp)
                    .height(2.dp)
                    .background(ColorDivider)
            )
            Text(
                text = "ABOUT YOU",
                color = ColorSectionLabel,
                fontFamily = JakartaPlusSans,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                letterSpacing = 1.5.sp
            )
        }
    }
}

@Composable
private fun StartCookingButton(onStartCooking: () -> Unit = {}, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .clip(RoundedCornerShape(50.dp))
            .background(GradientOrange),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = onStartCooking,
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Start Cooking",
                    color = Color.White,
                    fontFamily = JakartaPlusSans,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 17.sp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    painter = painterResource(id = R.drawable.arrow_icon),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .size(16.dp)
                        .graphicsLayer(rotationZ = 180f)
                )
            }
        }
    }
}

@Composable
fun RegisterScreen(onStartCooking: () -> Unit = {}) {
    var name by remember { mutableStateOf("") }
    var surname by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundPink)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 36.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        RegisterHeader()

        LabeledTextField(
            label = "Name",
            value = name,
            onValueChange = { name = it },
            placeholder = "Your name here..."
        )

        LabeledTextField(
            label = "Surname",
            value = surname,
            onValueChange = { surname = it },
            placeholder = "Your surname here..."
        )

        LabeledTextField(
            label = "Email Address",
            value = email,
            onValueChange = { email = it },
            placeholder = "name@example.com",
            leadingIconRes = R.drawable.ic_email,
            keyboardType = KeyboardType.Email
        )

        LabeledTextField(
            label = "Username",
            value = username,
            onValueChange = { username = it },
            placeholder = "example",
            leadingIconRes = R.drawable.ic_at
        )

        LabeledTextField(
            label = "Password",
            value = password,
            onValueChange = { password = it },
            placeholder = "••••••••",
            leadingIconRes = R.drawable.ic_lock,
            keyboardType = KeyboardType.Password,
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        painter = painterResource(
                            id = if (passwordVisible) R.drawable.ic_eye_off else R.drawable.ic_eye
                        ),
                        contentDescription = if (passwordVisible) "Hide password" else "Show password",
                        tint = ColorIconTint,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        )

        Spacer(modifier = Modifier.height(4.dp))

        StartCookingButton(onStartCooking)

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun RegisterScreenPreview() {
    Lab2_g10_madTheme {
        RegisterScreen()
    }
}
