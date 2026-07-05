package com.example.lab2_g10_mad.domain.usecase


import android.util.Log
import com.example.lab2_g10_mad.data.repository.NotificationRepository
import javax.inject.Inject

class MarkNotificationAsDeliveredUseCase @Inject constructor(
    private val notificationRepository: NotificationRepository
) {
    suspend operator fun invoke(notificationId: String): Boolean {
        return try {
            notificationRepository.markNotificationAsDelivered(notificationId)
            Log.d("MarkNotificationAsDeliveredUseCase", "Notification marked as delivered: $notificationId")
            true
        } catch (e: Exception) {
            Log.d("MarkNotificationAsDeliveredUseCase", "Error marking notification as delivered: ${e.message}")
            false
        }
    }
}