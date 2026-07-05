package com.example.lab2_g10_mad.ui.screens.camera.component

import android.content.Context
import androidx.camera.view.LifecycleCameraController
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlashOff
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.lab2_g10_mad.ui.viewmodel.CameraUIState

@Composable
fun CameraSection(
    uiState: CameraUIState,
    cameraController: LifecycleCameraController,
    context: Context,
    onSwapCamera: () -> Unit,
    onToggleFlash: (LifecycleCameraController) -> Unit,
    takePhoto: (Context, LifecycleCameraController) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        CameraPreview(
            cameraController = cameraController,
            isSaving = uiState.isSaving,
            onSwapCamera = onSwapCamera,
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.8f)
                .clip(RoundedCornerShape(24.dp))
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.2f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            if (uiState.isSaving) {
                CircularProgressIndicator(color = Color.White)
            } else {
                IconButton(
                    onClick = { onToggleFlash(cameraController) },
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = if (uiState.isFlashEnable) Icons.Filled.FlashOn else Icons.Filled.FlashOff,
                        contentDescription = "Flash",
                        tint = if (uiState.isFlashEnable) Color(0xFFFFCC00) else Color.White
                    )
                }

                Button(
                    onClick = {
                        takePhoto(context, cameraController)
                    },
                    modifier = Modifier
                        .size(75.dp)
                        .border(
                            width = 4.dp,
                            color = Color.White,
                            shape = CircleShape
                        ),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.White),
                    contentPadding = PaddingValues(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(color = Color.White, shape = CircleShape)
                    )
                }

                IconButton(
                    onClick = { onSwapCamera() },
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(imageVector = Icons.Filled.Refresh, contentDescription = "Swap", tint = Color.White)
                }
            }
        }
    }
}