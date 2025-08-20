package com.softlabs.bet20.architecture.features.preMatch.data.models.calendar_data.calendar;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TodayData.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/TodayData;", "", "all", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/CalendarCategory;", "periods", "", "", "(Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/CalendarCategory;Ljava/util/Map;)V", "getAll", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/CalendarCategory;", "getPeriods", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TodayData {
    public static final int $stable = 8;
    private final CalendarCategory all;
    private final Map<String, CalendarCategory> periods;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TodayData copy$default(TodayData todayData, CalendarCategory calendarCategory, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            calendarCategory = todayData.all;
        }
        if ((i & 2) != 0) {
            map = todayData.periods;
        }
        return todayData.copy(calendarCategory, map);
    }

    public final CalendarCategory component1() {
        return this.all;
    }

    public final Map<String, CalendarCategory> component2() {
        return this.periods;
    }

    public final TodayData copy(CalendarCategory all, Map<String, CalendarCategory> periods) {
        Intrinsics.checkNotNullParameter(all, "all");
        Intrinsics.checkNotNullParameter(periods, "periods");
        return new TodayData(all, periods);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TodayData) {
            TodayData todayData = (TodayData) obj;
            return Intrinsics.areEqual(this.all, todayData.all) && Intrinsics.areEqual(this.periods, todayData.periods);
        }
        return false;
    }

    public int hashCode() {
        return (this.all.hashCode() * 31) + this.periods.hashCode();
    }

    public String toString() {
        CalendarCategory calendarCategory = this.all;
        Map<String, CalendarCategory> map = this.periods;
        return "TodayData(all=" + calendarCategory + ", periods=" + map + ")";
    }

    public TodayData(CalendarCategory all, Map<String, CalendarCategory> periods) {
        Intrinsics.checkNotNullParameter(all, "all");
        Intrinsics.checkNotNullParameter(periods, "periods");
        this.all = all;
        this.periods = periods;
    }

    public final CalendarCategory getAll() {
        return this.all;
    }

    public final Map<String, CalendarCategory> getPeriods() {
        return this.periods;
    }
}
