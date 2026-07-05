package com.example.lab2_g10_mad.ui.viewmodel

import android.content.Context
import android.media.MediaActionSound
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.ImageProxy
import androidx.camera.view.LifecycleCameraController
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.io.File
import java.io.FileOutputStream
import javax.inject.Inject
import androidx.lifecycle.viewModelScope
import com.example.lab2_g10_mad.domain.MediaResultManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

data class CameraUIState(
    val hasPermission: Boolean = false,
    val isSaving: Boolean = false,
    val currentCameraSelected: CameraSelector = CameraSelector.DEFAULT_BACK_CAMERA,
    val isFlashEnable: Boolean = false,
    val capturedImageURI: String = "",
)

@HiltViewModel
class CameraViewModel @Inject constructor(
    private  val mediaResultManager: MediaResultManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(CameraUIState())
    val uiState: StateFlow<CameraUIState> = _uiState.asStateFlow()

    private val mediaActionSound = MediaActionSound().apply {
        load(MediaActionSound.SHUTTER_CLICK)
    }

    fun onPermissionResult(isGranted: Boolean) {
        _uiState.update { it.copy(hasPermission = isGranted) }
    }

    fun swapCamera() {
        _uiState.update { currentState ->
            val nextCamera = if (currentState.currentCameraSelected == CameraSelector.DEFAULT_BACK_CAMERA) {
                CameraSelector.DEFAULT_FRONT_CAMERA
            } else {
                CameraSelector.DEFAULT_BACK_CAMERA
            }
            currentState.copy(currentCameraSelected = nextCamera)
        }
    }

    fun toggleFlash(){
        _uiState.update { currentState ->
            val nextValue = !currentState.isFlashEnable
            currentState.copy(isFlashEnable = nextValue)
        }
    }

    fun takePhoto(
        context: Context,
        cameraController: LifecycleCameraController
    ) {
        if (_uiState.value.isSaving || _uiState.value.capturedImageURI.isNotEmpty()) return

        _uiState.update { it.copy(isSaving = true) }

        cameraController.imageCaptureFlashMode = if (_uiState.value.isFlashEnable) {
            ImageCapture.FLASH_MODE_ON
        } else {
            ImageCapture.FLASH_MODE_OFF
        }

        viewModelScope.launch(Dispatchers.Default) {
            mediaActionSound.play(MediaActionSound.SHUTTER_CLICK)
        }

        cameraController.takePicture(
            ContextCompat.getMainExecutor(context),
            object : ImageCapture.OnImageCapturedCallback() {
                override fun onCaptureSuccess(image: ImageProxy) {
                    super.onCaptureSuccess(image)

                    val buffer = image.planes[0].buffer
                    val bytes = ByteArray(buffer.capacity())
                    buffer.get(bytes)
                    val rotationDegrees = image.imageInfo.rotationDegrees.toFloat()

                    image.close()

                    viewModelScope.launch(Dispatchers.IO) {
                        val bitmap = android.graphics.BitmapFactory.decodeByteArray(bytes, 0, bytes.size)

                        val matrix = android.graphics.Matrix()
                        matrix.postRotate(rotationDegrees)

                        if (_uiState.value.currentCameraSelected == CameraSelector.DEFAULT_FRONT_CAMERA) {
                            matrix.postScale(-1f, 1f)
                        }

                        val processedBitmap = android.graphics.Bitmap.createBitmap(
                            bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true
                        )

                        val tempFile = File.createTempFile("upload_photo_", ".jpg", context.cacheDir)

                        FileOutputStream(tempFile).use { os ->
                            processedBitmap.compress(android.graphics.Bitmap.CompressFormat.JPEG, 95, os)
                            os.flush()
                        }

                        val localUri = tempFile.toUri().toString()

                        _uiState.update {
                            it.copy(
                                capturedImageURI = localUri,
                            )
                        }
                    }
                }

                override fun onError(exception: ImageCaptureException) {
                    _uiState.update { it.copy(isSaving = false) }
                    exception.printStackTrace()
                }
            }
        )
    }

    fun dispatchPhoto(uri: String){
        mediaResultManager.dispatchResult(uri)
    }

    private fun resetPreview() {
        _uiState.update { it.copy(capturedImageURI = "", isSaving = false) }
    }

    fun rejectPhoto(){
        resetPreview()
    }

    override fun onCleared() {
        super.onCleared()
        mediaActionSound.release()
    }
}