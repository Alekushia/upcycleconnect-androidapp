package com.upcycleconnect.app.ui.profile;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.ViewModel;
import com.upcycleconnect.app.data.model.ProviderProfileDto;
import com.upcycleconnect.app.data.model.UserDto;
import com.upcycleconnect.app.data.repository.ApiResult;
import com.upcycleconnect.app.data.repository.AuthRepository;
import com.upcycleconnect.app.data.repository.ProfileRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import dagger.hilt.android.qualifiers.ApplicationContext;
import kotlinx.coroutines.flow.StateFlow;
import java.io.File;
import java.io.FileOutputStream;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cJ \u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001fJ\"\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010\u001f2\b\u0010%\u001a\u0004\u0018\u00010\u001fJ\"\u0010&\u001a\u00020\u00192\u0006\u0010\'\u001a\u00020\u001f2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00190)J\u0016\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u001fJ\u0006\u0010-\u001a\u00020\u0019J1\u0010.\u001a\u00020\u00192\"\u0010/\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190100\u0012\u0006\u0012\u0004\u0018\u0001020)H\u0002\u00a2\u0006\u0002\u00103J\u001e\u00104\u001a\b\u0012\u0004\u0012\u00020\u001901\"\u0004\b\u0000\u00105*\b\u0012\u0004\u0012\u0002H501H\u0002J\u0012\u00106\u001a\u0004\u0018\u0001072\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u00068"}, d2 = {"Lcom/upcycleconnect/app/ui/profile/ProfileViewModel;", "Landroidx/lifecycle/ViewModel;", "profileRepository", "Lcom/upcycleconnect/app/data/repository/ProfileRepository;", "authRepository", "Lcom/upcycleconnect/app/data/repository/AuthRepository;", "context", "Landroid/content/Context;", "<init>", "(Lcom/upcycleconnect/app/data/repository/ProfileRepository;Lcom/upcycleconnect/app/data/repository/AuthRepository;Landroid/content/Context;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/upcycleconnect/app/ui/profile/ProfileUiState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_events", "Lkotlinx/coroutines/channels/Channel;", "Lcom/upcycleconnect/app/ui/profile/ProfileEvent;", "events", "Lkotlinx/coroutines/flow/Flow;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "load", "", "uploadAvatar", "uri", "Landroid/net/Uri;", "updateInfo", "firstName", "", "lastName", "phone", "updateCompany", "companyName", "description", "website", "changeEmail", "newEmail", "onSuccessMessage", "Lkotlin/Function1;", "changePassword", "current", "new", "logout", "runSheetAction", "block", "Lkotlin/coroutines/Continuation;", "Lcom/upcycleconnect/app/data/repository/ApiResult;", "", "(Lkotlin/jvm/functions/Function1;)V", "toUnit", "T", "copyUriToCache", "Ljava/io/File;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ProfileViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.upcycleconnect.app.data.repository.ProfileRepository profileRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.upcycleconnect.app.data.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.upcycleconnect.app.ui.profile.ProfileUiState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.upcycleconnect.app.ui.profile.ProfileUiState> state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.channels.Channel<com.upcycleconnect.app.ui.profile.ProfileEvent> _events = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<com.upcycleconnect.app.ui.profile.ProfileEvent> events = null;
    
    @javax.inject.Inject()
    public ProfileViewModel(@org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.repository.ProfileRepository profileRepository, @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.repository.AuthRepository authRepository, @dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.upcycleconnect.app.ui.profile.ProfileUiState> getState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.upcycleconnect.app.ui.profile.ProfileEvent> getEvents() {
        return null;
    }
    
    public final void load() {
    }
    
    public final void uploadAvatar(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri) {
    }
    
    public final void updateInfo(@org.jetbrains.annotations.NotNull()
    java.lang.String firstName, @org.jetbrains.annotations.NotNull()
    java.lang.String lastName, @org.jetbrains.annotations.Nullable()
    java.lang.String phone) {
    }
    
    public final void updateCompany(@org.jetbrains.annotations.NotNull()
    java.lang.String companyName, @org.jetbrains.annotations.Nullable()
    java.lang.String description, @org.jetbrains.annotations.Nullable()
    java.lang.String website) {
    }
    
    public final void changeEmail(@org.jetbrains.annotations.NotNull()
    java.lang.String newEmail, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onSuccessMessage) {
    }
    
    public final void changePassword(@org.jetbrains.annotations.NotNull()
    java.lang.String current, @org.jetbrains.annotations.NotNull()
    java.lang.String p1_54480) {
    }
    
    public final void logout() {
    }
    
    private final void runSheetAction(kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<kotlin.Unit>>, ? extends java.lang.Object> block) {
    }
    
    private final <T extends java.lang.Object>com.upcycleconnect.app.data.repository.ApiResult<kotlin.Unit> toUnit(com.upcycleconnect.app.data.repository.ApiResult<? extends T> $this$toUnit) {
        return null;
    }
    
    private final java.io.File copyUriToCache(android.net.Uri uri) {
        return null;
    }
}