package com.softlabs.bet20.architecture.features.preMatch.data.models.calendar_data.calendar;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: League.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J.\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/League;", "", "id", "", "countEventsLine", "countEventsLive", "(Ljava/lang/Integer;II)V", "getCountEventsLine", "()I", "getCountEventsLive", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;II)Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/League;", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class League {
    public static final int $stable = 0;
    private final int countEventsLine;
    private final int countEventsLive;
    private final Integer id;

    public static /* synthetic */ League copy$default(League league, Integer num, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = league.id;
        }
        if ((i3 & 2) != 0) {
            i = league.countEventsLine;
        }
        if ((i3 & 4) != 0) {
            i2 = league.countEventsLive;
        }
        return league.copy(num, i, i2);
    }

    public final Integer component1() {
        return this.id;
    }

    public final int component2() {
        return this.countEventsLine;
    }

    public final int component3() {
        return this.countEventsLive;
    }

    public final League copy(Integer num, int i, int i2) {
        return new League(num, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof League) {
            League league = (League) obj;
            return Intrinsics.areEqual(this.id, league.id) && this.countEventsLine == league.countEventsLine && this.countEventsLive == league.countEventsLive;
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.id;
        return ((((num == null ? 0 : num.hashCode()) * 31) + this.countEventsLine) * 31) + this.countEventsLive;
    }

    public String toString() {
        Integer num = this.id;
        int i = this.countEventsLine;
        int i2 = this.countEventsLive;
        return "League(id=" + num + ", countEventsLine=" + i + ", countEventsLive=" + i2 + ")";
    }

    public League(Integer num, int i, int i2) {
        this.id = num;
        this.countEventsLine = i;
        this.countEventsLive = i2;
    }

    public final Integer getId() {
        return this.id;
    }

    public final int getCountEventsLine() {
        return this.countEventsLine;
    }

    public final int getCountEventsLive() {
        return this.countEventsLive;
    }
}
