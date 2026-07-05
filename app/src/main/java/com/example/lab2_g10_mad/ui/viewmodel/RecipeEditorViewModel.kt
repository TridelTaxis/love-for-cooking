package com.example.lab2_g10_mad.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab2_g10_mad.data.mapper.toDomain
import com.example.lab2_g10_mad.data.mapper.toIngredientWithQuantity
import com.example.lab2_g10_mad.data.mapper.toUIModel
import com.example.lab2_g10_mad.data.repository.CuisineRepository
import com.example.lab2_g10_mad.data.repository.DietaryNeedRepository
import com.example.lab2_g10_mad.data.repository.IngredientRepository
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import com.example.lab2_g10_mad.domain.NotificationManager
import com.example.lab2_g10_mad.domain.model.CookingStep
import com.example.lab2_g10_mad.domain.model.CostRange
import com.example.lab2_g10_mad.domain.model.CourseType
import com.example.lab2_g10_mad.domain.model.Difficulty
import com.example.lab2_g10_mad.domain.model.Recipe
import com.example.lab2_g10_mad.domain.model.RecipeOwner
import com.example.lab2_g10_mad.domain.usecase.DeleteRecipeUseCase
import com.example.lab2_g10_mad.domain.usecase.GetCurrentLoggedUserInfoUseCase
import com.example.lab2_g10_mad.domain.usecase.GetRecipeUseCase
import com.example.lab2_g10_mad.domain.usecase.PostRecipeUseCase
import com.example.lab2_g10_mad.domain.util.OperationResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.lab2_g10_mad.domain.MediaResultManager
import kotlin.collections.toSet

// --- Enums and State Data ---

enum class EditorMode {
    CREATE,
    EDIT,
    REMIX
}

sealed interface CameraTarget {
    object MainRecipePhoto : CameraTarget
    object NewCookingStep : CameraTarget
    data class EditCookingStep(val stepIndex: Int) : CameraTarget
}

data class RecipeEditorState(

    val mode: EditorMode = EditorMode.CREATE,
    val sourceDomainId: String = "",
    val cameraTarget: CameraTarget? = null,
    val isPopUpPhotoOpen: Boolean = false,

    val isLoading: Boolean = false,
    var saveError: Boolean = false,
    // error states
    var titleError: Boolean = false,
    var imageError: Boolean = false,
    var prepTimeError: Boolean = false,
    var ingredientError: Boolean = false,
    var stepError: Boolean = false,
    var remixError: Boolean = false,

    // actual editable fields
    val editableTitle: String = "",
    val editableImageUrl: String = "",
    // recipe stats
    val editablePrepTime: Int = 0,
    val editableServings: Int = 1,
    val editableDifficulty: Difficulty = Difficulty.EASY,
    val editableCost: CostRange = CostRange.LOW,
    val editableCourseType: CourseType = CourseType.MAIN_COURSE,

    val editableChefSecret: String = "",
    val editableSteps: List<CookingStep> = listOf(CookingStep(description = "", imageURL = "")),


    //Suspended state that show what the user selected so far but are not still saved in the db
    val committedIngredientIds: Set<String> = emptySet(),
    //suspended state that show what the user selected in the view all page, but are not saved still
    val draftIngredientIds: Set<String> = emptySet(),
    // Map: IngredientId -> Quantity
    val ingredientQuantities: Map<String, Int> = emptyMap(),

    //Suspended state that show what the user selected so far but are not still saved in the db
    val committedCuisineIds: Set<String> = emptySet(),
    //suspended state that show what the user selected in the view all page, but are not saved still
    val draftCuisineIds: Set<String> = emptySet(),

    val committedDietaryNeedIds: Set<String> = emptySet(),

    val ingredientCuisineQuery: String = "",
    val prevOwnerId: String = ""
)

