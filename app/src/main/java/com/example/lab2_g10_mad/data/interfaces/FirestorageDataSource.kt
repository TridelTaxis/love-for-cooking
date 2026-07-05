package com.example.lab2_g10_mad.data.interfaces

import com.example.lab2_g10_mad.domain.util.OperationResult

interface FirestorageDataSource {
    suspend fun uploadFile(localUriString: String, fileName: String): OperationResult<String>
    suspend fun deleteFile(fileName: String): OperationResult<Boolean>
}