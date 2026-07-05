package com.example.lab2_g10_mad.data.mapper

import com.example.lab2_g10_mad.data.db.entity.NotificationEntity
import com.example.lab2_g10_mad.domain.model.Notification
import com.example.lab2_g10_mad.domain.model.NotificationType
import com.example.lab2_g10_mad.ui.model.NotificationUI

fun Notification.toUI(): NotificationUI{
    return NotificationUI(
        id = this.id,
        receiverId = this.receiverId,
        message = this.message,
        timestamp = this.timestamp,
        type = this.type,
        recipe = this.recipe,
        profile = this.profile,
        review = this.review,
        isRead = this.isRead,
        isDelivered = this.isDelivered
    )
}

fun NotificationEntity.toDomain(): Notification{
    return Notification(
        id = this.id,
        receiverId = this.receiverId,
        message = this.message,
        timestamp = formatTimestamp(this.timestamp),
        type = NotificationType.fromInt(this.type),
        recipe = this.recipe,
        profile = this.profile,
        review = this.review,
        isRead = this.isRead,
        isDelivered = this.isDelivered
    )
}


fun Notification.toEntity(): NotificationEntity{
    return NotificationEntity(
        id = this.id,
        receiverId = this.receiverId,
        message = this.message,
        timestamp = this.timestamp,
        type = this.type.value,
        recipe = this.recipe,
        profile = this.profile,
        review = this.review,
        isRead = this.isRead,
        isDelivered = this.isDelivered
    )
}

fun formatTimestamp(raw: String): String {
    return try {
        val millis = raw.toLong()
        val date = java.util.Date(millis)
        val outputFormat = java.text.SimpleDateFormat("dd MMM, HH:mm", java.util.Locale.getDefault())
        outputFormat.format(date)
    } catch (e: Exception) {
        raw
    }
}


