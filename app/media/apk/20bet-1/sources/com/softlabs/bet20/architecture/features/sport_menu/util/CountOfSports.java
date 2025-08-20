package com.softlabs.bet20.architecture.features.sport_menu.util;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Counter.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/sport_menu/util/CountOfSports;", "", "count", "", "sportIds", "", "", "(ILjava/util/List;)V", "getCount", "()I", "getSportIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CountOfSports {
    private final int count;
    private final List<Long> sportIds;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CountOfSports copy$default(CountOfSports countOfSports, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = countOfSports.count;
        }
        if ((i2 & 2) != 0) {
            list = countOfSports.sportIds;
        }
        return countOfSports.copy(i, list);
    }

    public final int component1() {
        return this.count;
    }

    public final List<Long> component2() {
        return this.sportIds;
    }

    public final CountOfSports copy(int i, List<Long> sportIds) {
        Intrinsics.checkNotNullParameter(sportIds, "sportIds");
        return new CountOfSports(i, sportIds);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CountOfSports) {
            CountOfSports countOfSports = (CountOfSports) obj;
            return this.count == countOfSports.count && Intrinsics.areEqual(this.sportIds, countOfSports.sportIds);
        }
        return false;
    }

    public int hashCode() {
        return (this.count * 31) + this.sportIds.hashCode();
    }

    public String toString() {
        int i = this.count;
        List<Long> list = this.sportIds;
        return "CountOfSports(count=" + i + ", sportIds=" + list + ")";
    }

    public CountOfSports(int i, List<Long> sportIds) {
        Intrinsics.checkNotNullParameter(sportIds, "sportIds");
        this.count = i;
        this.sportIds = sportIds;
    }

    public final int getCount() {
        return this.count;
    }

    public final List<Long> getSportIds() {
        return this.sportIds;
    }
}
