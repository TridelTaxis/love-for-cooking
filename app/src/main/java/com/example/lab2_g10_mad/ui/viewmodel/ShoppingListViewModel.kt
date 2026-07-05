package com.example.lab2_g10_mad.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab2_g10_mad.data.auth.AuthRepository
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.data.mapper.toUI
import com.example.lab2_g10_mad.domain.usecase.ClearShoppingListCheckedIngredientsUseCase
import com.example.lab2_g10_mad.domain.usecase.RemoveRecipeFromShoppingListUseCase
import com.example.lab2_g10_mad.ui.model.RecipeShoppingUI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ShoppingListViewModel @Inject constructor(
    private val profileRepository: ProfileRepository,
    private val authRepository: AuthRepository,
    private val removeRecipeFromShoppingListUseCase: RemoveRecipeFromShoppingListUseCase,
    private val clearShoppingListCheckedIngredientsUseCase: ClearShoppingListCheckedIngredientsUseCase
) : ViewModel() {

    private val _shoppingListState = MutableStateFlow<List<RecipeShoppingUI>>(emptyList())
    val shoppingListState: StateFlow<List<RecipeShoppingUI>> = _shoppingListState.asStateFlow()

    init {
        loadShoppingList()
    }

    fun loadShoppingList() {
        viewModelScope.launch {
            val currentUserId = authRepository.currentUserId ?: return@launch
            val profile = profileRepository.getProfileById(currentUserId) ?: return@launch
            
            _shoppingListState.value = profile.shoppingListItems.map { recipeShopping ->
                recipeShopping.toUI()
            }
        }
    }

    fun toggleRecipeExpanded(recipeId: String) {
        _shoppingListState.update { list ->
            list.map { recipe ->
                if (recipe.recipeId == recipeId) {
                    recipe.copy(isExpanded = !recipe.isExpanded)
                } else {
                    recipe
                }
            }
        }
    }

    fun toggleIngredientChecked(recipeId: String, ingredientId: String) {
        _shoppingListState.update { list ->
            list.map { recipe ->
                if (recipe.recipeId == recipeId) {
                    val updatedChecked = recipe.checkedIngredients.toMutableMap()
                    updatedChecked[ingredientId] = !(updatedChecked[ingredientId] ?: false)
                    recipe.copy(checkedIngredients = updatedChecked)
                } else {
                    recipe
                }
            }
        }
    }

    fun removeRecipeFromShoppingList(recipeId: String) {
        viewModelScope.launch {
            removeRecipeFromShoppingListUseCase(recipeId)
            loadShoppingList()
        }
    }

    fun clearSelectedIngredients() {
        viewModelScope.launch {
            clearShoppingListCheckedIngredientsUseCase(_shoppingListState.value)
            loadShoppingList()
        }
    }
}
