package com.softlabs.bet20.architecture.features.preMatch.data.models.calendar_data.calendar;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CalendarCategory.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/CalendarCategory;", "", "leagues", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/League;", "sportCategories", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/SportCategories;", "(Ljava/util/List;Ljava/util/List;)V", "getLeagues", "()Ljava/util/List;", "getSportCategories", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CalendarCategory {
    public static final int $stable = 8;
    private final List<League> leagues;
    private final List<SportCategories> sportCategories;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CalendarCategory copy$default(CalendarCategory calendarCategory, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = calendarCategory.leagues;
        }
        if ((i & 2) != 0) {
            list2 = calendarCategory.sportCategories;
        }
        return calendarCategory.copy(list, list2);
    }

    public final List<League> component1() {
        return this.leagues;
    }

    public final List<SportCategories> component2() {
        return this.sportCategories;
    }

    public final CalendarCategory copy(List<League> leagues, List<SportCategories> sportCategories) {
        Intrinsics.checkNotNullParameter(leagues, "leagues");
        Intrinsics.checkNotNullParameter(sportCategories, "sportCategories");
        return new CalendarCategory(leagues, sportCategories);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CalendarCategory) {
            CalendarCategory calendarCategory = (CalendarCategory) obj;
            return Intrinsics.areEqual(this.leagues, calendarCategory.leagues) && Intrinsics.areEqual(this.sportCategories, calendarCategory.sportCategories);
        }
        return false;
    }

    public int hashCode() {
        return (this.leagues.hashCode() * 31) + this.sportCategories.hashCode();
    }

    public String toString() {
        List<League> list = this.leagues;
        List<SportCategories> list2 = this.sportCategories;
        return "CalendarCategory(leagues=" + list + ", sportCategories=" + list2 + ")";
    }

    public CalendarCategory(List<League> leagues, List<SportCategories> sportCategories) {
        Intrinsics.checkNotNullParameter(leagues, "leagues");
        Intrinsics.checkNotNullParameter(sportCategories, "sportCategories");
        this.leagues = leagues;
        this.sportCategories = sportCategories;
    }

    public final List<League> getLeagues() {
        return this.leagues;
    }

    public final List<SportCategories> getSportCategories() {
        return this.sportCategories;
    }
}
