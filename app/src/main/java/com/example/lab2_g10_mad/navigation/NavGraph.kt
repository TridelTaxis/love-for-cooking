package com.example.lab2_g10_mad.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.lab2_g10_mad.data.auth.AuthState
import com.example.lab2_g10_mad.data.mapper.toUI
import com.example.lab2_g10_mad.ui.`interface`.SelectableItem
import com.example.lab2_g10_mad.ui.screens.CuisineIngredientSelectorScreen
import com.example.lab2_g10_mad.ui.screens.GetAllRecipesScreen
import com.example.lab2_g10_mad.ui.screens.recipe.RecipeDetailScreen
import com.example.lab2_g10_mad.ui.screens.exploreScreen.ExploreResultsScreen
import com.example.lab2_g10_mad.ui.screens.exploreScreen.ExploreScreen
import com.example.lab2_g10_mad.ui.screens.recipe.RecipeEditorScreen
import com.example.lab2_g10_mad.ui.viewmodel.AuthViewModel
import com.example.lab2_g10_mad.ui.viewmodel.EditorMode
import com.example.lab2_g10_mad.ui.viewmodel.ExploreRecipesViewModel
import com.example.lab2_g10_mad.ui.viewmodel.HomePageViewModel
import com.example.lab2_g10_mad.ui.viewmodel.RecipeEditorViewModel
import com.example.lab2_g10_mad.ui.viewmodel.RecipeViewModel
import com.example.lab2_g10_mad.ui.viewmodel.UserProfileViewModel
import com.example.lab2_g10_mad.ui.model.RecipeCard
import com.example.lab2_g10_mad.ui.components.authDialogs.AuthDialog
import com.example.lab2_g10_mad.utils.helper.findActivity
import androidx.compose.ui.platform.LocalContext
import com.example.lab2_g10_mad.ui.screens.camera.CameraResultScreen
import com.example.lab2_g10_mad.ui.screens.camera.CameraScreen
import com.example.lab2_g10_mad.ui.viewmodel.CameraViewModel
import com.example.lab2_g10_mad.ui.viewmodel.EditProfileViewModel
import com.example.lab2_g10_mad.domain.MediaPickerManager
import com.example.lab2_g10_mad.ui.model.RecipeUI
import com.example.lab2_g10_mad.ui.viewmodel.CameraTarget


