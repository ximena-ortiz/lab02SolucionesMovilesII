package com.softlabs.bet20.architecture.features.fullEvent.data;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.response.events.EventStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventDataDataModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003Jt\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u000fHÖ\u0001J\u0006\u00100\u001a\u00020-J\t\u00101\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017¨\u00062"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventEvent;", "", "id", "", "vendorEventId", "", GlobalKt.ARG_SPORT_ID, "leagueId", "status", "Lcom/softlabs/network/model/response/events/EventStatus;", "competitor1Id", "competitor2Id", "time", "liveMatchTracker", "statisticExist", "", "(JLjava/lang/String;JJLcom/softlabs/network/model/response/events/EventStatus;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getCompetitor1Id", "()J", "getCompetitor2Id", "getId", "getLeagueId", "getLiveMatchTracker", "()Ljava/lang/String;", "getSportId", "getStatisticExist", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatus", "()Lcom/softlabs/network/model/response/events/EventStatus;", "getTime", "getVendorEventId", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JLjava/lang/String;JJLcom/softlabs/network/model/response/events/EventStatus;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventEvent;", "equals", "", "other", "hashCode", "isActive", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullEventEvent {
    public static final int $stable = 0;
    private final long competitor1Id;
    private final long competitor2Id;
    private final long id;
    @SerializedName(alternate = {"league_id"}, value = "leagueId")
    private final long leagueId;
    private final String liveMatchTracker;
    @SerializedName(alternate = {"sport_id"}, value = GlobalKt.ARG_SPORT_ID)
    private final long sportId;
    @SerializedName("statistic_exists")
    private final Integer statisticExist;
    private final EventStatus status;
    private final String time;
    private final String vendorEventId;

    public final long component1() {
        return this.id;
    }

    public final Integer component10() {
        return this.statisticExist;
    }

    public final String component2() {
        return this.vendorEventId;
    }

    public final long component3() {
        return this.sportId;
    }

    public final long component4() {
        return this.leagueId;
    }

    public final EventStatus component5() {
        return this.status;
    }

    public final long component6() {
        return this.competitor1Id;
    }

    public final long component7() {
        return this.competitor2Id;
    }

    public final String component8() {
        return this.time;
    }

    public final String component9() {
        return this.liveMatchTracker;
    }

    public final FullEventEvent copy(long j, String vendorEventId, long j2, long j3, EventStatus status, long j4, long j5, String time, String liveMatchTracker, Integer num) {
        Intrinsics.checkNotNullParameter(vendorEventId, "vendorEventId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(liveMatchTracker, "liveMatchTracker");
        return new FullEventEvent(j, vendorEventId, j2, j3, status, j4, j5, time, liveMatchTracker, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FullEventEvent) {
            FullEventEvent fullEventEvent = (FullEventEvent) obj;
            return this.id == fullEventEvent.id && Intrinsics.areEqual(this.vendorEventId, fullEventEvent.vendorEventId) && this.sportId == fullEventEvent.sportId && this.leagueId == fullEventEvent.leagueId && this.status == fullEventEvent.status && this.competitor1Id == fullEventEvent.competitor1Id && this.competitor2Id == fullEventEvent.competitor2Id && Intrinsics.areEqual(this.time, fullEventEvent.time) && Intrinsics.areEqual(this.liveMatchTracker, fullEventEvent.liveMatchTracker) && Intrinsics.areEqual(this.statisticExist, fullEventEvent.statisticExist);
        }
        return false;
    }

    public int hashCode() {
        int m = ((((((((((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.vendorEventId.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.leagueId)) * 31) + this.status.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.competitor1Id)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.competitor2Id)) * 31) + this.time.hashCode()) * 31) + this.liveMatchTracker.hashCode()) * 31;
        Integer num = this.statisticExist;
        return m + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        long j = this.id;
        String str = this.vendorEventId;
        long j2 = this.sportId;
        long j3 = this.leagueId;
        EventStatus eventStatus = this.status;
        long j4 = this.competitor1Id;
        long j5 = this.competitor2Id;
        String str2 = this.time;
        String str3 = this.liveMatchTracker;
        Integer num = this.statisticExist;
        return "FullEventEvent(id=" + j + ", vendorEventId=" + str + ", sportId=" + j2 + ", leagueId=" + j3 + ", status=" + eventStatus + ", competitor1Id=" + j4 + ", competitor2Id=" + j5 + ", time=" + str2 + ", liveMatchTracker=" + str3 + ", statisticExist=" + num + ")";
    }

    public FullEventEvent(long j, String vendorEventId, long j2, long j3, EventStatus status, long j4, long j5, String time, String liveMatchTracker, Integer num) {
        Intrinsics.checkNotNullParameter(vendorEventId, "vendorEventId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(liveMatchTracker, "liveMatchTracker");
        this.id = j;
        this.vendorEventId = vendorEventId;
        this.sportId = j2;
        this.leagueId = j3;
        this.status = status;
        this.competitor1Id = j4;
        this.competitor2Id = j5;
        this.time = time;
        this.liveMatchTracker = liveMatchTracker;
        this.statisticExist = num;
    }

    public /* synthetic */ FullEventEvent(long j, String str, long j2, long j3, EventStatus eventStatus, long j4, long j5, String str2, String str3, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, j2, j3, eventStatus, j4, j5, (i & 128) != 0 ? "" : str2, str3, num);
    }

    public final long getId() {
        return this.id;
    }

    public final String getVendorEventId() {
        return this.vendorEventId;
    }

    public final long getSportId() {
        return this.sportId;
    }

    public final long getLeagueId() {
        return this.leagueId;
    }

    public final EventStatus getStatus() {
        return this.status;
    }

    public final long getCompetitor1Id() {
        return this.competitor1Id;
    }

    public final long getCompetitor2Id() {
        return this.competitor2Id;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getLiveMatchTracker() {
        return this.liveMatchTracker;
    }

    public final Integer getStatisticExist() {
        return this.statisticExist;
    }

    public final boolean isActive() {
        return this.status == EventStatus.LINE || this.status == EventStatus.ONLINE || this.status == EventStatus.STOPPED;
    }
}
