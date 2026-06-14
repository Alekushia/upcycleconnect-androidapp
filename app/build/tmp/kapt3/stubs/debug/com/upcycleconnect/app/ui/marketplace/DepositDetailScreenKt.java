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

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a6\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u001a0\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0003\u001a.\u0010\u0011\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0013H\u0003\u001a\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\u0013H\u0002\u00a8\u0006\u0019"}, d2 = {"DepositDetailScreen", "", "depositId", "", "onBack", "Lkotlin/Function0;", "onNavigateToSuivis", "viewModel", "Lcom/upcycleconnect/app/ui/marketplace/DepositDetailViewModel;", "DepositDetailContent", "deposit", "Lcom/upcycleconnect/app/data/model/MarketplaceDepositDto;", "purchasing", "", "onPurchase", "modifier", "Landroidx/compose/ui/Modifier;", "DepositImagePager", "photo1", "", "photo2", "photo3", "title", "formatDepositDate", "rawIso", "app_debug"})
public final class DepositDetailScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void DepositDetailScreen(int depositId, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateToSuivis, @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.ui.marketplace.DepositDetailViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void DepositDetailContent(com.upcycleconnect.app.data.model.MarketplaceDepositDto deposit, boolean purchasing, kotlin.jvm.functions.Function0<kotlin.Unit> onPurchase, androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void DepositImagePager(java.lang.String photo1, java.lang.String photo2, java.lang.String photo3, java.lang.String title) {
    }
    
    private static final java.lang.String formatDepositDate(java.lang.String rawIso) {
        return null;
    }
}