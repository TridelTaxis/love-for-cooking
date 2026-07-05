package com.example.lab2_g10_mad.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab2_g10_mad.data.mapper.toDomain
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import com.example.lab2_g10_mad.domain.model.Recipe
import com.example.lab2_g10_mad.domain.usecase.GetRecipeUseCase

import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.domain.MediaResultManager
import com.example.lab2_g10_mad.domain.NotificationManager
import com.example.lab2_g10_mad.domain.usecase.AddReviewToRecipeUseCase
import com.example.lab2_g10_mad.domain.usecase.CanUserReviewRecipeUseCase
import com.example.lab2_g10_mad.domain.usecase.HasUserCompletedRecipeUseCase
import com.example.lab2_g10_mad.domain.usecase.IsUserAuthenticatedUseCase
import com.example.lab2_g10_mad.domain.usecase.SaveRecipeUseCase
import com.example.lab2_g10_mad.domain.usecase.UnsaveRecipeUseCase
import com.example.lab2_g10_mad.domain.usecase.AddRecipeToDoneListUseCase
import com.example.lab2_g10_mad.domain.usecase.GetCurrentLoggedUserInfoUseCase
import com.example.lab2_g10_mad.domain.usecase.AddRecipeToShoppingListUseCase
import com.example.lab2_g10_mad.domain.util.OperationResult
import com.example.lab2_g10_mad.ui.model.ReviewUI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class ReviewEditorState(
    val showWriteReviewPanel: Boolean = false,
    val scoreError: Boolean = false,
//    val descriptionError: Boolean = false,
    val editableScore: Int = -1,
    val editableDescription: String = "",
    val editablePhotoList: List<String> = emptyList(),
    val isPopUpPhotoOpen: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

@HiltViewModel
class RecipeViewModel @Inject constructor(
    private val recipeRepository: RecipeRepository,
    private val profileRepository: ProfileRepository,
    private val getRecipeUseCase: GetRecipeUseCase,
    private val isUserAuthenticatedUseCase: IsUserAuthenticatedUseCase,
    private val hasUserCompletedRecipeUseCase: HasUserCompletedRecipeUseCase,
    private val canUserReviewRecipeUseCase: CanUserReviewRecipeUseCase,
    private val addReviewToRecipeUseCase: AddReviewToRecipeUseCase,
    private val addRecipeToDoneListUseCase: AddRecipeToDoneListUseCase,
    private val saveRecipeUseCase: SaveRecipeUseCase,
    private val unsaveRecipeUseCase: UnsaveRecipeUseCase,
    private val getCurrentLoggedUserInfoUseCase: GetCurrentLoggedUserInfoUseCase,
    private val addRecipeToShoppingListUseCase: AddRecipeToShoppingListUseCase,
    private val notificationManager: NotificationManager,
    val mediaResultManager: MediaResultManager
) : ViewModel() {

    private val _recipe = MutableStateFlow<Recipe?>(null)
    val recipe: StateFlow<Recipe?> = _recipe.asStateFlow()


    private val _hasCompletedRecipe = MutableStateFlow(false)
    val hasCompletedRecipe: StateFlow<Boolean> = _hasCompletedRecipe.asStateFlow()

    private val _canWriteReview = MutableStateFlow(false)
    val canWriteReview: StateFlow<Boolean> = _canWriteReview.asStateFlow()

    private val _reviewEditorState = MutableStateFlow(ReviewEditorState())
    val reviewEditorState: StateFlow<ReviewEditorState> = _reviewEditorState.asStateFlow()

    private val _isRecipeSaved = MutableStateFlow(false)
    val isRecipeSaved: StateFlow<Boolean> = _isRecipeSaved.asStateFlow()

    private val _isRecipeInShoppingList = MutableStateFlow(false)
    val isRecipeInShoppingList: StateFlow<Boolean> = _isRecipeInShoppingList.asStateFlow()

    fun getRecipe(recipeId: String) {
        viewModelScope.launch {
            // Fetch recipe
            val recipe = getRecipeUseCase(recipeId)
            _recipe.value = recipe.first()
            // Check if user has completed the recipe
            val completed = hasUserCompletedRecipeUseCase(recipeId)
            _hasCompletedRecipe.value = completed
            // Maybe check here if user saved the recipe (?)
        }
    }

    fun isUserAuthenticated(): Boolean {
        return isUserAuthenticatedUseCase()
    }

    fun hasUserCompletedRecipe(recipeId: String) {
        viewModelScope.launch {
            // Check if user has completed the recipe
            val completed = hasUserCompletedRecipeUseCase(recipeId)
            _hasCompletedRecipe.value = completed
        }
    }

    fun setRecipeAsCompleted(recipeId: String) {
        viewModelScope.launch {
            val result =
                addRecipeToDoneListUseCase(recipeId)
            _hasCompletedRecipe.value = result is OperationResult.Success<*>
        }
    }

    // Reviews section
    fun canUserWriteReview(recipeId: String){
        viewModelScope.launch {
            // Check if user can write a review
            val canReviewResult = canUserReviewRecipeUseCase(recipeId)
            _canWriteReview.value = canReviewResult is OperationResult.Success && canReviewResult.data
        }
    }

    // Review Editor Methods
    fun startWriteReview() {
        _reviewEditorState.value = ReviewEditorState(
            showWriteReviewPanel = true
        )
    }

    fun updateReviewScore(score: Int) {
        _reviewEditorState.update { it.copy(scoreError = false, editableScore = score) }
    }

    fun updateReviewDescription(description: String) {
        _reviewEditorState.update { it.copy(/*descriptionError = false,*/ editableDescription = description) }
    }

    fun addReviewPhoto(photoUrl: String) {
        _reviewEditorState.update { current ->
            if (current.editablePhotoList.size < 2) {
                current.copy(editablePhotoList = current.editablePhotoList + photoUrl)
            } else {
                current
            }
        }
    }

    fun removeReviewPhoto(index: Int) {
        _reviewEditorState.update { current ->
            if (index !in current.editablePhotoList.indices) current
            else current.copy(editablePhotoList = current.editablePhotoList.toMutableList().also { it.removeAt(index) })
        }
    }

    private fun isReviewValid(): Boolean {
        val current = reviewEditorState.value
        return current.editableScore >= 0 /*  && current.editableDescription.isNotBlank() */
    }

    fun submitReview(recipeId: String, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            val loggedUserInfo = getCurrentLoggedUserInfoUseCase()
            val current = _reviewEditorState.value

            if (!isReviewValid()) {
                _reviewEditorState.update {
                    it.copy(
                        scoreError = it.editableScore < 0,
                    )
                }
                return@launch
            }

            _reviewEditorState.update { it.copy(isLoading = true, errorMessage = null) }

            val review = ReviewUI(
                id = UUID.randomUUID().toString(),
                authorName = loggedUserInfo.name,
                authorTag = loggedUserInfo.tag,
                authorImageUrl = loggedUserInfo.imageURL,
                description = current.editableDescription,
                score = current.editableScore,
                photoList = current.editablePhotoList
            )

            val result = addReviewToRecipeUseCase(recipeId, review.toDomain())
            if (result is OperationResult.Success) {
                _recipe.value = result.data
                _reviewEditorState.value = ReviewEditorState()
                onSuccess()
                notificationManager.pushNewReviewNotificaion(review, recipe.value ?: Recipe())
            } else if (result is OperationResult.Error) {
                _reviewEditorState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = result.message
                    )
                }
            }
        }
    }


    fun closeReviewEditor() {
        _reviewEditorState.value = ReviewEditorState()
    }

    fun toggleReviewPhotoPopUp() {
        _reviewEditorState.update { it.copy(isPopUpPhotoOpen = !it.isPopUpPhotoOpen) }
    }

    private var mediaObservationJob: kotlinx.coroutines.Job? = null

    fun observeMediaResults() {
        if (mediaObservationJob?.isActive == true) return
        mediaObservationJob = viewModelScope.launch {
            mediaResultManager.mediaResult.collect { uri ->
                if (uri.isNotBlank()) {
                    addReviewPhoto(uri)
                    _reviewEditorState.update { it.copy(isPopUpPhotoOpen = false) }
                }
            }
        }
    }


    fun saveOrUnsaveRecipe() {
        viewModelScope.launch {
            val loggedUserInfo = getCurrentLoggedUserInfoUseCase()
            if (loggedUserInfo.id == "") return@launch

            val currentRecipeId = _recipe.value?.id ?: return@launch
            val currentUserId = loggedUserInfo.id


            if (_isRecipeSaved.value) {
                unsaveRecipeUseCase(profileId = currentUserId, recipeId = currentRecipeId) // TODO maybe refactor by using authRepo in the useCase to avoid passing currentUserId
                _isRecipeSaved.value = false
                Log.d("SaveRecipe", "Unsaved! isRecipeSaved: ${_isRecipeSaved.value}")
            } else {
                saveRecipeUseCase(profileId = currentUserId, recipeId = currentRecipeId)
                _isRecipeSaved.value = true
                Log.d("SaveRecipe", "Saved! isRecipeSaved: ${_isRecipeSaved.value}")
            }
        }
    }

    fun checkIfRecipeSaved(recipeId: String) {
        viewModelScope.launch {
            val loggedUserInfo = getCurrentLoggedUserInfoUseCase()
            val currentUserId = loggedUserInfo.id

            val profile = profileRepository.getProfileById(currentUserId)
            Log.d("SaveRecipe", "savedRecipeIds: ${profile?.savedRecipeIds}")
            Log.d("SaveRecipe", "recipeId: $recipeId")
            _isRecipeSaved.value = recipeId in (profile?.savedRecipeIds ?: emptyList())
            Log.d("SaveRecipe", "isRecipeSaved: ${_isRecipeSaved.value}")
            Log.d("SaveRecipe", "savedRecipeIds: ${profile?.savedRecipeIds}")
        }
    }

    fun checkIfRecipeInShoppingList(recipeId: String) {
        viewModelScope.launch {
            val loggedUserInfo = getCurrentLoggedUserInfoUseCase()
            val currentUserId = loggedUserInfo.id

            val profile = profileRepository.getProfileById(currentUserId)
            _isRecipeInShoppingList.value = profile?.shoppingListItems?.any { it.recipeId == recipeId } ?: false
            Log.d("ShoppingList", "isRecipeInShoppingList: ${_isRecipeInShoppingList.value}")
        }
    }

    fun addRecipeToShoppingList() {
        viewModelScope.launch {
            val currentRecipeId = _recipe.value?.id ?: return@launch
            val result = addRecipeToShoppingListUseCase(currentRecipeId)
            if (result is OperationResult.Success) {
                _isRecipeInShoppingList.value = true
                Log.d("ShoppingList", "Recipe added to shopping list!")
            } else if (result is OperationResult.Error) {
                Log.e("ShoppingList", "Error adding recipe to shopping list: ${result.message}")
            }
        }
    }
}

