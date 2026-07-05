package com.example.lab2_g10_mad.ui.screens.camera.component

import android.content.Context
import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalZeroShutterLag
import androidx.camera.core.ImageCapture
import androidx.camera.view.LifecycleCameraController
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.lifecycle.LifecycleOwner
import com.example.lab2_g10_mad.ui.viewmodel.CameraUIState

@OptIn(ExperimentalZeroShutterLag::class)
@Composable
fun rememberCameraController(
    context: Context,
    lifecycleOwner: LifecycleOwner,
    uiState: CameraUIState,
): LifecycleCameraController {

    val cameraController = remember {
        LifecycleCameraController(context).apply {
            cameraSelector = uiState.currentCameraSelected

            imageCaptureMode = ImageCapture.CAPTURE_MODE_ZERO_SHUTTER_LAG

            imageCaptureFlashMode = if (uiState.isFlashEnable) {
                ImageCapture.FLASH_MODE_ON
            } else {
                ImageCapture.FLASH_MODE_OFF
            }
        }
    }


    DisposableEffect(lifecycleOwner, uiState.hasPermission) {
        if (uiState.hasPermission) {
            try {
                cameraController.bindToLifecycle(lifecycleOwner)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        onDispose {
            cameraController.unbind()
        }
    }

    return cameraController
}

