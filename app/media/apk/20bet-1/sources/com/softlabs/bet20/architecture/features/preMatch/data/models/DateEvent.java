package com.softlabs.bet20.architecture.features.preMatch.data.models;

import com.softlabs.bet20.GlobalKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportListItemModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/DateEvent;", "", GlobalKt.ARG_DATE, "", "sportList", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportsDisciplineDTO;", "(Ljava/lang/String;Ljava/util/List;)V", "getDate", "()Ljava/lang/String;", "getSportList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DateEvent {
    public static final int $stable = 8;
    private final String date;
    private final List<SportsDisciplineDTO> sportList;

    public DateEvent() {
        this(null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DateEvent copy$default(DateEvent dateEvent, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dateEvent.date;
        }
        if ((i & 2) != 0) {
            list = dateEvent.sportList;
        }
        return dateEvent.copy(str, list);
    }

    public final String component1() {
        return this.date;
    }

    public final List<SportsDisciplineDTO> component2() {
        return this.sportList;
    }

    public final DateEvent copy(String date, List<SportsDisciplineDTO> sportList) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(sportList, "sportList");
        return new DateEvent(date, sportList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DateEvent) {
            DateEvent dateEvent = (DateEvent) obj;
            return Intrinsics.areEqual(this.date, dateEvent.date) && Intrinsics.areEqual(this.sportList, dateEvent.sportList);
        }
        return false;
    }

    public int hashCode() {
        return (this.date.hashCode() * 31) + this.sportList.hashCode();
    }

    public String toString() {
        String str = this.date;
        List<SportsDisciplineDTO> list = this.sportList;
        return "DateEvent(date=" + str + ", sportList=" + list + ")";
    }

    public DateEvent(String date, List<SportsDisciplineDTO> sportList) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(sportList, "sportList");
        this.date = date;
        this.sportList = sportList;
    }

    public final String getDate() {
        return this.date;
    }

    public /* synthetic */ DateEvent(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<SportsDisciplineDTO> getSportList() {
        return this.sportList;
    }
}
