package com.example.lab2_g10_mad.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab2_g10_mad.domain.usecase.GetMostSavedRecipesUseCase
import com.example.lab2_g10_mad.domain.usecase.GetRecommendedForYouRecipesUseCase
import com.example.lab2_g10_mad.domain.usecase.GetYourFollowsRecipesUseCase
import com.example.lab2_g10_mad.ui.model.RecipeCard
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomePagePageState(
    val recommendedForYou: List<RecipeCard> = emptyList(),
    val mostSavedRecipes: List<RecipeCard> = emptyList(),
    val yourFollows: List<RecipeCard> = emptyList()
)

@HiltViewModel
class HomePageViewModel @Inject constructor(
    recommendedForYouRecipesUseCase: GetRecommendedForYouRecipesUseCase,
    mostSavedRecipesUseCase: GetMostSavedRecipesUseCase,
    getYourFollowsRecipesUseCase: GetYourFollowsRecipesUseCase
) : ViewModel() {
    val uiState: StateFlow<HomePagePageState> = combine(
        recommendedForYouRecipesUseCase(),
        mostSavedRecipesUseCase(),
        getYourFollowsRecipesUseCase()
    ) { recommended, mostSaved, yourFollows ->
        HomePagePageState(
            recommendedForYou = recommended,
            mostSavedRecipes = mostSaved,
            yourFollows = yourFollows
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HomePagePageState()
    )
}