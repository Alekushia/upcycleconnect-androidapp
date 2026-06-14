package com.upcycleconnect.app.data.api

import com.google.gson.JsonObject
import com.upcycleconnect.app.data.model.CategoriesResponse
import com.upcycleconnect.app.data.model.ContractRequest
import com.upcycleconnect.app.data.model.CreatePrestationRequest
import com.upcycleconnect.app.data.model.FavoriteToggleResponse
import com.upcycleconnect.app.data.model.LoginRequest
import com.upcycleconnect.app.data.model.LoginResponse
import com.upcycleconnect.app.data.model.MarketplaceResponse
import com.upcycleconnect.app.data.model.MessageDto
import com.upcycleconnect.app.data.model.MessagesResponse
import com.upcycleconnect.app.data.model.ParticipantsResponse
import com.upcycleconnect.app.data.model.PrestationDto
import com.upcycleconnect.app.data.model.PrestationImageDto
import com.upcycleconnect.app.data.model.PrestationsResponse
import com.upcycleconnect.app.data.model.ProviderProfileDto
import com.upcycleconnect.app.data.model.PurchaseCheckoutResponse
import com.upcycleconnect.app.data.model.PurchaseDetailResponse
import com.upcycleconnect.app.data.model.PurchasesResponse
import com.upcycleconnect.app.data.model.PushTokenRequest
import com.upcycleconnect.app.data.model.RegisterRequest
import com.upcycleconnect.app.data.model.SendMessageRequest
import com.upcycleconnect.app.data.model.UpdatePrestationRequest
import com.upcycleconnect.app.data.model.UserDto
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.QueryMap

interface ApiService {

    @POST("api/v1/auth/login")
    suspend fun login(@Body req: LoginRequest): Response<LoginResponse>

    @POST("api/v1/auth/register")
    suspend fun register(@Body req: RegisterRequest): Response<LoginResponse>

    @POST("api/v1/auth/logout")
    suspend fun logout(): Response<Unit>

    @GET("api/v1/auth/me")
    suspend fun me(): Response<UserDto>

    @Multipart
    @POST("api/v1/profile/avatar")
    suspend fun uploadAvatar(@Part avatar: MultipartBody.Part): Response<JsonObject>

    @PUT("api/v1/profile/info")
    suspend fun updateInfo(@Body body: JsonObject): Response<JsonObject>

    @POST("api/v1/profile/change-password")
    suspend fun changePassword(@Body body: JsonObject): Response<JsonObject>

    @POST("api/v1/profile/email/start")
    suspend fun changeEmailStart(@Body body: JsonObject): Response<JsonObject>

    @GET("api/v1/provider/profile")
    suspend fun getProviderProfile(): Response<ProviderProfileDto>

    @PUT("api/v1/provider/profile")
    suspend fun updateProviderProfile(@Body body: JsonObject): Response<ProviderProfileDto>

    @GET("api/public/v1/categories")
    suspend fun getCategories(): Response<CategoriesResponse>

    @GET("api/v1/provider/marketplace")
    suspend fun getMarketplace(@QueryMap params: Map<String, String>): Response<MarketplaceResponse>

    @POST("api/v1/provider/marketplace/{id}/purchase")
    suspend fun purchaseDeposit(@Path("id") id: Int): Response<PurchaseCheckoutResponse>

    @GET("api/v1/provider/purchases")
    suspend fun getPurchases(): Response<PurchasesResponse>

    @GET("api/v1/provider/purchases/{id}")
    suspend fun getPurchaseDetail(@Path("id") id: Int): Response<PurchaseDetailResponse>

    @GET("api/v1/provider/prestations")
    suspend fun getPrestations(): Response<PrestationsResponse>

    @POST("api/v1/provider/prestations")
    suspend fun createPrestation(@Body req: CreatePrestationRequest): Response<PrestationDto>

    @PUT("api/v1/provider/prestations/{id}")
    suspend fun updatePrestation(
        @Path("id") id: Int,
        @Body req: UpdatePrestationRequest
    ): Response<PrestationDto>

    @PUT("api/v1/provider/prestations/{id}/submit")
    suspend fun submitPrestation(@Path("id") id: Int): Response<PrestationDto>

    @DELETE("api/v1/provider/prestations/{id}")
    suspend fun deletePrestation(@Path("id") id: Int): Response<Unit>

    @GET("api/v1/provider/prestations/{id}/participants")
    suspend fun getParticipants(@Path("id") id: Int): Response<ParticipantsResponse>

    @POST("api/v1/provider/prestations/{id}/contract")
    suspend fun sendContract(
        @Path("id") id: Int,
        @Body req: ContractRequest
    ): Response<JsonObject>

    @POST("api/v1/provider/marketplace/{id}/favorite")
    suspend fun addFavorite(@Path("id") id: Int): Response<FavoriteToggleResponse>

    @DELETE("api/v1/provider/marketplace/{id}/favorite")
    suspend fun removeFavorite(@Path("id") id: Int): Response<FavoriteToggleResponse>

    @GET("api/v1/provider/favorites")
    suspend fun getFavorites(@QueryMap params: Map<String, String> = emptyMap()): Response<MarketplaceResponse>

    @Multipart
    @POST("api/v1/provider/prestations/{id}/images")
    suspend fun uploadPrestationImage(
        @Path("id") id: Int,
        @Part image: MultipartBody.Part
    ): Response<PrestationImageDto>

    @DELETE("api/v1/provider/prestations/{id}/images/{imageId}")
    suspend fun deletePrestationImage(
        @Path("id") id: Int,
        @Path("imageId") imageId: Int
    ): Response<Unit>

    @POST("api/v1/notifications/push-token")
    suspend fun registerPushToken(@Body req: PushTokenRequest): Response<JsonObject>

    @DELETE("api/v1/notifications/push-token")
    suspend fun unregisterPushToken(): Response<Unit>

    @GET("api/v1/reservations/{id}/messages")
    suspend fun getReservationMessages(@Path("id") id: Int): Response<MessagesResponse>

    @POST("api/v1/reservations/{id}/messages")
    suspend fun sendReservationMessage(
        @Path("id") id: Int,
        @Body req: SendMessageRequest
    ): Response<MessageDto>
}
