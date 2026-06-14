package com.upcycleconnect.app.ui.marketplace;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.material3.FilterChipDefaults;
import androidx.compose.material3.TextFieldDefaults;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import coil.compose.AsyncImagePainter;
import com.upcycleconnect.app.data.api.Constants;
import com.upcycleconnect.app.data.model.MarketplaceDepositDto;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a&\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007\u001a\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0002\u001a&\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0003\u001aS\u0010\u0013\u001a\u00020\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0018H\u0003\u00a2\u0006\u0002\u0010\u0019\u001a4\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0003\u001a&\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0003\"\"\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\n0\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"MarketplaceScreen", "", "onDepositClick", "Lkotlin/Function1;", "", "viewModel", "Lcom/upcycleconnect/app/ui/marketplace/MarketplaceViewModel;", "saleTypeFilters", "", "Lkotlin/Pair;", "", "depositCountLabel", "count", "MarketplaceChip", "label", "selected", "", "onClick", "Lkotlin/Function0;", "DepositList", "deposits", "Lcom/upcycleconnect/app/data/model/MarketplaceDepositDto;", "togglingFavoriteId", "onToggleFavorite", "Lkotlin/Function2;", "(Ljava/util/List;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "DepositCard", "deposit", "toggling", "FavoriteButton", "favorited", "app_debug"})
public final class MarketplaceScreenKt {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> saleTypeFilters = null;
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void MarketplaceScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onDepositClick, @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.ui.marketplace.MarketplaceViewModel viewModel) {
    }
    
    private static final java.lang.String depositCountLabel(int count) {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    private static final void MarketplaceChip(java.lang.String label, boolean selected, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void DepositList(java.util.List<com.upcycleconnect.app.data.model.MarketplaceDepositDto> deposits, java.lang.Integer togglingFavoriteId, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onDepositClick, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> onToggleFavorite) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void DepositCard(com.upcycleconnect.app.data.model.MarketplaceDepositDto deposit, boolean toggling, kotlin.jvm.functions.Function0<kotlin.Unit> onClick, kotlin.jvm.functions.Function0<kotlin.Unit> onToggleFavorite) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void FavoriteButton(boolean favorited, boolean toggling, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
}