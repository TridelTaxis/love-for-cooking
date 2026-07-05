package com.example.lab2_g10_mad.domain.interfaces

import com.example.lab2_g10_mad.domain.model.Notification
import com.example.lab2_g10_mad.domain.util.OperationResult
import kotlinx.coroutines.flow.Flow

interface NotificationRepository {
    fun getAllNotifications(profileId: String): Flow<List<Notification>>

    fun getUndeliveredNotification(profileId: String): Flow<List<Notification>>

    suspend fun getNewNotificationId(): String
    suspend fun pushNewNotification(notification: Notification): Notification?
    suspend fun markNotificationAsDelivered(notificationId: String): OperationResult<Boolean>
    suspend fun markNotificationAsRead(notificationId: String): OperationResult<Boolean>
}