@Composable
fun AppNavGraph(
        navController: NavHostController,
        modifier: Modifier
) {

    val authVM: AuthViewModel = hiltViewModel()
    val authState by authVM.sessionState.collectAsStateWithLifecycle()
    val showDialog by authVM.showAuthDialog.collectAsStateWithLifecycle()
    val uiEvent by authVM.uiEvent.collectAsStateWithLifecycle()
    val context = LocalContext.current


    NavHost(
        navController = navController,
        startDestination = AuthGraph,
        modifier,
        enterTransition = { fadeIn(animationSpec = tween(durationMillis = 300)) },
        exitTransition  = { fadeOut(animationSpec = tween(durationMillis = 300)) },
        popEnterTransition = { fadeIn(animationSpec = tween(durationMillis = 300)) },
        popExitTransition  = { fadeOut(animationSpec = tween(durationMillis = 300)) },
        ) {

        homeGraph(navController)
        authGraph(navController, authVM)
        profileGraph(navController, authVM)

        composable<CuisineIngredientSelectionPage> { backEntry ->
            val args = backEntry.toRoute<CuisineIngredientSelectionPage>()

            val elementList: List<SelectableItem>
            val onSaveAction: () -> Unit
            val onToggleAction: (String) -> Unit
            val onBackAction: () -> Unit
            val onQueryChange: (String) -> Unit
            val ingredientCuisineQuery: String

            when (args.context) {
                PageContext.EDIT_PROFILE -> {
                    val profileBackStackEntry = remember(backEntry) { navController.getBackStackEntry<EditProfileRoute>() }
                    val editProfileVM: EditProfileViewModel = hiltViewModel(profileBackStackEntry)

                    onQueryChange = editProfileVM::onQueryChange
                    ingredientCuisineQuery =
                        editProfileVM.uiState.collectAsStateWithLifecycle().value.ingredientCuisineQuery

                    if (args.pageType == PageType.INGREDIENT) {
                        elementList =
                            editProfileVM.selectableIngredients.collectAsStateWithLifecycle().value
                        onToggleAction = editProfileVM::toggleIngredientDraft
                        onSaveAction = editProfileVM::confirmIngredientSelection
                        onBackAction = editProfileVM::resetIngredientDraft
                    } else {
                        elementList =
                            editProfileVM.selectableCuisine.collectAsStateWithLifecycle().value
                        onToggleAction = editProfileVM::toggleCuisineDraft
                        onSaveAction = editProfileVM::confirmCuisineSelection
                        onBackAction = editProfileVM::resetCuisineDraft
                    }
                }

                PageContext.EXPLORE -> {
                    val exploreBackStackEntry =
                        remember(backEntry) { navController.getBackStackEntry<ExploreScreen>() }
                    val exploreViewModel: ExploreRecipesViewModel =
                        hiltViewModel(exploreBackStackEntry)

                    onQueryChange = exploreViewModel::onQueryChange
                    ingredientCuisineQuery =
                        exploreViewModel.uiState.collectAsStateWithLifecycle().value.ingredientCuisineQuery

                    if (args.pageType == PageType.INGREDIENT) {
                        elementList =
                            exploreViewModel.selectableIngredients.collectAsStateWithLifecycle().value
                        onToggleAction = exploreViewModel::toggleIngredientDraft
                        onSaveAction = exploreViewModel::confirmIngredientSelection
                        onBackAction = exploreViewModel::resetIngredientDraft
                    } else {
                        elementList =
                            exploreViewModel.selectableCuisine.collectAsStateWithLifecycle().value
                        onToggleAction = exploreViewModel::toggleCuisineDraft
                        onSaveAction = exploreViewModel::confirmCuisineSelection
                        onBackAction = exploreViewModel::resetCuisineDraft
                    }
                }

                PageContext.EDIT_RECIPE -> {
                    val editBackStackEntry =
                        remember(backEntry) { navController.getBackStackEntry<RecipeEditorRoute>() }
                    val editorVM: RecipeEditorViewModel = hiltViewModel(editBackStackEntry)

                    onQueryChange = editorVM::onQueryChange
                    ingredientCuisineQuery =
                        editorVM.uiState.collectAsStateWithLifecycle().value.ingredientCuisineQuery

                    if (args.pageType == PageType.INGREDIENT) {
                        elementList =
                            editorVM.selectableIngredients.collectAsStateWithLifecycle().value
                        onToggleAction = editorVM::toggleIngredientDraft
                        onSaveAction = editorVM::confirmIngredientSelection
                        onBackAction = editorVM::resetIngredientDraft
                    } else {
                        elementList =
                            editorVM.selectableCuisine.collectAsStateWithLifecycle().value
                        onToggleAction = editorVM::toggleCuisineDraft
                        onSaveAction = editorVM::confirmCuisineSelection
                        onBackAction = editorVM::resetCuisineDraft
                    }
                }
            }

            CuisineIngredientSelectorScreen(
                elementList = elementList,
                onToggle = onToggleAction,
                onSave = {
                    onSaveAction()
                    navController.popBackStack()
                },
                onBack = {
                    onBackAction()
                    navController.popBackStack()
                },
                onQueryChange = onQueryChange,
                query = ingredientCuisineQuery

            )
        }

        composable<ExploreResultScreen> { backEntry ->

            val exploreBackStackEntry = remember(backEntry) {
                navController.getBackStackEntry<ExploreScreen>()
            }
            val exploreViewModel: ExploreRecipesViewModel = hiltViewModel(exploreBackStackEntry)

            val state by exploreViewModel.uiState.collectAsStateWithLifecycle()

            val selectedDietaryNeeds by exploreViewModel.selectedDietaryNeeds.collectAsStateWithLifecycle()

            val selectedIngredients by exploreViewModel.selectedIngredients.collectAsStateWithLifecycle()

            val selectedCuisines by exploreViewModel.selectedCuisines.collectAsStateWithLifecycle()

            val recipes by exploreViewModel.recipes.collectAsStateWithLifecycle()

            ExploreResultsScreen(
                state = state,
                recipes = recipes,
                selectedCuisines = selectedCuisines,
                selectedIngredients = selectedIngredients,
                selectedDietaryNeeds = selectedDietaryNeeds,

                onSearchChanged = { query ->
                    exploreViewModel.onSearchQueryChanged(query)
                },
                onRemoveCuisine = { cuisineId ->
                    exploreViewModel.removeCuisineFromEditing(cuisineId)
                },
                onRemoveIngredient = { ingredientId ->
                    exploreViewModel.removeIngredientFromEditing(ingredientId)
                },
                onRemoveDiet = { dietId ->
                    exploreViewModel.toggleDietaryNeed(dietId)
                },
                onClearAll = {
                    exploreViewModel.onResetFilters()
                },
                onBack = {
                    exploreViewModel.onResetFilters()
                    navController.popBackStack()
                },
                onRecipeClick = { recipeId ->
                    navController.navigate(
                        RecipeDetailRoute(
                            recipeId = recipeId
                        )
                    )
                }
            )
        }
        composable<ExploreScreen> {
            val exploreViewModel: ExploreRecipesViewModel = hiltViewModel()

            val state by exploreViewModel.uiState.collectAsStateWithLifecycle()
            val selectedCuisines by exploreViewModel.selectedCuisines.collectAsStateWithLifecycle()
            val selectedIngredients by exploreViewModel.selectedIngredients.collectAsStateWithLifecycle()
            val selectableDietaryNeed by exploreViewModel.selectableDietaryNeeds.collectAsStateWithLifecycle()

            ExploreScreen(
                state = state,
                selectedIngredients = selectedIngredients,
                selectedCuisines = selectedCuisines,
                selectableDietaryNeed = selectableDietaryNeed,

                onNavigateToResults = {
                    exploreViewModel.fetchRecipes()
                    navController.navigate(ExploreResultScreen)
                },
                onNavigateToCuisineSelector = {
                    navController.navigate(
                        route = CuisineIngredientSelectionPage(
                            context = PageContext.EXPLORE,
                            pageType = PageType.CUISINE
                        )
                    )
                },
                onNavigateToIngredientSelector = {
                    navController.navigate(
                        route = CuisineIngredientSelectionPage(
                            context = PageContext.EXPLORE,
                            pageType = PageType.INGREDIENT
                        )
                    )
                },

                onSearchQueryChanged = { query ->
                    exploreViewModel.onSearchQueryChanged(query)
                },
                onSearchActivated = {
                    exploreViewModel.onSearchActivated()
                },
                onRemoveCuisineChip = { item ->
                    exploreViewModel.removeCuisineFromEditing(item.id)
                },
                onRemoveIngredientChip = { item ->
                    exploreViewModel.removeIngredientFromEditing(item.id)
                },
                onToggleDietaryNeed = { dietId ->
                    exploreViewModel.toggleDietaryNeed(dietId)
                },
                onCostSelected = { costRange ->
                    exploreViewModel.onCostRangeSelected(costRange)
                },
                onDifficultySelected = { difficulty ->
                    exploreViewModel.onDifficultySelected(difficulty)
                },
                onCourseSelected = { courseType ->
                    exploreViewModel.onCourseSelected(courseType)
                },
                onResetFilters = {
                    exploreViewModel.onResetFilters()
                },
                onErrorDismissed = {
                    exploreViewModel.onErrorDismissed()
                }
            )
        }

        composable<RecipeEditorRoute> { backStackEntry ->
            ProtectedRoute(
                authState = authState,
                showDialog = showDialog,
                uiEvent = uiEvent,
                onDismissDialog = authVM::dismissAuthDialog,
                onSignIn = { authVM.signIn(context.findActivity() ?: context) },
                onRequestLogin = { authVM.requestLogin() }
            ) {
                val routeArgs = backStackEntry.toRoute<RecipeEditorRoute>()
                val editorVM: RecipeEditorViewModel = hiltViewModel()

                val selectedIngredients by editorVM.selectedIngredients.collectAsStateWithLifecycle()
                val selectedCuisines by editorVM.selectedCuisine.collectAsStateWithLifecycle()
                val selectedDietaryNeeds by editorVM.selectableDietaryNeeds.collectAsStateWithLifecycle()

                val uiState by editorVM.uiState.collectAsStateWithLifecycle()

                LaunchedEffect(routeArgs) {
                    when (routeArgs.mode) {
                        EditorMode.CREATE -> editorVM.startCreate()
                        EditorMode.EDIT -> editorVM.startEdit(routeArgs.sourceRecipeId)
                        EditorMode.REMIX -> editorVM.startRemix(routeArgs.sourceRecipeId)
                    }
                }

                LaunchedEffect(Unit) {
                    editorVM.observeCameraResults()
                }

                val resourceManager = editorVM.mediaResultManager
                val mediaPickerManager = remember(resourceManager) {
                    MediaPickerManager(resourceManager)
                }
                mediaPickerManager.RegisterPicker()

                RecipeEditorScreen(
                    onBack = {
                        navController.popBackStack()
                    },
                    onAttemptSave = { onSuccess ->
                        editorVM.attemptSaveEdits(onSuccess)
                    },
                    onDone = {
                        navController.popBackStack() // clears the stack after successfully saving, enables deletion of the viewmodel object
                        if (routeArgs.mode == EditorMode.EDIT && routeArgs.sourceRecipeId.isNotEmpty()) {
                            navController.navigate(RecipeDetailRoute(routeArgs.sourceRecipeId))
                        } else {
                            navController.navigate(ProfileRoute())
                        }
                    },
                    state = uiState,
                    selectedIngredients = selectedIngredients,
                    selectedCuisines = selectedCuisines,
                    selectedDietaryNeeds = selectedDietaryNeeds,
                    onAddMoreCuisine = { // TODO maybe refactor as nested graph
                        navController.navigate(
                            route = CuisineIngredientSelectionPage(
                                context = PageContext.EDIT_RECIPE,
                                pageType = PageType.CUISINE,
                            )
                        )
                    },
                    onAddMoreIngredient = { // TODO maybe refactor as nested graph
                        navController.navigate(
                            route = CuisineIngredientSelectionPage(
                                context = PageContext.EDIT_RECIPE,
                                pageType = PageType.INGREDIENT,
                            )
                        )
                    },
                    onUpdateIngredientQuantity = editorVM::updateIngredientQuantity,
                    onUpdateImage = {
                        editorVM.setCameraTarget(CameraTarget.MainRecipePhoto)
                    },
                    onCameraClick = {
                        navController.navigate(CameraRoute)
                    },
                    onGalleryClick = {
                        mediaPickerManager.launchGallery()
                    },
                    onTogglePopUpPhoto = {
                        editorVM.togglePopUpPhoto()
                    },
                    onUpdateTitle = editorVM::updateTitle,
                    onUpdatePrepTime = editorVM::updatePrepTime,
                    onUpdateServings = editorVM::updateServings,
                    onUpdateCost = editorVM::updateCost,
                    onUpdateDifficulty = editorVM::updateDifficulty,
                    onUpdateCourseType = editorVM::updateCourseType,
                    onRemoveIngredient = editorVM::removeIngredientFromEditing,
                    onRemoveCuisine = editorVM::removeCuisineFromEditing,
                    onToggleDietaryNeed = editorVM::toggleDietaryNeed,
                    onUpdateChefSecret = editorVM::updateChefSecret,
                    onUpdateStepDescription = editorVM::updateStepDescription,
                    onUpdateStepImage = { index ->
                        editorVM.setCameraTarget(CameraTarget.EditCookingStep(index))
                    },
                    onAddStep = editorVM::addStep,
                    onDelete = {
                        editorVM.deleteRecipe {
                            navController.navigate(ProfileRoute()) {
                                popUpTo(HomeGraph) { inclusive = false }
                            }
                        }
                    }
                )

                if (uiState.saveError) {
                    AlertDialog(
                        onDismissRequest = { editorVM.setSaveError(false) },
                        title = { Text("Error") },
                        text = { Text("Something went wrong") },
                        confirmButton = {
                            TextButton(onClick = { editorVM.setSaveError(false) }) {
                                Text("OK")
                            }
                        }
                    )
                }
            }
        }
        composable<RecipeDetailRoute> { backStackEntry ->
            val routeArgs = backStackEntry.toRoute<RecipeDetailRoute>()
            val recipeId = routeArgs.recipeId
            val recipeVM: RecipeViewModel = hiltViewModel()

            LaunchedEffect(recipeId) {
                recipeVM.getRecipe(recipeId)
                if (authState is AuthState.Authenticated) {
                    recipeVM.checkIfRecipeSaved(recipeId)
                    recipeVM.checkIfRecipeInShoppingList(recipeId)
                }
            }
            val recipe by recipeVM.recipe.collectAsStateWithLifecycle()
            val recipeOwnerId = recipe?.recipeOwner?.id

            val isRecipeSaved by recipeVM.isRecipeSaved.collectAsStateWithLifecycle()
            val hasCompletedRecipe by recipeVM.hasCompletedRecipe.collectAsStateWithLifecycle()
            val isRecipeInShoppingList by recipeVM.isRecipeInShoppingList.collectAsStateWithLifecycle()
            val reviewEditorState by recipeVM.reviewEditorState.collectAsStateWithLifecycle()

            val sessionState by authVM.sessionState.collectAsStateWithLifecycle()

            // Set up MediaPickerManager for review photos
            LaunchedEffect(Unit) {
                recipeVM.observeMediaResults()
            }

            val resourceManager = recipeVM.mediaResultManager
            val mediaPickerManager = remember(resourceManager) {
                MediaPickerManager(resourceManager)
            }
            mediaPickerManager.RegisterPicker()

            RecipeDetailScreen(
                recipeId = routeArgs.recipeId,
                recipe = recipe?.toUI() ?: RecipeUI(),
                onBack = {
                    navController.popBackStack()
                },
                onEditClick = {
                    navController.navigate(
                        route = RecipeEditorRoute(
                            sourceRecipeId = routeArgs.recipeId,
                            mode = EditorMode.EDIT
                        )
                    )
                },
                onRemixClick = {
                    if (sessionState is AuthState.Authenticated) {
                        navController.navigate(
                            route = RecipeEditorRoute(
                                sourceRecipeId = routeArgs.recipeId,
                                mode = EditorMode.REMIX
                            )
                        )
                    }
                    else{
                        authVM.requestLogin()
                    }
                },
                onAuthorClick = {
                    if (sessionState is AuthState.Authenticated) {
                        recipe?.toUI()?.ownerId?.let { ownerId ->
                            navController.navigate(ProfileRoute(userId = ownerId))
                        }
                    }else{
                        authVM.requestLogin()
                    }
                },

                isMine = authState is AuthState.Authenticated && authVM.currentUserId == recipe?.toUI()?.ownerId,
                onSaveClick = {
                    if (sessionState is AuthState.Authenticated) { // auth check
                        recipeVM.saveOrUnsaveRecipe()
                    } else {
                        authVM.requestLogin()
                    }
                },
                isRecipeSaved = isRecipeSaved,
                onDoneClick = {
                    if (sessionState is AuthState.Authenticated) { // auth check
                        recipeVM.setRecipeAsCompleted(routeArgs.recipeId)
                    } else {
                        authVM.requestLogin()
                    }
                },
                hasCompletedRecipe = hasCompletedRecipe,
                isRecipeInShoppingList = isRecipeInShoppingList,
                onAddToShoppingList = {
                    if (sessionState is AuthState.Authenticated) {
                        recipeVM.addRecipeToShoppingList()
                    }
                    else{
                        authVM.requestLogin()
                    }
                },
                reviewEditorState = reviewEditorState,
                onWriteReviewClick = {
                    if (sessionState is AuthState.Authenticated) { // auth check
                        if (hasCompletedRecipe) {
                            recipeVM.startWriteReview()
                        }
                    } else {
                        authVM.requestLogin()
                    }
                },
                onReviewSubmit = { score, description, photoList ->
                    recipeVM.updateReviewScore(score)
                    recipeVM.updateReviewDescription(description)
                    // Photos are already in ViewModel state via addReviewPhoto,
                    // no need to re-add them here
                    recipeVM.submitReview(recipeId)
                },
                onReviewPanelClose = { recipeVM.closeReviewEditor() },
                // Photo management callbacks
                onAddPhotoClick = { recipeVM.toggleReviewPhotoPopUp() },
                onRemovePhoto = { index -> recipeVM.removeReviewPhoto(index) },
                onCameraClick = {
                    navController.navigate(CameraRoute)
                },
                onGalleryClick = {
                    mediaPickerManager.launchGallery()
                },
                onDismissPhotoPopUp = { recipeVM.toggleReviewPhotoPopUp() },
            )

            if (showDialog) {
                AuthDialog(
                    uiEvent = uiEvent,
                    onDismiss = authVM::dismissAuthDialog,
                    onSignIn = { authVM.signIn(context.findActivity() ?: context) },
                    message = "You need to login to access this functionality"
                )
            }
        }
        composable<GetAllRecipesRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<GetAllRecipesRoute>()

            val recipes = when (route.source) {
                RecipeSource.HOME_RECOMMENDED, RecipeSource.HOME_MOST_SAVED -> {
                    val homePageVM: HomePageViewModel = hiltViewModel()
                    val uiState by homePageVM.uiState.collectAsStateWithLifecycle()
                    if (route.source == RecipeSource.HOME_RECOMMENDED)
                        uiState.recommendedForYou
                    else
                        uiState.mostSavedRecipes
                }
                RecipeSource.PROFILE_CREATIONS, RecipeSource.PROFILE_SAVED, RecipeSource.PROFILE_DONE -> {
                    val userProfileViewModel: UserProfileViewModel = hiltViewModel()
                    LaunchedEffect(route.userId) {
                        userProfileViewModel.loadProfile(route.userId)
                    }
                    val profile by userProfileViewModel.profile.collectAsStateWithLifecycle()
                    when (route.source) {
                        RecipeSource.PROFILE_CREATIONS -> profile?.postedRecipes ?: emptyList()
                        RecipeSource.PROFILE_SAVED -> profile?.savedRecipes ?: emptyList()
                        RecipeSource.PROFILE_DONE -> profile?.doneRecipes ?: emptyList()
                        else -> emptyList()
                    }
                }
            }

            GetAllRecipesScreen(
                onBackClick = { navController.popBackStack() },
                onRecipeClick = { recipeId ->
                    navController.navigate(RecipeDetailRoute(recipeId))
                },
                title = route.title,
                recipes = recipes
            )
        }
        composable<CameraRoute> {
            val cameraViewModel: CameraViewModel = hiltViewModel()
            val cameraUiState by cameraViewModel.uiState.collectAsStateWithLifecycle()

            CameraScreen(
                uiState = cameraUiState,
                onPermissionResult = { isGranted ->
                    cameraViewModel.onPermissionResult(isGranted)
                },
                takePhoto = { context, lifecycleController ->
                    cameraViewModel.takePhoto(context, lifecycleController)
                },
                onSwapCamera = {
                    cameraViewModel.swapCamera()
                },
                onToggleFlash = {
                    cameraViewModel.toggleFlash()
                },
                onNavigateToResult = {
                    navController.navigate(CameraResultRoute)
                }
            )
        }
        composable<CameraResultRoute> { backEntry ->
            val cameraBackStackEntry = remember(backEntry) {
                navController.getBackStackEntry<CameraRoute>()
            }
            val cameraViewModel: CameraViewModel = hiltViewModel(cameraBackStackEntry)
            val cameraUiState by cameraViewModel.uiState.collectAsStateWithLifecycle()

            CameraResultScreen(
                uiState = cameraUiState,
                onRejectPhoto = {
                    cameraViewModel.rejectPhoto()
                    navController.popBackStack()
                },
                onConfirmPhoto = { uri ->
                    cameraViewModel.dispatchPhoto(uri)
                    navController.popBackStack<CameraRoute>(inclusive = true)
                }
            )
        }
    }
}
