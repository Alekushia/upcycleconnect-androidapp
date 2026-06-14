package com.upcycleconnect.app.ui.suivis

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upcycleconnect.app.data.model.PurchaseDto
import com.upcycleconnect.app.data.repository.ApiResult
import com.upcycleconnect.app.data.repository.PurchaseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface SuivisContent {
    data object Loading : SuivisContent
    data class Content(val items: List<PurchaseDto>) : SuivisContent
    data object Empty : SuivisContent
    data class Error(val message: String) : SuivisContent
}

@HiltViewModel
class SuivisViewModel @Inject constructor(
    private val repository: PurchaseRepository
) : ViewModel() {

    private val _content = MutableStateFlow<SuivisContent>(SuivisContent.Loading)
    val content: StateFlow<SuivisContent> = _content.asStateFlow()

    init {
        load()
    }

    fun load() {
        _content.update { SuivisContent.Loading }
        viewModelScope.launch {
            when (val result = repository.getPurchases()) {
                is ApiResult.Success ->
                    _content.value = if (result.data.isEmpty()) {
                        SuivisContent.Empty
                    } else {
                        SuivisContent.Content(result.data)
                    }
                
                ApiResult.NotDeployed -> _content.value = SuivisContent.Empty
                is ApiResult.Error -> _content.value = SuivisContent.Error(result.message)
            }
        }
    }
}
