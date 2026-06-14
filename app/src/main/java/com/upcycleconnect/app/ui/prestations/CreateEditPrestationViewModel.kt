package com.upcycleconnect.app.ui.prestations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upcycleconnect.app.data.model.CategoryDto
import com.upcycleconnect.app.data.model.CreatePrestationRequest
import com.upcycleconnect.app.data.model.PrestationDto
import com.upcycleconnect.app.data.model.UpdatePrestationRequest
import com.upcycleconnect.app.data.repository.ApiResult
import com.upcycleconnect.app.data.repository.MarketplaceRepository
import com.upcycleconnect.app.data.repository.PrestationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CreateEditUiState(
    val isEdit: Boolean = false,
    val prestationId: Int? = null,
    val title: String = "",
    val categoryId: Int? = null,
    val description: String = "",
    val location: String = "",
    val price: String = "",
    val priceType: String = "fixed",
    val categories: List<CategoryDto> = emptyList(),
    val saving: Boolean = false,
    val error: String? = null,
    
    val canSubmit: Boolean = false
)

sealed interface CreateEditEvent {
    data class Saved(val message: String) : CreateEditEvent
    data class Message(val message: String) : CreateEditEvent
}

@HiltViewModel
class CreateEditPrestationViewModel @Inject constructor(
    private val prestationRepository: PrestationRepository,
    private val marketplaceRepository: MarketplaceRepository
) : ViewModel() {

    private val _state = MutableStateFlow(CreateEditUiState())
    val state: StateFlow<CreateEditUiState> = _state.asStateFlow()

    private val _events = Channel<CreateEditEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    private var initialized = false

    fun init(prestationId: Int?) {
        if (initialized) return
        initialized = true
        loadCategories()

        val id = prestationId?.takeIf { it >= 0 }
        if (id != null) {
            val cached = prestationRepository.cached(id)
            if (cached != null) {
                applyExisting(cached)
            } else {
                
                viewModelScope.launch {
                    prestationRepository.getPrestations()
                    prestationRepository.cached(id)?.let { applyExisting(it) }
                }
            }
        }
    }

    private fun applyExisting(prestation: PrestationDto) {
        val (cleanDescription, location) = splitLocation(prestation.description.orEmpty())
        _state.update {
            it.copy(
                isEdit = true,
                prestationId = prestation.id,
                title = prestation.title,
                categoryId = prestation.category?.id,
                description = cleanDescription,
                location = location,
                price = prestation.price.orEmpty(),
                priceType = prestation.price_type.ifBlank { "fixed" },
                canSubmit = prestation.status.equals("draft", ignoreCase = true)
            )
        }
    }

    fun onTitleChange(value: String) = _state.update { it.copy(title = value, error = null) }
    fun onCategoryChange(value: Int?) = _state.update { it.copy(categoryId = value, error = null) }
    fun onDescriptionChange(value: String) = _state.update { it.copy(description = value, error = null) }
    fun onLocationChange(value: String) = _state.update { it.copy(location = value) }
    fun onPriceChange(value: String) = _state.update { it.copy(price = value, error = null) }
    fun onPriceTypeChange(value: String) = _state.update { it.copy(priceType = value, error = null) }

    fun saveDraft() {
        val current = _state.value
        if (current.title.isBlank()) {
            _state.update { it.copy(error = "Le titre est obligatoire.") }
            return
        }
        _state.update { it.copy(saving = true, error = null) }
        viewModelScope.launch {
            val description = composeDescription(current.description, current.location)
            val price = current.price.trim().takeIf { it.isNotEmpty() && current.priceType != "quote" }

            val result = if (current.isEdit && current.prestationId != null) {
                prestationRepository.update(
                    current.prestationId,
                    UpdatePrestationRequest(
                        title = current.title.trim(),
                        category_id = current.categoryId,
                        description = description,
                        price = price,
                        price_type = current.priceType
                    )
                )
            } else {
                prestationRepository.create(
                    CreatePrestationRequest(
                        title = current.title.trim(),
                        category_id = current.categoryId,
                        description = description,
                        price = price,
                        price_type = current.priceType
                    )
                )
            }

            when (result) {
                is ApiResult.Success -> {
                    _state.update {
                        it.copy(
                            saving = false,
                            isEdit = true,
                            prestationId = result.data.id,
                            canSubmit = result.data.status.equals("draft", ignoreCase = true)
                        )
                    }
                    _events.send(CreateEditEvent.Saved("Prestation enregistrée"))
                }
                is ApiResult.Error -> _state.update { it.copy(saving = false, error = result.message) }
                ApiResult.NotDeployed -> _state.update {
                    it.copy(saving = false, error = "Action indisponible pour le moment.")
                }
            }
        }
    }

    fun submit() {
        val id = _state.value.prestationId ?: run {
            _state.update { it.copy(error = "Enregistrez d'abord la prestation.") }
            return
        }
        _state.update { it.copy(saving = true, error = null) }
        viewModelScope.launch {
            when (val result = prestationRepository.submit(id)) {
                is ApiResult.Success -> {
                    _state.update { it.copy(saving = false, canSubmit = false) }
                    _events.send(CreateEditEvent.Saved("Prestation soumise pour validation"))
                }
                is ApiResult.Error -> _state.update { it.copy(saving = false, error = result.message) }
                ApiResult.NotDeployed -> _state.update {
                    it.copy(saving = false, error = "Action indisponible pour le moment.")
                }
            }
        }
    }

    private fun loadCategories() {
        viewModelScope.launch {
            when (val result = marketplaceRepository.getCategories()) {
                is ApiResult.Success -> _state.update { it.copy(categories = result.data) }
                else -> Unit
            }
        }
    }

    private companion object {
        const val LOCATION_PREFIX = "📍 Lieu:"
    }

    private fun composeDescription(description: String, location: String): String? {
        val base = description.trim()
        val loc = location.trim()
        val combined = buildString {
            if (base.isNotEmpty()) append(base)
            if (loc.isNotEmpty()) {
                if (isNotEmpty()) append("\n\n")
                append("$LOCATION_PREFIX $loc")
            }
        }
        return combined.takeIf { it.isNotEmpty() }
    }

    private fun splitLocation(stored: String): Pair<String, String> {
        val index = stored.indexOf(LOCATION_PREFIX)
        if (index < 0) return stored.trim() to ""
        val description = stored.substring(0, index).trim()
        val location = stored.substring(index + LOCATION_PREFIX.length).trim()
        return description to location
    }
}
