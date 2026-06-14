package com.upcycleconnect.app.navigation;

import androidx.compose.runtime.Composable;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavType;
import java.net.URLDecoder;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006\u001a4\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n\u001a\u001e\u0010\f\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0003\u001a\u001e\u0010\r\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0003\u00a8\u0006\u000e"}, d2 = {"authGraph", "", "Landroidx/navigation/NavGraphBuilder;", "navController", "Landroidx/navigation/NavHostController;", "onAuthenticated", "Lkotlin/Function0;", "mainGraph", "onLoggedOut", "snackbar", "Lkotlin/Function1;", "", "LoginScreenHost", "RegisterScreenHost", "app_debug"})
public final class NavGraphKt {
    
    public static final void authGraph(@org.jetbrains.annotations.NotNull()
    androidx.navigation.NavGraphBuilder $this$authGraph, @org.jetbrains.annotations.NotNull()
    androidx.navigation.NavHostController navController, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onAuthenticated) {
    }
    
    public static final void mainGraph(@org.jetbrains.annotations.NotNull()
    androidx.navigation.NavGraphBuilder $this$mainGraph, @org.jetbrains.annotations.NotNull()
    androidx.navigation.NavHostController navController, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onLoggedOut, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> snackbar) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void LoginScreenHost(androidx.navigation.NavHostController navController, kotlin.jvm.functions.Function0<kotlin.Unit> onAuthenticated) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void RegisterScreenHost(androidx.navigation.NavHostController navController, kotlin.jvm.functions.Function0<kotlin.Unit> onAuthenticated) {
    }
}