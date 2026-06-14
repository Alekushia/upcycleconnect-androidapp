package com.upcycleconnect.app.data.repository

import com.upcycleconnect.app.data.api.ApiService
import com.upcycleconnect.app.data.model.ContractRequest
import com.upcycleconnect.app.data.model.CreatePrestationRequest
import com.upcycleconnect.app.data.model.ParticipantDto
import com.upcycleconnect.app.data.model.PrestationDto
import com.upcycleconnect.app.data.model.PrestationImageDto
import com.upcycleconnect.app.data.model.UpdatePrestationRequest
import okhttp3.MultipartBody
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PrestationRepository @Inject constructor(
    private val api: ApiService
) {

    private val cache = mutableMapOf<Int, PrestationDto>()

    fun cached(id: Int): PrestationDto? = cache[id]

    suspend fun getPrestations(): ApiResult<List<PrestationDto>> =
        when (val result = safeApiCall { api.getPrestations() }) {
            is ApiResult.Success -> {
                cache.clear()
                result.data.data.forEach { cache[it.id] = it }
                ApiResult.Success(result.data.data)
            }
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }

    suspend fun create(req: CreatePrestationRequest): ApiResult<PrestationDto> =
        safeApiCall { api.createPrestation(req) }.also { cacheIfSuccess(it) }

    suspend fun update(id: Int, req: UpdatePrestationRequest): ApiResult<PrestationDto> =
        safeApiCall { api.updatePrestation(id, req) }.also { cacheIfSuccess(it) }

    suspend fun submit(id: Int): ApiResult<PrestationDto> =
        safeApiCall { api.submitPrestation(id) }.also { cacheIfSuccess(it) }

    suspend fun delete(id: Int): ApiResult<Unit> =
        safeApiCall { api.deletePrestation(id) }.also {
            if (it is ApiResult.Success) cache.remove(id)
        }

    private fun cacheIfSuccess(result: ApiResult<PrestationDto>) {
        if (result is ApiResult.Success) cache[result.data.id] = result.data
    }

    suspend fun getParticipants(id: Int): ApiResult<List<ParticipantDto>> =
        when (val result = safeApiCall(treat404AsNotDeployed = true) { api.getParticipants(id) }) {
            is ApiResult.Success -> ApiResult.Success(result.data.data)
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }

    suspend fun sendContract(id: Int, req: ContractRequest): ApiResult<Unit> =
        when (val result = safeApiCall(treat404AsNotDeployed = true) { api.sendContract(id, req) }) {
            is ApiResult.Success -> ApiResult.Success(Unit)
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }

    suspend fun uploadImage(
        prestationId: Int,
        file: MultipartBody.Part
    ): ApiResult<PrestationImageDto> =
        when (val result = safeApiCall { api.uploadPrestationImage(prestationId, file) }) {
            is ApiResult.Success -> ApiResult.Success(result.data)
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }

    suspend fun deleteImage(prestationId: Int, imageId: Int): ApiResult<Unit> =
        when (val result = safeApiCall { api.deletePrestationImage(prestationId, imageId) }) {
            is ApiResult.Success -> ApiResult.Success(Unit)
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }
}
