package com.example.lab2_g10_mad.domain

import android.net.Uri
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import javax.inject.Inject

class MediaPickerManager @Inject constructor(
    private val mediaResourceManager: MediaResultManager
) {
    private var galleryLauncher: ManagedActivityResultLauncher<PickVisualMediaRequest, Uri?>? = null

    @Composable
    fun RegisterPicker() {
        galleryLauncher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.PickVisualMedia()
        ) { uri ->
            if (uri != null) {
                mediaResourceManager.dispatchResult(uri.toString())
            }
        }
    }

    fun launchGallery() {
        galleryLauncher?.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
            ?: throw IllegalStateException("Chiama registerPicker() prima!")
    }
}