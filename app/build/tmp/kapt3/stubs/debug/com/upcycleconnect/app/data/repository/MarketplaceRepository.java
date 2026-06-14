package com.upcycleconnect.app.data.repository;

import com.upcycleconnect.app.data.api.ApiService;
import com.upcycleconnect.app.data.model.CategoryDto;
import com.upcycleconnect.app.data.model.FavoriteToggleResponse;
import com.upcycleconnect.app.data.model.MarketplaceDepositDto;
import com.upcycleconnect.app.data.model.PurchaseCheckoutResponse;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\bJ\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rH\u0086@\u00a2\u0006\u0002\u0010\u0010JN\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e0\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0017\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\r2\u0006\u0010\u001b\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u001cJ$\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\r2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 H\u0086@\u00a2\u0006\u0002\u0010!J\u001a\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e0\rH\u0086@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2 = {"Lcom/upcycleconnect/app/data/repository/MarketplaceRepository;", "", "api", "Lcom/upcycleconnect/app/data/api/ApiService;", "<init>", "(Lcom/upcycleconnect/app/data/api/ApiService;)V", "lastLoaded", "", "", "Lcom/upcycleconnect/app/data/model/MarketplaceDepositDto;", "cachedDeposit", "id", "getCategories", "Lcom/upcycleconnect/app/data/repository/ApiResult;", "", "Lcom/upcycleconnect/app/data/model/CategoryDto;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMarketplace", "query", "", "categoryId", "condition", "saleType", "page", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "purchase", "Lcom/upcycleconnect/app/data/model/PurchaseCheckoutResponse;", "depositId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleFavorite", "Lcom/upcycleconnect/app/data/model/FavoriteToggleResponse;", "add", "", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFavorites", "app_debug"})
public final class MarketplaceRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.upcycleconnect.app.data.api.ApiService api = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<java.lang.Integer, com.upcycleconnect.app.data.model.MarketplaceDepositDto> lastLoaded = null;
    
    @javax.inject.Inject()
    public MarketplaceRepository(@org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.api.ApiService api) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.upcycleconnect.app.data.model.MarketplaceDepositDto cachedDeposit(int id) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCategories(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<? extends java.util.List<com.upcycleconnect.app.data.model.CategoryDto>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getMarketplace(@org.jetbrains.annotations.Nullable()
    java.lang.String query, @org.jetbrains.annotations.Nullable()
    java.lang.Integer categoryId, @org.jetbrains.annotations.Nullable()
    java.lang.String condition, @org.jetbrains.annotations.Nullable()
    java.lang.String saleType, int page, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<? extends java.util.List<com.upcycleconnect.app.data.model.MarketplaceDepositDto>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object purchase(int depositId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<com.upcycleconnect.app.data.model.PurchaseCheckoutResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object toggleFavorite(int depositId, boolean add, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<com.upcycleconnect.app.data.model.FavoriteToggleResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getFavorites(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<? extends java.util.List<com.upcycleconnect.app.data.model.MarketplaceDepositDto>>> $completion) {
        return null;
    }
}