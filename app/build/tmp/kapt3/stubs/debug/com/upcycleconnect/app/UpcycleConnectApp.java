package com.upcycleconnect.app;

import android.app.Application;
import coil.Coil;
import com.onesignal.OneSignal;
import com.onesignal.debug.LogLevel;
import dagger.hilt.android.HiltAndroidApp;
import okhttp3.OkHttpClient;
import javax.inject.Inject;

@dagger.hilt.android.HiltAndroidApp()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\r"}, d2 = {"Lcom/upcycleconnect/app/UpcycleConnectApp;", "Landroid/app/Application;", "<init>", "()V", "okHttpClient", "Lokhttp3/OkHttpClient;", "getOkHttpClient", "()Lokhttp3/OkHttpClient;", "setOkHttpClient", "(Lokhttp3/OkHttpClient;)V", "onCreate", "", "Companion", "app_debug"})
public final class UpcycleConnectApp extends android.app.Application {
    @javax.inject.Inject()
    public okhttp3.OkHttpClient okHttpClient;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ONESIGNAL_APP_ID = "a6434711-4a9d-42d8-a3cd-aa4c805bf252";
    @org.jetbrains.annotations.NotNull()
    public static final com.upcycleconnect.app.UpcycleConnectApp.Companion Companion = null;
    
    public UpcycleConnectApp() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final okhttp3.OkHttpClient getOkHttpClient() {
        return null;
    }
    
    public final void setOkHttpClient(@org.jetbrains.annotations.NotNull()
    okhttp3.OkHttpClient p0) {
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/upcycleconnect/app/UpcycleConnectApp$Companion;", "", "<init>", "()V", "ONESIGNAL_APP_ID", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}