package com.example.lab2_g10_mad.data.db

import android.util.Log
import com.example.lab2_g10_mad.data.db.util.Entity
import com.example.lab2_g10_mad.data.interfaces.GenericDataSource
import com.example.lab2_g10_mad.data.util.Collections
import com.example.lab2_g10_mad.domain.util.OperationResult
import com.example.lab2_g10_mad.ui.model.SearchParamsUI
import com.example.lab2_g10_mad.ui.model.isEmpty
import com.google.firebase.Firebase
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldPath
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class FirestoreDataSource<T: Entity>(
    private val entityName: String
): GenericDataSource<T> {
    private val db = Firebase.firestore
    private val LogTag = "Firestore_data_source"

    override fun getAll(): Flow<List<DocumentSnapshot>> {
        //If the db is empty it retur an empty list []
        Log.d(LogTag, "Request a GetAll")
        return db
            .collection(entityName)
            .snapshots()
            .map { queryDocumentSnapshots ->
                queryDocumentSnapshots.documents
            }
            .flowOn(
                Dispatchers.IO
            )
    }

    override fun getById(id: String): Flow<DocumentSnapshot?> {
        if (id.isBlank()) {
            Log.w(LogTag, "getById called with blank id for entity $entityName")
            return flowOf(null)
        }
        return db
            .collection(entityName)
            .document(id)
            .snapshots()
            .map { documentSnapshot ->
                if (documentSnapshot.exists())
                    documentSnapshot
                else
                    null
            }
            .catch { e ->
                Log.e(LogTag, e.message ?: "Get by id error")
                emit(null)
            }
            .flowOn(
                Dispatchers.IO
            )
    }

    override suspend fun getByIds(idList: List<String>): List<DocumentSnapshot?> =
        withContext(Dispatchers.IO) {
            /**
             * I cannot return a flow in this case, the app need to create a dedicated flow per each id
             * inside the list and return the combine of them.
             *
             * Much computation is required by the device and by firebase
             */

            try {
                val documentList = db
                    .collection(entityName)
                    .whereIn(FieldPath.documentId(), idList)
                    .get()
                    .await()
                    .documents

                Log.i(LogTag, "Get by ids list success $documentList")

                documentList
            } catch (e: Exception) {
                Log.e(LogTag, e.message ?: "get by ids error")
                emptyList()
            }
        }


    /**
     * Create a new document in firebase
     *
     * @return id of new document
     */
    override suspend fun getNewDocumentId(): OperationResult<String> = withContext(Dispatchers.IO) {
        try {
            Log.i(LogTag, "New document requested")

            val newDocument = db
                .collection(entityName)
                .document()

            OperationResult.Success(newDocument.id)
        } catch (e: Exception) {
            Log.e(LogTag, e.message ?: "New document error")
            OperationResult.Error("New document error")
        }
    }

    override suspend fun update(
        id: String,
        item: T
    ): OperationResult<T?> = withContext(Dispatchers.IO) {
        try {
            db
                .collection(entityName)
                .document(id)
                .set(item)
                .await()

            Log.i(LogTag, "Update of document $item success")

            OperationResult.Success(data = item)
        } catch (e: Exception) {
            Log.e(LogTag, e.message ?: "Update error")
            OperationResult.Error(e.message ?: "Update error")
        }
    }

    override suspend fun delete(id: String): OperationResult<Boolean> =
        withContext(Dispatchers.IO) {
            try {
                db
                    .collection(entityName)
                    .document(id)
                    .delete()
                    .await()

                OperationResult.Success(true)
            } catch (e: Exception) {
                Log.e(LogTag, e.message ?: "Delete error")
                OperationResult.Error(e.message ?: "Delete error")
            }
        }

    override suspend fun clearAll(): OperationResult<Boolean> = withContext(Dispatchers.IO) {
        try {
            val documents = db
                .collection(entityName)
                .get()
                .await()

            documents.forEach { querySnapshot ->
                querySnapshot.reference.delete()
            }

            OperationResult.Success(true)
        } catch (e: Exception) {
            Log.e(LogTag, e.message ?: "Clear all error")
            OperationResult.Error(e.message ?: "Clear all error")
        }
    }

    override suspend fun mockupData(data: List<T>): OperationResult<List<T>> = withContext(
        Dispatchers.IO
    ) {
        try {
            data.forEach { entity ->
                db
                    .collection(entityName)
                    .document(entity.id)
                    .set(entity)
                    .await()
            }

            Log.i(LogTag, "Mockup operation success")

            OperationResult.Success(data)
        } catch (e: Exception) {
            Log.e(LogTag, e.message ?: "Mockup error")
            OperationResult.Error("Mockup error")
        }
    }


    override fun getByQuery(paramsUI: SearchParamsUI): Flow<List<DocumentSnapshot>> {

        Log.d(LogTag, "[$entityName] getByQuery initiated with parameters: $paramsUI")
        val query: Query = when (entityName) {
            Collections.NOTIFICATION -> notificationQuery(paramsUI)
            Collections.RECIPE -> recipeQuery(paramsUI)
            else -> db.collection(entityName)
        }

        return query
            .snapshots()
            .map { querySnapshot ->
                Log.d(
                    LogTag,
                    "[$entityName] Query successfully fetched ${querySnapshot.documents.size} raw documents."
                )
                querySnapshot.documents
            }
            .catch { exception ->
                Log.e(
                    LogTag,
                    "[$entityName] Error fetching data via getByQuery: ${exception.message}",
                    exception
                )
                emit(emptyList())
            }
            .flowOn(Dispatchers.IO)
    }

    override suspend fun getAllSnap(): List<DocumentSnapshot> {
        Log.d(LogTag, "[$entityName] getAllSnap requested")
        return try {
            val snapshot = db.collection(entityName).get().await()
            Log.d(LogTag, "[$entityName] getAllSnap ok")
            snapshot.documents
        } catch (e: Exception) {
            Log.d(LogTag, "[$entityName] getAllSnap error $e")
            emptyList()
        }
    }

    /**
     * Fetches a single [DocumentSnapshot] from Firestore based on its unique identifier.
     *
     * @param id The unique identifier of the document to search for within the current collection.
     * @return The requested [DocumentSnapshot] if the document exists within the collection;
     * `null` if the document does not exist or if an error occurs during the query execution.
     */
    override suspend fun getSnapById(id: String): DocumentSnapshot? {
        Log.d(LogTag, "[$entityName] getSnapById requested for ID: $id")
        return try {
            val documentSnapshot = db.collection(entityName).document(id).get().await()
            if (documentSnapshot.exists()) {
                Log.d(LogTag, "[$entityName] getSnapById ok for ID: $id")
                documentSnapshot
            } else {
                Log.d(
                    LogTag,
                    "[$entityName] getSnapById error: Document with ID $id does not exist"
                )
                null
            }
        } catch (e: Exception) {
            Log.d(LogTag, "[$entityName] getSnapById error for ID $id: $e")
            null
        }
    }

    /**
     * Inserts a new item into the Firestore collection associated with this entity.
     *
     *
     * @param item The object of type [T] to be persisted in the database.
     * @return An [OperationResult.Success] containing the newly created document's String ID,
     * or an [OperationResult.Error] with the exception message if the operation fails.
     */
    override suspend fun add(item: T): OperationResult<String> = withContext(Dispatchers.IO) {
        Log.d(LogTag, "[$entityName] Attempting to add new item: $item")
        try {
            val newDocument = db.collection(entityName).add(item).await()
            Log.i(LogTag, "[$entityName] Item successfully added. Generated ID: ${newDocument.id}")
            OperationResult.Success(newDocument.id)
        } catch (e: Exception) {
            Log.e(LogTag, "[$entityName] Error occurred while adding item: ${e.message}", e)
            OperationResult.Error(e.message ?: "Add Error for entity $entityName")
        }
    }

    private fun recipeQuery(paramsUI: SearchParamsUI): Query {
        var query: Query = db.collection(entityName)

        if (paramsUI.courseId != null) {
            Log.d(
                LogTag,
                "[$entityName] Applying Firestore filter -> courseId == ${paramsUI.courseId}"
            )
            query = query.whereEqualTo("courseType", paramsUI.courseId)
        }

        if (paramsUI.difficulty != null) {
            Log.d(
                LogTag,
                "[$entityName] Applying Firestore filter -> difficulty == ${paramsUI.difficulty}"
            )
            query = query.whereEqualTo("difficulty", paramsUI.difficulty)
        }

        if (paramsUI.costRange != null) {
            Log.d(
                LogTag,
                "[$entityName] Applying Firestore filter -> costRange <= ${paramsUI.costRange}"
            )
            query = query.whereEqualTo("costRange", paramsUI.costRange)
        }

        return query
    }

    private fun notificationQuery(paramsUI: SearchParamsUI): Query {
        val profileId = paramsUI.profileId
        Log.d(LogTag, "[$entityName] Applying Firestore filter -> receiverId == $profileId")

        var query: Query = db.collection(entityName).whereEqualTo("receiverId", profileId)

        if (paramsUI.delivered != null) {
            Log.d(LogTag, "[$entityName] Applying Firestore filter -> isDelivered == ${paramsUI.delivered}")
            query = query.whereEqualTo("delivered", paramsUI.delivered)
        }

        return query
    }
}


