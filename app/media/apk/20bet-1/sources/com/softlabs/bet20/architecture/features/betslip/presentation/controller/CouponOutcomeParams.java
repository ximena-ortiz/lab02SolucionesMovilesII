package com.softlabs.bet20.architecture.features.betslip.presentation.controller;

import kotlin.Metadata;
/* compiled from: CouponOutcomeParams.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/controller/CouponOutcomeParams;", "", "isMulti", "", "comboBoostColor", "", "(ZI)V", "getComboBoostColor", "()I", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CouponOutcomeParams {
    public static final int $stable = 0;
    private final int comboBoostColor;
    private final boolean isMulti;

    public static /* synthetic */ CouponOutcomeParams copy$default(CouponOutcomeParams couponOutcomeParams, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = couponOutcomeParams.isMulti;
        }
        if ((i2 & 2) != 0) {
            i = couponOutcomeParams.comboBoostColor;
        }
        return couponOutcomeParams.copy(z, i);
    }

    public final boolean component1() {
        return this.isMulti;
    }

    public final int component2() {
        return this.comboBoostColor;
    }

    public final CouponOutcomeParams copy(boolean z, int i) {
        return new CouponOutcomeParams(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CouponOutcomeParams) {
            CouponOutcomeParams couponOutcomeParams = (CouponOutcomeParams) obj;
            return this.isMulti == couponOutcomeParams.isMulti && this.comboBoostColor == couponOutcomeParams.comboBoostColor;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.isMulti;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (r0 * 31) + this.comboBoostColor;
    }

    public String toString() {
        boolean z = this.isMulti;
        int i = this.comboBoostColor;
        return "CouponOutcomeParams(isMulti=" + z + ", comboBoostColor=" + i + ")";
    }

    public CouponOutcomeParams(boolean z, int i) {
        this.isMulti = z;
        this.comboBoostColor = i;
    }

    public final int getComboBoostColor() {
        return this.comboBoostColor;
    }

    public final boolean isMulti() {
        return this.isMulti;
    }
}
