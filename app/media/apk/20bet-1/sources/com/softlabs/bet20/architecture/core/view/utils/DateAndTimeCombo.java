package com.softlabs.bet20.architecture.core.view.utils;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: DateUtil.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/utils/DateAndTimeCombo;", "", GlobalKt.ARG_DATE, "", "time", "timestamp", "", "(Ljava/lang/String;Ljava/lang/String;J)V", "getDate", "()Ljava/lang/String;", "getTime", "getTimestamp", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DateAndTimeCombo {
    public static final int $stable = 0;
    private final String date;
    private final String time;
    private final long timestamp;

    public static /* synthetic */ DateAndTimeCombo copy$default(DateAndTimeCombo dateAndTimeCombo, String str, String str2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dateAndTimeCombo.date;
        }
        if ((i & 2) != 0) {
            str2 = dateAndTimeCombo.time;
        }
        if ((i & 4) != 0) {
            j = dateAndTimeCombo.timestamp;
        }
        return dateAndTimeCombo.copy(str, str2, j);
    }

    public final String component1() {
        return this.date;
    }

    public final String component2() {
        return this.time;
    }

    public final long component3() {
        return this.timestamp;
    }

    public final DateAndTimeCombo copy(String date, String time, long j) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        return new DateAndTimeCombo(date, time, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DateAndTimeCombo) {
            DateAndTimeCombo dateAndTimeCombo = (DateAndTimeCombo) obj;
            return Intrinsics.areEqual(this.date, dateAndTimeCombo.date) && Intrinsics.areEqual(this.time, dateAndTimeCombo.time) && this.timestamp == dateAndTimeCombo.timestamp;
        }
        return false;
    }

    public int hashCode() {
        return (((this.date.hashCode() * 31) + this.time.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.timestamp);
    }

    public String toString() {
        String str = this.date;
        String str2 = this.time;
        long j = this.timestamp;
        return "DateAndTimeCombo(date=" + str + ", time=" + str2 + ", timestamp=" + j + ")";
    }

    public DateAndTimeCombo(String date, String time, long j) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        this.date = date;
        this.time = time;
        this.timestamp = j;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getTime() {
        return this.time;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }
}
