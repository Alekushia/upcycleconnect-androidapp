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

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003JK\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020\tH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f\u00a8\u0006$"}, d2 = {"Lcom/upcycleconnect/app/ui/profile/ProfileUiState;", "", "loading", "", "user", "Lcom/upcycleconnect/app/data/model/UserDto;", "company", "Lcom/upcycleconnect/app/data/model/ProviderProfileDto;", "error", "", "uploadingAvatar", "savingSheet", "<init>", "(ZLcom/upcycleconnect/app/data/model/UserDto;Lcom/upcycleconnect/app/data/model/ProviderProfileDto;Ljava/lang/String;ZZ)V", "getLoading", "()Z", "getUser", "()Lcom/upcycleconnect/app/data/model/UserDto;", "getCompany", "()Lcom/upcycleconnect/app/data/model/ProviderProfileDto;", "getError", "()Ljava/lang/String;", "getUploadingAvatar", "getSavingSheet", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class ProfileUiState {
    private final boolean loading = false;
    @org.jetbrains.annotations.Nullable()
    private final com.upcycleconnect.app.data.model.UserDto user = null;
    @org.jetbrains.annotations.Nullable()
    private final com.upcycleconnect.app.data.model.ProviderProfileDto company = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    private final boolean uploadingAvatar = false;
    private final boolean savingSheet = false;
    
    public ProfileUiState(boolean loading, @org.jetbrains.annotations.Nullable()
    com.upcycleconnect.app.data.model.UserDto user, @org.jetbrains.annotations.Nullable()
    com.upcycleconnect.app.data.model.ProviderProfileDto company, @org.jetbrains.annotations.Nullable()
    java.lang.String error, boolean uploadingAvatar, boolean savingSheet) {
        super();
    }
    
    public final boolean getLoading() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.upcycleconnect.app.data.model.UserDto getUser() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.upcycleconnect.app.data.model.ProviderProfileDto getCompany() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    public final boolean getUploadingAvatar() {
        return false;
    }
    
    public final boolean getSavingSheet() {
        return false;
    }
    
    public ProfileUiState() {
        super();
    }
    
    public final boolean component1() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.upcycleconnect.app.data.model.UserDto component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.upcycleconnect.app.data.model.ProviderProfileDto component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component4() {
        return null;
    }
    
    public final boolean component5() {
        return false;
    }
    
    public final boolean component6() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.upcycleconnect.app.ui.profile.ProfileUiState copy(boolean loading, @org.jetbrains.annotations.Nullable()
    com.upcycleconnect.app.data.model.UserDto user, @org.jetbrains.annotations.Nullable()
    com.upcycleconnect.app.data.model.ProviderProfileDto company, @org.jetbrains.annotations.Nullable()
    java.lang.String error, boolean uploadingAvatar, boolean savingSheet) {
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