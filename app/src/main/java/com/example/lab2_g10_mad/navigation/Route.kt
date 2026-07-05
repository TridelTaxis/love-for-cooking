package com.example.lab2_g10_mad.navigation

import com.example.lab2_g10_mad.ui.viewmodel.EditorMode
import kotlinx.serialization.Serializable

@Serializable
enum class PageContext {
    EDIT_PROFILE,
    EDIT_RECIPE,
    EXPLORE
}

@Serializable
enum class EditProfileContext{
    LOGGED,
    REGISTRATION
}

@Serializable
enum class PageType {
    CUISINE,
    INGREDIENT
}

@Serializable
data class CuisineIngredientSelectionPage(val context: PageContext, val pageType: PageType)

@Serializable data class ProfileRoute(val userId: String = "CURRENT_USER")

@Serializable data class EditProfileRoute(val editProfileContext: EditProfileContext)

@Serializable object NavigationPageRoute

@Serializable object SelectIngredient {}

@Serializable object SelectCuisine {}

@Serializable object ExploreScreen {}

@Serializable object ExploreResultScreen

@Serializable data class RecipeDetailRoute(val recipeId: String)

@Serializable data class RecipeEditorRoute(val sourceRecipeId: String = "", val mode: EditorMode) {}

@Serializable object IngredientSelectorRoute

@Serializable object HomeScreen

@Serializable object FavouriteOfTheWeekScreen

@Serializable object RecommendedRecipesScreen

@Serializable object LoginScreen

@Serializable object RegisterScreen

@Serializable object ExploreUsersScreen

@Serializable object NotificationsRoute

@Serializable object ShoppingListRoute

@Serializable object AuthGraph

@Serializable object HomeGraph

@Serializable object ProfileGraph{}
@Serializable object AuthenticationDialogRoute

@Serializable
enum class RecipeSource {
    HOME_RECOMMENDED,
    HOME_MOST_SAVED,
    PROFILE_CREATIONS,
    PROFILE_SAVED,
    PROFILE_DONE
}

@Serializable data class GetAllRecipesRoute(val title: String = "", val source: RecipeSource = RecipeSource.HOME_MOST_SAVED, val userId: String = "")

@Serializable object CameraRoute

@Serializable object CameraResultRoute