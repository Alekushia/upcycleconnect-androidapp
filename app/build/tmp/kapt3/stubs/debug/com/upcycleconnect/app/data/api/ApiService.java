package com.upcycleconnect.app.data.api;

import com.google.gson.JsonObject;
import com.upcycleconnect.app.data.model.CategoriesResponse;
import com.upcycleconnect.app.data.model.ContractRequest;
import com.upcycleconnect.app.data.model.CreatePrestationRequest;
import com.upcycleconnect.app.data.model.FavoriteToggleResponse;
import com.upcycleconnect.app.data.model.LoginRequest;
import com.upcycleconnect.app.data.model.LoginResponse;
import com.upcycleconnect.app.data.model.MarketplaceResponse;
import com.upcycleconnect.app.data.model.MessageDto;
import com.upcycleconnect.app.data.model.MessagesResponse;
import com.upcycleconnect.app.data.model.ParticipantsResponse;
import com.upcycleconnect.app.data.model.PrestationDto;
import com.upcycleconnect.app.data.model.PrestationImageDto;
import com.upcycleconnect.app.data.model.PrestationsResponse;
import com.upcycleconnect.app.data.model.ProviderProfileDto;
import com.upcycleconnect.app.data.model.PurchaseCheckoutResponse;
import com.upcycleconnect.app.data.model.PurchaseDetailResponse;
import com.upcycleconnect.app.data.model.PurchasesResponse;
import com.upcycleconnect.app.data.model.PushTokenRequest;
import com.upcycleconnect.app.data.model.RegisterRequest;
import com.upcycleconnect.app.data.model.SendMessageRequest;
import com.upcycleconnect.app.data.model.UpdatePrestationRequest;
import com.upcycleconnect.app.data.model.UserDto;
import okhttp3.MultipartBody;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u00cc\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\rJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0016\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0016\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0017J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0016\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0017J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00032\b\b\u0001\u0010\u0016\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0017J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\rJ*\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00032\u0014\b\u0001\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0\"H\u00a7@\u00a2\u0006\u0002\u0010$J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00032\b\b\u0001\u0010\'\u001a\u00020(H\u00a7@\u00a2\u0006\u0002\u0010)J\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00032\b\b\u0001\u0010\'\u001a\u00020(H\u00a7@\u00a2\u0006\u0002\u0010)J\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001e\u00100\u001a\b\u0012\u0004\u0012\u0002010\u00032\b\b\u0001\u0010\u0005\u001a\u000202H\u00a7@\u00a2\u0006\u0002\u00103J(\u00104\u001a\b\u0012\u0004\u0012\u0002010\u00032\b\b\u0001\u0010\'\u001a\u00020(2\b\b\u0001\u0010\u0005\u001a\u000205H\u00a7@\u00a2\u0006\u0002\u00106J\u001e\u00107\u001a\b\u0012\u0004\u0012\u0002010\u00032\b\b\u0001\u0010\'\u001a\u00020(H\u00a7@\u00a2\u0006\u0002\u0010)J\u001e\u00108\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\b\b\u0001\u0010\'\u001a\u00020(H\u00a7@\u00a2\u0006\u0002\u0010)J\u001e\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u00032\b\b\u0001\u0010\'\u001a\u00020(H\u00a7@\u00a2\u0006\u0002\u0010)J(\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\'\u001a\u00020(2\b\b\u0001\u0010\u0005\u001a\u00020<H\u00a7@\u00a2\u0006\u0002\u0010=J\u001e\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u00032\b\b\u0001\u0010\'\u001a\u00020(H\u00a7@\u00a2\u0006\u0002\u0010)J\u001e\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u00032\b\b\u0001\u0010\'\u001a\u00020(H\u00a7@\u00a2\u0006\u0002\u0010)J*\u0010A\u001a\b\u0012\u0004\u0012\u00020 0\u00032\u0014\b\u0003\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0\"H\u00a7@\u00a2\u0006\u0002\u0010$J(\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\u00032\b\b\u0001\u0010\'\u001a\u00020(2\b\b\u0001\u0010D\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010EJ(\u0010F\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\b\b\u0001\u0010\'\u001a\u00020(2\b\b\u0001\u0010G\u001a\u00020(H\u00a7@\u00a2\u0006\u0002\u0010HJ\u001e\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0005\u001a\u00020JH\u00a7@\u00a2\u0006\u0002\u0010KJ\u0014\u0010L\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\u00032\b\b\u0001\u0010\'\u001a\u00020(H\u00a7@\u00a2\u0006\u0002\u0010)J(\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\u00032\b\b\u0001\u0010\'\u001a\u00020(2\b\b\u0001\u0010\u0005\u001a\u00020QH\u00a7@\u00a2\u0006\u0002\u0010R\u00a8\u0006S\u00c0\u0006\u0003"}, d2 = {"Lcom/upcycleconnect/app/data/api/ApiService;", "", "login", "Lretrofit2/Response;", "Lcom/upcycleconnect/app/data/model/LoginResponse;", "req", "Lcom/upcycleconnect/app/data/model/LoginRequest;", "(Lcom/upcycleconnect/app/data/model/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "Lcom/upcycleconnect/app/data/model/RegisterRequest;", "(Lcom/upcycleconnect/app/data/model/RegisterRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "me", "Lcom/upcycleconnect/app/data/model/UserDto;", "uploadAvatar", "Lcom/google/gson/JsonObject;", "avatar", "Lokhttp3/MultipartBody$Part;", "(Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateInfo", "body", "(Lcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changePassword", "changeEmailStart", "getProviderProfile", "Lcom/upcycleconnect/app/data/model/ProviderProfileDto;", "updateProviderProfile", "getCategories", "Lcom/upcycleconnect/app/data/model/CategoriesResponse;", "getMarketplace", "Lcom/upcycleconnect/app/data/model/MarketplaceResponse;", "params", "", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "purchaseDeposit", "Lcom/upcycleconnect/app/data/model/PurchaseCheckoutResponse;", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPurchases", "Lcom/upcycleconnect/app/data/model/PurchasesResponse;", "getPurchaseDetail", "Lcom/upcycleconnect/app/data/model/PurchaseDetailResponse;", "getPrestations", "Lcom/upcycleconnect/app/data/model/PrestationsResponse;", "createPrestation", "Lcom/upcycleconnect/app/data/model/PrestationDto;", "Lcom/upcycleconnect/app/data/model/CreatePrestationRequest;", "(Lcom/upcycleconnect/app/data/model/CreatePrestationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePrestation", "Lcom/upcycleconnect/app/data/model/UpdatePrestationRequest;", "(ILcom/upcycleconnect/app/data/model/UpdatePrestationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitPrestation", "deletePrestation", "getParticipants", "Lcom/upcycleconnect/app/data/model/ParticipantsResponse;", "sendContract", "Lcom/upcycleconnect/app/data/model/ContractRequest;", "(ILcom/upcycleconnect/app/data/model/ContractRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addFavorite", "Lcom/upcycleconnect/app/data/model/FavoriteToggleResponse;", "removeFavorite", "getFavorites", "uploadPrestationImage", "Lcom/upcycleconnect/app/data/model/PrestationImageDto;", "image", "(ILokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePrestationImage", "imageId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerPushToken", "Lcom/upcycleconnect/app/data/model/PushTokenRequest;", "(Lcom/upcycleconnect/app/data/model/PushTokenRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unregisterPushToken", "getReservationMessages", "Lcom/upcycleconnect/app/data/model/MessagesResponse;", "sendReservationMessage", "Lcom/upcycleconnect/app/data/model/MessageDto;", "Lcom/upcycleconnect/app/data/model/SendMessageRequest;", "(ILcom/upcycleconnect/app/data/model/SendMessageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface ApiService {
    
    @retrofit2.http.POST(value = "api/v1/auth/login")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object login(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.model.LoginRequest req, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.LoginResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/v1/auth/register")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object register(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.model.RegisterRequest req, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.LoginResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/v1/auth/logout")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object logout(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<kotlin.Unit>> $completion);
    
    @retrofit2.http.GET(value = "api/v1/auth/me")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object me(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.UserDto>> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.POST(value = "api/v1/profile/avatar")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object uploadAvatar(@retrofit2.http.Part()
    @org.jetbrains.annotations.NotNull()
    okhttp3.MultipartBody.Part avatar, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.google.gson.JsonObject>> $completion);
    
    @retrofit2.http.PUT(value = "api/v1/profile/info")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateInfo(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.google.gson.JsonObject body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.google.gson.JsonObject>> $completion);
    
    @retrofit2.http.POST(value = "api/v1/profile/change-password")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object changePassword(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.google.gson.JsonObject body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.google.gson.JsonObject>> $completion);
    
    @retrofit2.http.POST(value = "api/v1/profile/email/start")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object changeEmailStart(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.google.gson.JsonObject body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.google.gson.JsonObject>> $completion);
    
    @retrofit2.http.GET(value = "api/v1/provider/profile")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getProviderProfile(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.ProviderProfileDto>> $completion);
    
    @retrofit2.http.PUT(value = "api/v1/provider/profile")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateProviderProfile(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.google.gson.JsonObject body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.ProviderProfileDto>> $completion);
    
    @retrofit2.http.GET(value = "api/public/v1/categories")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCategories(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.CategoriesResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/v1/provider/marketplace")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMarketplace(@retrofit2.http.QueryMap()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> params, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.MarketplaceResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/v1/provider/marketplace/{id}/purchase")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object purchaseDeposit(@retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.PurchaseCheckoutResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/v1/provider/purchases")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPurchases(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.PurchasesResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/v1/provider/purchases/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPurchaseDetail(@retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.PurchaseDetailResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/v1/provider/prestations")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPrestations(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.PrestationsResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/v1/provider/prestations")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createPrestation(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.model.CreatePrestationRequest req, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.PrestationDto>> $completion);
    
    @retrofit2.http.PUT(value = "api/v1/provider/prestations/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updatePrestation(@retrofit2.http.Path(value = "id")
    int id, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.model.UpdatePrestationRequest req, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.PrestationDto>> $completion);
    
    @retrofit2.http.PUT(value = "api/v1/provider/prestations/{id}/submit")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object submitPrestation(@retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.PrestationDto>> $completion);
    
    @retrofit2.http.DELETE(value = "api/v1/provider/prestations/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deletePrestation(@retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<kotlin.Unit>> $completion);
    
    @retrofit2.http.GET(value = "api/v1/provider/prestations/{id}/participants")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getParticipants(@retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.ParticipantsResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/v1/provider/prestations/{id}/contract")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object sendContract(@retrofit2.http.Path(value = "id")
    int id, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.model.ContractRequest req, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.google.gson.JsonObject>> $completion);
    
    @retrofit2.http.POST(value = "api/v1/provider/marketplace/{id}/favorite")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object addFavorite(@retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.FavoriteToggleResponse>> $completion);
    
    @retrofit2.http.DELETE(value = "api/v1/provider/marketplace/{id}/favorite")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object removeFavorite(@retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.FavoriteToggleResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/v1/provider/favorites")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getFavorites(@retrofit2.http.QueryMap()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> params, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.MarketplaceResponse>> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.POST(value = "api/v1/provider/prestations/{id}/images")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object uploadPrestationImage(@retrofit2.http.Path(value = "id")
    int id, @retrofit2.http.Part()
    @org.jetbrains.annotations.NotNull()
    okhttp3.MultipartBody.Part image, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.PrestationImageDto>> $completion);
    
    @retrofit2.http.DELETE(value = "api/v1/provider/prestations/{id}/images/{imageId}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deletePrestationImage(@retrofit2.http.Path(value = "id")
    int id, @retrofit2.http.Path(value = "imageId")
    int imageId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<kotlin.Unit>> $completion);
    
    @retrofit2.http.POST(value = "api/v1/notifications/push-token")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object registerPushToken(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.model.PushTokenRequest req, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.google.gson.JsonObject>> $completion);
    
    @retrofit2.http.DELETE(value = "api/v1/notifications/push-token")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object unregisterPushToken(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<kotlin.Unit>> $completion);
    
    @retrofit2.http.GET(value = "api/v1/reservations/{id}/messages")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getReservationMessages(@retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.MessagesResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/v1/reservations/{id}/messages")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object sendReservationMessage(@retrofit2.http.Path(value = "id")
    int id, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.model.SendMessageRequest req, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.upcycleconnect.app.data.model.MessageDto>> $completion);
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}