package com.upcycleconnect.app.ui.marketplace

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upcycleconnect.app.data.model.MarketplaceDepositDto
import com.upcycleconnect.app.data.repository.ApiResult
import com.upcycleconnect.app.data.repository.MarketplaceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FavoritesUiState(
    val loading: Boolean = true,
    val favorites: List<MarketplaceDepositDto> = emptyList(),
    val error: String? = null,
    val togglingFavoriteId: Int? = null
)

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val repository: MarketplaceRepository
) : ViewModel() {

    private val _state = MutableStateFlow(FavoritesUiState())
    val state: StateFlow<FavoritesUiState> = _state.asStateFlow()

    init {
        load()
    }

    fun load() {
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            when (val result = repository.getFavorites()) {
                is ApiResult.Success -> _state.update {
                    it.copy(loading = false, favorites = result.data, error = null)
                }
                is ApiResult.Error -> _state.update {
                    it.copy(loading = false, error = result.message)
                }
                ApiResult.NotDeployed -> _state.update {
                    it.copy(loading = false, favorites = emptyList(), error = null)
                }
            }
        }
    }

    fun removeFavorite(depositId: Int) {
        _state.update { it.copy(togglingFavoriteId = depositId) }
        viewModelScope.launch {
            val result = repository.toggleFavorite(depositId, add = false)
            if (result is ApiResult.Success) {
                _state.update { current ->
                    current.copy(
                        togglingFavoriteId = null,
                        favorites = current.favorites.filterNot { it.id == depositId }
                    )
                }
            } else {
                _state.update { it.copy(togglingFavoriteId = null) }
            }
        }
    }
}
