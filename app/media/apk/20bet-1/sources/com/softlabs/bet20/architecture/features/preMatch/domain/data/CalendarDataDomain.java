package com.softlabs.bet20.architecture.features.preMatch.domain.data;

import com.softlabs.bet20.architecture.features.preMatch.data.models.SportsDiscipline;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CalendarDataDomain.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/domain/data/CalendarDataDomain;", "", "preMatchMode", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "sportsDisciplineList", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportsDiscipline;", "(Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;Ljava/util/List;)V", "getPreMatchMode", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "getSportsDisciplineList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CalendarDataDomain {
    public static final int $stable = 8;
    private final PreMatchMode preMatchMode;
    private final List<SportsDiscipline> sportsDisciplineList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CalendarDataDomain copy$default(CalendarDataDomain calendarDataDomain, PreMatchMode preMatchMode, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            preMatchMode = calendarDataDomain.preMatchMode;
        }
        if ((i & 2) != 0) {
            list = calendarDataDomain.sportsDisciplineList;
        }
        return calendarDataDomain.copy(preMatchMode, list);
    }

    public final PreMatchMode component1() {
        return this.preMatchMode;
    }

    public final List<SportsDiscipline> component2() {
        return this.sportsDisciplineList;
    }

    public final CalendarDataDomain copy(PreMatchMode preMatchMode, List<SportsDiscipline> sportsDisciplineList) {
        Intrinsics.checkNotNullParameter(preMatchMode, "preMatchMode");
        Intrinsics.checkNotNullParameter(sportsDisciplineList, "sportsDisciplineList");
        return new CalendarDataDomain(preMatchMode, sportsDisciplineList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CalendarDataDomain) {
            CalendarDataDomain calendarDataDomain = (CalendarDataDomain) obj;
            return Intrinsics.areEqual(this.preMatchMode, calendarDataDomain.preMatchMode) && Intrinsics.areEqual(this.sportsDisciplineList, calendarDataDomain.sportsDisciplineList);
        }
        return false;
    }

    public int hashCode() {
        return (this.preMatchMode.hashCode() * 31) + this.sportsDisciplineList.hashCode();
    }

    public String toString() {
        PreMatchMode preMatchMode = this.preMatchMode;
        List<SportsDiscipline> list = this.sportsDisciplineList;
        return "CalendarDataDomain(preMatchMode=" + preMatchMode + ", sportsDisciplineList=" + list + ")";
    }

    public CalendarDataDomain(PreMatchMode preMatchMode, List<SportsDiscipline> sportsDisciplineList) {
        Intrinsics.checkNotNullParameter(preMatchMode, "preMatchMode");
        Intrinsics.checkNotNullParameter(sportsDisciplineList, "sportsDisciplineList");
        this.preMatchMode = preMatchMode;
        this.sportsDisciplineList = sportsDisciplineList;
    }

    public final PreMatchMode getPreMatchMode() {
        return this.preMatchMode;
    }

    public final List<SportsDiscipline> getSportsDisciplineList() {
        return this.sportsDisciplineList;
    }
}
