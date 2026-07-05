package com.example.lab2_g10_mad.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab2_g10_mad.data.mapper.toDomainRequest
import com.example.lab2_g10_mad.data.mapper.toUIModel
import com.example.lab2_g10_mad.data.repository.CookingRoleRepository
import com.example.lab2_g10_mad.data.repository.CuisineRepository
import com.example.lab2_g10_mad.data.repository.DietaryNeedRepository
import com.example.lab2_g10_mad.data.repository.IngredientRepository
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.domain.MediaResultManager
import com.example.lab2_g10_mad.domain.model.Profile
import com.example.lab2_g10_mad.domain.usecase.UpdateProfileUseCase
import com.example.lab2_g10_mad.ui.model.CookingRoleUI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.collections.map
import kotlin.collections.toSet

data class EditProfileState (
    val editableFullName: String = "",
    val editableTag: String = "",
    val editableDescription: String = "",
    val editableCookingRole: String = "",
    val editableProfileImageURL: String = "",

    val ingredientCuisineQuery: String = "",

    //Suspended state that show what the user selected so far but are not still saved in the db
    val committedIngredientIds: Set<String> = emptySet(),

    //suspended state that show what the user selected in the view all page, but are not saved still
    val draftIngredientIds: Set<String> = emptySet(),

    //Suspended state that show what the user selected so far but are not still saved in the db
    val committedCuisineIds: Set<String> = emptySet(),

    //suspended state that show what the user selected in the view all page, but are not saved still
    val draftCuisineIds: Set<String> = emptySet(),

    val committedDietaryNeedIds: Set<String> = emptySet(),

    val committedCookingRole: CookingRoleUI = CookingRoleUI(),

    val isProfileValid: Boolean = false,

    val isLoading: Boolean = false,
    val isSavingError: Boolean = false,
    val isSavingSuccess: Boolean = false,
    val isPopUpPhotoOpen: Boolean = false
){
    val canUserSave: Boolean
        get() = !editableFullName.isBlank() && !editableDescription.isBlank()
}

