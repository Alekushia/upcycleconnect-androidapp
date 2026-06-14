package com.upcycleconnect.app.ui.suivis;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.lifecycle.ViewModel;
import com.upcycleconnect.app.data.api.Constants;
import com.upcycleconnect.app.data.model.PurchaseDto;
import com.upcycleconnect.app.data.repository.ApiResult;
import com.upcycleconnect.app.data.repository.PurchaseRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000B\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007\u001a\u001a\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0003\u001a \u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0003\u001a\u001a\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004H\u0003\u00a8\u0006\u001a"}, d2 = {"trackingSteps", "", "Lcom/upcycleconnect/app/ui/suivis/TrackingStep;", "status", "", "PurchaseDetailScreen", "", "purchaseId", "", "onBack", "Lkotlin/Function0;", "viewModel", "Lcom/upcycleconnect/app/ui/suivis/PurchaseDetailViewModel;", "PurchaseDetailContent", "purchase", "Lcom/upcycleconnect/app/data/model/PurchaseDto;", "modifier", "Landroidx/compose/ui/Modifier;", "TimelineRow", "step", "isFirst", "", "isLast", "QrSection", "qrUnlocked", "qrCode", "app_debug"})
public final class PurchaseDetailScreenKt {
    
    private static final java.util.List<com.upcycleconnect.app.ui.suivis.TrackingStep> trackingSteps(java.lang.String status) {
        return null;
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void PurchaseDetailScreen(int purchaseId, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack, @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.ui.suivis.PurchaseDetailViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void PurchaseDetailContent(com.upcycleconnect.app.data.model.PurchaseDto purchase, androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void TimelineRow(com.upcycleconnect.app.ui.suivis.TrackingStep step, boolean isFirst, boolean isLast) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void QrSection(boolean qrUnlocked, java.lang.String qrCode) {
    }
}