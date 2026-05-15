package com.example.janaushadhifinder.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.janaushadhifinder.data.model.*
import com.example.janaushadhifinder.data.repository.MedicineRepository
import com.example.janaushadhifinder.data.repository.StoreRepository
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class SearchViewModel : ViewModel() {
    private val repository = MedicineRepository()
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    private val _uiState = MutableStateFlow<SearchUiState>(SearchUiState.Idle)
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()
    private val _featuredMedicines = MutableStateFlow<List<Medicine>>(emptyList())
    val featuredMedicines: StateFlow<List<Medicine>> = _featuredMedicines.asStateFlow()

    init {
        loadFeatured()
        viewModelScope.launch {
            _searchQuery.debounce(300).distinctUntilChanged().collectLatest { query ->
                if (query.isBlank()) { _uiState.value = SearchUiState.Idle; return@collectLatest }
                _uiState.value = SearchUiState.Loading
                try {
                    val results = repository.searchMedicines(query)
                    _uiState.value = if (results.isEmpty()) SearchUiState.Empty else SearchUiState.Success(results)
                } catch (e: Exception) {
                    _uiState.value = SearchUiState.Error(e.message ?: "Search failed")
                }
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        if (query.isBlank()) _uiState.value = SearchUiState.Idle
    }

    fun clearSearch() { _searchQuery.value = ""; _uiState.value = SearchUiState.Idle }

    private fun loadFeatured() = viewModelScope.launch {
        try { _featuredMedicines.value = repository.getFeaturedMedicines() } catch (_: Exception) {}
    }
}

class MedicineDetailViewModel : ViewModel() {
    private val repository = MedicineRepository()
    private val _medicine = MutableStateFlow<Medicine?>(null)
    val medicine: StateFlow<Medicine?> = _medicine.asStateFlow()
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun loadMedicine(id: String) = viewModelScope.launch {
        _isLoading.value = true
        _medicine.value = repository.getMedicineById(id)
        _isLoading.value = false
    }
}

class StoreViewModel : ViewModel() {
    private val repository = StoreRepository()
    private val _uiState = MutableStateFlow<StoreUiState>(StoreUiState.Loading)
    val uiState: StateFlow<StoreUiState> = _uiState.asStateFlow()
    private val _selectedStore = MutableStateFlow<JanAushadhiStore?>(null)
    val selectedStore: StateFlow<JanAushadhiStore?> = _selectedStore.asStateFlow()
    private val _mapCenter = MutableStateFlow(Pair(20.5937, 78.9629))
    val mapCenter: StateFlow<Pair<Double, Double>> = _mapCenter.asStateFlow()

    init { loadAllStores() }

    fun loadNearbyStores(lat: Double, lng: Double) = viewModelScope.launch {
        _uiState.value = StoreUiState.Loading
        _mapCenter.value = Pair(lat, lng)
        try {
            val stores = repository.getNearbyStores(lat, lng)
            _uiState.value = StoreUiState.Success(if (stores.isEmpty()) repository.getAllStores() else stores)
        } catch (e: Exception) { _uiState.value = StoreUiState.Error(e.message ?: "Failed") }
    }

    fun loadAllStores() = viewModelScope.launch {
        _uiState.value = StoreUiState.Loading
        try { _uiState.value = StoreUiState.Success(repository.getAllStores()) }
        catch (e: Exception) { _uiState.value = StoreUiState.Error(e.message ?: "Failed") }
    }

    fun selectStore(store: JanAushadhiStore?) { _selectedStore.value = store }
}

class HomeViewModel : ViewModel() {
    private val repository = MedicineRepository()
    private val _featuredMedicines = MutableStateFlow<List<Medicine>>(emptyList())
    val featuredMedicines: StateFlow<List<Medicine>> = _featuredMedicines.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                _featuredMedicines.value = repository.getAllMedicines()
                    .sortedByDescending { it.savingsPercentage }.take(6)
            } catch (_: Exception) {}
        }
    }
}