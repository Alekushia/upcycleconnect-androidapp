package com.upcycleconnect.app.ui.marketplace;

import android.net.Uri;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.font.FontWeight;
import androidx.lifecycle.ViewModel;
import coil.compose.AsyncImagePainter;
import com.upcycleconnect.app.data.api.Constants;
import com.upcycleconnect.app.data.model.MarketplaceDepositDto;
import com.upcycleconnect.app.data.model.PurchaseCheckoutResponse;
import com.upcycleconnect.app.data.repository.ApiResult;
import com.upcycleconnect.app.data.repository.MarketplaceRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0007H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019"}, d2 = {"Lcom/upcycleconnect/app/ui/marketplace/DepositDetailUiState;", "", "deposit", "Lcom/upcycleconnect/app/data/model/MarketplaceDepositDto;", "purchasing", "", "loadError", "", "<init>", "(Lcom/upcycleconnect/app/data/model/MarketplaceDepositDto;ZLjava/lang/String;)V", "getDeposit", "()Lcom/upcycleconnect/app/data/model/MarketplaceDepositDto;", "getPurchasing", "()Z", "getLoadError", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class DepositDetailUiState {
    @org.jetbrains.annotations.Nullable()
    private final com.upcycleconnect.app.data.model.MarketplaceDepositDto deposit = null;
    private final boolean purchasing = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String loadError = null;
    
    public DepositDetailUiState(@org.jetbrains.annotations.Nullable()
    com.upcycleconnect.app.data.model.MarketplaceDepositDto deposit, boolean purchasing, @org.jetbrains.annotations.Nullable()
    java.lang.String loadError) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.upcycleconnect.app.data.model.MarketplaceDepositDto getDeposit() {
        return null;
    }
    
    public final boolean getPurchasing() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getLoadError() {
        return null;
    }
    
    public DepositDetailUiState() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.upcycleconnect.app.data.model.MarketplaceDepositDto component1() {
        return null;
    }
    
    public final boolean component2() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.upcycleconnect.app.ui.marketplace.DepositDetailUiState copy(@org.jetbrains.annotations.Nullable()
    com.upcycleconnect.app.data.model.MarketplaceDepositDto deposit, boolean purchasing, @org.jetbrains.annotations.Nullable()
    java.lang.String loadError) {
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