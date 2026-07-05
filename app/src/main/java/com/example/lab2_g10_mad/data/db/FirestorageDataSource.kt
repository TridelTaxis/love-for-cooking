package com.example.lab2_g10_mad.data.db

import android.net.Uri
import android.util.Log
import com.example.lab2_g10_mad.domain.util.OperationResult
import com.google.firebase.Firebase
import com.google.firebase.storage.storage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import androidx.core.net.toUri
import com.example.lab2_g10_mad.data.interfaces.FirestorageDataSource

class FirestorageDataSource(
    private val folderName: String
): FirestorageDataSource {
    private val storage = Firebase.storage
    private val logTag = "Storage_data_source"

    /**
     * Uploads a local file via its URI string and returns the remote public download URL.
     * * @param localUriString The local file URI on the device (content:// or file://)
     * @param fileName The target filename inside the storage bucket folder (e.g., "userId/profile.jpg")
     * @return An [OperationResult] containing the public HTTPS download URL on success.
     */
    override suspend fun uploadFile(localUriString: String, fileName: String): OperationResult<String> =
        withContext(Dispatchers.IO) {
            Log.d(logTag, "[$folderName] Starting file upload. Destination filename: $fileName")

            try {
                val localUri = localUriString.toUri()

                val fileRef = storage.reference
                    .child(folderName)
                    .child(fileName)

                fileRef.putFile(localUri).await()
                Log.i(logTag, "[$folderName] File upload completed successfully for: $fileName")

                val downloadUrl = fileRef.downloadUrl.await().toString()

                OperationResult.Success(downloadUrl)
            } catch (e: Exception) {
                Log.e(logTag, "[$folderName] Error occurred while uploading $fileName: ${e.message}", e)
                OperationResult.Error(e.message ?: "Failed to upload profile picture to storage bucket")
            }
        }

    /**
     * Deletes a specific file from the storage bucket folder.
     * * @param fileName The path/name of the file to remove.
     */
    override suspend fun deleteFile(fileName: String): OperationResult<Boolean> =
        withContext(Dispatchers.IO) {
            Log.d(logTag, "[$folderName] Attempting to delete file: $fileName")
            try {
                storage.reference.child(folderName).child(fileName).delete().await()
                Log.i(logTag, "[$folderName] File successfully deleted: $fileName")
                OperationResult.Success(true)
            } catch (e: Exception) {
                Log.e(logTag, "[$folderName] Error deleting file $fileName: ${e.message}", e)
                OperationResult.Error(e.message ?: "Failed to delete file from storage bucket")
            }
        }
}