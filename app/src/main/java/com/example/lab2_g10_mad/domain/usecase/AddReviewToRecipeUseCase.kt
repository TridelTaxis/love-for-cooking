package com.example.lab2_g10_mad.domain.usecase

import android.util.Log
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import com.example.lab2_g10_mad.domain.model.Recipe
import com.example.lab2_g10_mad.domain.model.Review
import com.example.lab2_g10_mad.domain.util.OperationResult
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject


class AddReviewToRecipeUseCase @Inject constructor(
    private val recipeRepository: RecipeRepository,
) {
    suspend operator fun invoke(recipeId: String, review: Review): OperationResult<Recipe> {
        val uploadResult = recipeRepository.uploadReviewImages(review.photoListURL, recipeId, review.id)
        val finalPhotoList = when (uploadResult) {
            is OperationResult.Success -> uploadResult.data
            is OperationResult.Error -> return OperationResult.Error("Upload review images failed: ${uploadResult.message}")
        }
        val updatedReview = review.copy(photoListURL = finalPhotoList)

        val recipe = recipeRepository.getRecipeById(recipeId).firstOrNull()
            ?: return OperationResult.Error("Recipe not found")

        val avgRating: Float = ((recipe.rating * recipe.reviewCount) + updatedReview.rating) / (recipe.reviewCount + 1)
        val updated = recipe.copy(
            rating = avgRating,
            reviewList = listOf(updatedReview) + recipe.reviewList,
            reviewCount = recipe.reviewCount + 1
        )
        Log.d("AddReviewToRecipeUseCase", "Updated recipe: $updated")

        val result = recipeRepository.updateRecipe(updated)
        Log.d("AddReviewToRecipeUseCase", "Repository result: $result")

        if (result is OperationResult.Error) {
            return OperationResult.Error("Error updating recipe")
        }
        else if (result is OperationResult.Success) {
            return OperationResult.Success(updated)
        }
        return OperationResult.Error("Unknown error")
    }
}

