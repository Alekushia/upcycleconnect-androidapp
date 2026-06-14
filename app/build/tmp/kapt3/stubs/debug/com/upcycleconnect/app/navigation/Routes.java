package com.upcycleconnect.app.navigation;

import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.material.icons.Icons;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u0015\u0010\u0018\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0002\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/upcycleconnect/app/navigation/Routes;", "", "<init>", "()V", "LOGIN", "", "REGISTER", "EMAIL_PENDING", "emailPending", "message", "MARKETPLACE", "FAVORITES", "SUIVIS", "PRESTATIONS", "PROFILE", "DEPOSIT_DETAIL", "depositDetail", "id", "", "PURCHASE_DETAIL", "purchaseDetail", "PRESTATION_DETAIL", "prestationDetail", "CREATE_EDIT_PRESTATION", "createEditPrestation", "(Ljava/lang/Integer;)Ljava/lang/String;", "app_debug"})
public final class Routes {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String LOGIN = "login";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String REGISTER = "register";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EMAIL_PENDING = "email_pending/{message}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String MARKETPLACE = "marketplace";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FAVORITES = "favorites";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String SUIVIS = "suivis";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PRESTATIONS = "prestations";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PROFILE = "profile";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DEPOSIT_DETAIL = "deposit_detail/{depositId}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PURCHASE_DETAIL = "purchase_detail/{purchaseId}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PRESTATION_DETAIL = "prestation_detail/{prestationId}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CREATE_EDIT_PRESTATION = "create_edit_prestation/{prestationId}";
    @org.jetbrains.annotations.NotNull()
    public static final com.upcycleconnect.app.navigation.Routes INSTANCE = null;
    
    private Routes() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String emailPending(@org.jetbrains.annotations.NotNull()
    java.lang.String message) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String depositDetail(int id) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String purchaseDetail(int id) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String prestationDetail(int id) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String createEditPrestation(@org.jetbrains.annotations.Nullable()
    java.lang.Integer id) {
        return null;
    }
}