@HiltViewModel
class RecipeEditorViewModel @Inject constructor(
    private val recipeRepository: RecipeRepository,
    private val getRecipeUseCase: GetRecipeUseCase,
    private val postRecipeUseCase: PostRecipeUseCase,
    private val deleteRecipeUseCase: DeleteRecipeUseCase,
    private val getCurrentLoggedUserInfoUseCase: GetCurrentLoggedUserInfoUseCase,
    private val cuisineRepository: CuisineRepository,
    private val ingredientRepository: IngredientRepository,
    private val dietaryNeedRepository: DietaryNeedRepository,
    private val notificationManager: NotificationManager,
    val mediaResultManager: MediaResultManager,
) : ViewModel() {

    // --- State and Internal Properties ---

    private val _uiState = MutableStateFlow(RecipeEditorState())
    val uiState: StateFlow<RecipeEditorState> = _uiState.asStateFlow()

    private var sourceRecipe: Recipe = Recipe()

    // --- Source Data Flows ---

    private val _allCuisinesFlow = cuisineRepository.getAllCuisines()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _allDietaryNeedsFlow = dietaryNeedRepository.getAllDietaryNeeds()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _allIngredientsFlow = ingredientRepository.getAllIngredients()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // --- UI Derived State (Selected Items) ---

    val selectedCuisine = combine(_allCuisinesFlow, _uiState) { all, state ->
        all.filterNotNull()
            .filter { it.id in state.committedCuisineIds }
            .map { it.toUIModel(isSelected = true) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val selectedIngredients = combine(_allIngredientsFlow, _uiState) { all, state ->
        all.filterNotNull()
            .filter { it.id in state.committedIngredientIds }
            .map { ingredient ->
                ingredient.toUIModel(isSelected = true).copy(
                    quantity = state.ingredientQuantities[ingredient.id] ?: 1
                )
            }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // --- UI Derived State (Selectable Items for Dialogs) ---

    val selectableCuisine = combine(_allCuisinesFlow, _uiState) { all, state ->
        all.filterNotNull().map { cuisine ->
            cuisine.toUIModel(
                isSelected = state.draftCuisineIds.contains(cuisine.id)
            )
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val selectableIngredients = combine(_allIngredientsFlow, _uiState) { all, state ->
        all.filterNotNull().map { ingredient ->
            ingredient.toUIModel(
                isSelected = state.draftIngredientIds.contains(ingredient.id)
            )
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val selectableDietaryNeeds = combine(_allDietaryNeedsFlow, _uiState) { dietaryNeeds, state ->
        dietaryNeeds.filterNotNull().map { dietaryNeed ->
            dietaryNeed.toUIModel(
                isSelected = state.committedDietaryNeedIds.contains(dietaryNeed.id)
            )
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // --- Mode and Initialization Management ---

    init {
        Log.d("RecipeEditorVM", "ViewModel Created: $this")
    }

    override fun onCleared() {
        super.onCleared()
        Log.d("RecipeEditorVM", "ViewModel Destroyed: $this")
    }

    private var isCreateInitialized = false
    private var isEditInitialized = false
    private var isRemixInitialized = false

    fun startCreate() {
        if (isCreateInitialized) return
        reset()
        _uiState.update {
            it.copy(
                committedCuisineIds = emptySet(),
                committedIngredientIds = emptySet(),
                committedDietaryNeedIds = emptySet(),
                draftIngredientIds = emptySet(),
                draftCuisineIds = emptySet(),
                ingredientQuantities = emptyMap(),
                mode = EditorMode.CREATE,
                sourceDomainId = "",
            )
        }
        isCreateInitialized = true
    }

    fun startEdit(sourceDomainId: String) {
        if (isEditInitialized) return
        reset()
        _uiState.update {
            it.copy(
                mode = EditorMode.EDIT,
                sourceDomainId = sourceDomainId
            )
        }
        viewModelScope.launch {
            val recipe = getRecipeUseCase(sourceDomainId).first()
            recipe?.let {
                sourceRecipe = it
                loadFromRecipe(it)
            }
        }
        isEditInitialized = true
    }

    fun startRemix(sourceDomainId: String) {
        if (isRemixInitialized) return
        reset()
        _uiState.update {
            it.copy(
                mode = EditorMode.REMIX,
                sourceDomainId = ""
            )
        }
        viewModelScope.launch {
            val recipe = getRecipeUseCase(sourceDomainId).first()
            recipe?.let {
                sourceRecipe = it
                loadFromRecipe(it)
            }
        }
        isRemixInitialized = true
    }


    private var oldRecipeTitle: String? = null

    private fun loadFromRecipe(recipe: Recipe) {
        val ingredientIds = recipe.ingredientList.map { it.ingredient.id }.toSet()
        val quantities = recipe.ingredientList.associate { it.ingredient.id to it.quantity }
        oldRecipeTitle = recipe.name


        _uiState.update {
            it.copy(
                titleError = false,
                imageError = false,
                prepTimeError = false,
                ingredientError = false,
                stepError = false,

                editableTitle = recipe.name,
                editableImageUrl = recipe.imageURL,
                editablePrepTime = recipe.prepTime,
                editableServings = recipe.servingCount,
                editableDifficulty = recipe.difficulty,
                editableCost = recipe.costRange,
                editableCourseType = recipe.courseType,
                editableChefSecret = recipe.chefSecret,
                editableSteps = recipe.instructionList,

                committedCuisineIds = recipe.cuisineList.map { it.id }.toSet(),
                draftCuisineIds = recipe.cuisineList.map { it.id }.toSet(),

                committedIngredientIds = ingredientIds,
                draftIngredientIds = ingredientIds,
                ingredientQuantities = quantities,

                committedDietaryNeedIds = recipe.dietaryNeeds.map { it.id }.toSet(),

                prevOwnerId = recipe.recipeOwner.id ?: "" //idk why is ? -> it's for notifying prev owner when remixing
                // TODO load other fields like course type

            )
        }
    }

    fun reset() {
        _uiState.update {
            it.copy(
                mode = EditorMode.CREATE,
                sourceDomainId = "",
                cameraTarget = null,
                isPopUpPhotoOpen = false,

                titleError = false,
                imageError = false,
                prepTimeError = false,
                ingredientError = false,
                stepError = false,

                editableTitle = "",
                editableImageUrl = "",

                editablePrepTime = 0,
                editableServings = 1,
                editableDifficulty = Difficulty.EASY,
                editableCost = CostRange.LOW,
                editableCourseType = CourseType.MAIN_COURSE,

                editableChefSecret = "",
                editableSteps = listOf(CookingStep(description = "", imageURL = "")),

                committedIngredientIds = emptySet(),
                draftIngredientIds = emptySet(),
                ingredientQuantities = emptyMap(),
                prevOwnerId = "",
            )
        }
        oldRecipeTitle = null
        isCreateInitialized = false
        isEditInitialized = false
        isRemixInitialized = false
    }

    // --- Basic Field Update Functions ---

    fun updateTitle(value: String) {
        _uiState.update { it.copy(titleError = false, editableTitle = value) }
    }

    fun updatePrepTime(value: Int) {
        _uiState.update { it.copy(prepTimeError = false, editablePrepTime = value) }
    }

    fun updateServings(value: Int) {
        _uiState.update { it.copy(editableServings = value) }
    }

    fun updateDifficulty(value: Difficulty) {
        _uiState.update { it.copy(editableDifficulty = value) }
    }

    fun updateCost(value: CostRange) {
        _uiState.update { it.copy(editableCost = value) }
    }

    fun updateCourseType(value: CourseType) {
        _uiState.update { it.copy(editableCourseType = value) }
    }

    fun updateChefSecret(value: String) {
        _uiState.update { it.copy(editableChefSecret = value) }
    }

    fun setImageUrl(url: String) {
        _uiState.update {
            it.copy(
                editableImageUrl = url,
                imageError = false
            )
        }
    }

    private var cameraObservationJob: kotlinx.coroutines.Job? = null

    fun observeCameraResults() {
        if (cameraObservationJob?.isActive == true) return
        cameraObservationJob = viewModelScope.launch {
            mediaResultManager.mediaResult.collect { uri ->
                if (uri.isNotBlank()) {
                    val target = _uiState.value.cameraTarget
                    if (target != null) {
                        handlePhotoResult(target, uri)
                    }
                }
            }
        }
    }

    private fun handlePhotoResult(target: CameraTarget, uri: String) {
        when (target) {
            is CameraTarget.MainRecipePhoto -> {
                setImageUrl(uri)
            }
            is CameraTarget.NewCookingStep -> {
                _uiState.update { current ->
                    current.copy(
                        editableSteps = current.editableSteps + CookingStep(description = "", imageURL = uri)
                    )
                }
            }
            is CameraTarget.EditCookingStep -> {
                setStepImageUrl(target.stepIndex, uri)
            }
        }
        _uiState.update { it.copy(cameraTarget = null, isPopUpPhotoOpen = false) }
    }

    fun setCameraTarget(target: CameraTarget) {
        _uiState.update { it.copy(cameraTarget = target, isPopUpPhotoOpen = true) }
    }

    fun togglePopUpPhoto() {
        _uiState.update { it.copy(isPopUpPhotoOpen = !it.isPopUpPhotoOpen) }
    }

    fun onQueryChange(query: String) {
        _uiState.update { state ->
            state.copy(ingredientCuisineQuery = query)
        }
    }

    // --- Recipe Step Management ---

    fun addStep() {
        _uiState.update { current ->
            current.copy(
                editableSteps = current.editableSteps + CookingStep()
            )
        }
    }

    fun updateStepDescription(index: Int, description: String) {
        _uiState.update { current ->
            if (index !in current.editableSteps.indices) current
            else current.copy(
                editableSteps = current.editableSteps.toMutableList().also {
                    it[index] = it[index].copy(description = description)
                }
            )
        }
    }

    fun setStepImageUrl(index: Int, url: String) {
        _uiState.update { current ->
            if (index !in current.editableSteps.indices) current
            else current.copy(
                editableSteps = current.editableSteps.toMutableList().also {
                    it[index] = it[index].copy(imageURL = url)
                }
            )
        }
    }

    // --- Selection Management (Ingredients, Cuisines, Dietary Needs) ---

    fun toggleCuisineDraft(id: String) {
        _uiState.update { state ->
            val newDraft = if (state.draftCuisineIds.contains(id)) {
                state.draftCuisineIds - id
            } else {
                state.draftCuisineIds + id
            }
            state.copy(draftCuisineIds = newDraft)
        }
    }

    fun toggleIngredientDraft(id: String) {
        _uiState.update { state ->
            val newDraft = if (state.draftIngredientIds.contains(id)) {
                state.draftIngredientIds - id
            } else {
                state.draftIngredientIds + id
            }
            state.copy(draftIngredientIds = newDraft)
        }
    }

    fun toggleDietaryNeed(id: String) {
        _uiState.update { state ->
            val currentNeeds = state.committedDietaryNeedIds
            val newNeeds = if (currentNeeds.contains(id)) {
                currentNeeds - id
            } else {
                currentNeeds + id
            }
            state.copy(committedDietaryNeedIds = newNeeds)
        }
    }

    fun confirmCuisineSelection() {
        _uiState.update { state ->
            state.copy(committedCuisineIds = state.draftCuisineIds)
        }
    }

    fun confirmIngredientSelection() {
        _uiState.update { state ->
            val newQuantities = state.ingredientQuantities.toMutableMap()
            state.draftIngredientIds.forEach { id ->
                if (!newQuantities.containsKey(id)) {
                    newQuantities[id] = 1
                }
            }
            // Optionally clean up quantities for removed ingredients
            val keysToRemove = newQuantities.keys - state.draftIngredientIds
            keysToRemove.forEach { newQuantities.remove(it) }

            state.copy(
                committedIngredientIds = state.draftIngredientIds,
                ingredientQuantities = newQuantities
            )
        }
    }

    fun updateIngredientQuantity(id: String, quantity: Int) {
        _uiState.update { state ->
            state.copy(
                ingredientQuantities = state.ingredientQuantities + (id to quantity)
            )
        }
    }

    fun resetCuisineDraft() {
        _uiState.update { state ->
            state.copy(draftCuisineIds = state.committedCuisineIds)
        }
    }

    fun resetIngredientDraft() {
        _uiState.update { state ->
            state.copy(draftIngredientIds = state.committedIngredientIds)
        }
    }

    fun removeCuisineFromEditing(id: String) {
        _uiState.update { currentState ->
            currentState.copy(
                committedCuisineIds = currentState.committedCuisineIds.filter { it != id }.toSet(),
                draftCuisineIds = currentState.draftCuisineIds.filter { it != id }.toSet()
            )
        }
    }

    fun removeIngredientFromEditing(id: String) {
        _uiState.update { currentState ->
            val newQuantities = currentState.ingredientQuantities.toMutableMap()
            newQuantities.remove(id)
            currentState.copy(
                committedIngredientIds = currentState.committedIngredientIds.filter { it != id }
                    .toSet(),
                draftIngredientIds = currentState.draftIngredientIds.filter { it != id }.toSet(),
                ingredientQuantities = newQuantities
            )
        }
    }

    // --- Validation and Saving Logic ---
    fun setSaveError(value: Boolean) {
        _uiState.update { it.copy(saveError = value) }
    }

    private fun isRemixValid(): Boolean {
        // TODO add validation for remixing (e.g. check if ingredients are the same)
        if (_uiState.value.editableTitle == oldRecipeTitle) {
            return false
        }
        return true
    }

    fun deleteRecipe(onSuccess: () -> Unit) {
        val recipeId = _uiState.value.sourceDomainId
        if (recipeId.isEmpty()) return

        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            val result = deleteRecipeUseCase(recipeId)
            _uiState.update { it.copy(isLoading = false) }
            if (result is OperationResult.Success) {
                onSuccess()
            } else {
                _uiState.update { it.copy(saveError = true) }
            }
        }
    }

    private fun isEditValid(): Boolean {
        val current = uiState.value
        val isTitleBlank = current.editableTitle.isBlank()
        val isImageBlank = current.editableImageUrl.isBlank()
        val isPrepTimeZero = current.editablePrepTime == 0
        val isStepInvalid = current.editableSteps.any { it.description.isBlank() }
        val isIngredientEmpty = current.committedIngredientIds.isEmpty()

        val baseFieldsValid = !isTitleBlank && !isImageBlank && !isPrepTimeZero && !isStepInvalid && !isIngredientEmpty

        if (current.mode == EditorMode.REMIX) {
            return baseFieldsValid && isRemixValid()
        }
        Log.d("RecipeEditorViewModel", "isEditValid: $current")
        return baseFieldsValid
    }

    fun attemptSaveEdits(onSuccess: () -> Unit) {
        viewModelScope.launch {

            _uiState.update { it ->
                it.copy(isLoading = true)
            }

            val loggedUserInfo = getCurrentLoggedUserInfoUseCase()
            Log.d("RecipeEditorViewModel", "attemptSaveEdits -> checking if valid")
            if (isEditValid()) {
                Log.d("RecipeEditorViewModel", "attemptSaveEdits -> is valid, trying to save")
                // save recipe to db
                val result = saveEdits(
                    ownerId = loggedUserInfo.id,
                    authorName = loggedUserInfo.name,
                    authorImageUrl = loggedUserInfo.imageURL,
                )
                Log.d("RecipeEditorViewModel", "attemptSaveEdits result-> $result")
                // update error states for saving recipe
                if (result is OperationResult.Success) {
                    _uiState.update {
                        it.copy(
                            saveError = false,
                            isLoading = false
                        )
                    }
                    onSuccess()
                } else {
                    _uiState.update {
                        it.copy(
                            saveError = true,
                            isLoading = false
                        )
                    }
                }
            } else {
                // update error states to trigger UI error messages
                Log.d(
                    "RecipeEditorViewModel",
                    "attemptSaveEdits -> is not valid, updating error states"
                )
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        titleError = it.editableTitle.isBlank(),
                        imageError = it.editableImageUrl.isBlank(),
                        prepTimeError = it.editablePrepTime == 0,
                        stepError = it.editableSteps.any { step -> step.description.isBlank() },
                        ingredientError = it.committedIngredientIds.isEmpty(),
                        remixError = if (it.mode == EditorMode.REMIX) !isRemixValid() else false
                    )
                }
            }
        }
    }

    private suspend fun saveEdits(
        ownerId: String?,
        authorName: String,
        authorImageUrl: String,
    ): OperationResult<Boolean> {
        val current = uiState.value
        val sourceRecipe = sourceRecipe //is used for the reviewList and rating

        val nameParts = authorName.split(" ", limit = 2)
        val recipeOwner = RecipeOwner(
            id = ownerId,
            name = nameParts.getOrElse(0) { "" },
            surname = nameParts.getOrElse(1) { "" },
            imageURL = authorImageUrl
        )
        val reviewList =
            if (current.mode == EditorMode.EDIT) sourceRecipe.reviewList else emptyList()
        val rating = if (current.mode == EditorMode.EDIT) sourceRecipe.rating else 0F
        val recipeId =
            if (current.mode == EditorMode.EDIT){
                current.sourceDomainId
            } else{
                val newId = recipeRepository.getNewRecipeId()
                newId
            }

        val mainImageUrl = when (val mainUploadResult = recipeRepository.uploadRecipeImage(current.editableImageUrl, recipeId)) {
            is OperationResult.Success -> mainUploadResult.data
            is OperationResult.Error -> return OperationResult.Error("Main image upload failed: ${mainUploadResult.message}")
        }

        val stepImages = current.editableSteps.map { it.imageURL }
        val stepsUploadedUrls = when (val stepsUploadResult = recipeRepository.uploadStepImages(stepImages, recipeId)) {
            is OperationResult.Success -> stepsUploadResult.data
            is OperationResult.Error -> return OperationResult.Error("Step images upload failed: ${stepsUploadResult.message}")
        }

        val updatedSteps = current.editableSteps.mapIndexed { index, step ->
            step.copy(imageURL = stepsUploadedUrls.getOrElse(index) { "" })
        }

        val recipeToSave = Recipe(
            id = recipeId,
            name = current.editableTitle,
            imageURL = mainImageUrl,
            recipeOwner = recipeOwner,
            prepTime = current.editablePrepTime,
            servingCount = current.editableServings,
            difficulty = current.editableDifficulty,
            costRange = current.editableCost,
            courseType = current.editableCourseType,
            cuisineList = selectedCuisine.value.map { it.toDomain() },
            ingredientList = selectedIngredients.value.map { it.toIngredientWithQuantity() },
            instructionList = updatedSteps,
            reviewList = reviewList,
            rating = rating,
            chefSecret = current.editableChefSecret,
            dietaryNeeds = _allDietaryNeedsFlow.value
                .filterNotNull()
                .filter { it.id in current.committedDietaryNeedIds },
        )

        Log.d("RecipeEditorViewModel", "saveEdits: $recipeToSave")

        when (val updatedRecipeIdResult = postRecipeUseCase(recipeToSave)) {
            is OperationResult.Success -> {
                if (_uiState.value.mode == EditorMode.CREATE) {
                   notificationManager.pushNewReccomandedNotification(recipeToSave)
                }
                if (_uiState.value.mode == EditorMode.REMIX) {
                    val prevOwnerId = _uiState.value.prevOwnerId
                    notificationManager.pushNewRemixNotification(recipeToSave, prevOwnerId)
                    notificationManager.pushNewReccomandedNotification(recipeToSave)
                }
                return OperationResult.Success(true)
            }

            is OperationResult.Error -> {
                return OperationResult.Error("Error saving recipe")
            }
        }
    }
}
