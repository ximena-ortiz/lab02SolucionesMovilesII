package com.softlabs.bet20.architecture.features.coupon.domain;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.core.domain.enums.MarketStatus;
import com.softlabs.network.model.response.events.EventStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponDomainModel.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\bG\b\u0087\b\u0018\u00002\u00020\u0001Bá\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\t\u0012\u0006\u0010\u0016\u001a\u00020\t\u0012\u0006\u0010\u0017\u001a\u00020\t\u0012\u0006\u0010\u0018\u001a\u00020\t\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u0007\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u001c\u0012\u0006\u0010 \u001a\u00020\u001c\u0012\u0006\u0010!\u001a\u00020\u001c\u0012\u0006\u0010\"\u001a\u00020\u001c¢\u0006\u0002\u0010#J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010+J\t\u0010G\u001a\u00020\u0014HÆ\u0003J\t\u0010H\u001a\u00020\tHÆ\u0003J\t\u0010I\u001a\u00020\tHÆ\u0003J\t\u0010J\u001a\u00020\tHÆ\u0003J\t\u0010K\u001a\u00020\tHÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0007HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u001cHÆ\u0003J\t\u0010P\u001a\u00020\u0007HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u001cHÆ\u0003J\t\u0010S\u001a\u00020\u001cHÆ\u0003J\t\u0010T\u001a\u00020\u001cHÆ\u0003J\t\u0010U\u001a\u00020\u001cHÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0007HÆ\u0003J\t\u0010X\u001a\u00020\tHÆ\u0003J\u0010\u0010Y\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010Z\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010[\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010.J\t\u0010\\\u001a\u00020\u000fHÆ\u0003J\u009e\u0002\u0010]\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\t2\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\u001c2\b\b\u0002\u0010!\u001a\u00020\u001c2\b\b\u0002\u0010\"\u001a\u00020\u001cHÆ\u0001¢\u0006\u0002\u0010^J\u0013\u0010_\u001a\u00020\u001c2\b\u0010`\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010a\u001a\u00020\u0007HÖ\u0001J\t\u0010b\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u001d\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0011\u0010 \u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b \u00100R\u0011\u0010\u001f\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u00100R\u0011\u0010\"\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\"\u00100R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u00100R\u0011\u0010!\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b!\u00100R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010/\u001a\u0004\b5\u0010.R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010/\u001a\u0004\b6\u0010.R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010%R\u0011\u0010\u0017\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u001a\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b:\u0010)R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b;\u0010)R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010,\u001a\u0004\b<\u0010+R\u0011\u0010\u0016\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b=\u00109R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b>\u00109R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010%R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010/\u001a\u0004\b@\u0010.R\u0011\u0010\u0015\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bA\u00109R\u0011\u0010\u0018\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bB\u00109¨\u0006c"}, d2 = {"Lcom/softlabs/bet20/architecture/features/coupon/domain/BetInCouponDomainModule;", "", GlobalKt.ARG_EVENT_ID, "", "marketId", "outcomeId", "outcomeType", "", "specifiers", "", FullLeagueRepositoryKt.RELATION_ODDS, "", "intermediateOdds", "oldOdds", "markerStatus", "Lcom/softlabs/core/domain/enums/MarketStatus;", "stake", "freebetId", "riskFreebetId", "eventStatus", "Lcom/softlabs/network/model/response/events/EventStatus;", "teams", FirebaseAnalytics.Param.SCORE, "outcomeName", "time", GlobalKt.ARG_SPORT_ID, "outcomeStatus", "isOutcomeSame", "", "eventType", "leagueId", "isFitsComboBoost", "isComboBoostMember", "isTop", "isLiveTop", "(JJJILjava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Lcom/softlabs/core/domain/enums/MarketStatus;Ljava/lang/Float;Ljava/lang/Long;Ljava/lang/Long;Lcom/softlabs/network/model/response/events/EventStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIZIJZZZZ)V", "getEventId", "()J", "getEventStatus", "()Lcom/softlabs/network/model/response/events/EventStatus;", "getEventType", "()I", "getFreebetId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getIntermediateOdds", "()Ljava/lang/Float;", "Ljava/lang/Float;", "()Z", "getLeagueId", "getMarkerStatus", "()Lcom/softlabs/core/domain/enums/MarketStatus;", "getMarketId", "getOdds", "getOldOdds", "getOutcomeId", "getOutcomeName", "()Ljava/lang/String;", "getOutcomeStatus", "getOutcomeType", "getRiskFreebetId", "getScore", "getSpecifiers", "getSportId", "getStake", "getTeams", "getTime", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JJJILjava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Lcom/softlabs/core/domain/enums/MarketStatus;Ljava/lang/Float;Ljava/lang/Long;Ljava/lang/Long;Lcom/softlabs/network/model/response/events/EventStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIZIJZZZZ)Lcom/softlabs/bet20/architecture/features/coupon/domain/BetInCouponDomainModule;", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class BetInCouponDomainModule {
    public static final int $stable = 0;
    private final long eventId;
    private final EventStatus eventStatus;
    private final int eventType;
    private final Long freebetId;
    private final Float intermediateOdds;
    private final boolean isComboBoostMember;
    private final boolean isFitsComboBoost;
    private final boolean isLiveTop;
    private final boolean isOutcomeSame;
    private final boolean isTop;
    private final long leagueId;
    private final MarketStatus markerStatus;
    private final long marketId;
    private final Float odds;
    private final Float oldOdds;
    private final long outcomeId;
    private final String outcomeName;
    private final int outcomeStatus;
    private final int outcomeType;
    private final Long riskFreebetId;
    private final String score;
    private final String specifiers;
    private final long sportId;
    private final Float stake;
    private final String teams;
    private final String time;

    public static /* synthetic */ BetInCouponDomainModule copy$default(BetInCouponDomainModule betInCouponDomainModule, long j, long j2, long j3, int i, String str, Float f, Float f2, Float f3, MarketStatus marketStatus, Float f4, Long l, Long l2, EventStatus eventStatus, String str2, String str3, String str4, String str5, long j4, int i2, boolean z, int i3, long j5, boolean z2, boolean z3, boolean z4, boolean z5, int i4, Object obj) {
        long j6 = (i4 & 1) != 0 ? betInCouponDomainModule.eventId : j;
        long j7 = (i4 & 2) != 0 ? betInCouponDomainModule.marketId : j2;
        long j8 = (i4 & 4) != 0 ? betInCouponDomainModule.outcomeId : j3;
        int i5 = (i4 & 8) != 0 ? betInCouponDomainModule.outcomeType : i;
        String str6 = (i4 & 16) != 0 ? betInCouponDomainModule.specifiers : str;
        Float f5 = (i4 & 32) != 0 ? betInCouponDomainModule.odds : f;
        Float f6 = (i4 & 64) != 0 ? betInCouponDomainModule.intermediateOdds : f2;
        Float f7 = (i4 & 128) != 0 ? betInCouponDomainModule.oldOdds : f3;
        MarketStatus marketStatus2 = (i4 & 256) != 0 ? betInCouponDomainModule.markerStatus : marketStatus;
        Float f8 = (i4 & 512) != 0 ? betInCouponDomainModule.stake : f4;
        return betInCouponDomainModule.copy(j6, j7, j8, i5, str6, f5, f6, f7, marketStatus2, f8, (i4 & 1024) != 0 ? betInCouponDomainModule.freebetId : l, (i4 & 2048) != 0 ? betInCouponDomainModule.riskFreebetId : l2, (i4 & 4096) != 0 ? betInCouponDomainModule.eventStatus : eventStatus, (i4 & 8192) != 0 ? betInCouponDomainModule.teams : str2, (i4 & 16384) != 0 ? betInCouponDomainModule.score : str3, (i4 & 32768) != 0 ? betInCouponDomainModule.outcomeName : str4, (i4 & 65536) != 0 ? betInCouponDomainModule.time : str5, (i4 & 131072) != 0 ? betInCouponDomainModule.sportId : j4, (i4 & 262144) != 0 ? betInCouponDomainModule.outcomeStatus : i2, (524288 & i4) != 0 ? betInCouponDomainModule.isOutcomeSame : z, (i4 & 1048576) != 0 ? betInCouponDomainModule.eventType : i3, (i4 & 2097152) != 0 ? betInCouponDomainModule.leagueId : j5, (i4 & 4194304) != 0 ? betInCouponDomainModule.isFitsComboBoost : z2, (8388608 & i4) != 0 ? betInCouponDomainModule.isComboBoostMember : z3, (i4 & 16777216) != 0 ? betInCouponDomainModule.isTop : z4, (i4 & 33554432) != 0 ? betInCouponDomainModule.isLiveTop : z5);
    }

    public final long component1() {
        return this.eventId;
    }

    public final Float component10() {
        return this.stake;
    }

    public final Long component11() {
        return this.freebetId;
    }

    public final Long component12() {
        return this.riskFreebetId;
    }

    public final EventStatus component13() {
        return this.eventStatus;
    }

    public final String component14() {
        return this.teams;
    }

    public final String component15() {
        return this.score;
    }

    public final String component16() {
        return this.outcomeName;
    }

    public final String component17() {
        return this.time;
    }

    public final long component18() {
        return this.sportId;
    }

    public final int component19() {
        return this.outcomeStatus;
    }

    public final long component2() {
        return this.marketId;
    }

    public final boolean component20() {
        return this.isOutcomeSame;
    }

    public final int component21() {
        return this.eventType;
    }

    public final long component22() {
        return this.leagueId;
    }

    public final boolean component23() {
        return this.isFitsComboBoost;
    }

    public final boolean component24() {
        return this.isComboBoostMember;
    }

    public final boolean component25() {
        return this.isTop;
    }

    public final boolean component26() {
        return this.isLiveTop;
    }

    public final long component3() {
        return this.outcomeId;
    }

    public final int component4() {
        return this.outcomeType;
    }

    public final String component5() {
        return this.specifiers;
    }

    public final Float component6() {
        return this.odds;
    }

    public final Float component7() {
        return this.intermediateOdds;
    }

    public final Float component8() {
        return this.oldOdds;
    }

    public final MarketStatus component9() {
        return this.markerStatus;
    }

    public final BetInCouponDomainModule copy(long j, long j2, long j3, int i, String specifiers, Float f, Float f2, Float f3, MarketStatus markerStatus, Float f4, Long l, Long l2, EventStatus eventStatus, String teams, String score, String outcomeName, String time, long j4, int i2, boolean z, int i3, long j5, boolean z2, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        Intrinsics.checkNotNullParameter(markerStatus, "markerStatus");
        Intrinsics.checkNotNullParameter(eventStatus, "eventStatus");
        Intrinsics.checkNotNullParameter(teams, "teams");
        Intrinsics.checkNotNullParameter(score, "score");
        Intrinsics.checkNotNullParameter(outcomeName, "outcomeName");
        Intrinsics.checkNotNullParameter(time, "time");
        return new BetInCouponDomainModule(j, j2, j3, i, specifiers, f, f2, f3, markerStatus, f4, l, l2, eventStatus, teams, score, outcomeName, time, j4, i2, z, i3, j5, z2, z3, z4, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BetInCouponDomainModule) {
            BetInCouponDomainModule betInCouponDomainModule = (BetInCouponDomainModule) obj;
            return this.eventId == betInCouponDomainModule.eventId && this.marketId == betInCouponDomainModule.marketId && this.outcomeId == betInCouponDomainModule.outcomeId && this.outcomeType == betInCouponDomainModule.outcomeType && Intrinsics.areEqual(this.specifiers, betInCouponDomainModule.specifiers) && Intrinsics.areEqual((Object) this.odds, (Object) betInCouponDomainModule.odds) && Intrinsics.areEqual((Object) this.intermediateOdds, (Object) betInCouponDomainModule.intermediateOdds) && Intrinsics.areEqual((Object) this.oldOdds, (Object) betInCouponDomainModule.oldOdds) && this.markerStatus == betInCouponDomainModule.markerStatus && Intrinsics.areEqual((Object) this.stake, (Object) betInCouponDomainModule.stake) && Intrinsics.areEqual(this.freebetId, betInCouponDomainModule.freebetId) && Intrinsics.areEqual(this.riskFreebetId, betInCouponDomainModule.riskFreebetId) && this.eventStatus == betInCouponDomainModule.eventStatus && Intrinsics.areEqual(this.teams, betInCouponDomainModule.teams) && Intrinsics.areEqual(this.score, betInCouponDomainModule.score) && Intrinsics.areEqual(this.outcomeName, betInCouponDomainModule.outcomeName) && Intrinsics.areEqual(this.time, betInCouponDomainModule.time) && this.sportId == betInCouponDomainModule.sportId && this.outcomeStatus == betInCouponDomainModule.outcomeStatus && this.isOutcomeSame == betInCouponDomainModule.isOutcomeSame && this.eventType == betInCouponDomainModule.eventType && this.leagueId == betInCouponDomainModule.leagueId && this.isFitsComboBoost == betInCouponDomainModule.isFitsComboBoost && this.isComboBoostMember == betInCouponDomainModule.isComboBoostMember && this.isTop == betInCouponDomainModule.isTop && this.isLiveTop == betInCouponDomainModule.isLiveTop;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = ((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.marketId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outcomeId)) * 31) + this.outcomeType) * 31) + this.specifiers.hashCode()) * 31;
        Float f = this.odds;
        int hashCode = (m + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.intermediateOdds;
        int hashCode2 = (hashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.oldOdds;
        int hashCode3 = (((hashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31) + this.markerStatus.hashCode()) * 31;
        Float f4 = this.stake;
        int hashCode4 = (hashCode3 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Long l = this.freebetId;
        int hashCode5 = (hashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.riskFreebetId;
        int hashCode6 = (((((((((((((((hashCode5 + (l2 != null ? l2.hashCode() : 0)) * 31) + this.eventStatus.hashCode()) * 31) + this.teams.hashCode()) * 31) + this.score.hashCode()) * 31) + this.outcomeName.hashCode()) * 31) + this.time.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportId)) * 31) + this.outcomeStatus) * 31;
        boolean z = this.isOutcomeSame;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int m2 = (((((hashCode6 + i) * 31) + this.eventType) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.leagueId)) * 31;
        boolean z2 = this.isFitsComboBoost;
        int i2 = z2;
        if (z2 != 0) {
            i2 = 1;
        }
        int i3 = (m2 + i2) * 31;
        boolean z3 = this.isComboBoostMember;
        int i4 = z3;
        if (z3 != 0) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        boolean z4 = this.isTop;
        int i6 = z4;
        if (z4 != 0) {
            i6 = 1;
        }
        int i7 = (i5 + i6) * 31;
        boolean z5 = this.isLiveTop;
        return i7 + (z5 ? 1 : z5 ? 1 : 0);
    }

    public String toString() {
        long j = this.eventId;
        long j2 = this.marketId;
        long j3 = this.outcomeId;
        int i = this.outcomeType;
        String str = this.specifiers;
        Float f = this.odds;
        Float f2 = this.intermediateOdds;
        Float f3 = this.oldOdds;
        MarketStatus marketStatus = this.markerStatus;
        Float f4 = this.stake;
        Long l = this.freebetId;
        Long l2 = this.riskFreebetId;
        EventStatus eventStatus = this.eventStatus;
        String str2 = this.teams;
        String str3 = this.score;
        String str4 = this.outcomeName;
        String str5 = this.time;
        long j4 = this.sportId;
        int i2 = this.outcomeStatus;
        boolean z = this.isOutcomeSame;
        int i3 = this.eventType;
        long j5 = this.leagueId;
        boolean z2 = this.isFitsComboBoost;
        boolean z3 = this.isComboBoostMember;
        boolean z4 = this.isTop;
        boolean z5 = this.isLiveTop;
        return "BetInCouponDomainModule(eventId=" + j + ", marketId=" + j2 + ", outcomeId=" + j3 + ", outcomeType=" + i + ", specifiers=" + str + ", odds=" + f + ", intermediateOdds=" + f2 + ", oldOdds=" + f3 + ", markerStatus=" + marketStatus + ", stake=" + f4 + ", freebetId=" + l + ", riskFreebetId=" + l2 + ", eventStatus=" + eventStatus + ", teams=" + str2 + ", score=" + str3 + ", outcomeName=" + str4 + ", time=" + str5 + ", sportId=" + j4 + ", outcomeStatus=" + i2 + ", isOutcomeSame=" + z + ", eventType=" + i3 + ", leagueId=" + j5 + ", isFitsComboBoost=" + z2 + ", isComboBoostMember=" + z3 + ", isTop=" + z4 + ", isLiveTop=" + z5 + ")";
    }

    public BetInCouponDomainModule(long j, long j2, long j3, int i, String specifiers, Float f, Float f2, Float f3, MarketStatus markerStatus, Float f4, Long l, Long l2, EventStatus eventStatus, String teams, String score, String outcomeName, String time, long j4, int i2, boolean z, int i3, long j5, boolean z2, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        Intrinsics.checkNotNullParameter(markerStatus, "markerStatus");
        Intrinsics.checkNotNullParameter(eventStatus, "eventStatus");
        Intrinsics.checkNotNullParameter(teams, "teams");
        Intrinsics.checkNotNullParameter(score, "score");
        Intrinsics.checkNotNullParameter(outcomeName, "outcomeName");
        Intrinsics.checkNotNullParameter(time, "time");
        this.eventId = j;
        this.marketId = j2;
        this.outcomeId = j3;
        this.outcomeType = i;
        this.specifiers = specifiers;
        this.odds = f;
        this.intermediateOdds = f2;
        this.oldOdds = f3;
        this.markerStatus = markerStatus;
        this.stake = f4;
        this.freebetId = l;
        this.riskFreebetId = l2;
        this.eventStatus = eventStatus;
        this.teams = teams;
        this.score = score;
        this.outcomeName = outcomeName;
        this.time = time;
        this.sportId = j4;
        this.outcomeStatus = i2;
        this.isOutcomeSame = z;
        this.eventType = i3;
        this.leagueId = j5;
        this.isFitsComboBoost = z2;
        this.isComboBoostMember = z3;
        this.isTop = z4;
        this.isLiveTop = z5;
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

    public final int getOutcomeType() {
        return this.outcomeType;
    }

    public final String getSpecifiers() {
        return this.specifiers;
    }

    public final Float getOdds() {
        return this.odds;
    }

    public final Float getIntermediateOdds() {
        return this.intermediateOdds;
    }

    public final Float getOldOdds() {
        return this.oldOdds;
    }

    public final MarketStatus getMarkerStatus() {
        return this.markerStatus;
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

    public final EventStatus getEventStatus() {
        return this.eventStatus;
    }

    public final String getTeams() {
        return this.teams;
    }

    public final String getScore() {
        return this.score;
    }

    public final String getOutcomeName() {
        return this.outcomeName;
    }

    public final String getTime() {
        return this.time;
    }

    public final long getSportId() {
        return this.sportId;
    }

    public final int getOutcomeStatus() {
        return this.outcomeStatus;
    }

    public final boolean isOutcomeSame() {
        return this.isOutcomeSame;
    }

    public final int getEventType() {
        return this.eventType;
    }

    public final long getLeagueId() {
        return this.leagueId;
    }

    public final boolean isFitsComboBoost() {
        return this.isFitsComboBoost;
    }

    public final boolean isComboBoostMember() {
        return this.isComboBoostMember;
    }

    public final boolean isTop() {
        return this.isTop;
    }

    public final boolean isLiveTop() {
        return this.isLiveTop;
    }
}
