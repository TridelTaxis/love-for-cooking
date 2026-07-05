package com.example.lab2_g10_mad.ui.model


import com.example.lab2_g10_mad.domain.model.NotificationType
import com.example.lab2_g10_mad.domain.model.ProfileEntityInfo
import com.example.lab2_g10_mad.domain.model.RecipeEntityInfo
import com.example.lab2_g10_mad.domain.model.ReviewEntityInfo

data class NotificationUI(
    val id: String = "",
    val receiverId: String = "",
    val message: String = "",
    val timestamp: String = "",
    val type: NotificationType = NotificationType.NEW_NOTIFICATION,
    val recipe: RecipeEntityInfo = RecipeEntityInfo(),
    val profile: ProfileEntityInfo = ProfileEntityInfo(),
    val review: ReviewEntityInfo = ReviewEntityInfo(),
    var isRead: Boolean = false,
    var isDelivered: Boolean = false,
) /*{
    val title: Any
}*/