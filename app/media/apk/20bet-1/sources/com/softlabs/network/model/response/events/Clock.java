package com.softlabs.network.model.response.events;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Clock.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/softlabs/network/model/response/events/Clock;", "", "matchTime", "", "stoppageTime", "stoppageTimeAnnounced", "remainingTime", "remainingTimeInPeriod", "stopped", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMatchTime", "()Ljava/lang/String;", "getRemainingTime", "getRemainingTimeInPeriod", "getStoppageTime", "getStoppageTimeAnnounced", "getStopped", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Clock {
    private final String matchTime;
    private final String remainingTime;
    private final String remainingTimeInPeriod;
    private final String stoppageTime;
    private final String stoppageTimeAnnounced;
    private final String stopped;

    public Clock() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ Clock copy$default(Clock clock, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = clock.matchTime;
        }
        if ((i & 2) != 0) {
            str2 = clock.stoppageTime;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = clock.stoppageTimeAnnounced;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = clock.remainingTime;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = clock.remainingTimeInPeriod;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = clock.stopped;
        }
        return clock.copy(str, str7, str8, str9, str10, str6);
    }

    public final String component1() {
        return this.matchTime;
    }

    public final String component2() {
        return this.stoppageTime;
    }

    public final String component3() {
        return this.stoppageTimeAnnounced;
    }

    public final String component4() {
        return this.remainingTime;
    }

    public final String component5() {
        return this.remainingTimeInPeriod;
    }

    public final String component6() {
        return this.stopped;
    }

    public final Clock copy(String matchTime, String stoppageTime, String stoppageTimeAnnounced, String remainingTime, String remainingTimeInPeriod, String stopped) {
        Intrinsics.checkNotNullParameter(matchTime, "matchTime");
        Intrinsics.checkNotNullParameter(stoppageTime, "stoppageTime");
        Intrinsics.checkNotNullParameter(stoppageTimeAnnounced, "stoppageTimeAnnounced");
        Intrinsics.checkNotNullParameter(remainingTime, "remainingTime");
        Intrinsics.checkNotNullParameter(remainingTimeInPeriod, "remainingTimeInPeriod");
        Intrinsics.checkNotNullParameter(stopped, "stopped");
        return new Clock(matchTime, stoppageTime, stoppageTimeAnnounced, remainingTime, remainingTimeInPeriod, stopped);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Clock) {
            Clock clock = (Clock) obj;
            return Intrinsics.areEqual(this.matchTime, clock.matchTime) && Intrinsics.areEqual(this.stoppageTime, clock.stoppageTime) && Intrinsics.areEqual(this.stoppageTimeAnnounced, clock.stoppageTimeAnnounced) && Intrinsics.areEqual(this.remainingTime, clock.remainingTime) && Intrinsics.areEqual(this.remainingTimeInPeriod, clock.remainingTimeInPeriod) && Intrinsics.areEqual(this.stopped, clock.stopped);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.matchTime.hashCode() * 31) + this.stoppageTime.hashCode()) * 31) + this.stoppageTimeAnnounced.hashCode()) * 31) + this.remainingTime.hashCode()) * 31) + this.remainingTimeInPeriod.hashCode()) * 31) + this.stopped.hashCode();
    }

    public String toString() {
        String str = this.matchTime;
        String str2 = this.stoppageTime;
        String str3 = this.stoppageTimeAnnounced;
        String str4 = this.remainingTime;
        String str5 = this.remainingTimeInPeriod;
        String str6 = this.stopped;
        return "Clock(matchTime=" + str + ", stoppageTime=" + str2 + ", stoppageTimeAnnounced=" + str3 + ", remainingTime=" + str4 + ", remainingTimeInPeriod=" + str5 + ", stopped=" + str6 + ")";
    }

    public Clock(String matchTime, String stoppageTime, String stoppageTimeAnnounced, String remainingTime, String remainingTimeInPeriod, String stopped) {
        Intrinsics.checkNotNullParameter(matchTime, "matchTime");
        Intrinsics.checkNotNullParameter(stoppageTime, "stoppageTime");
        Intrinsics.checkNotNullParameter(stoppageTimeAnnounced, "stoppageTimeAnnounced");
        Intrinsics.checkNotNullParameter(remainingTime, "remainingTime");
        Intrinsics.checkNotNullParameter(remainingTimeInPeriod, "remainingTimeInPeriod");
        Intrinsics.checkNotNullParameter(stopped, "stopped");
        this.matchTime = matchTime;
        this.stoppageTime = stoppageTime;
        this.stoppageTimeAnnounced = stoppageTimeAnnounced;
        this.remainingTime = remainingTime;
        this.remainingTimeInPeriod = remainingTimeInPeriod;
        this.stopped = stopped;
    }

    public /* synthetic */ Clock(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6);
    }

    public final String getMatchTime() {
        return this.matchTime;
    }

    public final String getStoppageTime() {
        return this.stoppageTime;
    }

    public final String getStoppageTimeAnnounced() {
        return this.stoppageTimeAnnounced;
    }

    public final String getRemainingTime() {
        return this.remainingTime;
    }

    public final String getRemainingTimeInPeriod() {
        return this.remainingTimeInPeriod;
    }

    public final String getStopped() {
        return this.stopped;
    }
}
