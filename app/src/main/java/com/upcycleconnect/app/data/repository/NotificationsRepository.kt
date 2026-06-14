package com.upcycleconnect.app.data.repository

import com.upcycleconnect.app.data.api.ApiService
import com.upcycleconnect.app.data.model.PushTokenRequest
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotificationsRepository @Inject constructor(
    private val api: ApiService
) {

    suspend fun registerPushToken(playerId: String): ApiResult<Unit> {
        if (playerId.isBlank()) return ApiResult.Success(Unit)
        return when (safeApiCall { api.registerPushToken(PushTokenRequest(playerId)) }) {
            is ApiResult.Success -> ApiResult.Success(Unit)
            is ApiResult.Error -> ApiResult.Success(Unit)
            ApiResult.NotDeployed -> ApiResult.Success(Unit)
        }
    }

    suspend fun unregisterPushToken(): ApiResult<Unit> =
        when (safeApiCall { api.unregisterPushToken() }) {
            is ApiResult.Success -> ApiResult.Success(Unit)
            else -> ApiResult.Success(Unit)
        }
}
