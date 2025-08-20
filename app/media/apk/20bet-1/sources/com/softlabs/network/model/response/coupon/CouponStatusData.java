package com.softlabs.network.model.response.coupon;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponStatusData.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/softlabs/network/model/response/coupon/CouponStatusData;", "", "id", "", "userId", "bets", "", "Lcom/softlabs/network/model/response/coupon/CouponBet;", "(JJLjava/util/List;)V", "getBets", "()Ljava/util/List;", "getId", "()J", "getUserId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CouponStatusData {
    private final List<CouponBet> bets;
    private final long id;
    private final long userId;

    public CouponStatusData() {
        this(0L, 0L, null, 7, null);
    }

    public static /* synthetic */ CouponStatusData copy$default(CouponStatusData couponStatusData, long j, long j2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = couponStatusData.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = couponStatusData.userId;
        }
        long j4 = j2;
        List<CouponBet> list2 = list;
        if ((i & 4) != 0) {
            list2 = couponStatusData.bets;
        }
        return couponStatusData.copy(j3, j4, list2);
    }

    public final long component1() {
        return this.id;
    }

    public final long component2() {
        return this.userId;
    }

    public final List<CouponBet> component3() {
        return this.bets;
    }

    public final CouponStatusData copy(long j, long j2, List<CouponBet> bets) {
        Intrinsics.checkNotNullParameter(bets, "bets");
        return new CouponStatusData(j, j2, bets);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CouponStatusData) {
            CouponStatusData couponStatusData = (CouponStatusData) obj;
            return this.id == couponStatusData.id && this.userId == couponStatusData.userId && Intrinsics.areEqual(this.bets, couponStatusData.bets);
        }
        return false;
    }

    public int hashCode() {
        return (((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.userId)) * 31) + this.bets.hashCode();
    }

    public String toString() {
        long j = this.id;
        long j2 = this.userId;
        List<CouponBet> list = this.bets;
        return "CouponStatusData(id=" + j + ", userId=" + j2 + ", bets=" + list + ")";
    }

    public CouponStatusData(long j, long j2, List<CouponBet> bets) {
        Intrinsics.checkNotNullParameter(bets, "bets");
        this.id = j;
        this.userId = j2;
        this.bets = bets;
    }

    public final long getId() {
        return this.id;
    }

    public final long getUserId() {
        return this.userId;
    }

    public /* synthetic */ CouponStatusData(long j, long j2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) == 0 ? j2 : 0L, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<CouponBet> getBets() {
        return this.bets;
    }
}
