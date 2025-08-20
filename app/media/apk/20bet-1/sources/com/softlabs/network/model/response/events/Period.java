package com.softlabs.network.model.response.events;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Period.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/softlabs/network/model/response/events/Period;", "", "team1Score", "", "team2Score", "number", "matchStatusCode", "", "type", "", "(IIIJLjava/lang/String;)V", "getMatchStatusCode", "()J", "getNumber", "()I", "getTeam1Score", "getTeam2Score", "getType", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Period {
    private final long matchStatusCode;
    private final int number;
    private final int team1Score;
    private final int team2Score;
    private final String type;

    public Period() {
        this(0, 0, 0, 0L, null, 31, null);
    }

    public static /* synthetic */ Period copy$default(Period period, int i, int i2, int i3, long j, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = period.team1Score;
        }
        if ((i4 & 2) != 0) {
            i2 = period.team2Score;
        }
        int i5 = i2;
        if ((i4 & 4) != 0) {
            i3 = period.number;
        }
        int i6 = i3;
        if ((i4 & 8) != 0) {
            j = period.matchStatusCode;
        }
        long j2 = j;
        if ((i4 & 16) != 0) {
            str = period.type;
        }
        return period.copy(i, i5, i6, j2, str);
    }

    public final int component1() {
        return this.team1Score;
    }

    public final int component2() {
        return this.team2Score;
    }

    public final int component3() {
        return this.number;
    }

    public final long component4() {
        return this.matchStatusCode;
    }

    public final String component5() {
        return this.type;
    }

    public final Period copy(int i, int i2, int i3, long j, String str) {
        return new Period(i, i2, i3, j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Period) {
            Period period = (Period) obj;
            return this.team1Score == period.team1Score && this.team2Score == period.team2Score && this.number == period.number && this.matchStatusCode == period.matchStatusCode && Intrinsics.areEqual(this.type, period.type);
        }
        return false;
    }

    public int hashCode() {
        int m = ((((((this.team1Score * 31) + this.team2Score) * 31) + this.number) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.matchStatusCode)) * 31;
        String str = this.type;
        return m + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        int i = this.team1Score;
        int i2 = this.team2Score;
        int i3 = this.number;
        long j = this.matchStatusCode;
        String str = this.type;
        return "Period(team1Score=" + i + ", team2Score=" + i2 + ", number=" + i3 + ", matchStatusCode=" + j + ", type=" + str + ")";
    }

    public Period(int i, int i2, int i3, long j, String str) {
        this.team1Score = i;
        this.team2Score = i2;
        this.number = i3;
        this.matchStatusCode = j;
        this.type = str;
    }

    public /* synthetic */ Period(int i, int i2, int i3, long j, String str, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) == 0 ? i3 : 0, (i4 & 8) != 0 ? 0L : j, (i4 & 16) != 0 ? "" : str);
    }

    public final int getTeam1Score() {
        return this.team1Score;
    }

    public final int getTeam2Score() {
        return this.team2Score;
    }

    public final int getNumber() {
        return this.number;
    }

    public final long getMatchStatusCode() {
        return this.matchStatusCode;
    }

    public final String getType() {
        return this.type;
    }
}
