package com.upcycleconnect.app.ui.suivis;

import androidx.lifecycle.ViewModel;
import com.upcycleconnect.app.data.model.PurchaseDto;
import com.upcycleconnect.app.data.repository.ApiResult;
import com.upcycleconnect.app.data.repository.PurchaseRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u000f"}, d2 = {"Lcom/upcycleconnect/app/ui/suivis/SuivisViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/upcycleconnect/app/data/repository/PurchaseRepository;", "<init>", "(Lcom/upcycleconnect/app/data/repository/PurchaseRepository;)V", "_content", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/upcycleconnect/app/ui/suivis/SuivisContent;", "content", "Lkotlinx/coroutines/flow/StateFlow;", "getContent", "()Lkotlinx/coroutines/flow/StateFlow;", "load", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class SuivisViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.upcycleconnect.app.data.repository.PurchaseRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.upcycleconnect.app.ui.suivis.SuivisContent> _content = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.upcycleconnect.app.ui.suivis.SuivisContent> content = null;
    
    @javax.inject.Inject()
    public SuivisViewModel(@org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.repository.PurchaseRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.upcycleconnect.app.ui.suivis.SuivisContent> getContent() {
        return null;
    }
    
    public final void load() {
    }
}