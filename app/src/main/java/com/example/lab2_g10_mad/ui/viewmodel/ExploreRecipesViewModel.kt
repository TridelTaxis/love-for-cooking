package com.example.lab2_g10_mad.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab2_g10_mad.data.mapper.toUIModel
import com.example.lab2_g10_mad.data.repository.CuisineRepository
import com.example.lab2_g10_mad.data.repository.DietaryNeedRepository
import com.example.lab2_g10_mad.data.repository.IngredientRepository
import com.example.lab2_g10_mad.domain.usecase.GetFilterOptionsUseCase
import com.example.lab2_g10_mad.domain.usecase.SearchRecipesUseCase
import com.example.lab2_g10_mad.ui.model.CostRangeUI
import com.example.lab2_g10_mad.ui.model.CourseTypeUI
import com.example.lab2_g10_mad.ui.model.DifficultyUI
import com.example.lab2_g10_mad.ui.model.FilterOptionsUI
import com.example.lab2_g10_mad.ui.model.SearchParamsUI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.collections.map
import kotlin.math.log


data class ExploreUiState(
    val selectedCuisineNames: List<String> = emptyList(),
    val selectedIngredientNames: List<String> = emptyList(),
    val selectedDietNames: List<String> = emptyList(),

    val searchQuery: String = "",

    // true = l'utente sta cercando per titolo → i filtri a bottone devono essere ignorati
    // false = l'utente sta usando i filtri a bottone → la searchQuery deve essere ignorata
    val isTextSearchActive: Boolean = false,

    val selectedCostRange: CostRangeUI? = null,
    val difficulty: DifficultyUI? = null,
    val selectedCourse: CourseTypeUI? = null,

    val isLoadingFilters: Boolean = false,
    val isLoadingRecipes: Boolean = false,
    val errorMessage: String? = null,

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
)


