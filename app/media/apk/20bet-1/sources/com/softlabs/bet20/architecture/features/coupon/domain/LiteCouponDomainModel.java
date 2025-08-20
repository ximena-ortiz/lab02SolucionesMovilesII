package com.softlabs.bet20.architecture.features.coupon.domain;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponDomainModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/coupon/domain/LiteCouponDomainModel;", "", GlobalKt.ARG_EVENT_ID, "", "marketId", "outcomeId", "eventType", "", "specifiers", "", "(JJJILjava/lang/String;)V", "getEventId", "()J", "getEventType", "()I", "getMarketId", "getOutcomeId", "getSpecifiers", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LiteCouponDomainModel {
    public static final int $stable = 0;
    private final long eventId;
    private final int eventType;
    private final long marketId;
    private final long outcomeId;
    private final String specifiers;

    public final long component1() {
        return this.eventId;
    }

    public final long component2() {
        return this.marketId;
    }

    public final long component3() {
        return this.outcomeId;
    }

    public final int component4() {
        return this.eventType;
    }

    public final String component5() {
        return this.specifiers;
    }

    public final LiteCouponDomainModel copy(long j, long j2, long j3, int i, String specifiers) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        return new LiteCouponDomainModel(j, j2, j3, i, specifiers);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiteCouponDomainModel) {
            LiteCouponDomainModel liteCouponDomainModel = (LiteCouponDomainModel) obj;
            return this.eventId == liteCouponDomainModel.eventId && this.marketId == liteCouponDomainModel.marketId && this.outcomeId == liteCouponDomainModel.outcomeId && this.eventType == liteCouponDomainModel.eventType && Intrinsics.areEqual(this.specifiers, liteCouponDomainModel.specifiers);
        }
        return false;
    }

    public int hashCode() {
        return (((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.marketId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outcomeId)) * 31) + this.eventType) * 31) + this.specifiers.hashCode();
    }

    public String toString() {
        long j = this.eventId;
        long j2 = this.marketId;
        long j3 = this.outcomeId;
        int i = this.eventType;
        String str = this.specifiers;
        return "LiteCouponDomainModel(eventId=" + j + ", marketId=" + j2 + ", outcomeId=" + j3 + ", eventType=" + i + ", specifiers=" + str + ")";
    }

    public LiteCouponDomainModel(long j, long j2, long j3, int i, String specifiers) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        this.eventId = j;
        this.marketId = j2;
        this.outcomeId = j3;
        this.eventType = i;
        this.specifiers = specifiers;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final long getMarketId() {
        return this.marketId;
    }

    public final long getOutcomeId() {
        return this.outcomeId;
    }

    public final int getEventType() {
        return this.eventType;
    }

    public final String getSpecifiers() {
        return this.specifiers;
    }
}
