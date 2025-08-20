package com.softlabs.network.model.response.common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.response.preMatch.League;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Detail.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b2\b\u0086\b\u0018\u00002\u00020\u0001B±\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\b\b\u0002\u0010\u0017\u001a\u00020\t\u0012\b\b\u0002\u0010\u0018\u001a\u00020\t¢\u0006\u0002\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u00104\u001a\u00020\u0014HÆ\u0003J\t\u00105\u001a\u00020\u000bHÆ\u0003J\t\u00106\u001a\u00020\tHÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\t\u00108\u001a\u00020\tHÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0006HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\t\u0010<\u001a\u00020\tHÆ\u0003J\t\u0010=\u001a\u00020\u000bHÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0006HÆ\u0003Jµ\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\tHÆ\u0001J\u0013\u0010B\u001a\u00020\u00142\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020\u0006HÖ\u0001J\t\u0010E\u001a\u00020\tHÖ\u0001R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0015\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0016\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u0017\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010#R\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001dR\u0011\u0010\u0018\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001b¨\u0006F"}, d2 = {"Lcom/softlabs/network/model/response/common/Detail;", "", "leagueId", "", GlobalKt.ARG_EVENT_ID, "eventType", "", "status", "betName", "", "value", "", "marketId", "outcomeId", "outcomeType", "specifiers", "result", "league", "Lcom/softlabs/network/model/response/preMatch/League;", "isCashOut", "", "cashOut", "cashOutHash", "eventTime", "vendorEventId", "(JJIILjava/lang/String;DJJILjava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/response/preMatch/League;ZDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBetName", "()Ljava/lang/String;", "getCashOut", "()D", "getCashOutHash", "getEventId", "()J", "getEventTime", "getEventType", "()I", "()Z", "getLeague", "()Lcom/softlabs/network/model/response/preMatch/League;", "getLeagueId", "getMarketId", "getOutcomeId", "getOutcomeType", "getResult", "getSpecifiers", "getStatus", "getValue", "getVendorEventId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Detail {
    @SerializedName("bet_name")
    private final String betName;
    private final double cashOut;
    private final String cashOutHash;
    @SerializedName("event_id")
    private final long eventId;
    @SerializedName("event_time")
    private final String eventTime;
    private final int eventType;
    private final boolean isCashOut;
    private final League league;
    @SerializedName("league_id")
    private final long leagueId;
    private final long marketId;
    private final long outcomeId;
    private final int outcomeType;
    private final String result;
    private final String specifiers;
    private final int status;
    private final double value;
    private final String vendorEventId;

    public Detail() {
        this(0L, 0L, 0, 0, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0L, 0L, 0, null, null, null, false, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, 131071, null);
    }

    public final long component1() {
        return this.leagueId;
    }

    public final String component10() {
        return this.specifiers;
    }

    public final String component11() {
        return this.result;
    }

    public final League component12() {
        return this.league;
    }

    public final boolean component13() {
        return this.isCashOut;
    }

    public final double component14() {
        return this.cashOut;
    }

    public final String component15() {
        return this.cashOutHash;
    }

    public final String component16() {
        return this.eventTime;
    }

    public final String component17() {
        return this.vendorEventId;
    }

    public final long component2() {
        return this.eventId;
    }

    public final int component3() {
        return this.eventType;
    }

    public final int component4() {
        return this.status;
    }

    public final String component5() {
        return this.betName;
    }

    public final double component6() {
        return this.value;
    }

    public final long component7() {
        return this.marketId;
    }

    public final long component8() {
        return this.outcomeId;
    }

    public final int component9() {
        return this.outcomeType;
    }

    public final Detail copy(long j, long j2, int i, int i2, String betName, double d, long j3, long j4, int i3, String specifiers, String result, League league, boolean z, double d2, String cashOutHash, String eventTime, String vendorEventId) {
        Intrinsics.checkNotNullParameter(betName, "betName");
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(cashOutHash, "cashOutHash");
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        Intrinsics.checkNotNullParameter(vendorEventId, "vendorEventId");
        return new Detail(j, j2, i, i2, betName, d, j3, j4, i3, specifiers, result, league, z, d2, cashOutHash, eventTime, vendorEventId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Detail) {
            Detail detail = (Detail) obj;
            return this.leagueId == detail.leagueId && this.eventId == detail.eventId && this.eventType == detail.eventType && this.status == detail.status && Intrinsics.areEqual(this.betName, detail.betName) && Double.compare(this.value, detail.value) == 0 && this.marketId == detail.marketId && this.outcomeId == detail.outcomeId && this.outcomeType == detail.outcomeType && Intrinsics.areEqual(this.specifiers, detail.specifiers) && Intrinsics.areEqual(this.result, detail.result) && Intrinsics.areEqual(this.league, detail.league) && this.isCashOut == detail.isCashOut && Double.compare(this.cashOut, detail.cashOut) == 0 && Intrinsics.areEqual(this.cashOutHash, detail.cashOutHash) && Intrinsics.areEqual(this.eventTime, detail.eventTime) && Intrinsics.areEqual(this.vendorEventId, detail.vendorEventId);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = ((((((((((((((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.leagueId) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId)) * 31) + this.eventType) * 31) + this.status) * 31) + this.betName.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.value)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.marketId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outcomeId)) * 31) + this.outcomeType) * 31) + this.specifiers.hashCode()) * 31) + this.result.hashCode()) * 31;
        League league = this.league;
        int hashCode = (m + (league == null ? 0 : league.hashCode())) * 31;
        boolean z = this.isCashOut;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((((((((hashCode + i) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.cashOut)) * 31) + this.cashOutHash.hashCode()) * 31) + this.eventTime.hashCode()) * 31) + this.vendorEventId.hashCode();
    }

    public String toString() {
        long j = this.leagueId;
        long j2 = this.eventId;
        int i = this.eventType;
        int i2 = this.status;
        String str = this.betName;
        double d = this.value;
        long j3 = this.marketId;
        long j4 = this.outcomeId;
        int i3 = this.outcomeType;
        String str2 = this.specifiers;
        String str3 = this.result;
        League league = this.league;
        boolean z = this.isCashOut;
        double d2 = this.cashOut;
        String str4 = this.cashOutHash;
        String str5 = this.eventTime;
        String str6 = this.vendorEventId;
        return "Detail(leagueId=" + j + ", eventId=" + j2 + ", eventType=" + i + ", status=" + i2 + ", betName=" + str + ", value=" + d + ", marketId=" + j3 + ", outcomeId=" + j4 + ", outcomeType=" + i3 + ", specifiers=" + str2 + ", result=" + str3 + ", league=" + league + ", isCashOut=" + z + ", cashOut=" + d2 + ", cashOutHash=" + str4 + ", eventTime=" + str5 + ", vendorEventId=" + str6 + ")";
    }

    public Detail(long j, long j2, int i, int i2, String betName, double d, long j3, long j4, int i3, String specifiers, String result, League league, boolean z, double d2, String cashOutHash, String eventTime, String vendorEventId) {
        Intrinsics.checkNotNullParameter(betName, "betName");
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(cashOutHash, "cashOutHash");
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        Intrinsics.checkNotNullParameter(vendorEventId, "vendorEventId");
        this.leagueId = j;
        this.eventId = j2;
        this.eventType = i;
        this.status = i2;
        this.betName = betName;
        this.value = d;
        this.marketId = j3;
        this.outcomeId = j4;
        this.outcomeType = i3;
        this.specifiers = specifiers;
        this.result = result;
        this.league = league;
        this.isCashOut = z;
        this.cashOut = d2;
        this.cashOutHash = cashOutHash;
        this.eventTime = eventTime;
        this.vendorEventId = vendorEventId;
    }

    public /* synthetic */ Detail(long j, long j2, int i, int i2, String str, double d, long j3, long j4, int i3, String str2, String str3, League league, boolean z, double d2, String str4, String str5, String str6, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0L : j, (i4 & 2) != 0 ? 0L : j2, (i4 & 4) != 0 ? 0 : i, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? "" : str, (i4 & 32) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d, (i4 & 64) != 0 ? 0L : j3, (i4 & 128) == 0 ? j4 : 0L, (i4 & 256) != 0 ? 0 : i3, (i4 & 512) != 0 ? "" : str2, (i4 & 1024) != 0 ? "" : str3, (i4 & 2048) != 0 ? null : league, (i4 & 4096) != 0 ? false : z, (i4 & 8192) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d2, (i4 & 16384) != 0 ? "" : str4, (i4 & 32768) != 0 ? "" : str5, (i4 & 65536) != 0 ? "" : str6);
    }

    public final long getLeagueId() {
        return this.leagueId;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final int getEventType() {
        return this.eventType;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getBetName() {
        return this.betName;
    }

    public final double getValue() {
        return this.value;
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

    public final String getResult() {
        return this.result;
    }

    public final League getLeague() {
        return this.league;
    }

    public final boolean isCashOut() {
        return this.isCashOut;
    }

    public final double getCashOut() {
        return this.cashOut;
    }

    public final String getCashOutHash() {
        return this.cashOutHash;
    }

    public final String getEventTime() {
        return this.eventTime;
    }

    public final String getVendorEventId() {
        return this.vendorEventId;
    }
}
