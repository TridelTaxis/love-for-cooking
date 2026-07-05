package com.example.lab2_g10_mad.navigation

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.lab2_g10_mad.ui.screens.homepage.FavouritesOfTheWeekScreen
import com.example.lab2_g10_mad.ui.screens.homepage.HomeScreen
import com.example.lab2_g10_mad.ui.screens.homepage.RecommendedRecipesScreen
import com.example.lab2_g10_mad.ui.viewmodel.HomePageViewModel
import com.example.lab2_g10_mad.ui.screens.notifications.NotificationsPage
import com.example.lab2_g10_mad.ui.viewmodel.NotificationViewModel
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle


fun NavGraphBuilder.homeGraph(navController: NavController) {
    navigation<HomeGraph>(startDestination = HomeScreen) {
        composable<HomeScreen> {
            val homePageVM: HomePageViewModel = hiltViewModel()
            val uiState by homePageVM.uiState.collectAsStateWithLifecycle()

            HomeScreen(
                recommendedForYouRecipes = uiState.recommendedForYou,
                mostSavedRecipes = uiState.mostSavedRecipes,
                yourFollows = uiState.yourFollows,
                onRecommended = {
                    navController.navigate(GetAllRecipesRoute("Recommended For You", RecipeSource.HOME_RECOMMENDED))
                },
                onMostSaved = {
                    navController.navigate(GetAllRecipesRoute("Most Saved", RecipeSource.HOME_MOST_SAVED))
                },
                onRecipeClick = {
                    navController.navigate(RecipeDetailRoute(it))
                },
                onNotification = {
                    navController.navigate(NotificationsRoute)
                }
            )
        }

        composable<FavouriteOfTheWeekScreen> {
            FavouritesOfTheWeekScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable<RecommendedRecipesScreen> {
            RecommendedRecipesScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable<NotificationsRoute> {
            val notificationVM: NotificationViewModel = hiltViewModel()

            //LaunchedEffect(Unit) {
             //   notificationVM.loadNotifications(SessionManager.currentUserId ?: "")
          //  }

            val notifications by notificationVM.filteredNotifications.collectAsStateWithLifecycle()
            val selectedFilter by notificationVM.selectedFilter.collectAsStateWithLifecycle()

            NotificationsPage(
                notifications = notifications,
                selectedFilter = selectedFilter,
                onFilterSelected = { notificationVM.onFilterSelected(it) },
                onBack = { navController.popBackStack() },
                onRecipeClick = { recipeId ->
                    navController.navigate(RecipeDetailRoute(recipeId = recipeId))
                }

            )
        }
    }
}