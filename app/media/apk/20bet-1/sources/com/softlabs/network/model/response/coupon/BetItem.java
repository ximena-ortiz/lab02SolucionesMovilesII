package com.softlabs.network.model.response.coupon;

import androidx.core.app.NotificationCompat;
import com.google.firebase.messaging.Constants;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.core.domain.enums.MarketStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponDataModel.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b0\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u00108\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u0010$J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u000bHÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010*J\t\u0010@\u001a\u00020\u000fHÆ\u0003J²\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010BJ\u0013\u0010C\u001a\u00020\u00172\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u00020\u0005HÖ\u0001J\t\u0010F\u001a\u00020\u000bHÖ\u0001R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u0010%\u001a\u0004\b\u0016\u0010$R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010#\u001a\u0004\b.\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001aR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010+\u001a\u0004\b1\u0010*¨\u0006G"}, d2 = {"Lcom/softlabs/network/model/response/coupon/BetItem;", "", GlobalKt.ARG_EVENT_ID, "", "eventType", "", "sbEventId", "marketId", "outcomeId", "outcomeType", "specifiers", "", FullLeagueRepositoryKt.RELATION_ODDS, "", "markerStatusId", "Lcom/softlabs/core/domain/enums/MarketStatus;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, NotificationCompat.CATEGORY_EVENT, "Lcom/softlabs/network/model/response/coupon/EventDto;", "stake", "freebetId", "riskFreebetId", "isComboBoostMember", "", "(JIIJJILjava/lang/String;Ljava/lang/Float;Lcom/softlabs/core/domain/enums/MarketStatus;Ljava/lang/String;Lcom/softlabs/network/model/response/coupon/EventDto;Ljava/lang/Float;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V", "getError", "()Ljava/lang/String;", "getEvent", "()Lcom/softlabs/network/model/response/coupon/EventDto;", "getEventId", "()J", "getEventType", "()I", "getFreebetId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMarkerStatusId", "()Lcom/softlabs/core/domain/enums/MarketStatus;", "getMarketId", "getOdds", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getOutcomeId", "getOutcomeType", "getRiskFreebetId", "getSbEventId", "getSpecifiers", "getStake", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JIIJJILjava/lang/String;Ljava/lang/Float;Lcom/softlabs/core/domain/enums/MarketStatus;Ljava/lang/String;Lcom/softlabs/network/model/response/coupon/EventDto;Ljava/lang/Float;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)Lcom/softlabs/network/model/response/coupon/BetItem;", "equals", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetItem {
    private final String error;
    private final EventDto event;
    private final long eventId;
    private final int eventType;
    private final Long freebetId;
    private final Boolean isComboBoostMember;
    private final MarketStatus markerStatusId;
    private final long marketId;
    private final Float odds;
    private final long outcomeId;
    private final int outcomeType;
    private final Long riskFreebetId;
    private final int sbEventId;
    private final String specifiers;
    private final Float stake;

    public final long component1() {
        return this.eventId;
    }

    public final String component10() {
        return this.error;
    }

    public final EventDto component11() {
        return this.event;
    }

    public final Float component12() {
        return this.stake;
    }

    public final Long component13() {
        return this.freebetId;
    }

    public final Long component14() {
        return this.riskFreebetId;
    }

    public final Boolean component15() {
        return this.isComboBoostMember;
    }

    public final int component2() {
        return this.eventType;
    }

    public final int component3() {
        return this.sbEventId;
    }

    public final long component4() {
        return this.marketId;
    }

    public final long component5() {
        return this.outcomeId;
    }

    public final int component6() {
        return this.outcomeType;
    }

    public final String component7() {
        return this.specifiers;
    }

    public final Float component8() {
        return this.odds;
    }

    public final MarketStatus component9() {
        return this.markerStatusId;
    }

    public final BetItem copy(long j, int i, int i2, long j2, long j3, int i3, String specifiers, Float f, MarketStatus markerStatusId, String str, EventDto eventDto, Float f2, Long l, Long l2, Boolean bool) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        Intrinsics.checkNotNullParameter(markerStatusId, "markerStatusId");
        return new BetItem(j, i, i2, j2, j3, i3, specifiers, f, markerStatusId, str, eventDto, f2, l, l2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BetItem) {
            BetItem betItem = (BetItem) obj;
            return this.eventId == betItem.eventId && this.eventType == betItem.eventType && this.sbEventId == betItem.sbEventId && this.marketId == betItem.marketId && this.outcomeId == betItem.outcomeId && this.outcomeType == betItem.outcomeType && Intrinsics.areEqual(this.specifiers, betItem.specifiers) && Intrinsics.areEqual((Object) this.odds, (Object) betItem.odds) && this.markerStatusId == betItem.markerStatusId && Intrinsics.areEqual(this.error, betItem.error) && Intrinsics.areEqual(this.event, betItem.event) && Intrinsics.areEqual((Object) this.stake, (Object) betItem.stake) && Intrinsics.areEqual(this.freebetId, betItem.freebetId) && Intrinsics.areEqual(this.riskFreebetId, betItem.riskFreebetId) && Intrinsics.areEqual(this.isComboBoostMember, betItem.isComboBoostMember);
        }
        return false;
    }

    public int hashCode() {
        int m = ((((((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + this.eventType) * 31) + this.sbEventId) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.marketId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outcomeId)) * 31) + this.outcomeType) * 31) + this.specifiers.hashCode()) * 31;
        Float f = this.odds;
        int hashCode = (((m + (f == null ? 0 : f.hashCode())) * 31) + this.markerStatusId.hashCode()) * 31;
        String str = this.error;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        EventDto eventDto = this.event;
        int hashCode3 = (hashCode2 + (eventDto == null ? 0 : eventDto.hashCode())) * 31;
        Float f2 = this.stake;
        int hashCode4 = (hashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Long l = this.freebetId;
        int hashCode5 = (hashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.riskFreebetId;
        int hashCode6 = (hashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool = this.isComboBoostMember;
        return hashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        long j = this.eventId;
        int i = this.eventType;
        int i2 = this.sbEventId;
        long j2 = this.marketId;
        long j3 = this.outcomeId;
        int i3 = this.outcomeType;
        String str = this.specifiers;
        Float f = this.odds;
        MarketStatus marketStatus = this.markerStatusId;
        String str2 = this.error;
        EventDto eventDto = this.event;
        Float f2 = this.stake;
        Long l = this.freebetId;
        Long l2 = this.riskFreebetId;
        Boolean bool = this.isComboBoostMember;
        return "BetItem(eventId=" + j + ", eventType=" + i + ", sbEventId=" + i2 + ", marketId=" + j2 + ", outcomeId=" + j3 + ", outcomeType=" + i3 + ", specifiers=" + str + ", odds=" + f + ", markerStatusId=" + marketStatus + ", error=" + str2 + ", event=" + eventDto + ", stake=" + f2 + ", freebetId=" + l + ", riskFreebetId=" + l2 + ", isComboBoostMember=" + bool + ")";
    }

    public BetItem(long j, int i, int i2, long j2, long j3, int i3, String specifiers, Float f, MarketStatus markerStatusId, String str, EventDto eventDto, Float f2, Long l, Long l2, Boolean bool) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        Intrinsics.checkNotNullParameter(markerStatusId, "markerStatusId");
        this.eventId = j;
        this.eventType = i;
        this.sbEventId = i2;
        this.marketId = j2;
        this.outcomeId = j3;
        this.outcomeType = i3;
        this.specifiers = specifiers;
        this.odds = f;
        this.markerStatusId = markerStatusId;
        this.error = str;
        this.event = eventDto;
        this.stake = f2;
        this.freebetId = l;
        this.riskFreebetId = l2;
        this.isComboBoostMember = bool;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final int getEventType() {
        return this.eventType;
    }

    public final int getSbEventId() {
        return this.sbEventId;
    }

    public final long getMarketId() {
        return this.marketId;
    }

    public final long getOutcomeId() {
        return this.outcomeId;
    }

    public final int getOutcomeType() {
        return this.outcomeType;
    }

    public final String getSpecifiers() {
        return this.specifiers;
    }

    public final Float getOdds() {
        return this.odds;
    }

    public final MarketStatus getMarkerStatusId() {
        return this.markerStatusId;
    }

    public final String getError() {
        return this.error;
    }

    public final EventDto getEvent() {
        return this.event;
    }

    public final Float getStake() {
        return this.stake;
    }

    public final Long getFreebetId() {
        return this.freebetId;
    }

    public final Long getRiskFreebetId() {
        return this.riskFreebetId;
    }

    public final Boolean isComboBoostMember() {
        return this.isComboBoostMember;
    }
}
