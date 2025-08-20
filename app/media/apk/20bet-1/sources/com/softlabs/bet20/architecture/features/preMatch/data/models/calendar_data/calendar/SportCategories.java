package com.softlabs.bet20.architecture.features.preMatch.data.models.calendar_data.calendar;

import kotlin.Metadata;
/* compiled from: SportCategories.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/SportCategories;", "", "countEventsLine", "", "countEventsLive", "id", "(III)V", "getCountEventsLine", "()I", "getCountEventsLive", "getId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportCategories {
    public static final int $stable = 0;
    private final int countEventsLine;
    private final int countEventsLive;
    private final int id;

    public static /* synthetic */ SportCategories copy$default(SportCategories sportCategories, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = sportCategories.countEventsLine;
        }
        if ((i4 & 2) != 0) {
            i2 = sportCategories.countEventsLive;
        }
        if ((i4 & 4) != 0) {
            i3 = sportCategories.id;
        }
        return sportCategories.copy(i, i2, i3);
    }

    public final int component1() {
        return this.countEventsLine;
    }

    public final int component2() {
        return this.countEventsLive;
    }

    public final int component3() {
        return this.id;
    }

    public final SportCategories copy(int i, int i2, int i3) {
        return new SportCategories(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SportCategories) {
            SportCategories sportCategories = (SportCategories) obj;
            return this.countEventsLine == sportCategories.countEventsLine && this.countEventsLive == sportCategories.countEventsLive && this.id == sportCategories.id;
        }
        return false;
    }

    public int hashCode() {
        return (((this.countEventsLine * 31) + this.countEventsLive) * 31) + this.id;
    }

    public String toString() {
        int i = this.countEventsLine;
        int i2 = this.countEventsLive;
        int i3 = this.id;
        return "SportCategories(countEventsLine=" + i + ", countEventsLive=" + i2 + ", id=" + i3 + ")";
    }

    public SportCategories(int i, int i2, int i3) {
        this.countEventsLine = i;
        this.countEventsLive = i2;
        this.id = i3;
    }

    public final int getCountEventsLine() {
        return this.countEventsLine;
    }

    public final int getCountEventsLive() {
        return this.countEventsLive;
    }

    public final int getId() {
        return this.id;
    }
}
