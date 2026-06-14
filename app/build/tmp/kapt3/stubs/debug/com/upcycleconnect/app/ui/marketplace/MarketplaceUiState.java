package com.upcycleconnect.app.ui.marketplace;

import androidx.lifecycle.ViewModel;
import com.upcycleconnect.app.data.model.CategoryDto;
import com.upcycleconnect.app.data.model.MarketplaceDepositDto;
import com.upcycleconnect.app.data.repository.ApiResult;
import com.upcycleconnect.app.data.repository.MarketplaceRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u00c6\u0003J\u000b\u0010\'\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\t\u0010(\u001a\u00020\u000bH\u00c6\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\u000b\u0010*\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\u0088\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u00c6\u0001\u00a2\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\u00032\b\u00100\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00101\u001a\u00020\u000eH\u00d6\u0001J\t\u00102\u001a\u00020\u000bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\"\u0010\u001e\u00a8\u00063"}, d2 = {"Lcom/upcycleconnect/app/ui/marketplace/MarketplaceUiState;", "", "loading", "", "refreshing", "deposits", "", "Lcom/upcycleconnect/app/data/model/MarketplaceDepositDto;", "categories", "Lcom/upcycleconnect/app/data/model/CategoryDto;", "error", "", "query", "selectedCategoryId", "", "selectedCondition", "selectedSaleType", "togglingFavoriteId", "<init>", "(ZZLjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getLoading", "()Z", "getRefreshing", "getDeposits", "()Ljava/util/List;", "getCategories", "getError", "()Ljava/lang/String;", "getQuery", "getSelectedCategoryId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSelectedCondition", "getSelectedSaleType", "getTogglingFavoriteId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(ZZLjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/upcycleconnect/app/ui/marketplace/MarketplaceUiState;", "equals", "other", "hashCode", "toString", "app_debug"})
public final class MarketplaceUiState {
    private final boolean loading = false;
    private final boolean refreshing = false;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.upcycleconnect.app.data.model.MarketplaceDepositDto> deposits = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.upcycleconnect.app.data.model.CategoryDto> categories = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String query = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer selectedCategoryId = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String selectedCondition = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String selectedSaleType = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer togglingFavoriteId = null;
    
    public MarketplaceUiState(boolean loading, boolean refreshing, @org.jetbrains.annotations.NotNull()
    java.util.List<com.upcycleconnect.app.data.model.MarketplaceDepositDto> deposits, @org.jetbrains.annotations.NotNull()
    java.util.List<com.upcycleconnect.app.data.model.CategoryDto> categories, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.Nullable()
    java.lang.Integer selectedCategoryId, @org.jetbrains.annotations.Nullable()
    java.lang.String selectedCondition, @org.jetbrains.annotations.Nullable()
    java.lang.String selectedSaleType, @org.jetbrains.annotations.Nullable()
    java.lang.Integer togglingFavoriteId) {
        super();
    }
    
    public final boolean getLoading() {
        return false;
    }
    
    public final boolean getRefreshing() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.upcycleconnect.app.data.model.MarketplaceDepositDto> getDeposits() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.upcycleconnect.app.data.model.CategoryDto> getCategories() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getQuery() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getSelectedCategoryId() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getSelectedCondition() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getSelectedSaleType() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getTogglingFavoriteId() {
        return null;
    }
    
    public MarketplaceUiState() {
        super();
    }
    
    public final boolean component1() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component10() {
        return null;
    }
    
    public final boolean component2() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.upcycleconnect.app.data.model.MarketplaceDepositDto> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.upcycleconnect.app.data.model.CategoryDto> component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component7() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.upcycleconnect.app.ui.marketplace.MarketplaceUiState copy(boolean loading, boolean refreshing, @org.jetbrains.annotations.NotNull()
    java.util.List<com.upcycleconnect.app.data.model.MarketplaceDepositDto> deposits, @org.jetbrains.annotations.NotNull()
    java.util.List<com.upcycleconnect.app.data.model.CategoryDto> categories, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.Nullable()
    java.lang.Integer selectedCategoryId, @org.jetbrains.annotations.Nullable()
    java.lang.String selectedCondition, @org.jetbrains.annotations.Nullable()
    java.lang.String selectedSaleType, @org.jetbrains.annotations.Nullable()
    java.lang.Integer togglingFavoriteId) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}