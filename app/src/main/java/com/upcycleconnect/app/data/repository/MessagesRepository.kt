package com.upcycleconnect.app.data.repository

import com.upcycleconnect.app.data.api.ApiService
import com.upcycleconnect.app.data.model.MessageDto
import com.upcycleconnect.app.data.model.SendMessageRequest
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MessagesRepository @Inject constructor(
    private val api: ApiService
) {

    suspend fun getMessages(reservationId: Int): ApiResult<List<MessageDto>> =
        when (val result = safeApiCall { api.getReservationMessages(reservationId) }) {
            is ApiResult.Success -> ApiResult.Success(result.data.data)
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }

    suspend fun sendMessage(reservationId: Int, content: String): ApiResult<MessageDto> =
        when (val result = safeApiCall {
            api.sendReservationMessage(reservationId, SendMessageRequest(content))
        }) {
            is ApiResult.Success -> ApiResult.Success(result.data)
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }
}
