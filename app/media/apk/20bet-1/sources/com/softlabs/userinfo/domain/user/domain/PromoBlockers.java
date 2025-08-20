package com.softlabs.userinfo.domain.user.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: UserPresentationModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J'\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/PromoBlockers;", "", "isBlockedCasino", "", "isBlockedPromotions", "isBlockedVip", "(ZZZ)V", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PromoBlockers {
    private final boolean isBlockedCasino;
    private final boolean isBlockedPromotions;
    private final boolean isBlockedVip;

    public PromoBlockers() {
        this(false, false, false, 7, null);
    }

    public static /* synthetic */ PromoBlockers copy$default(PromoBlockers promoBlockers, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = promoBlockers.isBlockedCasino;
        }
        if ((i & 2) != 0) {
            z2 = promoBlockers.isBlockedPromotions;
        }
        if ((i & 4) != 0) {
            z3 = promoBlockers.isBlockedVip;
        }
        return promoBlockers.copy(z, z2, z3);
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

    public final PromoBlockers copy(boolean z, boolean z2, boolean z3) {
        return new PromoBlockers(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PromoBlockers) {
            PromoBlockers promoBlockers = (PromoBlockers) obj;
            return this.isBlockedCasino == promoBlockers.isBlockedCasino && this.isBlockedPromotions == promoBlockers.isBlockedPromotions && this.isBlockedVip == promoBlockers.isBlockedVip;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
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
        return i3 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        boolean z = this.isBlockedCasino;
        boolean z2 = this.isBlockedPromotions;
        boolean z3 = this.isBlockedVip;
        return "PromoBlockers(isBlockedCasino=" + z + ", isBlockedPromotions=" + z2 + ", isBlockedVip=" + z3 + ")";
    }

    public PromoBlockers(boolean z, boolean z2, boolean z3) {
        this.isBlockedCasino = z;
        this.isBlockedPromotions = z2;
        this.isBlockedVip = z3;
    }

    public /* synthetic */ PromoBlockers(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }

    public final boolean isBlockedCasino() {
        return this.isBlockedCasino;
    }

    public final boolean isBlockedPromotions() {
        return this.isBlockedPromotions;
    }

    public final boolean isBlockedVip() {
        return this.isBlockedVip;
    }
}
