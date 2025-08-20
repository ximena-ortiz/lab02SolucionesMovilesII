package com.softlabs.network.model.response.coupon;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponShareRequestData.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/softlabs/network/model/response/coupon/CouponShareRequestData;", "", "bets", "", "Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;", "(Ljava/util/List;)V", "getBets", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CouponShareRequestData {
    private final List<CouponAddRequestData> bets;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CouponShareRequestData copy$default(CouponShareRequestData couponShareRequestData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = couponShareRequestData.bets;
        }
        return couponShareRequestData.copy(list);
    }

    public final List<CouponAddRequestData> component1() {
        return this.bets;
    }

    public final CouponShareRequestData copy(List<CouponAddRequestData> bets) {
        Intrinsics.checkNotNullParameter(bets, "bets");
        return new CouponShareRequestData(bets);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CouponShareRequestData) && Intrinsics.areEqual(this.bets, ((CouponShareRequestData) obj).bets);
    }

    public int hashCode() {
        return this.bets.hashCode();
    }

    public String toString() {
        List<CouponAddRequestData> list = this.bets;
        return "CouponShareRequestData(bets=" + list + ")";
    }

    public CouponShareRequestData(List<CouponAddRequestData> bets) {
        Intrinsics.checkNotNullParameter(bets, "bets");
        this.bets = bets;
    }

    public final List<CouponAddRequestData> getBets() {
        return this.bets;
    }
}
