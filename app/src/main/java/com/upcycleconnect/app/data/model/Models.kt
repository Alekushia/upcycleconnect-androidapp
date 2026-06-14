package com.upcycleconnect.app.data.model

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val first_name: String,
    val last_name: String,
    val email: String,
    val password: String,
    val phone: String?,
    val account_type: String = "provider",
    val company_name: String?,
    val siret: String?
)

data class LoginResponse(
    val token: String?,
    val user: UserDto?,
    val message: String?,
    @SerializedName("pending_verification")
    val pendingVerification: Boolean? = null
)

data class UserDto(
    val id: Int,
    val first_name: String,
    val last_name: String,
    val email: String,
    val phone: String?,
    val avatar_url: String?,
    val status: String,
    val role: String? = null
) {
    val fullName: String get() = listOf(first_name, last_name).filter { it.isNotBlank() }.joinToString(" ")
}

data class ProviderProfileDto(
    val company_name: String,
    val siret: String?,
    val description: String?,
    val website: String?,
    val status: String
)

data class CategoryDto(
    val id: Int,
    val name: String,
    val color: String? = null,
    val icon: String? = null,
    val slug: String? = null
)

data class CategoriesResponse(val data: List<CategoryDto>)

data class CollectionPointDto(
    val id: Int,
    val name: String,
    val address: String,
    val city: String,
    val latitude: Double?,
    val longitude: Double?,
    val opening_hours: String?
)

data class MarketplaceDepositDto(
    val id: Int,
    val title: String,
    val description: String,
    val condition: String,
    val sale_type: String,
    val price_cents: Int = 0,
    val photo1: String?,
    val photo2: String? = null,
    val photo3: String? = null,
    val qr_code: String? = null,
    val is_favorited: Boolean = false,
    val purchased_by: Int? = null,
    val category: CategoryDto?,
    val collection_point: CollectionPointDto?,
    val user: UserDto? = null,
    val estimated_weight: Double?,
    val created_at: String
)

data class MarketplaceResponse(
    val data: List<MarketplaceDepositDto>,
    val meta: MetaDto? = null
)

data class PurchaseCheckoutResponse(
    val type: String,
    val checkout_url: String? = null,
    val qr_code: String? = null,
    val data: PurchaseDonData? = null
)

data class PurchaseDonData(
    val id: Int,
    val deposit_id: Int,
    val provider_id: Int,
    val amount_cents: Int,
    val status: String,
    val paid_at: String?,
    val deposit: DepositInPurchaseDto? = null
)

data class DepositInPurchaseDto(
    val id: Int,
    val title: String,
    val photo1: String?,
    val qr_code: String?,
    val sale_type: String = "vente",
    val price_cents: Int = 0,
    val category: CategoryDto? = null,
    val collection_point: CollectionPointDto? = null
)

data class PurchaseDto(
    val id: Int,
    val status: String,
    val amount_cents: Long,
    val paid_at: String? = null,
    val deposit: DepositInPurchaseDto
)

data class PurchasesResponse(val data: List<PurchaseDto>)

data class PurchaseDetailResponse(val data: PurchaseDto)

data class PrestationImageDto(
    val id: Int,
    val url: String,
    val order: Int
)

data class PrestationDto(
    val id: Int,
    val title: String,
    val description: String?,
    val price: String?,
    val price_type: String,
    val status: String,
    val category: CategoryDto?,
    val images: List<PrestationImageDto> = emptyList()
)

data class PrestationsResponse(
    val data: List<PrestationDto>,
    val meta: MetaDto?
)

data class MetaDto(
    val current_page: Int,
    val last_page: Int,
    val total: Int
)

data class CreatePrestationRequest(
    val title: String,
    val category_id: Int?,
    val description: String?,
    val price: String?,
    val price_type: String
)

data class UpdatePrestationRequest(
    val title: String?,
    val category_id: Int?,
    val description: String?,
    val price: String?,
    val price_type: String?
)

data class ParticipantDto(
    val id: Int,
    val first_name: String,
    val last_name: String,
    val email: String,
    val avatar_url: String? = null,
    val registered_at: String
)

data class ParticipantsResponse(val data: List<ParticipantDto>)

data class ContractRequest(
    val rules: String,
    val description: String,
    val location: String,
    val scheduled_at: String
)

data class FavoriteToggleResponse(
    val message: String? = null,
    val is_favorited: Boolean
)

data class PushTokenRequest(
    val player_id: String
)

data class MessageDto(
    val id: Int,
    val content: String,
    val sender_id: Int,
    val sender_name: String? = null,
    val created_at: String
)

data class MessagesResponse(val data: List<MessageDto>)

data class SendMessageRequest(val content: String)
