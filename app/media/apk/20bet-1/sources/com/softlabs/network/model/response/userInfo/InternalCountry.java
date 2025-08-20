package com.softlabs.network.model.response.userInfo;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: IPData.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000b\"\u0004\b\u000e\u0010\rR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u000b\"\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/softlabs/network/model/response/userInfo/InternalCountry;", "", "isBlockedCasino", "", "isBlockedPromotions", "isBlockedVip", "blocked", "", "(ZZZI)V", "getBlocked", "()I", "()Z", "setBlockedCasino", "(Z)V", "setBlockedPromotions", "setBlockedVip", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class InternalCountry {
    private final int blocked;
    @SerializedName("isBlockedCasino")
    private boolean isBlockedCasino;
    @SerializedName("isBlockedPromotions")
    private boolean isBlockedPromotions;
    @SerializedName("isBlockedVip")
    private boolean isBlockedVip;

    public InternalCountry() {
        this(false, false, false, 0, 15, null);
    }

    public static /* synthetic */ InternalCountry copy$default(InternalCountry internalCountry, boolean z, boolean z2, boolean z3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = internalCountry.isBlockedCasino;
        }
        if ((i2 & 2) != 0) {
            z2 = internalCountry.isBlockedPromotions;
        }
        if ((i2 & 4) != 0) {
            z3 = internalCountry.isBlockedVip;
        }
        if ((i2 & 8) != 0) {
            i = internalCountry.blocked;
        }
        return internalCountry.copy(z, z2, z3, i);
    }

    public final boolean component1() {
        return this.isBlockedCasino;
    }

    public final boolean component2() {
        return this.isBlockedPromotions;
    }

    public final boolean component3() {
        return this.isBlockedVip;
    }

    public final int component4() {
        return this.blocked;
    }

    public final InternalCountry copy(boolean z, boolean z2, boolean z3, int i) {
        return new InternalCountry(z, z2, z3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InternalCountry) {
            InternalCountry internalCountry = (InternalCountry) obj;
            return this.isBlockedCasino == internalCountry.isBlockedCasino && this.isBlockedPromotions == internalCountry.isBlockedPromotions && this.isBlockedVip == internalCountry.isBlockedVip && this.blocked == internalCountry.blocked;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    public int hashCode() {
        boolean z = this.isBlockedCasino;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ?? r2 = this.isBlockedPromotions;
        int i2 = r2;
        if (r2 != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        boolean z2 = this.isBlockedVip;
        return ((i3 + (z2 ? 1 : z2 ? 1 : 0)) * 31) + this.blocked;
    }

    public String toString() {
        boolean z = this.isBlockedCasino;
        boolean z2 = this.isBlockedPromotions;
        boolean z3 = this.isBlockedVip;
        int i = this.blocked;
        return "InternalCountry(isBlockedCasino=" + z + ", isBlockedPromotions=" + z2 + ", isBlockedVip=" + z3 + ", blocked=" + i + ")";
    }

    public InternalCountry(boolean z, boolean z2, boolean z3, int i) {
        this.isBlockedCasino = z;
        this.isBlockedPromotions = z2;
        this.isBlockedVip = z3;
        this.blocked = i;
    }

    public /* synthetic */ InternalCountry(boolean z, boolean z2, boolean z3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? false : z3, (i2 & 8) != 0 ? 0 : i);
    }

    public final boolean isBlockedCasino() {
        return this.isBlockedCasino;
    }

    public final void setBlockedCasino(boolean z) {
        this.isBlockedCasino = z;
    }

    public final boolean isBlockedPromotions() {
        return this.isBlockedPromotions;
    }

    public final void setBlockedPromotions(boolean z) {
        this.isBlockedPromotions = z;
    }

    public final boolean isBlockedVip() {
        return this.isBlockedVip;
    }

    public final void setBlockedVip(boolean z) {
        this.isBlockedVip = z;
    }

    public final int getBlocked() {
        return this.blocked;
    }
}
