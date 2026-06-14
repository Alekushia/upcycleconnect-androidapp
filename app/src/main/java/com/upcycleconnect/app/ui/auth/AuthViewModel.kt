package com.upcycleconnect.app.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upcycleconnect.app.data.model.RegisterRequest
import com.upcycleconnect.app.data.repository.AuthRepository
import com.upcycleconnect.app.data.repository.AuthResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthUiState(
    val loading: Boolean = false,
    val error: String? = null
)

sealed interface AuthNavEvent {
    data object Authenticated : AuthNavEvent
    data class EmailPending(val message: String) : AuthNavEvent
}

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(AuthUiState())
    val state: StateFlow<AuthUiState> = _state.asStateFlow()

    private val _events = Channel<AuthNavEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun clearError() = _state.update { it.copy(error = null) }

    fun login(email: String, password: String) {
        if (!validateLogin(email, password)) return
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            when (val result = authRepository.login(email, password)) {
                AuthResult.Authenticated -> {
                    _state.update { it.copy(loading = false) }
                    _events.send(AuthNavEvent.Authenticated)
                }
                is AuthResult.EmailPending -> {
                    _state.update { it.copy(loading = false) }
                    _events.send(AuthNavEvent.EmailPending(result.message))
                }
                is AuthResult.Error -> {
                    _state.update { it.copy(loading = false, error = result.message) }
                }
            }
        }
    }

    fun register(form: RegisterForm) {
        val validation = form.validate()
        if (validation != null) {
            _state.update { it.copy(error = validation) }
            return
        }
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            val request = RegisterRequest(
                first_name = form.firstName.trim(),
                last_name = form.lastName.trim(),
                email = form.email.trim(),
                password = form.password,
                phone = form.phone.trim().takeIf { it.isNotEmpty() },
                company_name = form.companyName.trim(),
                siret = form.siret.trim().takeIf { it.isNotEmpty() }
            )
            when (val result = authRepository.register(request)) {
                AuthResult.Authenticated -> {
                    _state.update { it.copy(loading = false) }
                    _events.send(AuthNavEvent.Authenticated)
                }
                is AuthResult.EmailPending -> {
                    _state.update { it.copy(loading = false) }
                    _events.send(AuthNavEvent.EmailPending(result.message))
                }
                is AuthResult.Error -> {
                    _state.update { it.copy(loading = false, error = result.message) }
                }
            }
        }
    }

    private fun validateLogin(email: String, password: String): Boolean {
        if (email.isBlank() || password.isBlank()) {
            _state.update { it.copy(error = "Veuillez renseigner votre email et votre mot de passe.") }
            return false
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()) {
            _state.update { it.copy(error = "Adresse email invalide.") }
            return false
        }
        return true
    }
}

data class RegisterForm(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val phone: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val companyName: String = "",
    val siret: String = ""
) {
    
    fun validate(): String? {
        if (firstName.isBlank() || lastName.isBlank()) return "Le prénom et le nom sont obligatoires."
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()) {
            return "Adresse email invalide."
        }
        if (password.length < 8) return "Le mot de passe doit contenir au moins 8 caractères."
        if (password != confirmPassword) return "Les mots de passe ne correspondent pas."
        if (companyName.isBlank()) return "Le nom de l'entreprise est obligatoire."
        val siretTrim = siret.trim()
        if (siretTrim.isNotEmpty() && (siretTrim.length != 14 || !siretTrim.all { it.isDigit() })) {
            return "Le SIRET doit contenir 14 chiffres."
        }
        return null
    }
}
