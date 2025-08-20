package com.softlabs.socket.domain.model.payload;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.response.AttributesPayload;
import com.softlabs.network.model.response.events.StatisticData;
import com.softlabs.network.model.response.sport_status.SportStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportStatusChangedPayload.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/SportStatusChangedPayload;", "", GlobalKt.ARG_EVENT_ID, "", "attributes", "Lcom/softlabs/network/model/response/AttributesPayload;", "statistics", "Lcom/softlabs/network/model/response/events/StatisticData;", "status", "Lcom/softlabs/network/model/response/sport_status/SportStatus;", "(JLcom/softlabs/network/model/response/AttributesPayload;Lcom/softlabs/network/model/response/events/StatisticData;Lcom/softlabs/network/model/response/sport_status/SportStatus;)V", "getAttributes", "()Lcom/softlabs/network/model/response/AttributesPayload;", "getEventId", "()J", "getStatistics", "()Lcom/softlabs/network/model/response/events/StatisticData;", "getStatus", "()Lcom/softlabs/network/model/response/sport_status/SportStatus;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportStatusChangedPayload {
    @SerializedName("attributes")
    private final AttributesPayload attributes;
    @SerializedName(GlobalKt.ARG_EVENT_ID)
    private final long eventId;
    private final StatisticData statistics;
    @SerializedName("status")
    private final SportStatus status;

    public static /* synthetic */ SportStatusChangedPayload copy$default(SportStatusChangedPayload sportStatusChangedPayload, long j, AttributesPayload attributesPayload, StatisticData statisticData, SportStatus sportStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            j = sportStatusChangedPayload.eventId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            attributesPayload = sportStatusChangedPayload.attributes;
        }
        AttributesPayload attributesPayload2 = attributesPayload;
        if ((i & 4) != 0) {
            statisticData = sportStatusChangedPayload.statistics;
        }
        StatisticData statisticData2 = statisticData;
        if ((i & 8) != 0) {
            sportStatus = sportStatusChangedPayload.status;
        }
        return sportStatusChangedPayload.copy(j2, attributesPayload2, statisticData2, sportStatus);
    }

    public final long component1() {
        return this.eventId;
    }

    public final AttributesPayload component2() {
        return this.attributes;
    }

    public final StatisticData component3() {
        return this.statistics;
    }

    public final SportStatus component4() {
        return this.status;
    }

    public final SportStatusChangedPayload copy(long j, AttributesPayload attributes, StatisticData statistics, SportStatus status) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(statistics, "statistics");
        Intrinsics.checkNotNullParameter(status, "status");
        return new SportStatusChangedPayload(j, attributes, statistics, status);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SportStatusChangedPayload) {
            SportStatusChangedPayload sportStatusChangedPayload = (SportStatusChangedPayload) obj;
            return this.eventId == sportStatusChangedPayload.eventId && Intrinsics.areEqual(this.attributes, sportStatusChangedPayload.attributes) && Intrinsics.areEqual(this.statistics, sportStatusChangedPayload.statistics) && Intrinsics.areEqual(this.status, sportStatusChangedPayload.status);
        }
        return false;
    }

    public int hashCode() {
        return (((((EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + this.attributes.hashCode()) * 31) + this.statistics.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        long j = this.eventId;
        AttributesPayload attributesPayload = this.attributes;
        StatisticData statisticData = this.statistics;
        SportStatus sportStatus = this.status;
        return "SportStatusChangedPayload(eventId=" + j + ", attributes=" + attributesPayload + ", statistics=" + statisticData + ", status=" + sportStatus + ")";
    }

    public SportStatusChangedPayload(long j, AttributesPayload attributes, StatisticData statistics, SportStatus status) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(statistics, "statistics");
        Intrinsics.checkNotNullParameter(status, "status");
        this.eventId = j;
        this.attributes = attributes;
        this.statistics = statistics;
        this.status = status;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final AttributesPayload getAttributes() {
        return this.attributes;
    }

    public final StatisticData getStatistics() {
        return this.statistics;
    }

    public final SportStatus getStatus() {
        return this.status;
    }
}
