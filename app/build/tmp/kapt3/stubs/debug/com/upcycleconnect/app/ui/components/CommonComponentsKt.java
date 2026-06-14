package com.upcycleconnect.app.ui.components;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.TextFieldDefaults;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.VisualTransformation;
import com.upcycleconnect.app.data.model.MarketplaceDepositDto;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000r\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007\u001a8\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nH\u0007\u001a6\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nH\u0007\u001a\"\u0010\f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u001a\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u001a\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007\u001a+\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007\u00a2\u0006\u0004\b\u0015\u0010\u0016\u001a<\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007\u001a2\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0007\u001a\u0087\u0001\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00062\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010 2\u0006\u0010!\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u001a2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u001a2\b\b\u0002\u0010&\u001a\u00020\'2\b\b\u0002\u0010(\u001a\u00020\u001a2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0004\b+\u0010,\u001a/\u0010-\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020/2\u0011\u00100\u001a\r\u0012\u0004\u0012\u00020\u00010\n\u00a2\u0006\u0002\b1H\u0007\u001a\u001b\u00102\u001a\u00020\u0003*\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u00a2\u0006\u0004\b3\u00104\u001a\u001a\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0014062\u0006\u0010\u0010\u001a\u00020\u0006\u001a\u0010\u00107\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002\u001a\u000e\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0006\u001a\u0015\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010;\u00a2\u0006\u0002\u0010=\u001a\u000e\u0010>\u001a\u00020\u00062\u0006\u0010?\u001a\u00020;\u001a\u0015\u0010@\u001a\u00020\u00062\b\u0010<\u001a\u0004\u0018\u00010;\u00a2\u0006\u0002\u0010A\u001a\u000e\u0010B\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\'\u001a\u000e\u0010D\u001a\u00020\u00062\u0006\u0010E\u001a\u00020F\u001a\u0015\u0010G\u001a\u00020\u00142\b\u0010H\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010I\u00a8\u0006J"}, d2 = {"LoadingBox", "", "modifier", "Landroidx/compose/ui/Modifier;", "ErrorBox", "message", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "onRetry", "Lkotlin/Function0;", "NotDeployedBox", "EmptyState", "SectionHeader", "title", "StatusBadge", "status", "TagChip", "text", "color", "Landroidx/compose/ui/graphics/Color;", "TagChip-bw27NRU", "(Ljava/lang/String;JLandroidx/compose/ui/Modifier;)V", "UpcycleButton", "onClick", "enabled", "", "loading", "UpcycleSecondaryButton", "UpcycleTextField", "value", "onValueChange", "Lkotlin/Function1;", "label", "isPassword", "keyboardType", "Landroidx/compose/ui/text/input/KeyboardType;", "singleLine", "minLines", "", "isError", "supportingText", "placeholder", "UpcycleTextField-CUnxt74", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZIZIZLjava/lang/String;Ljava/lang/String;)V", "UpcycleCard", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "content", "Landroidx/compose/runtime/Composable;", "border", "border-4WTKRHQ", "(Landroidx/compose/ui/Modifier;J)Landroidx/compose/ui/Modifier;", "statusVisual", "Lkotlin/Pair;", "labelFor", "conditionLabel", "condition", "estimatedPriceEuros", "", "estimatedWeightKg", "(Ljava/lang/Double;)D", "formatEuros", "amount", "estimatedPriceLabel", "(Ljava/lang/Double;)Ljava/lang/String;", "formatEuroCents", "priceCents", "depositPriceLabel", "deposit", "Lcom/upcycleconnect/app/data/model/MarketplaceDepositDto;", "categoryColor", "hex", "(Ljava/lang/String;)J", "app_debug"})
public final class CommonComponentsKt {
    
    @androidx.compose.runtime.Composable()
    public static final void LoadingBox(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ErrorBox(@org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier, @org.jetbrains.annotations.Nullable()
    androidx.compose.ui.graphics.vector.ImageVector icon, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function0<kotlin.Unit> onRetry) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void NotDeployedBox(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.vector.ImageVector icon, @org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function0<kotlin.Unit> onRetry) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void EmptyState(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.vector.ImageVector icon, @org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void SectionHeader(@org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void StatusBadge(@org.jetbrains.annotations.NotNull()
    java.lang.String status, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void UpcycleButton(@org.jetbrains.annotations.NotNull()
    java.lang.String text, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier, boolean enabled, boolean loading) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void UpcycleSecondaryButton(@org.jetbrains.annotations.NotNull()
    java.lang.String text, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier, boolean enabled) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void UpcycleCard(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier, @org.jetbrains.annotations.NotNull()
    androidx.compose.foundation.layout.PaddingValues contentPadding, @org.jetbrains.annotations.NotNull()
    androidx.compose.runtime.internal.ComposableFunction0<kotlin.Unit> content) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final kotlin.Pair<java.lang.String, androidx.compose.ui.graphics.Color> statusVisual(@org.jetbrains.annotations.NotNull()
    java.lang.String status) {
        return null;
    }
    
    private static final java.lang.String labelFor(java.lang.String status) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String conditionLabel(@org.jetbrains.annotations.NotNull()
    java.lang.String condition) {
        return null;
    }
    
    public static final double estimatedPriceEuros(@org.jetbrains.annotations.Nullable()
    java.lang.Double estimatedWeightKg) {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String formatEuros(double amount) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String estimatedPriceLabel(@org.jetbrains.annotations.Nullable()
    java.lang.Double estimatedWeightKg) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String formatEuroCents(int priceCents) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String depositPriceLabel(@org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.model.MarketplaceDepositDto deposit) {
        return null;
    }
    
    public static final long categoryColor(@org.jetbrains.annotations.Nullable()
    java.lang.String hex) {
        return 0L;
    }
}