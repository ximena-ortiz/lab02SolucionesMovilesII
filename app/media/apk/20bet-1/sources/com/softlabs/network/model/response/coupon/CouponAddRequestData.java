package com.softlabs.network.model.response.coupon;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponAddRequestData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003JE\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\tHÖ\u0001J\t\u0010)\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006*"}, d2 = {"Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;", "", GlobalKt.ARG_EVENT_ID, "", "marketId", "outcomeId", "specifiers", "", "outcomeType", "", "eventType", "(JJJLjava/lang/String;II)V", "getEventId", "()J", "setEventId", "(J)V", "getEventType", "()I", "setEventType", "(I)V", "getMarketId", "setMarketId", "getOutcomeId", "setOutcomeId", "getOutcomeType", "setOutcomeType", "getSpecifiers", "()Ljava/lang/String;", "setSpecifiers", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CouponAddRequestData {
    private long eventId;
    private int eventType;
    private long marketId;
    private long outcomeId;
    private int outcomeType;
    private String specifiers;

    public CouponAddRequestData() {
        this(0L, 0L, 0L, null, 0, 0, 63, null);
    }

    public final long component1() {
        return this.eventId;
    }

    public final long component2() {
        return this.marketId;
    }

    public final long component3() {
        return this.outcomeId;
    }

    public final String component4() {
        return this.specifiers;
    }

    public final int component5() {
        return this.outcomeType;
    }

    public final int component6() {
        return this.eventType;
    }

    public final CouponAddRequestData copy(long j, long j2, long j3, String specifiers, int i, int i2) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        return new CouponAddRequestData(j, j2, j3, specifiers, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CouponAddRequestData) {
            CouponAddRequestData couponAddRequestData = (CouponAddRequestData) obj;
            return this.eventId == couponAddRequestData.eventId && this.marketId == couponAddRequestData.marketId && this.outcomeId == couponAddRequestData.outcomeId && Intrinsics.areEqual(this.specifiers, couponAddRequestData.specifiers) && this.outcomeType == couponAddRequestData.outcomeType && this.eventType == couponAddRequestData.eventType;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.marketId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outcomeId)) * 31) + this.specifiers.hashCode()) * 31) + this.outcomeType) * 31) + this.eventType;
    }

    public String toString() {
        long j = this.eventId;
        long j2 = this.marketId;
        long j3 = this.outcomeId;
        String str = this.specifiers;
        int i = this.outcomeType;
        int i2 = this.eventType;
        return "CouponAddRequestData(eventId=" + j + ", marketId=" + j2 + ", outcomeId=" + j3 + ", specifiers=" + str + ", outcomeType=" + i + ", eventType=" + i2 + ")";
    }

    public CouponAddRequestData(long j, long j2, long j3, String specifiers, int i, int i2) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        this.eventId = j;
        this.marketId = j2;
        this.outcomeId = j3;
        this.specifiers = specifiers;
        this.outcomeType = i;
        this.eventType = i2;
    }

    public /* synthetic */ CouponAddRequestData(long j, long j2, long j3, String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? 0L : j2, (i3 & 4) == 0 ? j3 : 0L, (i3 & 8) != 0 ? "" : str, (i3 & 16) != 0 ? 0 : i, (i3 & 32) == 0 ? i2 : 0);
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final void setEventId(long j) {
        this.eventId = j;
    }

    public final long getMarketId() {
        return this.marketId;
    }

    public final void setMarketId(long j) {
        this.marketId = j;
    }

    public final long getOutcomeId() {
        return this.outcomeId;
    }

    public final void setOutcomeId(long j) {
        this.outcomeId = j;
    }

    public final String getSpecifiers() {
        return this.specifiers;
    }

    public final void setSpecifiers(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.specifiers = str;
    }

    public final int getOutcomeType() {
        return this.outcomeType;
    }

    public final void setOutcomeType(int i) {
        this.outcomeType = i;
    }

    public final int getEventType() {
        return this.eventType;
    }

    public final void setEventType(int i) {
        this.eventType = i;
    }
}
