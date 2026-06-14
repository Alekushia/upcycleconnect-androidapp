package com.upcycleconnect.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.onesignal.OneSignal
import com.upcycleconnect.app.data.local.TokenDataStore
import com.upcycleconnect.app.data.repository.AuthRepository
import com.upcycleconnect.app.data.repository.NotificationsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface AuthGate {
    data object Loading : AuthGate
    data object LoggedOut : AuthGate
    data object LoggedIn : AuthGate
}

@HiltViewModel
class MainViewModel @Inject constructor(
    private val tokenDataStore: TokenDataStore,
    private val authRepository: AuthRepository,
    private val notificationsRepository: NotificationsRepository
) : ViewModel() {

    private val _authGate = MutableStateFlow<AuthGate>(AuthGate.Loading)
    val authGate: StateFlow<AuthGate> = _authGate.asStateFlow()

    init {
        resolveInitialState()
    }

    private fun resolveInitialState() {
        viewModelScope.launch {
            val token = tokenDataStore.token.first()
            if (token.isNullOrBlank()) {
                _authGate.value = AuthGate.LoggedOut
            } else {
                _authGate.value = AuthGate.LoggedIn
                registerPushToken()
            }
        }
    }

    fun onAuthenticated() {
        _authGate.value = AuthGate.LoggedIn
        registerPushToken()
    }

    fun onSessionInvalidated() {
        viewModelScope.launch {
            authRepository.clearSession()
            _authGate.value = AuthGate.LoggedOut
        }
    }

    private fun registerPushToken() {
        viewModelScope.launch {
            runCatching { OneSignal.Notifications.requestPermission(false) }

            val playerId = resolvePlayerId()
            if (!playerId.isNullOrBlank()) {
                notificationsRepository.registerPushToken(playerId)
            }
        }
    }

    private suspend fun resolvePlayerId(): String? {
        repeat(PLAYER_ID_RETRIES) {
            val id = OneSignal.User.pushSubscription.id
            if (!id.isNullOrBlank()) return id
            delay(PLAYER_ID_RETRY_DELAY_MS)
        }
        return OneSignal.User.pushSubscription.id?.takeIf { it.isNotBlank() }
    }

    private companion object {
        const val PLAYER_ID_RETRIES = 5
        const val PLAYER_ID_RETRY_DELAY_MS = 800L
    }
}
