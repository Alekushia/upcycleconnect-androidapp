package com.upcycleconnect.app.data.repository

import com.upcycleconnect.app.data.api.ApiService
import com.upcycleconnect.app.data.model.PurchaseDto
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PurchaseRepository @Inject constructor(
    private val api: ApiService
) {

    suspend fun getPurchases(): ApiResult<List<PurchaseDto>> =
        when (val result = safeApiCall(treat404AsNotDeployed = true) { api.getPurchases() }) {
            is ApiResult.Success -> ApiResult.Success(result.data.data)
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }

    suspend fun getPurchaseDetail(id: Int): ApiResult<PurchaseDto> =
        when (val result = safeApiCall(treat404AsNotDeployed = true) { api.getPurchaseDetail(id) }) {
            is ApiResult.Success -> ApiResult.Success(result.data.data)
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }
}
