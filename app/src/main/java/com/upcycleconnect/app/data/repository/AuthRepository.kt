package com.upcycleconnect.app.data.repository

import com.onesignal.OneSignal
import com.upcycleconnect.app.data.api.ApiService
import com.upcycleconnect.app.data.local.TokenDataStore
import com.upcycleconnect.app.data.model.LoginRequest
import com.upcycleconnect.app.data.model.RegisterRequest
import javax.inject.Inject
import javax.inject.Singleton

sealed class AuthResult {
    data object Authenticated : AuthResult()
    data class EmailPending(val message: String) : AuthResult()
    data class Error(val message: String) : AuthResult()
}

@Singleton
class AuthRepository @Inject constructor(
    private val api: ApiService,
    private val tokenDataStore: TokenDataStore,
    private val notificationsRepository: NotificationsRepository
) {

    suspend fun login(email: String, password: String): AuthResult {
        return try {
            val response = api.login(LoginRequest(email.trim(), password))
            when (response.code()) {
                200 -> {
                    val body = response.body()
                    val token = body?.token
                    val user = body?.user
                    if (token != null && user != null) {
                        
                        tokenDataStore.saveSession(token, user)

                        val profileResp = try { api.getProviderProfile() } catch (e: Exception) { null }
                        if (profileResp == null || !profileResp.isSuccessful) {
                            tokenDataStore.clear()
                            return AuthResult.Error(
                                "Cette application est réservée aux prestataires.\n" +
                                "Créez un compte prestataire sur upcycleconnect.xyz."
                            )
                        }

                        AuthResult.Authenticated
                    } else {
                        AuthResult.Error("Réponse inattendue du serveur.")
                    }
                }
                202 -> AuthResult.EmailPending(
                    response.body()?.message
                        ?: "Un email de vérification a été envoyé à votre adresse."
                )
                403 -> AuthResult.EmailPending(
                    response.body()?.message
                        ?: "Votre compte n'est pas encore activé. Vérifiez votre email."
                )
                401, 422 -> AuthResult.Error("Email ou mot de passe incorrect.")
                else -> AuthResult.Error(parseMessage(response.errorBody()?.string()))
            }
        } catch (e: Exception) {
            AuthResult.Error("Erreur réseau. Vérifiez votre connexion.")
        }
    }

    suspend fun register(request: RegisterRequest): AuthResult {
        return try {
            val response = api.register(request)
            when (response.code()) {
                200 -> {
                    val body = response.body()
                    val token = body?.token
                    val user = body?.user
                    if (token != null && user != null) {
                        tokenDataStore.saveSession(token, user)
                        AuthResult.Authenticated
                    } else {
                        AuthResult.EmailPending(
                            body?.message
                                ?: "Votre compte a été créé ! Vérifiez vos emails pour activer votre compte."
                        )
                    }
                }
                201, 202 -> AuthResult.EmailPending(
                    response.body()?.message
                        ?: "Votre compte a été créé ! Vérifiez vos emails pour activer votre compte."
                )
                else -> AuthResult.Error(parseMessage(response.errorBody()?.string()))
            }
        } catch (e: Exception) {
            AuthResult.Error("Erreur réseau. Vérifiez votre connexion.")
        }
    }

    suspend fun logout() {
        notificationsRepository.unregisterPushToken()
        runCatching { OneSignal.logout() }
        runCatching { api.logout() }
        tokenDataStore.clear()
    }

    suspend fun clearSession() {
        tokenDataStore.clear()
    }

    private fun parseMessage(raw: String?): String {
        if (raw.isNullOrBlank()) return "Une erreur est survenue."
        return try {
            val json = com.google.gson.JsonParser.parseString(raw)
            if (json.isJsonObject && json.asJsonObject.has("message")) {
                json.asJsonObject.get("message").asString
            } else {
                "Une erreur est survenue."
            }
        } catch (e: Exception) {
            "Une erreur est survenue."
        }
    }
}
