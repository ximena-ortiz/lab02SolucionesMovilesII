package com.softlabs.bet20.model.bet;

import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BetRequest.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010#J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015Jn\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\tHÖ\u0001J\t\u00104\u001a\u00020\u000bHÖ\u0001R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0011R\u001a\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#¨\u00065"}, d2 = {"Lcom/softlabs/bet20/model/bet/BetRequest;", "", GlobalKt.ARG_EVENT_ID, "", "marketId", "outcomeId", FullLeagueRepositoryKt.RELATION_ODDS, "", "outcomeType", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "stake", "specifiers", "freebetId", "(JJJFILjava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Long;)V", "getError", "()Ljava/lang/String;", "getEventId", "()J", "getFreebetId", "()Ljava/lang/Long;", "setFreebetId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getMarketId", "getOdds", "()F", "setOdds", "(F)V", "getOutcomeId", "getOutcomeType", "()I", "getSpecifiers", "getStake", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JJJFILjava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Long;)Lcom/softlabs/bet20/model/bet/BetRequest;", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetRequest {
    public static final int $stable = 8;
    @SerializedName(Constants.IPC_BUNDLE_KEY_SEND_ERROR)
    private final String error;
    @SerializedName(GlobalKt.ARG_EVENT_ID)
    private final long eventId;
    @SerializedName("freebetId")
    private Long freebetId;
    @SerializedName("marketId")
    private final long marketId;
    @SerializedName(FullLeagueRepositoryKt.RELATION_ODDS)
    private float odds;
    @SerializedName("outcomeId")
    private final long outcomeId;
    @SerializedName("outcomeType")
    private final int outcomeType;
    @SerializedName("specifiers")
    private final String specifiers;
    @SerializedName("stake")
    private final Float stake;

    public final long component1() {
        return this.eventId;
    }

    public final long component2() {
        return this.marketId;
    }

    public final long component3() {
        return this.outcomeId;
    }

    public final float component4() {
        return this.odds;
    }

    public final int component5() {
        return this.outcomeType;
    }

    public final String component6() {
        return this.error;
    }

    public final Float component7() {
        return this.stake;
    }

    public final String component8() {
        return this.specifiers;
    }

    public final Long component9() {
        return this.freebetId;
    }

    public final BetRequest copy(long j, long j2, long j3, float f, int i, String str, Float f2, String specifiers, Long l) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        return new BetRequest(j, j2, j3, f, i, str, f2, specifiers, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BetRequest) {
            BetRequest betRequest = (BetRequest) obj;
            return this.eventId == betRequest.eventId && this.marketId == betRequest.marketId && this.outcomeId == betRequest.outcomeId && Float.compare(this.odds, betRequest.odds) == 0 && this.outcomeType == betRequest.outcomeType && Intrinsics.areEqual(this.error, betRequest.error) && Intrinsics.areEqual((Object) this.stake, (Object) betRequest.stake) && Intrinsics.areEqual(this.specifiers, betRequest.specifiers) && Intrinsics.areEqual(this.freebetId, betRequest.freebetId);
        }
        return false;
    }

    public int hashCode() {
        int m = ((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.marketId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outcomeId)) * 31) + Float.floatToIntBits(this.odds)) * 31) + this.outcomeType) * 31;
        String str = this.error;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        Float f = this.stake;
        int hashCode2 = (((hashCode + (f == null ? 0 : f.hashCode())) * 31) + this.specifiers.hashCode()) * 31;
        Long l = this.freebetId;
        return hashCode2 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        long j = this.eventId;
        long j2 = this.marketId;
        long j3 = this.outcomeId;
        float f = this.odds;
        int i = this.outcomeType;
        String str = this.error;
        Float f2 = this.stake;
        String str2 = this.specifiers;
        Long l = this.freebetId;
        return "BetRequest(eventId=" + j + ", marketId=" + j2 + ", outcomeId=" + j3 + ", odds=" + f + ", outcomeType=" + i + ", error=" + str + ", stake=" + f2 + ", specifiers=" + str2 + ", freebetId=" + l + ")";
    }

    public BetRequest(long j, long j2, long j3, float f, int i, String str, Float f2, String specifiers, Long l) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        this.eventId = j;
        this.marketId = j2;
        this.outcomeId = j3;
        this.odds = f;
        this.outcomeType = i;
        this.error = str;
        this.stake = f2;
        this.specifiers = specifiers;
        this.freebetId = l;
    }

    public /* synthetic */ BetRequest(long j, long j2, long j3, float f, int i, String str, Float f2, String str2, Long l, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, f, i, str, (i2 & 64) != 0 ? null : f2, str2, (i2 & 256) != 0 ? null : l);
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

    public final float getOdds() {
        return this.odds;
    }

    public final void setOdds(float f) {
        this.odds = f;
    }

    public final int getOutcomeType() {
        return this.outcomeType;
    }

    public final String getError() {
        return this.error;
    }

    public final Float getStake() {
        return this.stake;
    }

    public final String getSpecifiers() {
        return this.specifiers;
    }

    public final Long getFreebetId() {
        return this.freebetId;
    }

    public final void setFreebetId(Long l) {
        this.freebetId = l;
    }
}
