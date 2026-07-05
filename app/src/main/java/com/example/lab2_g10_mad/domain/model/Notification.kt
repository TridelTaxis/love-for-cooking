package com.example.lab2_g10_mad.domain.model

data class Notification(
    var id: String = "",
    val receiverId: String = "",
    val message: String = "",
    val timestamp: String = "",
    val type: NotificationType = NotificationType.NEW_NOTIFICATION,
    val recipe: RecipeEntityInfo = RecipeEntityInfo(),
    val profile: ProfileEntityInfo = ProfileEntityInfo(),
    val review: ReviewEntityInfo = ReviewEntityInfo(),
    var isRead: Boolean = false,
    var isDelivered: Boolean = false,
)

fun Notification.setId(newId: String): Notification{
    this.id = newId
    return this
}

data class RecipeEntityInfo(
    val recipeId: String = "",
    val recipeName: String = "",
    val recipeImageUrl: String = "",
    val reviewText: String = ""
)

data class ProfileEntityInfo(
    val profileId: String = "",
    val userName: String = "",
    val userAvatarUrl: String = ""
)

data class ReviewEntityInfo(
    val score: Int = 0,
    val description: String = ""
)

enum class NotificationType(val value: Int) {
    REMIX(0), REVIEW(1), RECOMMENDED(2), NEW_NOTIFICATION(3);

    companion object {
        fun fromInt(value: Int): NotificationType {
            return entries.find { it.value == value } ?: NEW_NOTIFICATION
        }
    }
}