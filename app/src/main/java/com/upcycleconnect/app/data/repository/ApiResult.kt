package com.upcycleconnect.app.data.repository

import com.google.gson.JsonParser
import retrofit2.Response
import java.io.IOException

sealed class ApiResult<out T> {
    data class Success<T>(val data: T) : ApiResult<T>()
    data class Error(val message: String, val code: Int? = null) : ApiResult<Nothing>()
    object NotDeployed : ApiResult<Nothing>()
}

suspend fun <T> safeApiCall(
    treat404AsNotDeployed: Boolean = false,
    block: suspend () -> Response<T>
): ApiResult<T> {
    return try {
        val response = block()
        when {
            response.isSuccessful -> {
                val body = response.body()
                if (body != null) {
                    ApiResult.Success(body)
                } else {
                    
                    @Suppress("UNCHECKED_CAST")
                    ApiResult.Success(Unit as T)
                }
            }
            response.code() == 404 && treat404AsNotDeployed -> ApiResult.NotDeployed
            else -> ApiResult.Error(
                message = parseErrorMessage(response) ?: defaultMessageFor(response.code()),
                code = response.code()
            )
        }
    } catch (e: IOException) {
        
        if (treat404AsNotDeployed) {
            ApiResult.NotDeployed
        } else {
            ApiResult.Error("Erreur réseau. Vérifiez votre connexion.")
        }
    } catch (e: Exception) {
        ApiResult.Error("Une erreur inattendue est survenue.")
    }
}

private fun <T> parseErrorMessage(response: Response<T>): String? {
    return try {
        val raw = response.errorBody()?.string()?.takeIf { it.isNotBlank() } ?: return null
        val json = JsonParser.parseString(raw)
        if (json.isJsonObject && json.asJsonObject.has("message")) {
            json.asJsonObject.get("message").asString
        } else {
            null
        }
    } catch (e: Exception) {
        null
    }
}

private fun defaultMessageFor(code: Int): String = when (code) {
    401, 422 -> "Email ou mot de passe incorrect"
    403 -> "Accès refusé."
    in 500..599 -> "Erreur serveur. Réessayez plus tard."
    else -> "Une erreur est survenue (code $code)."
}
