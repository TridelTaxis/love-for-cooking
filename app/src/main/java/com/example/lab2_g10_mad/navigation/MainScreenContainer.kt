package com.example.lab2_g10_mad.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hasRoute
import com.example.lab2_g10_mad.domain.usecase.MarkNotificationAsDeliveredUseCase
import com.example.lab2_g10_mad.ui.components.BottomNavBar
import com.example.lab2_g10_mad.ui.components.notificationBanner.InAppNotificationBanner
import com.example.lab2_g10_mad.ui.viewmodel.MainViewModel
import com.example.lab2_g10_mad.ui.viewmodel.NotificationPopupState

@Composable
fun MainScreenContainer() {
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val mainViewModel: MainViewModel = hiltViewModel()
    val popupState by mainViewModel.popupState.collectAsStateWithLifecycle()

    val bottomBarRoutes = listOf(
        HomeScreen::class,
        ExploreScreen::class,
        ExploreUsersScreen::class,
        ProfileRoute::class,
        RecipeDetailRoute::class,
        RecipeEditorRoute::class
    )

    val showBottomBar = currentDestination?.let {
        dest -> bottomBarRoutes.any {
            routeClass -> dest.hasRoute(routeClass)
        }
    } ?: false

    Box(modifier = Modifier.fillMaxSize()) {

        Scaffold(
            bottomBar = {
                if (showBottomBar) {
                    BottomNavBar(navController, currentDestination)
                }
            }
        ) { paddingValues ->
            val modifier = if (showBottomBar) {
                Modifier.padding(bottom = paddingValues.calculateBottomPadding())
            } else {
                Modifier
            }

            AppNavGraph(navController, modifier)
        }

        // 3. BANNER NOTIFICA FLUTTUANTE (Non-coprente e Swipeable)
        AnimatedVisibility(
            visible = popupState !is NotificationPopupState.Hidden,
            // Animazione di comparsa dall'alto (slide down) e dissolvenza
            enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut(),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding() // Evita di sovrapporsi all'orologio/icone di sistema
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            InAppNotificationBanner(
                state = popupState,
                onDismiss = { mainViewModel.dismissPopup() },
                onClick = {
                    when (val state = popupState) {
                        is NotificationPopupState.Single -> {
                            mainViewModel.markNotificationsAsRead(listOf(state.notification.id))
                            state.notification.recipe.recipeId.let { id ->
                                navController.navigate(RecipeDetailRoute(recipeId = id))
                            }
                        }
                        is NotificationPopupState.Summary -> {
                            mainViewModel.markNotificationsAsRead(state.notificationIds)
                            navController.navigate(NotificationsRoute)
                        }
                        else -> {}
                    }
                    mainViewModel.dismissPopup() // Chiude il banner dopo il click
                }
            )
        }
    }
}