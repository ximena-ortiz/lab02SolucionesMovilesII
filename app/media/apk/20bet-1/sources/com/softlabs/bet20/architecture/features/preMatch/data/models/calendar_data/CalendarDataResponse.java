package com.softlabs.bet20.architecture.features.preMatch.data.models.calendar_data;

import com.softlabs.bet20.architecture.features.preMatch.data.models.calendar_data.calendar.CalendarData;
import com.softlabs.bet20.architecture.features.preMatch.data.models.calendar_data.relations.RelationsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CalendarDataResponse.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/CalendarDataResponse;", "", "calendar", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/CalendarData;", "relations", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/relations/RelationsData;", "(Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/CalendarData;Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/relations/RelationsData;)V", "getCalendar", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/calendar/CalendarData;", "getRelations", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/relations/RelationsData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CalendarDataResponse {
    public static final int $stable = 8;
    private final CalendarData calendar;
    private final RelationsData relations;

    public static /* synthetic */ CalendarDataResponse copy$default(CalendarDataResponse calendarDataResponse, CalendarData calendarData, RelationsData relationsData, int i, Object obj) {
        if ((i & 1) != 0) {
            calendarData = calendarDataResponse.calendar;
        }
        if ((i & 2) != 0) {
            relationsData = calendarDataResponse.relations;
        }
        return calendarDataResponse.copy(calendarData, relationsData);
    }

    public final CalendarData component1() {
        return this.calendar;
    }

    public final RelationsData component2() {
        return this.relations;
    }

    public final CalendarDataResponse copy(CalendarData calendar, RelationsData relations) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        Intrinsics.checkNotNullParameter(relations, "relations");
        return new CalendarDataResponse(calendar, relations);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CalendarDataResponse) {
            CalendarDataResponse calendarDataResponse = (CalendarDataResponse) obj;
            return Intrinsics.areEqual(this.calendar, calendarDataResponse.calendar) && Intrinsics.areEqual(this.relations, calendarDataResponse.relations);
        }
        return false;
    }

    public int hashCode() {
        return (this.calendar.hashCode() * 31) + this.relations.hashCode();
    }

    public String toString() {
        CalendarData calendarData = this.calendar;
        RelationsData relationsData = this.relations;
        return "CalendarDataResponse(calendar=" + calendarData + ", relations=" + relationsData + ")";
    }

    public CalendarDataResponse(CalendarData calendar, RelationsData relations) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        Intrinsics.checkNotNullParameter(relations, "relations");
        this.calendar = calendar;
        this.relations = relations;
    }

    public final CalendarData getCalendar() {
        return this.calendar;
    }

    public final RelationsData getRelations() {
        return this.relations;
    }
}
