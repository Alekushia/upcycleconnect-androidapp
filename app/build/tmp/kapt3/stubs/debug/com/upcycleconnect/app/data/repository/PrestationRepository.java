package com.upcycleconnect.app.data.repository;

import com.upcycleconnect.app.data.api.ApiService;
import com.upcycleconnect.app.data.model.ContractRequest;
import com.upcycleconnect.app.data.model.CreatePrestationRequest;
import com.upcycleconnect.app.data.model.ParticipantDto;
import com.upcycleconnect.app.data.model.PrestationDto;
import com.upcycleconnect.app.data.model.PrestationImageDto;
import com.upcycleconnect.app.data.model.UpdatePrestationRequest;
import okhttp3.MultipartBody;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\bJ\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e0\rH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0013J$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u000b\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\r2\u0006\u0010\u000b\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0018J\u0016\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0002J\"\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u000e0\r2\u0006\u0010\u000b\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0018J$\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\r2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020 H\u0086@\u00a2\u0006\u0002\u0010!J$\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\r2\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020&H\u0086@\u00a2\u0006\u0002\u0010\'J$\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001a0\r2\u0006\u0010$\u001a\u00020\b2\u0006\u0010)\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006+"}, d2 = {"Lcom/upcycleconnect/app/data/repository/PrestationRepository;", "", "api", "Lcom/upcycleconnect/app/data/api/ApiService;", "<init>", "(Lcom/upcycleconnect/app/data/api/ApiService;)V", "cache", "", "", "Lcom/upcycleconnect/app/data/model/PrestationDto;", "cached", "id", "getPrestations", "Lcom/upcycleconnect/app/data/repository/ApiResult;", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "create", "req", "Lcom/upcycleconnect/app/data/model/CreatePrestationRequest;", "(Lcom/upcycleconnect/app/data/model/CreatePrestationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "Lcom/upcycleconnect/app/data/model/UpdatePrestationRequest;", "(ILcom/upcycleconnect/app/data/model/UpdatePrestationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submit", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "", "cacheIfSuccess", "result", "getParticipants", "Lcom/upcycleconnect/app/data/model/ParticipantDto;", "sendContract", "Lcom/upcycleconnect/app/data/model/ContractRequest;", "(ILcom/upcycleconnect/app/data/model/ContractRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadImage", "Lcom/upcycleconnect/app/data/model/PrestationImageDto;", "prestationId", "file", "Lokhttp3/MultipartBody$Part;", "(ILokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteImage", "imageId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class PrestationRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.upcycleconnect.app.data.api.ApiService api = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<java.lang.Integer, com.upcycleconnect.app.data.model.PrestationDto> cache = null;
    
    @javax.inject.Inject()
    public PrestationRepository(@org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.api.ApiService api) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.upcycleconnect.app.data.model.PrestationDto cached(int id) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getPrestations(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<? extends java.util.List<com.upcycleconnect.app.data.model.PrestationDto>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object create(@org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.model.CreatePrestationRequest req, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<com.upcycleconnect.app.data.model.PrestationDto>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object update(int id, @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.model.UpdatePrestationRequest req, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<com.upcycleconnect.app.data.model.PrestationDto>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object submit(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<com.upcycleconnect.app.data.model.PrestationDto>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object delete(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<kotlin.Unit>> $completion) {
        return null;
    }
    
    private final void cacheIfSuccess(com.upcycleconnect.app.data.repository.ApiResult<com.upcycleconnect.app.data.model.PrestationDto> result) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getParticipants(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<? extends java.util.List<com.upcycleconnect.app.data.model.ParticipantDto>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object sendContract(int id, @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.model.ContractRequest req, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<kotlin.Unit>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object uploadImage(int prestationId, @org.jetbrains.annotations.NotNull()
    okhttp3.MultipartBody.Part file, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<com.upcycleconnect.app.data.model.PrestationImageDto>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteImage(int prestationId, int imageId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<kotlin.Unit>> $completion) {
        return null;
    }
}