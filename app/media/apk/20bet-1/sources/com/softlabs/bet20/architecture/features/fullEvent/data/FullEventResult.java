package com.softlabs.bet20.architecture.features.fullEvent.data;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.response.events.Clock;
import com.softlabs.network.model.response.events.Period;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventDataDataModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u000bHÆ\u0003JC\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\""}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventResult;", "", "matchStatusId", "", "team1Score", "", "team2Score", "periods", "", "Lcom/softlabs/network/model/response/events/Period;", "clock", "Lcom/softlabs/network/model/response/events/Clock;", "(JIILjava/util/List;Lcom/softlabs/network/model/response/events/Clock;)V", "getClock", "()Lcom/softlabs/network/model/response/events/Clock;", "getMatchStatusId", "()J", "getPeriods", "()Ljava/util/List;", "getTeam1Score", "()I", "getTeam2Score", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullEventResult {
    public static final int $stable = 8;
    private final Clock clock;
    private final long matchStatusId;
    private final List<Period> periods;
    private final int team1Score;
    private final int team2Score;

    public FullEventResult() {
        this(0L, 0, 0, null, null, 31, null);
    }

    public static /* synthetic */ FullEventResult copy$default(FullEventResult fullEventResult, long j, int i, int i2, List list, Clock clock, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = fullEventResult.matchStatusId;
        }
        long j2 = j;
        if ((i3 & 2) != 0) {
            i = fullEventResult.team1Score;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = fullEventResult.team2Score;
        }
        int i5 = i2;
        List<Period> list2 = list;
        if ((i3 & 8) != 0) {
            list2 = fullEventResult.periods;
        }
        List list3 = list2;
        if ((i3 & 16) != 0) {
            clock = fullEventResult.clock;
        }
        return fullEventResult.copy(j2, i4, i5, list3, clock);
    }

    public final long component1() {
        return this.matchStatusId;
    }

    public final int component2() {
        return this.team1Score;
    }

    public final int component3() {
        return this.team2Score;
    }

    public final List<Period> component4() {
        return this.periods;
    }

    public final Clock component5() {
        return this.clock;
    }

    public final FullEventResult copy(long j, int i, int i2, List<Period> periods, Clock clock) {
        Intrinsics.checkNotNullParameter(periods, "periods");
        return new FullEventResult(j, i, i2, periods, clock);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FullEventResult) {
            FullEventResult fullEventResult = (FullEventResult) obj;
            return this.matchStatusId == fullEventResult.matchStatusId && this.team1Score == fullEventResult.team1Score && this.team2Score == fullEventResult.team2Score && Intrinsics.areEqual(this.periods, fullEventResult.periods) && Intrinsics.areEqual(this.clock, fullEventResult.clock);
        }
        return false;
    }

    public int hashCode() {
        int m = ((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.matchStatusId) * 31) + this.team1Score) * 31) + this.team2Score) * 31) + this.periods.hashCode()) * 31;
        Clock clock = this.clock;
        return m + (clock == null ? 0 : clock.hashCode());
    }

    public String toString() {
        long j = this.matchStatusId;
        int i = this.team1Score;
        int i2 = this.team2Score;
        List<Period> list = this.periods;
        Clock clock = this.clock;
        return "FullEventResult(matchStatusId=" + j + ", team1Score=" + i + ", team2Score=" + i2 + ", periods=" + list + ", clock=" + clock + ")";
    }

    public FullEventResult(long j, int i, int i2, List<Period> periods, Clock clock) {
        Intrinsics.checkNotNullParameter(periods, "periods");
        this.matchStatusId = j;
        this.team1Score = i;
        this.team2Score = i2;
        this.periods = periods;
        this.clock = clock;
    }

    public final long getMatchStatusId() {
        return this.matchStatusId;
    }

    public final int getTeam1Score() {
        return this.team1Score;
    }

    public final int getTeam2Score() {
        return this.team2Score;
    }

    public /* synthetic */ FullEventResult(long j, int i, int i2, List list, Clock clock, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? CollectionsKt.emptyList() : list, (i3 & 16) != 0 ? null : clock);
    }

    public final List<Period> getPeriods() {
        return this.periods;
    }

    public final Clock getClock() {
        return this.clock;
    }
}
