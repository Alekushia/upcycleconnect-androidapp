package com.upcycleconnect.app.data.repository

import com.google.gson.Gson
import com.google.gson.JsonObject
import com.upcycleconnect.app.data.api.ApiService
import com.upcycleconnect.app.data.local.TokenDataStore
import com.upcycleconnect.app.data.model.ProviderProfileDto
import com.upcycleconnect.app.data.model.UserDto
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProfileRepository @Inject constructor(
    private val api: ApiService,
    private val tokenDataStore: TokenDataStore,
    private val gson: Gson
) {

    suspend fun getMe(): ApiResult<UserDto> {
        val result = safeApiCall { api.me() }
        if (result is ApiResult.Success) {
            tokenDataStore.saveUser(result.data)
        }
        return result
    }

    suspend fun getProviderProfile(): ApiResult<ProviderProfileDto> =
        safeApiCall { api.getProviderProfile() }

    suspend fun updateInfo(
        firstName: String,
        lastName: String,
        phone: String?
    ): ApiResult<UserDto> {
        val body = JsonObject().apply {
            addProperty("first_name", firstName)
            addProperty("last_name", lastName)
            addProperty("phone", phone)
        }
        val result = safeApiCall { api.updateInfo(body) }
        return when (result) {
            is ApiResult.Success -> {
                val user = runCatching { gson.fromJson(result.data, UserDto::class.java) }.getOrNull()
                if (user != null) {
                    tokenDataStore.saveUser(user)
                    ApiResult.Success(user)
                } else {
                    ApiResult.Error("Réponse inattendue du serveur.")
                }
            }
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }
    }

    suspend fun updateCompany(
        companyName: String,
        description: String?,
        website: String?
    ): ApiResult<ProviderProfileDto> {
        val body = JsonObject().apply {
            addProperty("company_name", companyName)
            addProperty("description", description)
            addProperty("website", website)
        }
        return safeApiCall { api.updateProviderProfile(body) }
    }

    suspend fun changeEmail(newEmail: String): ApiResult<JsonObject> {
        val body = JsonObject().apply { addProperty("new_email", newEmail.trim()) }
        return safeApiCall { api.changeEmailStart(body) }
    }

    suspend fun changePassword(current: String, new: String): ApiResult<JsonObject> {
        
        val body = JsonObject().apply {
            addProperty("current", current)
            addProperty("new", new)
        }
        return safeApiCall { api.changePassword(body) }
    }

    suspend fun uploadAvatar(file: File): ApiResult<String> {
        val mediaType = when (file.extension.lowercase()) {
            "png" -> "image/png"
            "webp" -> "image/webp"
            else -> "image/jpeg"
        }.toMediaTypeOrNull()
        val part = MultipartBody.Part.createFormData(
            name = "avatar",
            filename = file.name,
            body = file.asRequestBody(mediaType)
        )
        return when (val result = safeApiCall { api.uploadAvatar(part) }) {
            is ApiResult.Success -> {
                val url = result.data.takeIf { it.has("avatar_url") }
                    ?.get("avatar_url")?.asString
                if (url != null) {
                    
                    runCatching { getMe() }
                    ApiResult.Success(url)
                } else {
                    ApiResult.Error("Réponse inattendue du serveur.")
                }
            }
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }
    }
}
