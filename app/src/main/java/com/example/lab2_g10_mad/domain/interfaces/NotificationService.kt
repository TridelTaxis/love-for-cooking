package com.example.lab2_g10_mad.domain.interfaces

import com.example.lab2_g10_mad.domain.model.Notification
import com.example.lab2_g10_mad.domain.model.Recipe
import com.example.lab2_g10_mad.ui.model.ReviewUI
import kotlinx.coroutines.flow.Flow

interface NotificationService {
    fun getMyNotifications(): Flow<List<Notification>>
    fun getMyUndeliveredNotification(): Flow<List<Notification>>

    suspend fun setNotificationRead(notificationId: String): Boolean
    suspend fun setNotificationDelivered(notificationId: String): Boolean
    suspend fun pushNewReccomandedNotification(recipe: Recipe): Boolean
    suspend fun pushNewReviewNotificaion(review: ReviewUI, recipe: Recipe): Boolean
    suspend fun pushNewRemixNotification(recipe: Recipe, prevOwnerId: String): Boolean

}