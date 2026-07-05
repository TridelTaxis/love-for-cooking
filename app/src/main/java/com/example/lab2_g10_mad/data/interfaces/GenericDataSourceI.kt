package com.example.lab2_g10_mad.data.interfaces

import com.example.lab2_g10_mad.data.db.util.Entity
import com.example.lab2_g10_mad.domain.util.OperationResult
import com.example.lab2_g10_mad.ui.model.SearchParamsUI
import com.google.firebase.firestore.DocumentSnapshot
import kotlinx.coroutines.flow.Flow
interface GenericDataSource<T: Entity> {
     fun getAll(): Flow<List<DocumentSnapshot?>>
     fun getById(id: String): Flow<DocumentSnapshot?>

     fun getByQuery(paramsUI: SearchParamsUI): Flow<List<DocumentSnapshot?>>

     suspend fun getAllSnap(): List<DocumentSnapshot>

     suspend fun add(item: T): OperationResult<String>
     suspend fun getByIds(idList: List<String>): List<DocumentSnapshot?>
     suspend fun getNewDocumentId() : OperationResult<String>
     suspend fun update(id: String, item: T): OperationResult<T?>
     suspend fun delete(id: String): OperationResult<Boolean>
     suspend fun clearAll(): OperationResult<Boolean>
     suspend fun mockupData(data: List<T>): OperationResult<List<T>>

     suspend fun getSnapById(id: String): DocumentSnapshot?

}

