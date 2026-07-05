package com.example.lab2_g10_mad.ui.components.authDialogs

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.viewmodel.AuthUiEvent

//@Composable
//fun AuthDialog(
//    uiEvent: AuthUiEvent,
//    onDismiss: () -> Unit,
//    onSignIn: (Context) -> Unit,
//    message: String = "Login with Google to continue",
//    modifier: Modifier = Modifier
//) {
//    val context = LocalContext.current
//
//    AlertDialog(
//        onDismissRequest = onDismiss,
//        title = { Text("Sign in") },
//        text = {
//            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
//                Text(text = message)
//                if (uiEvent is AuthUiEvent.Error) {
//                    Text(
//                        text = uiEvent.message,
//                        color = MaterialTheme.colorScheme.error,
//                        fontSize = 13.sp
//                    )
//                }
//                if (uiEvent is AuthUiEvent.Loading) {
//                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
//                }
//            }
//        },
//        confirmButton = {
//            Button(
//                onClick = { onSignIn(context) },
//                enabled = uiEvent !is AuthUiEvent.Loading
//            ) {
//                Text("Login with Google")
//            }
//        },
//        dismissButton = {
//            TextButton(onClick = onDismiss) { Text("Cancel") }
//        }
//    )
//}