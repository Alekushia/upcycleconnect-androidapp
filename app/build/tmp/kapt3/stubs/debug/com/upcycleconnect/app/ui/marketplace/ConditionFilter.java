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

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r\u00a8\u0006\u000e"}, d2 = {"Lcom/upcycleconnect/app/ui/marketplace/ConditionFilter;", "", "value", "", "label", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "getLabel", "ALL", "GOOD", "FAIR", "POOR", "app_debug"})
public enum ConditionFilter {
    /*public static final*/ ALL /* = new ALL(null, null) */,
    /*public static final*/ GOOD /* = new GOOD(null, null) */,
    /*public static final*/ FAIR /* = new FAIR(null, null) */,
    /*public static final*/ POOR /* = new POOR(null, null) */;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String value = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String label = null;
    
    ConditionFilter(java.lang.String value, java.lang.String label) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getValue() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLabel() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.upcycleconnect.app.ui.marketplace.ConditionFilter> getEntries() {
        return null;
    }
}