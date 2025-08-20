package com.softlabs.bet20.architecture.features.preMatch.data.models.calendar_data.calendar;

import com.softlabs.bet20.architecture.features.preMatch.domain.PreMatchUseCaseKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CalendarData.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/CalendarData;", "", "all", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/CalendarCategory;", PreMatchUseCaseKt.NAME_ID_TODAY, "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/TodayData;", "byDate", "", "", "(Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/CalendarCategory;Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/TodayData;Ljava/util/Map;)V", "getAll", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/CalendarCategory;", "getByDate", "()Ljava/util/Map;", "getToday", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/TodayData;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CalendarData {
    public static final int $stable = 8;
    private final CalendarCategory all;
    private final Map<String, CalendarCategory> byDate;
    private final TodayData today;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CalendarData copy$default(CalendarData calendarData, CalendarCategory calendarCategory, TodayData todayData, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            calendarCategory = calendarData.all;
        }
        if ((i & 2) != 0) {
            todayData = calendarData.today;
        }
        if ((i & 4) != 0) {
            map = calendarData.byDate;
        }
        return calendarData.copy(calendarCategory, todayData, map);
    }

    public final CalendarCategory component1() {
        return this.all;
    }

    public final TodayData component2() {
        return this.today;
    }

    public final Map<String, CalendarCategory> component3() {
        return this.byDate;
    }

    public final CalendarData copy(CalendarCategory all, TodayData today, Map<String, CalendarCategory> byDate) {
        Intrinsics.checkNotNullParameter(all, "all");
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(byDate, "byDate");
        return new CalendarData(all, today, byDate);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CalendarData) {
            CalendarData calendarData = (CalendarData) obj;
            return Intrinsics.areEqual(this.all, calendarData.all) && Intrinsics.areEqual(this.today, calendarData.today) && Intrinsics.areEqual(this.byDate, calendarData.byDate);
        }
        return false;
    }

    public int hashCode() {
        return (((this.all.hashCode() * 31) + this.today.hashCode()) * 31) + this.byDate.hashCode();
    }

    public String toString() {
        CalendarCategory calendarCategory = this.all;
        TodayData todayData = this.today;
        Map<String, CalendarCategory> map = this.byDate;
        return "CalendarData(all=" + calendarCategory + ", today=" + todayData + ", byDate=" + map + ")";
    }

    public CalendarData(CalendarCategory all, TodayData today, Map<String, CalendarCategory> byDate) {
        Intrinsics.checkNotNullParameter(all, "all");
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(byDate, "byDate");
        this.all = all;
        this.today = today;
        this.byDate = byDate;
    }

    public final CalendarCategory getAll() {
        return this.all;
    }

    public final TodayData getToday() {
        return this.today;
    }

    public final Map<String, CalendarCategory> getByDate() {
        return this.byDate;
    }
}
