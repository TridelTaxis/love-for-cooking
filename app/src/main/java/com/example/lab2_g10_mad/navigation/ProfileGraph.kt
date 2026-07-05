package com.example.lab2_g10_mad.navigation


import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.toRoute
import com.example.lab2_g10_mad.data.auth.AuthState
import com.example.lab2_g10_mad.domain.MediaPickerManager
import com.example.lab2_g10_mad.ui.screens.profile.EditProfilePage
import com.example.lab2_g10_mad.ui.screens.profile.ProfilePage
import com.example.lab2_g10_mad.ui.screens.shopping.ShoppingListScreen

import com.example.lab2_g10_mad.ui.viewmodel.AuthViewModel
import com.example.lab2_g10_mad.ui.viewmodel.EditProfileViewModel
import com.example.lab2_g10_mad.ui.viewmodel.ShoppingListViewModel
import com.example.lab2_g10_mad.ui.viewmodel.UserProfileViewModel
import com.example.lab2_g10_mad.utils.helper.findActivity
import kotlinx.coroutines.launch

fun NavGraphBuilder.profileGraph(
    navController: NavController,
    authVM: AuthViewModel
) {
    navigation<ProfileGraph> (
        startDestination = ProfileRoute(userId = "CURRENT_USER")
    ) {
        composable<ProfileRoute> { backEntry ->
            val authState by authVM.sessionState.collectAsStateWithLifecycle()
            val currentLoggedUserInfo by authVM.currentLoggedUserInfo.collectAsStateWithLifecycle()
            val showAuthDialog by authVM.showAuthDialog.collectAsStateWithLifecycle()
            val showLogoutDialog by authVM.showLogoutDialog.collectAsStateWithLifecycle()
            val uiEvent by authVM.uiEvent.collectAsStateWithLifecycle()
            val context = LocalContext.current

            ProtectedRoute(
                authState = authState,
                showDialog = showAuthDialog,
                uiEvent = uiEvent,
                onDismissDialog = authVM::dismissAuthDialog,
                onSignIn = { authVM.signIn(context.findActivity() ?: context) },
                onRequestLogin = { authVM.requestLogin() }
            ) {
                val userProfileViewModel: UserProfileViewModel = hiltViewModel()
                val args = backEntry.toRoute<ProfileRoute>()
                var profileRequestedId = args.userId
                if (profileRequestedId.isEmpty() || profileRequestedId == "CURRENT_USER") {
                    profileRequestedId = currentLoggedUserInfo.id
                }
                /*if (authState is AuthState.Authenticated) {
                    userProfileViewModel.checkIfProfileIsFollowed()
                    userProfileViewModel.getFollowersCount()
                }*/

                LaunchedEffect(profileRequestedId) {
                    if (profileRequestedId.isNotEmpty()) {
                        userProfileViewModel.loadProfile(profileRequestedId)
                    }
                }

                val profile by userProfileViewModel.profile.collectAsStateWithLifecycle()
                val isProfileFollowed by userProfileViewModel.isProfileFollowed.collectAsStateWithLifecycle()
                val followersCount by userProfileViewModel.followersCount.collectAsStateWithLifecycle()


                ProfilePage(
                    profile = profile,
                    isProfileFollowed = isProfileFollowed,
                    followersCount = followersCount,
                    onEditClick = {
                        navController.navigate(EditProfileRoute(EditProfileContext.LOGGED))
                    },
                    onClickRecipe = { navController.navigate(RecipeDetailRoute(it)) },
                    isMine = authState is AuthState.Authenticated && profileRequestedId == currentLoggedUserInfo.id,
                    onShoppingList = { navController.navigate(ShoppingListRoute) },
                    onLogout = {
                        authVM.logOut()
                        authVM.dismissLogoutDialog()
                        navController.navigate(LoginScreen) {
                            popUpTo(HomeScreen) {
                                inclusive = true
                            }
                        }
                               },
                    onBack = { navController.popBackStack() },
                    onFollowClick = {
                        userProfileViewModel.toggleFollow()
                    },
                    onClickViewAllCreations = {
                        navController.navigate(GetAllRecipesRoute("Profile creations", RecipeSource.PROFILE_CREATIONS, profileRequestedId))
                    },
                    onClickViewAllDone = {
                        navController.navigate(GetAllRecipesRoute("Make them again", RecipeSource.PROFILE_DONE, profileRequestedId))
                    },
                    onClickViewAllSaved = {
                        navController.navigate(GetAllRecipesRoute("Saved recipes", RecipeSource.PROFILE_SAVED, profileRequestedId))
                    },
                    showLogoutDialog = showLogoutDialog,
                    onLogoutRequest = { authVM.requestLogout() },
                    onLogoutDismiss = { authVM.dismissLogoutDialog() }
                )
            }
        }

        composable<EditProfileRoute> { backEntry ->
            val authState by authVM.sessionState.collectAsStateWithLifecycle()
            val showDialog by authVM.showAuthDialog.collectAsStateWithLifecycle()
            val uiEvent by authVM.uiEvent.collectAsStateWithLifecycle()
            val context = LocalContext.current

            ProtectedRoute(
                authState = authState,
                showDialog = showDialog,
                uiEvent = uiEvent,
                onDismissDialog = authVM::dismissAuthDialog,
                onSignIn = { authVM.signIn(context.findActivity() ?: context) },
                onRequestLogin = { authVM.requestLogin() }
            ) {
                val editProfileVM: EditProfileViewModel = hiltViewModel()
                val args = backEntry.toRoute<EditProfileRoute>()

                val onSave = editProfileVM::attemptSaveEdits
                val selectedIngredients by editProfileVM.selectedIngredients.collectAsStateWithLifecycle()
                val selectedCuisine by editProfileVM.selectedCuisine.collectAsStateWithLifecycle()
                val selectedDietaryNeeds by editProfileVM.selectableDietaryNeeds.collectAsStateWithLifecycle()
                val cookingRoles by editProfileVM.cookingRoles.collectAsStateWithLifecycle()
                val uiState by editProfileVM.uiState.collectAsStateWithLifecycle()


                LaunchedEffect(Unit) {
                    if (authVM.currentUserId?.isNotBlank() == true) {
                        editProfileVM.loadProfile(authVM.currentUserId)
                    }
                }

                LaunchedEffect(uiState.isSavingSuccess) {
                    if (uiState.isSavingSuccess) {
                        when(args.editProfileContext) {
                            EditProfileContext.LOGGED -> navController.popBackStack()
                            EditProfileContext.REGISTRATION -> navController.navigate(HomeScreen)
                        }
                    }
                }

                LaunchedEffect(Unit) {
                    editProfileVM.observeCameraResults()
                }

                val resourceManager = editProfileVM.mediaResultManager

                val mediaPickerManager = remember(resourceManager) {
                    MediaPickerManager(resourceManager)
                }


                mediaPickerManager.RegisterPicker()

                EditProfilePage(
                    onBack = { navController.popBackStack() },
                    selectedCuisine = selectedCuisine,
                    selectedIngredients = selectedIngredients,
                    selectedDietaryNeeds = selectedDietaryNeeds,
                    cookingRoles = cookingRoles,
                    onCuisineMoreClick = {
                        navController.navigate(
                            CuisineIngredientSelectionPage(
                                context = PageContext.EDIT_PROFILE,
                                pageType = PageType.CUISINE
                            )
                        )
                    },
                    onIngredientMoreClick = {
                        navController.navigate(
                            CuisineIngredientSelectionPage(
                                context = PageContext.EDIT_PROFILE,
                                pageType = PageType.INGREDIENT
                            )
                        )
                    },
                    onSave = onSave,
                    onChangeTag = editProfileVM::updateTag,
                    onChangeFullName = editProfileVM::updateEditableFullName,
                    onChangeDescription = editProfileVM::updateDescription,
                    onRemoveCuisineChip = { cuisineChip -> editProfileVM.removeCuisineFromEditing(cuisineChip.id) },
                    onRemoveIngredientChip = { ingredientChip -> editProfileVM.removeIngredientFromEditing(ingredientChip.id) },
                    onToggleDietaryNeed = editProfileVM::toggleDietaryNeed,
                    uiState = uiState,
                    onToggleCookingRole = editProfileVM::updateCommittedCookingRole,
                    onCameraClick = {
                        navController.navigate(CameraRoute)
                    },
                    onTogglePopUpPhoto = {
                        editProfileVM.togglePopUpPhoto()
                    },
                    onGalleryClick = {
                        mediaPickerManager.launchGallery()
                    }
                )
            }
        }
    }

    composable<ShoppingListRoute> {
        val shoppingListViewModel: ShoppingListViewModel = hiltViewModel()
        val shoppingListState by shoppingListViewModel.shoppingListState.collectAsStateWithLifecycle()
        ShoppingListScreen(
            onBack = { navController.popBackStack() },
            shoppingListState = shoppingListState,
            onRecipeImageClick = { navController.navigate(RecipeDetailRoute(it)) },
            toggleRecipeExpanded = shoppingListViewModel::toggleRecipeExpanded,
            toggleIngredientChecked = shoppingListViewModel::toggleIngredientChecked,
            clearSelectedIngredients = shoppingListViewModel::clearSelectedIngredients,
            removeRecipeFromShoppingList = shoppingListViewModel::removeRecipeFromShoppingList
        )
    }
}