package com.upcycleconnect.app.data.repository

import com.upcycleconnect.app.data.api.ApiService
import com.upcycleconnect.app.data.model.CategoryDto
import com.upcycleconnect.app.data.model.FavoriteToggleResponse
import com.upcycleconnect.app.data.model.MarketplaceDepositDto
import com.upcycleconnect.app.data.model.PurchaseCheckoutResponse
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MarketplaceRepository @Inject constructor(
    private val api: ApiService
) {

    private val lastLoaded = mutableMapOf<Int, MarketplaceDepositDto>()

    fun cachedDeposit(id: Int): MarketplaceDepositDto? = lastLoaded[id]

    suspend fun getCategories(): ApiResult<List<CategoryDto>> =
        when (val result = safeApiCall { api.getCategories() }) {
            is ApiResult.Success -> ApiResult.Success(result.data.data)
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }

    suspend fun getMarketplace(
        query: String?,
        categoryId: Int?,
        condition: String?,
        saleType: String? = null,
        page: Int = 1
    ): ApiResult<List<MarketplaceDepositDto>> {
        val params = buildMap {
            query?.trim()?.takeIf { it.isNotEmpty() }?.let { put("q", it) }
            categoryId?.let { put("category_id", it.toString()) }
            condition?.takeIf { it.isNotBlank() }?.let { put("condition", it) }
            saleType?.takeIf { it.isNotBlank() }?.let { put("sale_type", it) }
            put("page", page.toString())
            put("per_page", "20")
        }
        return when (val result = safeApiCall(treat404AsNotDeployed = true) {
            api.getMarketplace(params)
        }) {
            is ApiResult.Success -> {
                result.data.data.forEach { lastLoaded[it.id] = it }
                ApiResult.Success(result.data.data)
            }
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }
    }

    suspend fun purchase(depositId: Int): ApiResult<PurchaseCheckoutResponse> =
        when (val result = safeApiCall(treat404AsNotDeployed = true) {
            api.purchaseDeposit(depositId)
        }) {
            is ApiResult.Success -> ApiResult.Success(result.data)
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }

    suspend fun toggleFavorite(depositId: Int, add: Boolean): ApiResult<FavoriteToggleResponse> {
        val result = safeApiCall {
            if (add) api.addFavorite(depositId) else api.removeFavorite(depositId)
        }
        if (result is ApiResult.Success) {
            lastLoaded[depositId]?.let { cached ->
                lastLoaded[depositId] = cached.copy(is_favorited = result.data.is_favorited)
            }
        }
        return when (result) {
            is ApiResult.Success -> ApiResult.Success(result.data)
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }
    }

    suspend fun getFavorites(): ApiResult<List<MarketplaceDepositDto>> =
        when (val result = safeApiCall(treat404AsNotDeployed = true) {
            api.getFavorites()
        }) {
            is ApiResult.Success -> {
                result.data.data.forEach { lastLoaded[it.id] = it }
                ApiResult.Success(result.data.data)
            }
            is ApiResult.Error -> result
            ApiResult.NotDeployed -> ApiResult.NotDeployed
        }
}
