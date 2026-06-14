package com.upcycleconnect.app.ui.prestations;

import androidx.lifecycle.ViewModel;
import com.upcycleconnect.app.data.model.CategoryDto;
import com.upcycleconnect.app.data.model.CreatePrestationRequest;
import com.upcycleconnect.app.data.model.PrestationDto;
import com.upcycleconnect.app.data.model.UpdatePrestationRequest;
import com.upcycleconnect.app.data.repository.ApiResult;
import com.upcycleconnect.app.data.repository.MarketplaceRepository;
import com.upcycleconnect.app.data.repository.PrestationRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u000e\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"J\u0015\u0010#\u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ\u000e\u0010$\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"J\u000e\u0010%\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"J\u000e\u0010&\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"J\u000e\u0010\'\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"J\u0006\u0010(\u001a\u00020\u0019J\u0006\u0010)\u001a\u00020\u0019J\b\u0010*\u001a\u00020\u0019H\u0002J\u001a\u0010+\u001a\u0004\u0018\u00010\"2\u0006\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020\"H\u0002J\u001c\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0/2\u0006\u00100\u001a\u00020\"H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00062"}, d2 = {"Lcom/upcycleconnect/app/ui/prestations/CreateEditPrestationViewModel;", "Landroidx/lifecycle/ViewModel;", "prestationRepository", "Lcom/upcycleconnect/app/data/repository/PrestationRepository;", "marketplaceRepository", "Lcom/upcycleconnect/app/data/repository/MarketplaceRepository;", "<init>", "(Lcom/upcycleconnect/app/data/repository/PrestationRepository;Lcom/upcycleconnect/app/data/repository/MarketplaceRepository;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/upcycleconnect/app/ui/prestations/CreateEditUiState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_events", "Lkotlinx/coroutines/channels/Channel;", "Lcom/upcycleconnect/app/ui/prestations/CreateEditEvent;", "events", "Lkotlinx/coroutines/flow/Flow;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "initialized", "", "init", "", "prestationId", "", "(Ljava/lang/Integer;)V", "applyExisting", "prestation", "Lcom/upcycleconnect/app/data/model/PrestationDto;", "onTitleChange", "value", "", "onCategoryChange", "onDescriptionChange", "onLocationChange", "onPriceChange", "onPriceTypeChange", "saveDraft", "submit", "loadCategories", "composeDescription", "description", "location", "splitLocation", "Lkotlin/Pair;", "stored", "Companion", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CreateEditPrestationViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.upcycleconnect.app.data.repository.PrestationRepository prestationRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.upcycleconnect.app.data.repository.MarketplaceRepository marketplaceRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.upcycleconnect.app.ui.prestations.CreateEditUiState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.upcycleconnect.app.ui.prestations.CreateEditUiState> state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.channels.Channel<com.upcycleconnect.app.ui.prestations.CreateEditEvent> _events = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<com.upcycleconnect.app.ui.prestations.CreateEditEvent> events = null;
    private boolean initialized = false;
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String LOCATION_PREFIX = "\ud83d\udccd Lieu:";
    @org.jetbrains.annotations.NotNull()
    private static final com.upcycleconnect.app.ui.prestations.CreateEditPrestationViewModel.Companion Companion = null;
    
    @javax.inject.Inject()
    public CreateEditPrestationViewModel(@org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.repository.PrestationRepository prestationRepository, @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.repository.MarketplaceRepository marketplaceRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.upcycleconnect.app.ui.prestations.CreateEditUiState> getState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.upcycleconnect.app.ui.prestations.CreateEditEvent> getEvents() {
        return null;
    }
    
    public final void init(@org.jetbrains.annotations.Nullable()
    java.lang.Integer prestationId) {
    }
    
    private final void applyExisting(com.upcycleconnect.app.data.model.PrestationDto prestation) {
    }
    
    public final void onTitleChange(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void onCategoryChange(@org.jetbrains.annotations.Nullable()
    java.lang.Integer value) {
    }
    
    public final void onDescriptionChange(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void onLocationChange(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void onPriceChange(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void onPriceTypeChange(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void saveDraft() {
    }
    
    public final void submit() {
    }
    
    private final void loadCategories() {
    }
    
    private final java.lang.String composeDescription(java.lang.String description, java.lang.String location) {
        return null;
    }
    
    private final kotlin.Pair<java.lang.String, java.lang.String> splitLocation(java.lang.String stored) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/upcycleconnect/app/ui/prestations/CreateEditPrestationViewModel$Companion;", "", "<init>", "()V", "LOCATION_PREFIX", "", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}