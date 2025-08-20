package com.softlabs.socket.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: ApiStatus.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u0013\u001a\u00020\u0010J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/softlabs/socket/domain/model/SportApiStatus;", "", "feedIsUp", "", "liveBetsEnabled", "liveOddsEnabled", "(III)V", "getFeedIsUp", "()I", "getLiveBetsEnabled", "getLiveOddsEnabled", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "isEnabled", "toString", "", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportApiStatus {
    private final int feedIsUp;
    private final int liveBetsEnabled;
    private final int liveOddsEnabled;

    public SportApiStatus() {
        this(0, 0, 0, 7, null);
    }

    public static /* synthetic */ SportApiStatus copy$default(SportApiStatus sportApiStatus, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = sportApiStatus.feedIsUp;
        }
        if ((i4 & 2) != 0) {
            i2 = sportApiStatus.liveBetsEnabled;
        }
        if ((i4 & 4) != 0) {
            i3 = sportApiStatus.liveOddsEnabled;
        }
        return sportApiStatus.copy(i, i2, i3);
    }

    public final int component1() {
        return this.feedIsUp;
    }

    public final int component2() {
        return this.liveBetsEnabled;
    }

    public final int component3() {
        return this.liveOddsEnabled;
    }

    public final SportApiStatus copy(int i, int i2, int i3) {
        return new SportApiStatus(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SportApiStatus) {
            SportApiStatus sportApiStatus = (SportApiStatus) obj;
            return this.feedIsUp == sportApiStatus.feedIsUp && this.liveBetsEnabled == sportApiStatus.liveBetsEnabled && this.liveOddsEnabled == sportApiStatus.liveOddsEnabled;
        }
        return false;
    }

    public int hashCode() {
        return (((this.feedIsUp * 31) + this.liveBetsEnabled) * 31) + this.liveOddsEnabled;
    }

    public String toString() {
        int i = this.feedIsUp;
        int i2 = this.liveBetsEnabled;
        int i3 = this.liveOddsEnabled;
        return "SportApiStatus(feedIsUp=" + i + ", liveBetsEnabled=" + i2 + ", liveOddsEnabled=" + i3 + ")";
    }

    public SportApiStatus(int i, int i2, int i3) {
        this.feedIsUp = i;
        this.liveBetsEnabled = i2;
        this.liveOddsEnabled = i3;
    }

    public /* synthetic */ SportApiStatus(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }

    public final int getFeedIsUp() {
        return this.feedIsUp;
    }

    public final int getLiveBetsEnabled() {
        return this.liveBetsEnabled;
    }

    public final int getLiveOddsEnabled() {
        return this.liveOddsEnabled;
    }

    public final boolean isEnabled() {
        return this.liveBetsEnabled == 1 && this.liveOddsEnabled == 1 && this.feedIsUp == 1;
    }
}
