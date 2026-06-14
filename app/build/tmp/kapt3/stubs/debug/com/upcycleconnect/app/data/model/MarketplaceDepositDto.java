package com.upcycleconnect.app.data.model;

import com.google.gson.annotations.SerializedName;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b5\b\u0086\b\u0018\u00002\u00020\u0001B\u00af\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u0005\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\t\u00106\u001a\u00020\u0003H\u00c6\u0003J\t\u00107\u001a\u00020\u0005H\u00c6\u0003J\t\u00108\u001a\u00020\u0005H\u00c6\u0003J\t\u00109\u001a\u00020\u0005H\u00c6\u0003J\t\u0010:\u001a\u00020\u0005H\u00c6\u0003J\t\u0010;\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010@\u001a\u00020\u000fH\u00c6\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010*J\u000b\u0010B\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0014H\u00c6\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0016H\u00c6\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\u0018H\u00c6\u0003\u00a2\u0006\u0002\u00103J\t\u0010F\u001a\u00020\u0005H\u00c6\u0003J\u00ca\u0001\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010HJ\u0013\u0010I\u001a\u00020\u000f2\b\u0010J\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010K\u001a\u00020\u0003H\u00d6\u0001J\t\u0010L\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010(R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103R\u0011\u0010\u0019\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001f\u00a8\u0006M"}, d2 = {"Lcom/upcycleconnect/app/data/model/MarketplaceDepositDto;", "", "id", "", "title", "", "description", "condition", "sale_type", "price_cents", "photo1", "photo2", "photo3", "qr_code", "is_favorited", "", "purchased_by", "category", "Lcom/upcycleconnect/app/data/model/CategoryDto;", "collection_point", "Lcom/upcycleconnect/app/data/model/CollectionPointDto;", "user", "Lcom/upcycleconnect/app/data/model/UserDto;", "estimated_weight", "", "created_at", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Lcom/upcycleconnect/app/data/model/CategoryDto;Lcom/upcycleconnect/app/data/model/CollectionPointDto;Lcom/upcycleconnect/app/data/model/UserDto;Ljava/lang/Double;Ljava/lang/String;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getDescription", "getCondition", "getSale_type", "getPrice_cents", "getPhoto1", "getPhoto2", "getPhoto3", "getQr_code", "()Z", "getPurchased_by", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCategory", "()Lcom/upcycleconnect/app/data/model/CategoryDto;", "getCollection_point", "()Lcom/upcycleconnect/app/data/model/CollectionPointDto;", "getUser", "()Lcom/upcycleconnect/app/data/model/UserDto;", "getEstimated_weight", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCreated_at", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Lcom/upcycleconnect/app/data/model/CategoryDto;Lcom/upcycleconnect/app/data/model/CollectionPointDto;Lcom/upcycleconnect/app/data/model/UserDto;Ljava/lang/Double;Ljava/lang/String;)Lcom/upcycleconnect/app/data/model/MarketplaceDepositDto;", "equals", "other", "hashCode", "toString", "app_debug"})
public final class MarketplaceDepositDto {
    private final int id = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String title = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String description = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String condition = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String sale_type = null;
    private final int price_cents = 0;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String photo1 = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String photo2 = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String photo3 = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String qr_code = null;
    private final boolean is_favorited = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer purchased_by = null;
    @org.jetbrains.annotations.Nullable()
    private final com.upcycleconnect.app.data.model.CategoryDto category = null;
    @org.jetbrains.annotations.Nullable()
    private final com.upcycleconnect.app.data.model.CollectionPointDto collection_point = null;
    @org.jetbrains.annotations.Nullable()
    private final com.upcycleconnect.app.data.model.UserDto user = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double estimated_weight = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String created_at = null;
    
    public MarketplaceDepositDto(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String description, @org.jetbrains.annotations.NotNull()
    java.lang.String condition, @org.jetbrains.annotations.NotNull()
    java.lang.String sale_type, int price_cents, @org.jetbrains.annotations.Nullable()
    java.lang.String photo1, @org.jetbrains.annotations.Nullable()
    java.lang.String photo2, @org.jetbrains.annotations.Nullable()
    java.lang.String photo3, @org.jetbrains.annotations.Nullable()
    java.lang.String qr_code, boolean is_favorited, @org.jetbrains.annotations.Nullable()
    java.lang.Integer purchased_by, @org.jetbrains.annotations.Nullable()
    com.upcycleconnect.app.data.model.CategoryDto category, @org.jetbrains.annotations.Nullable()
    com.upcycleconnect.app.data.model.CollectionPointDto collection_point, @org.jetbrains.annotations.Nullable()
    com.upcycleconnect.app.data.model.UserDto user, @org.jetbrains.annotations.Nullable()
    java.lang.Double estimated_weight, @org.jetbrains.annotations.NotNull()
    java.lang.String created_at) {
        super();
    }
    
    public final int getId() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTitle() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDescription() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCondition() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getSale_type() {
        return null;
    }
    
    public final int getPrice_cents() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getPhoto1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getPhoto2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getPhoto3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getQr_code() {
        return null;
    }
    
    public final boolean is_favorited() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getPurchased_by() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.upcycleconnect.app.data.model.CategoryDto getCategory() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.upcycleconnect.app.data.model.CollectionPointDto getCollection_point() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.upcycleconnect.app.data.model.UserDto getUser() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getEstimated_weight() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCreated_at() {
        return null;
    }
    
    public final int component1() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component10() {
        return null;
    }
    
    public final boolean component11() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component12() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.upcycleconnect.app.data.model.CategoryDto component13() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.upcycleconnect.app.data.model.CollectionPointDto component14() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.upcycleconnect.app.data.model.UserDto component15() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component16() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component17() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component5() {
        return null;
    }
    
    public final int component6() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component7() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.upcycleconnect.app.data.model.MarketplaceDepositDto copy(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String description, @org.jetbrains.annotations.NotNull()
    java.lang.String condition, @org.jetbrains.annotations.NotNull()
    java.lang.String sale_type, int price_cents, @org.jetbrains.annotations.Nullable()
    java.lang.String photo1, @org.jetbrains.annotations.Nullable()
    java.lang.String photo2, @org.jetbrains.annotations.Nullable()
    java.lang.String photo3, @org.jetbrains.annotations.Nullable()
    java.lang.String qr_code, boolean is_favorited, @org.jetbrains.annotations.Nullable()
    java.lang.Integer purchased_by, @org.jetbrains.annotations.Nullable()
    com.upcycleconnect.app.data.model.CategoryDto category, @org.jetbrains.annotations.Nullable()
    com.upcycleconnect.app.data.model.CollectionPointDto collection_point, @org.jetbrains.annotations.Nullable()
    com.upcycleconnect.app.data.model.UserDto user, @org.jetbrains.annotations.Nullable()
    java.lang.Double estimated_weight, @org.jetbrains.annotations.NotNull()
    java.lang.String created_at) {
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