@HiltViewModel
class EditProfileViewModel @Inject constructor(
    private val profileRepository: ProfileRepository,
    private val cuisineRepository: CuisineRepository,
    private val ingredientRepository: IngredientRepository,
    private val dietaryNeedRepository: DietaryNeedRepository,
    private val cookingRoleRepository: CookingRoleRepository,
    private val updateProfileUseCase: UpdateProfileUseCase,
    val mediaResultManager: MediaResultManager
): ViewModel() {

    private var cameraObservationJob: kotlinx.coroutines.Job? = null

    fun observeCameraResults() {
        if (cameraObservationJob?.isActive == true) return
        cameraObservationJob = viewModelScope.launch {
            mediaResultManager.mediaResult.collect { uri ->
                if (uri.isNotBlank()) {
                    _uiState.update { it.copy(editableProfileImageURL = uri) }
                }
            }
        }
    }

    private val _cookingRoleFlow = cookingRoleRepository.getAllCookingRoles()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _dietaryNeedsFlow = dietaryNeedRepository.getAllDietaryNeeds()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _allCuisinesFlow = cuisineRepository.getAllCuisines()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _allIngredientsFlow = ingredientRepository.getAllIngredients()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _allDietaryNeedsFlow = dietaryNeedRepository.getAllDietaryNeeds()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _uiState = MutableStateFlow(EditProfileState())
    val uiState: StateFlow<EditProfileState> = _uiState.asStateFlow()


    //flow of ingredient chips already selected
    val selectedCuisine = combine(_allCuisinesFlow, _uiState) { all, state ->
        all.filterNotNull()
            .filter { it.id in state.committedCuisineIds }
            .map { it.toUIModel(isSelected = true) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    //flow of ingredient chips already selected
    val selectedIngredients = combine(_allIngredientsFlow, _uiState) { all, state ->
        all.filterNotNull()
            .filter { it.id in state.committedIngredientIds }
            .map { it.toUIModel(isSelected = true) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    //flow of ingredient in view all page
    val selectableCuisine = combine(_allCuisinesFlow, _uiState) { all, state ->
        all.filterNotNull().map { cuisine ->
            cuisine.toUIModel(
                isSelected = state.draftCuisineIds.contains(cuisine.id)
            )
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    //flow of ingredient in view all page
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


    fun loadProfile(profileId: String?) {
        if (profileId.isNullOrBlank() || _currentProfileId.value == profileId) return

        _currentProfileId.value = profileId

        viewModelScope.launch {
            Log.d("EditProfileViewModel", "Requesting edit profile of this id: $profileId")

            val fetchedProfile = profileRepository.getProfileById(profileId)
            profile = fetchedProfile

            Log.d("EditProfileViewModel", "Profile fetched $profile")

            fetchedProfile?.let { profile ->
                _uiState.update { state ->
                    state.copy(
                        editableTag = profile.tag,
                        isProfileValid = profile.isValid,
                        editableFullName = profile.name + profile.surname,
                        editableDescription = profile.description,
                        editableProfileImageURL = profile.imageURL,
                        committedIngredientIds = profile.preferredIngredientIds.toSet(),
                        draftIngredientIds = profile.preferredIngredientIds.toSet(),
                        draftCuisineIds = profile.preferredCuisineIds.toSet(),
                        committedCuisineIds = profile.preferredCuisineIds.toSet(),
                        committedDietaryNeedIds = profile.preferredDietaryNeedIds.toSet(),
                        committedCookingRole = profile.cookingRole.toUIModel(),
                    )
                }
            }
        }
    }

    fun togglePopUpPhoto(){
        _uiState.update { it ->
            it.copy(isPopUpPhotoOpen = !it.isPopUpPhotoOpen)
        }
    }

    fun updateProfileImage(uri: String) {
        _uiState.update { it.copy(editableProfileImageURL = uri) }
    }

    val cookingRoles: StateFlow<List<CookingRoleUI>> = _cookingRoleFlow
        .map { cookingRoleList ->
            cookingRoleList.map { cookingRole ->
                cookingRole.toUIModel()
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )


    //function to confirm all the ingredients selected by the user
    fun confirmIngredientSelection() {
        _uiState.update { state ->
            state.copy(committedIngredientIds = state.draftIngredientIds)
        }
    }

    fun resetIngredientDraft() {
        _uiState.update { state ->
            state.copy(draftIngredientIds = state.committedIngredientIds)
        }
    }

    //Function to toggle a ingredient in view all page
    fun confirmCuisineSelection() {
        _uiState.update { state ->
            state.copy(committedCuisineIds = state.draftCuisineIds)
        }
    }

    fun resetCuisineDraft() {
        _uiState.update { state ->
            state.copy(draftCuisineIds = state.committedCuisineIds)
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

    fun onQueryChange(query: String) {
        _uiState.update { state ->
            state.copy(ingredientCuisineQuery = query)
        }
    }

    private val _currentProfileId = MutableStateFlow("")

    private var profile: Profile? = null

    fun removeIngredientFromEditing(id: String) {
        _uiState.update { currentState ->
            currentState.copy(
                committedIngredientIds = currentState.committedIngredientIds.filter { it != id }
                    .toSet(),
                draftIngredientIds = currentState.draftIngredientIds.filter { it != id }.toSet()
            )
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


    fun updateEditableFullName(newFullName: String) {
        _uiState.update { currentState ->
            currentState.copy(
                editableFullName = newFullName,
            )
        }
    }

    fun updateTag(newTag: String) {
        _uiState.update { it.copy(editableTag = newTag) }
    }

    fun updateDescription(newDescription: String) {
        _uiState.update { currentState ->
            currentState.copy(
                editableDescription = newDescription,
            )
        }
    }

    fun updateCommittedCookingRole(cookingRole: CookingRoleUI) {
        _uiState.update { it.copy(committedCookingRole = cookingRole) }
    }

    fun updateDietaryNeeds(newList: Set<String>) {
        _uiState.update { it.copy(committedDietaryNeedIds = newList) }
    }

    private suspend fun saveEdits(): Boolean {
        val postedRecipeIds = profile!!.postedRecipeIds
        val request = _uiState.value.toDomainRequest(postedRecipeIds)
        return updateProfileUseCase(request)
    }

    fun attemptSaveEdits() {
        _uiState.update { it ->
            it.copy(isLoading = true)
        }

        if (!isEditValid()) return

        viewModelScope.launch {
            val isSuccess = saveEdits()
            delay(3000)

            _uiState.update { currentState ->
                currentState.copy(
                    isSavingError = !isSuccess,
                    isLoading = false,
                    isSavingSuccess = isSuccess
                )
            }
        }
    }

    private fun isEditValid(): Boolean {
        val current = _uiState.value
        return current.canUserSave
    }
}