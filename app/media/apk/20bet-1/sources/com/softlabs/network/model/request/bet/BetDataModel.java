package com.softlabs.network.model.request.bet;

import com.google.firebase.messaging.Constants;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BetDataModel.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003Jw\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0005HÖ\u0001J\t\u00101\u001a\u00020\nHÖ\u0001R\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001c¨\u00062"}, d2 = {"Lcom/softlabs/network/model/request/bet/BetDataModel;", "", GlobalKt.ARG_EVENT_ID, "", "eventType", "", "marketId", "outcomeId", "outcomeType", "specifiers", "", FullLeagueRepositoryKt.RELATION_ODDS, "", "markerStatusId", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "stake", "freebetId", "(JIJJILjava/lang/String;FILjava/lang/String;FJ)V", "getError", "()Ljava/lang/String;", "getEventId", "()J", "getEventType", "()I", "getFreebetId", "getMarkerStatusId", "getMarketId", "getOdds", "()F", "getOutcomeId", "getOutcomeType", "getSpecifiers", "getStake", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetDataModel {
    private final String error;
    private final long eventId;
    private final int eventType;
    private final long freebetId;
    private final int markerStatusId;
    private final long marketId;
    private final float odds;
    private final long outcomeId;
    private final int outcomeType;
    private final String specifiers;
    private final float stake;

    public final long component1() {
        return this.eventId;
    }

    public final float component10() {
        return this.stake;
    }

    public final long component11() {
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

    public final int component5() {
        return this.outcomeType;
    }

    public final String component6() {
        return this.specifiers;
    }

    public final float component7() {
        return this.odds;
    }

    public final int component8() {
        return this.markerStatusId;
    }

    public final String component9() {
        return this.error;
    }

    public final BetDataModel copy(long j, int i, long j2, long j3, int i2, String specifiers, float f, int i3, String error, float f2, long j4) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        Intrinsics.checkNotNullParameter(error, "error");
        return new BetDataModel(j, i, j2, j3, i2, specifiers, f, i3, error, f2, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BetDataModel) {
            BetDataModel betDataModel = (BetDataModel) obj;
            return this.eventId == betDataModel.eventId && this.eventType == betDataModel.eventType && this.marketId == betDataModel.marketId && this.outcomeId == betDataModel.outcomeId && this.outcomeType == betDataModel.outcomeType && Intrinsics.areEqual(this.specifiers, betDataModel.specifiers) && Float.compare(this.odds, betDataModel.odds) == 0 && this.markerStatusId == betDataModel.markerStatusId && Intrinsics.areEqual(this.error, betDataModel.error) && Float.compare(this.stake, betDataModel.stake) == 0 && this.freebetId == betDataModel.freebetId;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + this.eventType) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.marketId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outcomeId)) * 31) + this.outcomeType) * 31) + this.specifiers.hashCode()) * 31) + Float.floatToIntBits(this.odds)) * 31) + this.markerStatusId) * 31) + this.error.hashCode()) * 31) + Float.floatToIntBits(this.stake)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.freebetId);
    }

    public String toString() {
        long j = this.eventId;
        int i = this.eventType;
        long j2 = this.marketId;
        long j3 = this.outcomeId;
        int i2 = this.outcomeType;
        String str = this.specifiers;
        float f = this.odds;
        int i3 = this.markerStatusId;
        String str2 = this.error;
        float f2 = this.stake;
        long j4 = this.freebetId;
        return "BetDataModel(eventId=" + j + ", eventType=" + i + ", marketId=" + j2 + ", outcomeId=" + j3 + ", outcomeType=" + i2 + ", specifiers=" + str + ", odds=" + f + ", markerStatusId=" + i3 + ", error=" + str2 + ", stake=" + f2 + ", freebetId=" + j4 + ")";
    }

    public BetDataModel(long j, int i, long j2, long j3, int i2, String specifiers, float f, int i3, String error, float f2, long j4) {
        Intrinsics.checkNotNullParameter(specifiers, "specifiers");
        Intrinsics.checkNotNullParameter(error, "error");
        this.eventId = j;
        this.eventType = i;
        this.marketId = j2;
        this.outcomeId = j3;
        this.outcomeType = i2;
        this.specifiers = specifiers;
        this.odds = f;
        this.markerStatusId = i3;
        this.error = error;
        this.stake = f2;
        this.freebetId = j4;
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

    public final int getOutcomeType() {
        return this.outcomeType;
    }

    public final String getSpecifiers() {
        return this.specifiers;
    }

    public final float getOdds() {
        return this.odds;
    }

    public final int getMarkerStatusId() {
        return this.markerStatusId;
    }

    public final String getError() {
        return this.error;
    }

    public final float getStake() {
        return this.stake;
    }

    public final long getFreebetId() {
        return this.freebetId;
    }
}
