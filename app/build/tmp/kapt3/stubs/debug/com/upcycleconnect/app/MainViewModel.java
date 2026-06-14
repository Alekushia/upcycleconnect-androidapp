package com.upcycleconnect.app;

import androidx.lifecycle.ViewModel;
import com.onesignal.OneSignal;
import com.upcycleconnect.app.data.local.TokenDataStore;
import com.upcycleconnect.app.data.repository.AuthRepository;
import com.upcycleconnect.app.data.repository.NotificationsRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\u0012J\b\u0010\u0015\u001a\u00020\u0012H\u0002J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0082@\u00a2\u0006\u0002\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001a"}, d2 = {"Lcom/upcycleconnect/app/MainViewModel;", "Landroidx/lifecycle/ViewModel;", "tokenDataStore", "Lcom/upcycleconnect/app/data/local/TokenDataStore;", "authRepository", "Lcom/upcycleconnect/app/data/repository/AuthRepository;", "notificationsRepository", "Lcom/upcycleconnect/app/data/repository/NotificationsRepository;", "<init>", "(Lcom/upcycleconnect/app/data/local/TokenDataStore;Lcom/upcycleconnect/app/data/repository/AuthRepository;Lcom/upcycleconnect/app/data/repository/NotificationsRepository;)V", "_authGate", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/upcycleconnect/app/AuthGate;", "authGate", "Lkotlinx/coroutines/flow/StateFlow;", "getAuthGate", "()Lkotlinx/coroutines/flow/StateFlow;", "resolveInitialState", "", "onAuthenticated", "onSessionInvalidated", "registerPushToken", "resolvePlayerId", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class MainViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.upcycleconnect.app.data.local.TokenDataStore tokenDataStore = null;
    @org.jetbrains.annotations.NotNull()
    private final com.upcycleconnect.app.data.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.upcycleconnect.app.data.repository.NotificationsRepository notificationsRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.upcycleconnect.app.AuthGate> _authGate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.upcycleconnect.app.AuthGate> authGate = null;
    @java.lang.Deprecated()
    public static final int PLAYER_ID_RETRIES = 5;
    @java.lang.Deprecated()
    public static final long PLAYER_ID_RETRY_DELAY_MS = 800L;
    @org.jetbrains.annotations.NotNull()
    private static final com.upcycleconnect.app.MainViewModel.Companion Companion = null;
    
    @javax.inject.Inject()
    public MainViewModel(@org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.local.TokenDataStore tokenDataStore, @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.repository.NotificationsRepository notificationsRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.upcycleconnect.app.AuthGate> getAuthGate() {
        return null;
    }
    
    private final void resolveInitialState() {
    }
    
    public final void onAuthenticated() {
    }
    
    public final void onSessionInvalidated() {
    }
    
    private final void registerPushToken() {
    }
    
    private final java.lang.Object resolvePlayerId(kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/upcycleconnect/app/MainViewModel$Companion;", "", "<init>", "()V", "PLAYER_ID_RETRIES", "", "PLAYER_ID_RETRY_DELAY_MS", "", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}