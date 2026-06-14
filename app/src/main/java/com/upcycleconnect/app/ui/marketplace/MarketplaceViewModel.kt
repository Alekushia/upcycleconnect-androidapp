package com.upcycleconnect.app.ui.marketplace

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upcycleconnect.app.data.model.CategoryDto
import com.upcycleconnect.app.data.model.MarketplaceDepositDto
import com.upcycleconnect.app.data.repository.ApiResult
import com.upcycleconnect.app.data.repository.MarketplaceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MarketplaceUiState(
    val loading: Boolean = true,
    val refreshing: Boolean = false,
    val deposits: List<MarketplaceDepositDto> = emptyList(),
    val categories: List<CategoryDto> = emptyList(),
    val error: String? = null,
    val query: String = "",
    val selectedCategoryId: Int? = null,
    val selectedCondition: String? = null,
    val selectedSaleType: String? = null,
    val togglingFavoriteId: Int? = null
)

enum class ConditionFilter(val value: String?, val label: String) {
    ALL(null, "Tous états"),
    GOOD("good", "Bon état"),
    FAIR("fair", "État moyen"),
    POOR("poor", "Abîmé")
}

@OptIn(FlowPreview::class)
@HiltViewModel
class MarketplaceViewModel @Inject constructor(
    private val marketplaceRepo: MarketplaceRepository
) : ViewModel() {

    private val _state = MutableStateFlow(MarketplaceUiState())
    val state: StateFlow<MarketplaceUiState> = _state.asStateFlow()

    private val _queryFlow = MutableStateFlow("")

    init {
        loadCategories()
        _queryFlow
            .debounce(500L)
            .distinctUntilChanged()
            .onEach { load() }
            .launchIn(viewModelScope)
        load()
    }

    fun onQueryChange(q: String) {
        _state.update { it.copy(query = q) }
        _queryFlow.value = q
    }

    fun onCategorySelected(id: Int?) {
        _state.update { it.copy(selectedCategoryId = id) }
        load()
    }

    fun onConditionSelected(cond: String?) {
        _state.update { it.copy(selectedCondition = cond) }
        load()
    }

    fun onSaleTypeSelected(type: String?) {
        _state.update { it.copy(selectedSaleType = type) }
        load()
    }

    fun toggleFavorite(depositId: Int, currentlyFavorited: Boolean) {
        _state.update { it.copy(togglingFavoriteId = depositId) }
        viewModelScope.launch {
            marketplaceRepo.toggleFavorite(depositId, add = !currentlyFavorited)
            _state.update { it.copy(togglingFavoriteId = null) }
            load()
        }
    }

    fun retry() = load()

    fun refresh() = load(refreshing = true)

    private fun load(refreshing: Boolean = false) {
        val current = _state.value
        _state.update {
            if (refreshing) it.copy(refreshing = true, error = null)
            else it.copy(loading = true, error = null)
        }
        viewModelScope.launch {
            when (val result = marketplaceRepo.getMarketplace(
                query = current.query.takeIf { it.isNotBlank() },
                categoryId = current.selectedCategoryId,
                condition = current.selectedCondition,
                saleType = current.selectedSaleType
            )) {
                is ApiResult.Success -> {
                    val condition = current.selectedCondition
                    val filtered = if (condition != null) {
                        result.data.filter { it.condition.equals(condition, ignoreCase = true) }
                    } else {
                        result.data
                    }
                    _state.update {
                        it.copy(loading = false, refreshing = false, deposits = filtered, error = null)
                    }
                }
                is ApiResult.Error -> _state.update {
                    it.copy(loading = false, refreshing = false, error = result.message)
                }
                ApiResult.NotDeployed -> _state.update {
                    it.copy(
                        loading = false,
                        refreshing = false,
                        error = "Cette fonctionnalité sera bientôt disponible."
                    )
                }
            }
        }
    }

    private fun loadCategories() {
        viewModelScope.launch {
            when (val r = marketplaceRepo.getCategories()) {
                is ApiResult.Success -> _state.update { it.copy(categories = r.data) }
                else -> {  }
            }
        }
    }
}
