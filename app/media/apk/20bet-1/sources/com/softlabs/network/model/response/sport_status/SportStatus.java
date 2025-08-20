package com.softlabs.network.model.response.sport_status;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.response.events.Clock;
import com.softlabs.network.model.response.events.Period;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportStatus.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JM\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\bHÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006%"}, d2 = {"Lcom/softlabs/network/model/response/sport_status/SportStatus;", "", GlobalKt.ARG_EVENT_ID, "", "matchStatusId", "clock", "Lcom/softlabs/network/model/response/events/Clock;", "team1Score", "", "team2Score", "periods", "", "Lcom/softlabs/network/model/response/events/Period;", "(JJLcom/softlabs/network/model/response/events/Clock;IILjava/util/List;)V", "getClock", "()Lcom/softlabs/network/model/response/events/Clock;", "getEventId", "()J", "getMatchStatusId", "getPeriods", "()Ljava/util/List;", "getTeam1Score", "()I", "getTeam2Score", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportStatus {
    @SerializedName("clock")
    private final Clock clock;
    @SerializedName(GlobalKt.ARG_EVENT_ID)
    private final long eventId;
    @SerializedName("matchStatusId")
    private final long matchStatusId;
    @SerializedName("periods")
    private final List<Period> periods;
    @SerializedName("team1Score")
    private final int team1Score;
    @SerializedName("team2Score")
    private final int team2Score;

    public final long component1() {
        return this.eventId;
    }

    public final long component2() {
        return this.matchStatusId;
    }

    public final Clock component3() {
        return this.clock;
    }

    public final int component4() {
        return this.team1Score;
    }

    public final int component5() {
        return this.team2Score;
    }

    public final List<Period> component6() {
        return this.periods;
    }

    public final SportStatus copy(long j, long j2, Clock clock, int i, int i2, List<Period> periods) {
        Intrinsics.checkNotNullParameter(periods, "periods");
        return new SportStatus(j, j2, clock, i, i2, periods);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SportStatus) {
            SportStatus sportStatus = (SportStatus) obj;
            return this.eventId == sportStatus.eventId && this.matchStatusId == sportStatus.matchStatusId && Intrinsics.areEqual(this.clock, sportStatus.clock) && this.team1Score == sportStatus.team1Score && this.team2Score == sportStatus.team2Score && Intrinsics.areEqual(this.periods, sportStatus.periods);
        }
        return false;
    }

    public int hashCode() {
        int m = ((EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.matchStatusId)) * 31;
        Clock clock = this.clock;
        return ((((((m + (clock == null ? 0 : clock.hashCode())) * 31) + this.team1Score) * 31) + this.team2Score) * 31) + this.periods.hashCode();
    }

    public String toString() {
        long j = this.eventId;
        long j2 = this.matchStatusId;
        Clock clock = this.clock;
        int i = this.team1Score;
        int i2 = this.team2Score;
        List<Period> list = this.periods;
        return "SportStatus(eventId=" + j + ", matchStatusId=" + j2 + ", clock=" + clock + ", team1Score=" + i + ", team2Score=" + i2 + ", periods=" + list + ")";
    }

    public SportStatus(long j, long j2, Clock clock, int i, int i2, List<Period> periods) {
        Intrinsics.checkNotNullParameter(periods, "periods");
        this.eventId = j;
        this.matchStatusId = j2;
        this.clock = clock;
        this.team1Score = i;
        this.team2Score = i2;
        this.periods = periods;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final long getMatchStatusId() {
        return this.matchStatusId;
    }

    public final Clock getClock() {
        return this.clock;
    }

    public final int getTeam1Score() {
        return this.team1Score;
    }

    public final int getTeam2Score() {
        return this.team2Score;
    }

    public final List<Period> getPeriods() {
        return this.periods;
    }
}
