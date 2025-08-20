package com.softlabs.network.model.response.userInfo;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ComPointAccounts.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/network/model/response/userInfo/Casino;", "", "redeemable", "Lcom/softlabs/network/model/response/userInfo/Redeemable;", "(Lcom/softlabs/network/model/response/userInfo/Redeemable;)V", "getRedeemable", "()Lcom/softlabs/network/model/response/userInfo/Redeemable;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Casino {
    private final Redeemable redeemable;

    public Casino() {
        this(null, 1, null);
    }

    public static /* synthetic */ Casino copy$default(Casino casino, Redeemable redeemable, int i, Object obj) {
        if ((i & 1) != 0) {
            redeemable = casino.redeemable;
        }
        return casino.copy(redeemable);
    }

    public final Redeemable component1() {
        return this.redeemable;
    }

    public final Casino copy(Redeemable redeemable) {
        return new Casino(redeemable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Casino) && Intrinsics.areEqual(this.redeemable, ((Casino) obj).redeemable);
    }

    public int hashCode() {
        Redeemable redeemable = this.redeemable;
        if (redeemable == null) {
            return 0;
        }
        return redeemable.hashCode();
    }

    public String toString() {
        Redeemable redeemable = this.redeemable;
        return "Casino(redeemable=" + redeemable + ")";
    }

    public Casino(Redeemable redeemable) {
        this.redeemable = redeemable;
    }

    public /* synthetic */ Casino(Redeemable redeemable, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : redeemable);
    }

    public final Redeemable getRedeemable() {
        return this.redeemable;
    }
}
