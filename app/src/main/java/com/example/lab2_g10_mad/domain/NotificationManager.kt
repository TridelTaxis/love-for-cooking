package com.example.lab2_g10_mad.domain

import android.util.Log
import com.example.lab2_g10_mad.data.auth.SessionManager
import com.example.lab2_g10_mad.data.repository.NotificationRepository
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.domain.interfaces.NotificationService
import com.example.lab2_g10_mad.domain.model.Notification
import com.example.lab2_g10_mad.domain.model.NotificationType
import com.example.lab2_g10_mad.domain.model.ProfileEntityInfo
import com.example.lab2_g10_mad.domain.model.Recipe
import com.example.lab2_g10_mad.domain.model.RecipeEntityInfo
import com.example.lab2_g10_mad.domain.model.ReviewEntityInfo
import com.example.lab2_g10_mad.domain.usecase.GetCurrentLoggedUserInfoUseCase
import com.example.lab2_g10_mad.domain.util.OperationResult
import com.example.lab2_g10_mad.ui.model.ReviewUI
import kotlinx.coroutines.flow.Flow
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class NotificationManager @Inject constructor(
    val notificationRepository: NotificationRepository,
    val profileRepository: ProfileRepository,
    val getCurrentLoggedUserInfoUseCase: GetCurrentLoggedUserInfoUseCase
): NotificationService {

    val logTag = "NotificationManager"

    override suspend fun pushNewRemixNotification(recipe: Recipe, prevOwnerId: String): Boolean{
        val notification = createNotificationForRemix(recipe, prevOwnerId)
        notificationRepository.pushNewNotification(notification = notification)
        return true
    }

    override suspend fun pushNewReviewNotificaion(review: ReviewUI, recipe: Recipe): Boolean{
        val notification = createNotificationForReview(review, recipe)
        notificationRepository.pushNewNotification(notification = notification)
        return true
    }

    override suspend fun pushNewReccomandedNotification(recipe: Recipe): Boolean{
        val newNotification = createNotificationForRecommendedRecipe(recipe)

        Log.d(logTag, "Prendo tutti i profili e tutti gli ingredienti")

        val profileIds = profileRepository.getAllProfilesIds()
        val recipeIngredientsIds = recipe.ingredientList.map { it.ingredient.id }.toSet()
        val newNotificationId = notificationRepository.getNewNotificationId()
        val notification = newNotification.copy(id = newNotificationId)

        Log.d(logTag, "Ho preso tutti i profili e tutti gli ingredienti")
        Log.d(logTag, "$profileIds - $recipeIngredientsIds")

        for(profileId in profileIds) {
            val profile = profileRepository.getProfileById(profileId)
            val profileFavouriteIngredientsIds = profile?.preferredIngredientIds?.toSet()
            val matchingIngredients = recipeIngredientsIds.intersect(profileFavouriteIngredientsIds?.toSet()
                ?: emptySet())
            if (matchingIngredients.size >= 2 && profileId != notification.profile.profileId) {
                Log.d(logTag, "Match trovato su questo profilo $profile")

                val newNotificationId = notificationRepository.getNewNotificationId()
                val individualizedNotification = notification.copy(
                    id = newNotificationId,
                    receiverId = profileId
                )
                notificationRepository.pushNewNotification(individualizedNotification)
            }
        }
        return true
    }

    override suspend fun setNotificationDelivered(notificationId: String): Boolean {
        return when(val result = notificationRepository.markNotificationAsDelivered(notificationId)){
            is OperationResult.Success -> true
            is OperationResult.Error -> false
        }
    }

    override suspend fun setNotificationRead(notificationId: String): Boolean {
        return when(val result = notificationRepository.markNotificationAsRead(notificationId)){
            is OperationResult.Success -> true
            is OperationResult.Error -> false
        }
    }

    override fun getMyNotifications(): Flow<List<Notification>>{
        val currentUserId = SessionManager.currentUserId
        return notificationRepository.getAllNotifications(currentUserId)
    }

    override fun getMyUndeliveredNotification(): Flow<List<Notification>>{
        val currentUserId = SessionManager.currentUserId
        return notificationRepository.getUndeliveredNotification(currentUserId)
    }

    private suspend fun createNotificationForRecommendedRecipe(recipe: Recipe): Notification {
        val loggedUserInfo = getCurrentLoggedUserInfoUseCase()

        return Notification(
            receiverId = "",
            message = "You have a new recommended recipe: ${recipe.name}",
            timestamp = System.currentTimeMillis().toString(),
            type = NotificationType.RECOMMENDED,
            recipe = RecipeEntityInfo(
                recipeId = recipe.id,
                recipeName = recipe.name,
                recipeImageUrl = recipe.imageURL
            ),
            profile = ProfileEntityInfo(
                profileId = loggedUserInfo.id,
                userName = "${loggedUserInfo.name} ${loggedUserInfo.surname}",
                userAvatarUrl = loggedUserInfo.imageURL
            ),
            isRead = false,
            isDelivered = false
        )
    }

    private suspend fun createNotificationForRemix(sourceRecipe: Recipe, prevOwnerId: String): Notification {
        val loggedUserInfo = getCurrentLoggedUserInfoUseCase()

        val notification =  Notification(
            id = notificationRepository.getNewNotificationId(),
            receiverId = prevOwnerId,
            message = "${loggedUserInfo.name} ${loggedUserInfo.surname} has remixed your recipe ${sourceRecipe.name}",
            timestamp = System.currentTimeMillis().toString(),
            type = NotificationType.REMIX,
            recipe = RecipeEntityInfo(
                recipeId = sourceRecipe.id,
                recipeName = sourceRecipe.name,
                recipeImageUrl = sourceRecipe.imageURL,
            ),
            profile = ProfileEntityInfo(
                profileId = loggedUserInfo.id,
                userName = "${loggedUserInfo.name} ${loggedUserInfo.surname}",
                userAvatarUrl = loggedUserInfo.imageURL
            ),
            isRead = false,
            isDelivered = false
        )
        return notification
    }

    private suspend fun createNotificationForReview(review: ReviewUI, recipe: Recipe): Notification {
        val loggedUserInfo = getCurrentLoggedUserInfoUseCase()
        return Notification(
            id = UUID.randomUUID().toString(),
            receiverId = recipe.recipeOwner.id ?: "",
            message = "${loggedUserInfo.name} ${loggedUserInfo.surname} has reviewed your recipe ${recipe.name}",
            timestamp = System.currentTimeMillis().toString(),
            type = NotificationType.REVIEW,
            recipe = RecipeEntityInfo(
                recipeId = recipe.id,
                recipeName = recipe.name,
                recipeImageUrl = recipe.imageURL,
                reviewText = review.description
            ),
            profile = ProfileEntityInfo(
                profileId = loggedUserInfo.id,
                userName = "${loggedUserInfo.name} ${loggedUserInfo.surname}",
                userAvatarUrl = loggedUserInfo.imageURL
            ),
            review = ReviewEntityInfo(
                score = review.score,
                description = review.description
            ),
            isRead = false,
            isDelivered = false
        )
    }

}