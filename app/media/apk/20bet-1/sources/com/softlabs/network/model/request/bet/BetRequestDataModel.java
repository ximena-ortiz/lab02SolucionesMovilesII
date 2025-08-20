package com.softlabs.network.model.request.bet;

import com.google.firebase.messaging.Constants;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MakeBetRequestDataModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0010J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010!J\t\u0010,\u001a\u00020\fHÆ\u0003Jx\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0005HÖ\u0001J\t\u00103\u001a\u00020\fHÖ\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012R\u0015\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!¨\u00064"}, d2 = {"Lcom/softlabs/network/model/request/bet/BetRequestDataModel;", "", GlobalKt.ARG_EVENT_ID, "", "eventType", "", "marketId", "outcomeId", FullLeagueRepositoryKt.RELATION_ODDS, "", "outcomeType", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "stake", "specifiers", "freebetId", "(JIJJFILjava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Long;)V", "getError", "()Ljava/lang/String;", "getEventId", "()J", "getEventType", "()I", "getFreebetId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMarketId", "getOdds", "()F", "getOutcomeId", "getOutcomeType", "getSpecifiers", "getStake", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JIJJFILjava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Long;)Lcom/softlabs/network/model/request/bet/BetRequestDataModel;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetRequestDataModel {
    private final String error;
    private final long eventId;
    private final int eventType;
    private final Long freebetId;
    private final long marketId;
    private final float odds;
    private final long outcomeId;
    private final int outcomeType;
    private final String specifiers;
    private final Float stake;

    public final long component1() {
        return this.eventId;
    }

    public final Long component10() {
        return this.freebetId;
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

    public final float component5() {
        return this.odds;
    }

    public final int component6() {
        return this.outcomeType;
    }

    public final String component7() {
        return this.error;
    }

    public final Float component8() {
        return this.stake;
    }

    public final String component9() {
        return this.specifiers;
    }

    public final BetRequestDataModel copy(long j, int i, long j2, long j3, float f, int i2, String str, Float f2, String specifiers, Long l) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        return new BetRequestDataModel(j, i, j2, j3, f, i2, str, f2, specifiers, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BetRequestDataModel) {
            BetRequestDataModel betRequestDataModel = (BetRequestDataModel) obj;
            return this.eventId == betRequestDataModel.eventId && this.eventType == betRequestDataModel.eventType && this.marketId == betRequestDataModel.marketId && this.outcomeId == betRequestDataModel.outcomeId && Float.compare(this.odds, betRequestDataModel.odds) == 0 && this.outcomeType == betRequestDataModel.outcomeType && Intrinsics.areEqual(this.error, betRequestDataModel.error) && Intrinsics.areEqual((Object) this.stake, (Object) betRequestDataModel.stake) && Intrinsics.areEqual(this.specifiers, betRequestDataModel.specifiers) && Intrinsics.areEqual(this.freebetId, betRequestDataModel.freebetId);
        }
        return false;
    }

    public int hashCode() {
        int m = ((((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + this.eventType) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.marketId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outcomeId)) * 31) + Float.floatToIntBits(this.odds)) * 31) + this.outcomeType) * 31;
        String str = this.error;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        Float f = this.stake;
        int hashCode2 = (((hashCode + (f == null ? 0 : f.hashCode())) * 31) + this.specifiers.hashCode()) * 31;
        Long l = this.freebetId;
        return hashCode2 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        long j = this.eventId;
        int i = this.eventType;
        long j2 = this.marketId;
        long j3 = this.outcomeId;
        float f = this.odds;
        int i2 = this.outcomeType;
        String str = this.error;
        Float f2 = this.stake;
        String str2 = this.specifiers;
        Long l = this.freebetId;
        return "BetRequestDataModel(eventId=" + j + ", eventType=" + i + ", marketId=" + j2 + ", outcomeId=" + j3 + ", odds=" + f + ", outcomeType=" + i2 + ", error=" + str + ", stake=" + f2 + ", specifiers=" + str2 + ", freebetId=" + l + ")";
    }

    public BetRequestDataModel(long j, int i, long j2, long j3, float f, int i2, String str, Float f2, String specifiers, Long l) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        this.eventId = j;
        this.eventType = i;
        this.marketId = j2;
        this.outcomeId = j3;
        this.odds = f;
        this.outcomeType = i2;
        this.error = str;
        this.stake = f2;
        this.specifiers = specifiers;
        this.freebetId = l;
    }

    public /* synthetic */ BetRequestDataModel(long j, int i, long j2, long j3, float f, int i2, String str, Float f2, String str2, Long l, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, i, j2, j3, f, i2, (i3 & 64) != 0 ? null : str, f2, str2, l);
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

    public final float getOdds() {
        return this.odds;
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
}
