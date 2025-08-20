package com.softlabs.socket.domain.model.payload;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.network.model.response.market.Market;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: OddsChangePayload.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/OddsChangePayload;", "", GlobalKt.ARG_EVENT_ID, "", "eventType", "", "messageId", FullLeagueRepositoryKt.RELATION_ODDS, "", "Lcom/softlabs/network/model/response/market/Market;", "(JIJLjava/util/List;)V", "getEventId", "()J", "getEventType", "()I", "getMessageId", "getOdds", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OddsChangePayload {
    @SerializedName(GlobalKt.ARG_EVENT_ID)
    private final long eventId;
    @SerializedName("eventType")
    private final int eventType;
    @SerializedName("messageId")
    private final long messageId;
    @SerializedName(FullLeagueRepositoryKt.RELATION_ODDS)
    private final List<Market> odds;

    public static /* synthetic */ OddsChangePayload copy$default(OddsChangePayload oddsChangePayload, long j, int i, long j2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = oddsChangePayload.eventId;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            i = oddsChangePayload.eventType;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            j2 = oddsChangePayload.messageId;
        }
        long j4 = j2;
        List<Market> list2 = list;
        if ((i2 & 8) != 0) {
            list2 = oddsChangePayload.odds;
        }
        return oddsChangePayload.copy(j3, i3, j4, list2);
    }

    public final long component1() {
        return this.eventId;
    }

    public final int component2() {
        return this.eventType;
    }

    public final long component3() {
        return this.messageId;
    }

    public final List<Market> component4() {
        return this.odds;
    }

    public final OddsChangePayload copy(long j, int i, long j2, List<Market> odds) {
        Intrinsics.checkNotNullParameter(odds, "odds");
        return new OddsChangePayload(j, i, j2, odds);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OddsChangePayload) {
            OddsChangePayload oddsChangePayload = (OddsChangePayload) obj;
            return this.eventId == oddsChangePayload.eventId && this.eventType == oddsChangePayload.eventType && this.messageId == oddsChangePayload.messageId && Intrinsics.areEqual(this.odds, oddsChangePayload.odds);
        }
        return false;
    }

    public int hashCode() {
        return (((((EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + this.eventType) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.messageId)) * 31) + this.odds.hashCode();
    }

    public String toString() {
        long j = this.eventId;
        int i = this.eventType;
        long j2 = this.messageId;
        List<Market> list = this.odds;
        return "OddsChangePayload(eventId=" + j + ", eventType=" + i + ", messageId=" + j2 + ", odds=" + list + ")";
    }

    public OddsChangePayload(long j, int i, long j2, List<Market> odds) {
        Intrinsics.checkNotNullParameter(odds, "odds");
        this.eventId = j;
        this.eventType = i;
        this.messageId = j2;
        this.odds = odds;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final int getEventType() {
        return this.eventType;
    }

    public final long getMessageId() {
        return this.messageId;
    }

    public final List<Market> getOdds() {
        return this.odds;
    }
}
