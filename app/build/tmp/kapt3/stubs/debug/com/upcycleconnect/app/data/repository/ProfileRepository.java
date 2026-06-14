package com.upcycleconnect.app.data.repository;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.upcycleconnect.app.data.api.ApiService;
import com.upcycleconnect.app.data.local.TokenDataStore;
import com.upcycleconnect.app.data.model.ProviderProfileDto;
import com.upcycleconnect.app.data.model.UserDto;
import okhttp3.MultipartBody;
import java.io.File;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bH\u0086@\u00a2\u0006\u0002\u0010\rJ.\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0015J0\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b2\u0006\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010\u001c\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u001dJ$\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010!J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u0010#\u001a\u00020$H\u0086@\u00a2\u0006\u0002\u0010%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2 = {"Lcom/upcycleconnect/app/data/repository/ProfileRepository;", "", "api", "Lcom/upcycleconnect/app/data/api/ApiService;", "tokenDataStore", "Lcom/upcycleconnect/app/data/local/TokenDataStore;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Lcom/upcycleconnect/app/data/api/ApiService;Lcom/upcycleconnect/app/data/local/TokenDataStore;Lcom/google/gson/Gson;)V", "getMe", "Lcom/upcycleconnect/app/data/repository/ApiResult;", "Lcom/upcycleconnect/app/data/model/UserDto;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProviderProfile", "Lcom/upcycleconnect/app/data/model/ProviderProfileDto;", "updateInfo", "firstName", "", "lastName", "phone", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCompany", "companyName", "description", "website", "changeEmail", "Lcom/google/gson/JsonObject;", "newEmail", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changePassword", "current", "new", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadAvatar", "file", "Ljava/io/File;", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ProfileRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.upcycleconnect.app.data.api.ApiService api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.upcycleconnect.app.data.local.TokenDataStore tokenDataStore = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.gson.Gson gson = null;
    
    @javax.inject.Inject()
    public ProfileRepository(@org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.api.ApiService api, @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.local.TokenDataStore tokenDataStore, @org.jetbrains.annotations.NotNull()
    com.google.gson.Gson gson) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getMe(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<com.upcycleconnect.app.data.model.UserDto>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getProviderProfile(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<com.upcycleconnect.app.data.model.ProviderProfileDto>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateInfo(@org.jetbrains.annotations.NotNull()
    java.lang.String firstName, @org.jetbrains.annotations.NotNull()
    java.lang.String lastName, @org.jetbrains.annotations.Nullable()
    java.lang.String phone, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<com.upcycleconnect.app.data.model.UserDto>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateCompany(@org.jetbrains.annotations.NotNull()
    java.lang.String companyName, @org.jetbrains.annotations.Nullable()
    java.lang.String description, @org.jetbrains.annotations.Nullable()
    java.lang.String website, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<com.upcycleconnect.app.data.model.ProviderProfileDto>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object changeEmail(@org.jetbrains.annotations.NotNull()
    java.lang.String newEmail, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<com.google.gson.JsonObject>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object changePassword(@org.jetbrains.annotations.NotNull()
    java.lang.String current, @org.jetbrains.annotations.NotNull()
    java.lang.String p1_54480, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<com.google.gson.JsonObject>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object uploadAvatar(@org.jetbrains.annotations.NotNull()
    java.io.File file, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<java.lang.String>> $completion) {
        return null;
    }
}