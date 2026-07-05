package com.example.lab2_g10_mad.ui.screens.camera

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import androidx.camera.view.LifecycleCameraController
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.lab2_g10_mad.ui.screens.camera.component.CameraSection
import com.example.lab2_g10_mad.ui.screens.camera.component.rememberCameraController
import com.example.lab2_g10_mad.ui.viewmodel.CameraUIState
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState

@SuppressLint("ClickableViewAccessibility")
@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun CameraScreen(
    uiState: CameraUIState,
    onPermissionResult: (Boolean) -> Unit = {},
    takePhoto: (Context, LifecycleCameraController) -> Unit = { _, _ -> },
    onSwapCamera: () -> Unit = {},
    onToggleFlash: (LifecycleCameraController) -> Unit = {},
    onNavigateToResult: () -> Unit = {}
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val permissionState = rememberPermissionState(Manifest.permission.CAMERA)

    LaunchedEffect(permissionState.status.isGranted) {
        onPermissionResult(permissionState.status.isGranted)
    }
    LaunchedEffect(Unit) {
        if (!permissionState.status.isGranted) {
            permissionState.launchPermissionRequest()
        }
    }

    LaunchedEffect(uiState.capturedImageURI) {
        if (uiState.capturedImageURI.isNotEmpty()) {
            onNavigateToResult()
        }
    }

    val cameraController = rememberCameraController(
        context = context,
        lifecycleOwner = lifecycleOwner,
        uiState = uiState,
    )

    LaunchedEffect(uiState.currentCameraSelected) {
        cameraController.cameraSelector = uiState.currentCameraSelected
    }

    LaunchedEffect(uiState.isFlashEnable) {
        cameraController.imageCaptureFlashMode = if (uiState.isFlashEnable) {
            androidx.camera.core.ImageCapture.FLASH_MODE_ON
        } else {
            androidx.camera.core.ImageCapture.FLASH_MODE_OFF
        }
    }


    if (permissionState.status.isGranted || uiState.hasPermission) {
        AnimatedVisibility(
            visible = true,
            enter = fadeIn(animationSpec = tween(300)),
            exit  = fadeOut(animationSpec = tween(300)),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .background(Color.Black)
            ) {
                CameraSection(
                    uiState = uiState,
                    cameraController = cameraController,
                    context = context,
                    onSwapCamera = onSwapCamera,
                    onToggleFlash = onToggleFlash,
                    takePhoto = takePhoto,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    } else {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Permesso fotocamera negato.", color = Color.White)
        }
    }
}