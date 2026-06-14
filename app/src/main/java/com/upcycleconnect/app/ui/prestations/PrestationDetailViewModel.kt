package com.upcycleconnect.app.ui.prestations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upcycleconnect.app.data.model.ContractRequest
import com.upcycleconnect.app.data.model.ParticipantDto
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

data class PrestationDetailUiState(
    val loading: Boolean = true,
    val prestation: PrestationDto? = null,
    val participants: List<ParticipantDto> = emptyList(),
    val error: String? = null,
    val submitting: Boolean = false,
    val sendingContract: Boolean = false
)

sealed interface PrestationDetailEvent {
    data class Message(val message: String) : PrestationDetailEvent
    data object ContractSent : PrestationDetailEvent
    data object Refreshed : PrestationDetailEvent
}

@HiltViewModel
class PrestationDetailViewModel @Inject constructor(
    private val repository: PrestationRepository
) : ViewModel() {

    private val _state = MutableStateFlow(PrestationDetailUiState())
    val state: StateFlow<PrestationDetailUiState> = _state.asStateFlow()

    private val _events = Channel<PrestationDetailEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    private var currentId: Int? = null

    fun load(id: Int) {
        currentId = id
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            val cached = repository.cached(id)
            if (cached != null) {
                _state.update { it.copy(loading = false, prestation = cached) }
            } else {
                
                repository.getPrestations()
                val refreshed = repository.cached(id)
                if (refreshed != null) {
                    _state.update { it.copy(loading = false, prestation = refreshed) }
                } else {
                    _state.update {
                        it.copy(loading = false, error = "Prestation introuvable.")
                    }
                }
            }
            loadParticipants(id)
        }
    }

    private suspend fun loadParticipants(id: Int) {
        when (val result = repository.getParticipants(id)) {
            is ApiResult.Success -> _state.update { it.copy(participants = result.data) }
            
            ApiResult.NotDeployed -> _state.update { it.copy(participants = emptyList()) }
            is ApiResult.Error -> _state.update { it.copy(participants = emptyList()) }
        }
    }

    fun submit() {
        val id = currentId ?: return
        _state.update { it.copy(submitting = true) }
        viewModelScope.launch {
            when (val result = repository.submit(id)) {
                is ApiResult.Success -> {
                    _state.update { it.copy(submitting = false, prestation = result.data) }
                    _events.send(PrestationDetailEvent.Message("Prestation soumise pour validation"))
                }
                is ApiResult.Error -> {
                    _state.update { it.copy(submitting = false) }
                    _events.send(PrestationDetailEvent.Message(result.message))
                }
                ApiResult.NotDeployed -> {
                    _state.update { it.copy(submitting = false) }
                    _events.send(PrestationDetailEvent.Message("Action indisponible pour le moment"))
                }
            }
        }
    }

    fun sendContract(request: ContractRequest) {
        val id = currentId ?: return
        _state.update { it.copy(sendingContract = true) }
        viewModelScope.launch {
            when (repository.sendContract(id, request)) {
                is ApiResult.Success -> {
                    _state.update { it.copy(sendingContract = false) }
                    _events.send(PrestationDetailEvent.ContractSent)
                }
                else -> {
                    
                    _state.update { it.copy(sendingContract = false) }
                    _events.send(
                        PrestationDetailEvent.Message(
                            "Erreur lors de l'envoi — vérifiez votre connexion"
                        )
                    )
                }
            }
        }
    }
}
