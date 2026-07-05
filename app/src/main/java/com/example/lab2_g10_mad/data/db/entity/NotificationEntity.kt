package com.example.lab2_g10_mad.data.db.entity

import com.example.lab2_g10_mad.data.db.util.Entity
import com.example.lab2_g10_mad.domain.model.NotificationType
import com.example.lab2_g10_mad.domain.model.ProfileEntityInfo
import com.example.lab2_g10_mad.domain.model.RecipeEntityInfo
import com.example.lab2_g10_mad.domain.model.ReviewEntityInfo



data class NotificationEntity(
    override val id: String = "",
    val receiverId: String = "",
    val message: String = "",
    val timestamp: String = "",
    val type: Int = -1,
    val recipe: RecipeEntityInfo = RecipeEntityInfo(),
    val profile: ProfileEntityInfo = ProfileEntityInfo(),
    val review: ReviewEntityInfo = ReviewEntityInfo(),
    var isDelivered: Boolean = false,
    var isRead: Boolean = false,
): Entity

