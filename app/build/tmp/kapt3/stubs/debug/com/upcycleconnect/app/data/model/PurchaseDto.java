package com.upcycleconnect.app.data.model;

import com.google.gson.annotations.SerializedName;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\nH\u00c6\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001J\t\u0010 \u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006!"}, d2 = {"Lcom/upcycleconnect/app/data/model/PurchaseDto;", "", "id", "", "status", "", "amount_cents", "", "paid_at", "deposit", "Lcom/upcycleconnect/app/data/model/DepositInPurchaseDto;", "<init>", "(ILjava/lang/String;JLjava/lang/String;Lcom/upcycleconnect/app/data/model/DepositInPurchaseDto;)V", "getId", "()I", "getStatus", "()Ljava/lang/String;", "getAmount_cents", "()J", "getPaid_at", "getDeposit", "()Lcom/upcycleconnect/app/data/model/DepositInPurchaseDto;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
public final class PurchaseDto {
    private final int id = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String status = null;
    private final long amount_cents = 0L;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String paid_at = null;
    @org.jetbrains.annotations.NotNull()
    private final com.upcycleconnect.app.data.model.DepositInPurchaseDto deposit = null;
    
    public PurchaseDto(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String status, long amount_cents, @org.jetbrains.annotations.Nullable()
    java.lang.String paid_at, @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.model.DepositInPurchaseDto deposit) {
        super();
    }
    
    public final int getId() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getStatus() {
        return null;
    }
    
    public final long getAmount_cents() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getPaid_at() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.upcycleconnect.app.data.model.DepositInPurchaseDto getDeposit() {
        return null;
    }
    
    public final int component1() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    public final long component3() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.upcycleconnect.app.data.model.DepositInPurchaseDto component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.upcycleconnect.app.data.model.PurchaseDto copy(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String status, long amount_cents, @org.jetbrains.annotations.Nullable()
    java.lang.String paid_at, @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.model.DepositInPurchaseDto deposit) {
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