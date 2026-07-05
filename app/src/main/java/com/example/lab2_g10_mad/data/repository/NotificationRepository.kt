package com.example.lab2_g10_mad.data.repository

import android.util.Log
import com.example.lab2_g10_mad.data.db.entity.NotificationEntity
import com.example.lab2_g10_mad.data.interfaces.GenericDataSource
import com.example.lab2_g10_mad.data.mapper.toDomain
import com.example.lab2_g10_mad.data.mapper.toEntity
import com.example.lab2_g10_mad.domain.interfaces.NotificationRepository
import com.example.lab2_g10_mad.domain.model.Notification
import com.example.lab2_g10_mad.domain.util.OperationResult
import com.example.lab2_g10_mad.ui.model.SearchParamsUI
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import com.google.firebase.firestore.toObject
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.onEach

class NotificationRepository(
    private val dataSource: GenericDataSource<NotificationEntity>
): NotificationRepository {
    override fun getAllNotifications(profileId: String): Flow<List<Notification>> {
        return dataSource.getByQuery(SearchParamsUI(profileId = profileId))
            .onEach { documentSnapshots ->
                Log.d("NotoficationRepository", "[$profileId] Il database è cambiato! Ricevuti ${documentSnapshots.size} snapshot dal server.")
            }
            .map { documentSnapshots ->
                documentSnapshots.mapNotNull { documentSnapshot ->
                    val entity = documentSnapshot?.toObject<NotificationEntity>()
                    entity?.toDomain()?.copy(id = documentSnapshot.id)
                }
            }
    }

    override fun getUndeliveredNotification(profileId: String): Flow<List<Notification>> {
        return dataSource.getByQuery(
            paramsUI = SearchParamsUI(
                profileId = profileId,
                delivered = false
            )
        )
            .onEach { documentSnapshots ->
                Log.d("NotoficationRepository", "Requested undelivered notifications ${documentSnapshots.size}")
            }
            .map { documentSnapshots ->
                documentSnapshots.mapNotNull { documentSnapshot ->
                    try {
                        val entity = documentSnapshot?.toObject<NotificationEntity>()
                        entity?.toDomain()?.copy(id = documentSnapshot.id)
                    } catch (e: Exception) {
                        Log.w("NotificationRepository", "Bozuk doküman atlandı: ${documentSnapshot?.id}", e)
                        null
                    }
                }
            }
    }

    override suspend fun getNewNotificationId(): String {
        return when(val result = dataSource.getNewDocumentId()){
            is OperationResult.Success -> result.data
            is OperationResult.Error -> ""
        }

    }

    override suspend fun pushNewNotification(notification: Notification): Notification? {
        Log.d("NotificationRepository", "Spinta nuova notifica con UUID: ${notification.id}")

        return when (val response = dataSource.update(notification.id, notification.toEntity())) {
            is OperationResult.Success -> notification
            is OperationResult.Error -> {
                Log.e("NotificationRepository", "Errore nel push della notifica: ${response.message}")
                null
            }
        }
    }

    override suspend fun markNotificationAsDelivered(notificationId: String): OperationResult<Boolean> {
        Log.d("NotificationRepository", "Entrato in markNotificationAsDelivered per $notificationId")
        if (notificationId.isBlank()) return OperationResult.Error("ID notifica vuoto")

        val notificationSnapshot = dataSource.getById(notificationId).first()
            ?: return OperationResult.Error("Notification not found for ID: $notificationId")

        val notificationEntity = notificationSnapshot.toObject<NotificationEntity>()
            ?: return OperationResult.Error("Notification entity null")

        val updatedNotification = notificationEntity.copy(id = notificationId, isDelivered = true)

        return when (val response = dataSource.update(notificationId, updatedNotification)) {
            is OperationResult.Success -> OperationResult.Success(true)
            is OperationResult.Error -> OperationResult.Error(response.message)
        }
    }

    override suspend fun markNotificationAsRead(notificationId: String): OperationResult<Boolean> {
        Log.d("NotificationRepository", "Entrato in markNotificationAsRead per $notificationId")
        if (notificationId.isBlank()) return OperationResult.Error("ID notifica vuoto")

        val notificationSnapshot = dataSource.getById(notificationId).first()
            ?: return OperationResult.Error("Notification not found for ID: $notificationId")

        val notificationEntity = notificationSnapshot.toObject<NotificationEntity>()
            ?: return OperationResult.Error("Notification entity null")

        val updatedNotification = notificationEntity.copy(id = notificationId, isRead = true)

        return when (val response = dataSource.update(notificationId, updatedNotification)) {
            is OperationResult.Success -> OperationResult.Success(true)
            is OperationResult.Error -> OperationResult.Error(response.message)
        }
    }
}