@HiltViewModel
class ExploreRecipesViewModel @Inject constructor(
    private val getFilterOptions: GetFilterOptionsUseCase,
    private val searchRecipes: SearchRecipesUseCase,
    private val cuisineRepository: CuisineRepository,
    private val dietaryNeedRepository: DietaryNeedRepository,
    private val ingredientRepository: IngredientRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExploreUiState())
    val uiState: StateFlow<ExploreUiState> = _uiState.asStateFlow()

    private val _userHasSearched = MutableStateFlow(false)

    @OptIn(FlowPreview::class)
    private val _debouncedQueryFlow = _uiState
        .map { it.ingredientCuisineQuery }
        .distinctUntilChanged()
        .debounce(300)


    //I have to create a Pair cause flatMapLatest accept just a single object
    @OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
    val recipes = combine(_userHasSearched, _uiState) { userHasSearched, currentState ->
        Pair(userHasSearched, currentState)
    }
        .debounce(300)
        .flatMapLatest { (userHasSearched, currentState) ->
            if (!userHasSearched) {
                flowOf(emptyList())
            } else {
                // Se isTextSearchActive == true, i filtri a bottone vengono azzerati nella query;
                // se è false, la searchQuery viene ignorata e si usano solo i filtri.
                val currentCuisines = if (currentState.isTextSearchActive) emptyList() else selectedCuisines.value
                val currentIngredients = if (currentState.isTextSearchActive) emptyList() else selectedIngredients.value
                val currentDiets = if (currentState.isTextSearchActive) emptyList() else selectedDietaryNeeds.value
                val effectiveQuery = if (currentState.isTextSearchActive) currentState.searchQuery else ""
                val effectiveCostRange = if (currentState.isTextSearchActive) null else currentState.selectedCostRange
                val effectiveDifficulty = if (currentState.isTextSearchActive) null else currentState.difficulty
                val effectiveCourse = if (currentState.isTextSearchActive) null else currentState.selectedCourse

                val queryParams = SearchParamsUI(
                    query = effectiveQuery,
                    selectedCuisineNames = currentCuisines.map { it.name },
                    selectedDietNames = currentDiets.map { it.name },
                    selectedIngredientNames = currentIngredients.map { it.name },
                    costRange = effectiveCostRange?.value,
                    difficulty = effectiveDifficulty?.value,
                    courseId = effectiveCourse?.value,
                )

                Log.d("Explore_view_model", "Eseguo la query su Firestore con: $queryParams")

                searchRecipes(queryParams)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _allCuisinesFlow = cuisineRepository.getAllCuisines()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _allIngredientsFlow = ingredientRepository.getAllIngredients()
        .stateIn(scope = viewModelScope, started = SharingStarted.WhileSubscribed(5000), initialValue = emptyList())
    private val _allDietaryNeedsFlow = dietaryNeedRepository.getAllDietaryNeeds()
        .stateIn(scope = viewModelScope, started = SharingStarted.WhileSubscribed(5000), initialValue = emptyList())

    val selectedCuisines = combine(_allCuisinesFlow, _uiState) { all, state ->
        all
            .filter { it.id in state.committedCuisineIds }
            .map { it.toUIModel(isSelected = true) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    //flow of ingredient chips already selected
    val selectedIngredients = combine(_allIngredientsFlow, _uiState) { all, state ->
        all
            .filter { it.id in state.committedIngredientIds }
            .map { it.toUIModel(isSelected = true) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    //flow of ingredient in view all page
    val selectableCuisine = combine(
        _allCuisinesFlow,
        _uiState,
        _debouncedQueryFlow
    ) { all, state, debouncedQuery ->

        all
            .filter { cuisine ->
                cuisine.name.contains(debouncedQuery, ignoreCase = true)
            }
            .map { cuisine ->
                cuisine.toUIModel(
                    isSelected = state.draftCuisineIds.contains(cuisine.id)
                )
            }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    //flow of ingredient in view all page
    val selectableIngredients = combine(
        _allIngredientsFlow,
        _uiState,
        _debouncedQueryFlow
    ) { all, state, debouncedQuery ->

        all
            .filter { ingredient ->
                ingredient.name.contains(debouncedQuery, ignoreCase = true)
            }
            .map { ingredient ->
                ingredient.toUIModel(
                    isSelected = state.draftIngredientIds.contains(ingredient.id)
                )
            }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val selectableDietaryNeeds = combine(_allDietaryNeedsFlow, _uiState){dietaryNeeds, state ->
        dietaryNeeds.filterNotNull().map { dietaryNeed ->
            dietaryNeed.toUIModel(
                isSelected = state.committedDietaryNeedIds.contains(dietaryNeed.id)
            )
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val selectedDietaryNeeds = combine(_allDietaryNeedsFlow, _uiState) { all, state ->
        all.filterNotNull()
            .filter { it.id in state.committedDietaryNeedIds }
            .map { it.toUIModel(isSelected = true) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())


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

    fun onQueryChange(query: String){
        _uiState.update { state ->
            state.copy(ingredientCuisineQuery = query)
        }
    }

    //function to confirm all the ingredients selected by the user
    fun confirmIngredientSelection() {
        _uiState.update { state ->
            // L'utente sta usando i filtri a bottone: disattiva la modalità ricerca testuale
            state.copy(
                committedIngredientIds = state.draftIngredientIds,
                isTextSearchActive = false,
                searchQuery = "",
            )
        }
    }

    fun resetIngredientDraft() {
        _uiState.update { state ->
            state.copy(draftIngredientIds = state.committedIngredientIds)
        }
    }
    //Function to toggle a cuisine in view all page
    fun confirmCuisineSelection() {
        _uiState.update { state ->
            // L'utente sta usando i filtri a bottone: disattiva la modalità ricerca testuale
            state.copy(
                committedCuisineIds = state.draftCuisineIds,
                isTextSearchActive = false,
                searchQuery = "",
            )
        }
    }
    fun resetCuisineDraft() {
        _uiState.update { state ->
            state.copy(draftCuisineIds = state.committedCuisineIds)
        }
    }

    init {
        loadFilterOptions()
    }

    private fun loadFilterOptions() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingFilters = true) }
            getFilterOptions()
                .catch { e ->
                    _uiState.update { it.copy(isLoadingFilters = false, errorMessage = e.localizedMessage) }
                }
                .collect { options: FilterOptionsUI ->
                    _uiState.update {
                        it.copy(
                            isLoadingFilters     = false,
                        )
                    }
                }
        }
    }

    fun removeIngredientFromEditing(id: String) {
        _uiState.update { currentState ->
            currentState.copy(
                committedIngredientIds = currentState.committedIngredientIds.filter { it != id }.toSet(),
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


    /**
     * Chiamata ogni volta che l'utente digita nella SearchBar dei risultati.
     * Mantiene attiva la modalità ricerca testuale (isTextSearchActive = true)
     * in modo che i filtri a bottone non interferiscano.
     */
    fun onSearchQueryChanged(query: String) {
        _uiState.update { it.copy(searchQuery = query, isTextSearchActive = true) }
    }

    /**
     * Chiamata quando l'utente tocca/mette il focus sulla SearchBar (PRIMA di digitare).
     * Azzera tutti i filtri a bottone e attiva la modalità ricerca testuale.
     * In questo modo la ricerca per titolo parte sempre dall'intero catalogo.
     */
    fun onSearchActivated() {
        _uiState.update { currentState ->
            currentState.copy(
                isTextSearchActive = true,
                // Reset di tutti i filtri a bottone
                draftIngredientIds = emptySet(),
                committedIngredientIds = emptySet(),
                draftCuisineIds = emptySet(),
                committedCuisineIds = emptySet(),
                committedDietaryNeedIds = emptySet(),
                selectedCostRange = null,
                difficulty = null,
                selectedCourse = null,
            )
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
            // L'utente sta usando i filtri a bottone: disattiva la modalità ricerca testuale
            state.copy(
                committedDietaryNeedIds = newNeeds,
                isTextSearchActive = false,
                searchQuery = "",
            )
        }
    }

    fun onCostRangeSelected(costRange: CostRangeUI) {
        _uiState.update { state ->
            val new = if (state.selectedCostRange == costRange) null else costRange  // toggle
            // L'utente sta usando i filtri a bottone: disattiva la modalità ricerca testuale
            state.copy(selectedCostRange = new, isTextSearchActive = false, searchQuery = "")
        }
    }

    fun onDifficultySelected(difficulty: DifficultyUI) {
        _uiState.update { state ->
            val newDiff = if (state.difficulty == difficulty) null else difficulty
            // L'utente sta usando i filtri a bottone: disattiva la modalità ricerca testuale
            state.copy(difficulty = newDiff, isTextSearchActive = false, searchQuery = "")
        }
    }

    fun onCourseSelected(courseType: CourseTypeUI?) {
        // L'utente sta usando i filtri a bottone: disattiva la modalità ricerca testuale
        _uiState.update { it.copy(selectedCourse = courseType, isTextSearchActive = false, searchQuery = "") }
    }

    fun onResetFilters() {
        _userHasSearched.value = false

        _uiState.update { currentState ->
            currentState.copy(
                searchQuery = "",
                isTextSearchActive = false,
                draftIngredientIds = emptySet(),
                committedIngredientIds = emptySet(),
                draftCuisineIds = emptySet(),
                committedCuisineIds = emptySet(),
                committedDietaryNeedIds = emptySet(),
                selectedCostRange = null,
                difficulty = null,
                selectedCourse = null,
            )
        }
    }

    fun onErrorDismissed() {
        _uiState.update { it.copy(errorMessage = null) }
    }

     fun fetchRecipes() {
         _uiState.update { it.copy(isLoadingRecipes = true, errorMessage = null) }

         _userHasSearched.value = true

         viewModelScope.launch {
             recipes.collect {
                 _uiState.update { it.copy(isLoadingRecipes = false) }
             }
         }
     }
}
