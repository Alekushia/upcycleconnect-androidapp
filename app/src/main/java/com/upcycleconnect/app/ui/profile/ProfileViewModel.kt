package com.upcycleconnect.app.ui.profile

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upcycleconnect.app.data.model.ProviderProfileDto
import com.upcycleconnect.app.data.model.UserDto
import com.upcycleconnect.app.data.repository.ApiResult
import com.upcycleconnect.app.data.repository.AuthRepository
import com.upcycleconnect.app.data.repository.ProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream
import javax.inject.Inject

data class ProfileUiState(
    val loading: Boolean = true,
    val user: UserDto? = null,
    val company: ProviderProfileDto? = null,
    val error: String? = null,
    val uploadingAvatar: Boolean = false,
    val savingSheet: Boolean = false
)

sealed interface ProfileEvent {
    data class Message(val message: String) : ProfileEvent
    data object SheetSaved : ProfileEvent
    data object LoggedOut : ProfileEvent
}

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val profileRepository: ProfileRepository,
    private val authRepository: AuthRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileUiState())
    val state: StateFlow<ProfileUiState> = _state.asStateFlow()

    private val _events = Channel<ProfileEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    init {
        load()
    }

    fun load() {
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            val userResult = profileRepository.getMe()
            val companyResult = profileRepository.getProviderProfile()

            val user = (userResult as? ApiResult.Success)?.data
            val company = (companyResult as? ApiResult.Success)?.data

            if (user == null && userResult is ApiResult.Error) {
                _state.update { it.copy(loading = false, error = userResult.message) }
            } else {
                _state.update {
                    it.copy(loading = false, user = user, company = company, error = null)
                }
            }
        }
    }

    fun uploadAvatar(uri: Uri) {
        _state.update { it.copy(uploadingAvatar = true) }
        viewModelScope.launch {
            val file = copyUriToCache(uri)
            if (file == null) {
                _state.update { it.copy(uploadingAvatar = false) }
                _events.send(ProfileEvent.Message("Impossible de lire l'image sélectionnée."))
                return@launch
            }
            when (val result = profileRepository.uploadAvatar(file)) {
                is ApiResult.Success -> {
                    _state.update { it.copy(uploadingAvatar = false) }
                    load()
                    _events.send(ProfileEvent.Message("Photo de profil mise à jour"))
                }
                is ApiResult.Error -> {
                    _state.update { it.copy(uploadingAvatar = false) }
                    _events.send(ProfileEvent.Message(result.message))
                }
                ApiResult.NotDeployed -> {
                    _state.update { it.copy(uploadingAvatar = false) }
                    _events.send(ProfileEvent.Message("Action indisponible pour le moment"))
                }
            }
            file.delete()
        }
    }

    fun updateInfo(firstName: String, lastName: String, phone: String?) {
        runSheetAction {
            profileRepository.updateInfo(firstName, lastName, phone).toUnit()
        }
    }

    fun updateCompany(companyName: String, description: String?, website: String?) {
        runSheetAction {
            profileRepository.updateCompany(companyName, description, website).toUnit()
        }
    }

    fun changeEmail(newEmail: String, onSuccessMessage: (String) -> Unit) {
        _state.update { it.copy(savingSheet = true) }
        viewModelScope.launch {
            when (val result = profileRepository.changeEmail(newEmail)) {
                is ApiResult.Success -> {
                    _state.update { it.copy(savingSheet = false) }
                    onSuccessMessage("Un email de vérification a été envoyé à votre ancienne adresse.")
                    _events.send(ProfileEvent.SheetSaved)
                }
                is ApiResult.Error -> {
                    _state.update { it.copy(savingSheet = false) }
                    _events.send(ProfileEvent.Message(result.message))
                }
                ApiResult.NotDeployed -> {
                    _state.update { it.copy(savingSheet = false) }
                    _events.send(ProfileEvent.Message("Action indisponible pour le moment"))
                }
            }
        }
    }

    fun changePassword(current: String, new: String) {
        runSheetAction {
            profileRepository.changePassword(current, new).toUnit()
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
            _events.send(ProfileEvent.LoggedOut)
        }
    }

    private fun runSheetAction(block: suspend () -> ApiResult<Unit>) {
        _state.update { it.copy(savingSheet = true) }
        viewModelScope.launch {
            when (val result = block()) {
                is ApiResult.Success -> {
                    _state.update { it.copy(savingSheet = false) }
                    load()
                    _events.send(ProfileEvent.SheetSaved)
                }
                is ApiResult.Error -> {
                    _state.update { it.copy(savingSheet = false) }
                    _events.send(ProfileEvent.Message(result.message))
                }
                ApiResult.NotDeployed -> {
                    _state.update { it.copy(savingSheet = false) }
                    _events.send(ProfileEvent.Message("Action indisponible pour le moment"))
                }
            }
        }
    }

    private fun <T> ApiResult<T>.toUnit(): ApiResult<Unit> = when (this) {
        is ApiResult.Success -> ApiResult.Success(Unit)
        is ApiResult.Error -> this
        ApiResult.NotDeployed -> ApiResult.NotDeployed
    }

    private fun copyUriToCache(uri: Uri): File? {
        return try {
            val extension = when (context.contentResolver.getType(uri)) {
                "image/png" -> "png"
                "image/webp" -> "webp"
                else -> "jpg"
            }
            val file = File(context.cacheDir, "avatar_upload_${System.currentTimeMillis()}.$extension")
            context.contentResolver.openInputStream(uri)?.use { input ->
                FileOutputStream(file).use { output -> input.copyTo(output) }
            } ?: return null
            file
        } catch (e: Exception) {
            null
        }
    }
}
