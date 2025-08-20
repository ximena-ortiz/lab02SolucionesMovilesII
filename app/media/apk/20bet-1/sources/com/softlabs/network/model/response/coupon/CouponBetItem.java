package com.softlabs.network.model.response.coupon;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponBetItem.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0002\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J`\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0005HÖ\u0001J\t\u0010*\u001a\u00020\fHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012¨\u0006+"}, d2 = {"Lcom/softlabs/network/model/response/coupon/CouponBetItem;", "", GlobalKt.ARG_EVENT_ID, "", "eventType", "", "marketId", "outcomeId", FullLeagueRepositoryKt.RELATION_ODDS, "", "outcomeType", "specifiers", "", "status", "(JIJJLjava/lang/Float;ILjava/lang/String;I)V", "getEventId", "()J", "getEventType", "()I", "getMarketId", "getOdds", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getOutcomeId", "getOutcomeType", "getSpecifiers", "()Ljava/lang/String;", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(JIJJLjava/lang/Float;ILjava/lang/String;I)Lcom/softlabs/network/model/response/coupon/CouponBetItem;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CouponBetItem {
    @SerializedName(GlobalKt.ARG_EVENT_ID)
    private final long eventId;
    @SerializedName("eventType")
    private final int eventType;
    @SerializedName("marketId")
    private final long marketId;
    @SerializedName(FullLeagueRepositoryKt.RELATION_ODDS)
    private final Float odds;
    @SerializedName("outcomeId")
    private final long outcomeId;
    @SerializedName("outcomeType")
    private final int outcomeType;
    @SerializedName("specifiers")
    private final String specifiers;
    @SerializedName("status")
    private final int status;

    public final long component1() {
        return this.eventId;
    }

    public final int component2() {
        return this.eventType;
    }

    public final long component3() {
        return this.marketId;
    }

    public final long component4() {
        return this.outcomeId;
    }

    public final Float component5() {
        return this.odds;
    }

    public final int component6() {
        return this.outcomeType;
    }

    public final String component7() {
        return this.specifiers;
    }

    public final int component8() {
        return this.status;
    }

    public final CouponBetItem copy(long j, int i, long j2, long j3, Float f, int i2, String specifiers, int i3) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        return new CouponBetItem(j, i, j2, j3, f, i2, specifiers, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CouponBetItem) {
            CouponBetItem couponBetItem = (CouponBetItem) obj;
            return this.eventId == couponBetItem.eventId && this.eventType == couponBetItem.eventType && this.marketId == couponBetItem.marketId && this.outcomeId == couponBetItem.outcomeId && Intrinsics.areEqual((Object) this.odds, (Object) couponBetItem.odds) && this.outcomeType == couponBetItem.outcomeType && Intrinsics.areEqual(this.specifiers, couponBetItem.specifiers) && this.status == couponBetItem.status;
        }
        return false;
    }

    public int hashCode() {
        int m = ((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + this.eventType) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.marketId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outcomeId)) * 31;
        Float f = this.odds;
        return ((((((m + (f == null ? 0 : f.hashCode())) * 31) + this.outcomeType) * 31) + this.specifiers.hashCode()) * 31) + this.status;
    }

    public String toString() {
        long j = this.eventId;
        int i = this.eventType;
        long j2 = this.marketId;
        long j3 = this.outcomeId;
        Float f = this.odds;
        int i2 = this.outcomeType;
        String str = this.specifiers;
        int i3 = this.status;
        return "CouponBetItem(eventId=" + j + ", eventType=" + i + ", marketId=" + j2 + ", outcomeId=" + j3 + ", odds=" + f + ", outcomeType=" + i2 + ", specifiers=" + str + ", status=" + i3 + ")";
    }

    public CouponBetItem(long j, int i, long j2, long j3, Float f, int i2, String specifiers, int i3) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        this.eventId = j;
        this.eventType = i;
        this.marketId = j2;
        this.outcomeId = j3;
        this.odds = f;
        this.outcomeType = i2;
        this.specifiers = specifiers;
        this.status = i3;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final int getEventType() {
        return this.eventType;
    }

    public final long getMarketId() {
        return this.marketId;
    }

    public final long getOutcomeId() {
        return this.outcomeId;
    }

    public final Float getOdds() {
        return this.odds;
    }

    public final int getOutcomeType() {
        return this.outcomeType;
    }

    public final String getSpecifiers() {
        return this.specifiers;
    }

    public final int getStatus() {
        return this.status;
    }
}
