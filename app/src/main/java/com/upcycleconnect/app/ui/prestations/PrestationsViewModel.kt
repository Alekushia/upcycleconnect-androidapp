package com.upcycleconnect.app.ui.prestations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upcycleconnect.app.data.model.PrestationDto
import com.upcycleconnect.app.data.repository.ApiResult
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

sealed interface PrestationsContent {
    data object Loading : PrestationsContent
    data class Content(
        val published: List<PrestationDto>,
        val drafts: List<PrestationDto>
    ) : PrestationsContent
    data object Empty : PrestationsContent
    data class Error(val message: String) : PrestationsContent
}

@HiltViewModel
class PrestationsViewModel @Inject constructor(
    private val repository: PrestationRepository
) : ViewModel() {

    private val _content = MutableStateFlow<PrestationsContent>(PrestationsContent.Loading)
    val content: StateFlow<PrestationsContent> = _content.asStateFlow()

    private val _messages = Channel<String>(Channel.BUFFERED)
    val messages = _messages.receiveAsFlow()

    init {
        load()
    }

    fun load() {
        _content.update { PrestationsContent.Loading }
        viewModelScope.launch {
            when (val result = repository.getPrestations()) {
                is ApiResult.Success -> {
                    val drafts = result.data.filter { it.status.equals("draft", ignoreCase = true) }
                    val published = result.data.filter { !it.status.equals("draft", ignoreCase = true) }
                    _content.value = if (result.data.isEmpty()) {
                        PrestationsContent.Empty
                    } else {
                        PrestationsContent.Content(published = published, drafts = drafts)
                    }
                }
                ApiResult.NotDeployed -> _content.value = PrestationsContent.Empty
                is ApiResult.Error -> _content.value = PrestationsContent.Error(result.message)
            }
        }
    }

    fun delete(id: Int) {
        viewModelScope.launch {
            when (val result = repository.delete(id)) {
                is ApiResult.Success -> {
                    _messages.send("Prestation supprimée")
                    load()
                }
                is ApiResult.Error -> _messages.send(result.message)
                ApiResult.NotDeployed -> _messages.send("Action indisponible pour le moment")
            }
        }
    }
}
