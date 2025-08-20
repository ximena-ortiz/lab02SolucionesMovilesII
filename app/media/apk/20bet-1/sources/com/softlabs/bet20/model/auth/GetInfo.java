package com.softlabs.bet20.model.auth;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.features.profile.presentation.User;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetInfo.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/model/auth/GetInfo;", "", "user", "Lcom/softlabs/bet20/architecture/features/profile/presentation/User;", "apiErrorCode", "", "(Lcom/softlabs/bet20/architecture/features/profile/presentation/User;I)V", "getApiErrorCode", "()I", "getUser", "()Lcom/softlabs/bet20/architecture/features/profile/presentation/User;", "setUser", "(Lcom/softlabs/bet20/architecture/features/profile/presentation/User;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GetInfo {
    public static final int $stable = 8;
    @SerializedName("apiErrorCode")
    private final int apiErrorCode;
    @SerializedName("user")
    private User user;

    public GetInfo() {
        this(null, 0, 3, null);
    }

    public static /* synthetic */ GetInfo copy$default(GetInfo getInfo, User user, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            user = getInfo.user;
        }
        if ((i2 & 2) != 0) {
            i = getInfo.apiErrorCode;
        }
        return getInfo.copy(user, i);
    }

    public final User component1() {
        return this.user;
    }

    public final int component2() {
        return this.apiErrorCode;
    }

    public final GetInfo copy(User user, int i) {
        return new GetInfo(user, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GetInfo) {
            GetInfo getInfo = (GetInfo) obj;
            return Intrinsics.areEqual(this.user, getInfo.user) && this.apiErrorCode == getInfo.apiErrorCode;
        }
        return false;
    }

    public int hashCode() {
        User user = this.user;
        return ((user == null ? 0 : user.hashCode()) * 31) + this.apiErrorCode;
    }

    public String toString() {
        User user = this.user;
        int i = this.apiErrorCode;
        return "GetInfo(user=" + user + ", apiErrorCode=" + i + ")";
    }

    public GetInfo(User user, int i) {
        this.user = user;
        this.apiErrorCode = i;
    }

    public /* synthetic */ GetInfo(User user, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : user, (i2 & 2) != 0 ? 0 : i);
    }

    public final User getUser() {
        return this.user;
    }

    public final void setUser(User user) {
        this.user = user;
    }

    public final int getApiErrorCode() {
        return this.apiErrorCode;
    }
}
