package com.softlabs.preferences.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: DateData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/softlabs/preferences/data/DateData;", "", "day", "", "month", "year", "stringDate", "", "(IIILjava/lang/String;)V", "getDay", "()I", "getMonth", "getStringDate", "()Ljava/lang/String;", "getYear", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "preferences_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DateData {
    private final int day;
    private final int month;
    private final String stringDate;
    private final int year;

    public static /* synthetic */ DateData copy$default(DateData dateData, int i, int i2, int i3, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = dateData.day;
        }
        if ((i4 & 2) != 0) {
            i2 = dateData.month;
        }
        if ((i4 & 4) != 0) {
            i3 = dateData.year;
        }
        if ((i4 & 8) != 0) {
            str = dateData.stringDate;
        }
        return dateData.copy(i, i2, i3, str);
    }

    public final int component1() {
        return this.day;
    }

    public final int component2() {
        return this.month;
    }

    public final int component3() {
        return this.year;
    }

    public final String component4() {
        return this.stringDate;
    }

    public final DateData copy(int i, int i2, int i3, String stringDate) {
        Intrinsics.checkNotNullParameter(stringDate, "stringDate");
        return new DateData(i, i2, i3, stringDate);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DateData) {
            DateData dateData = (DateData) obj;
            return this.day == dateData.day && this.month == dateData.month && this.year == dateData.year && Intrinsics.areEqual(this.stringDate, dateData.stringDate);
        }
        return false;
    }

    public int hashCode() {
        return (((((this.day * 31) + this.month) * 31) + this.year) * 31) + this.stringDate.hashCode();
    }

    public String toString() {
        int i = this.day;
        int i2 = this.month;
        int i3 = this.year;
        String str = this.stringDate;
        return "DateData(day=" + i + ", month=" + i2 + ", year=" + i3 + ", stringDate=" + str + ")";
    }

    public DateData(int i, int i2, int i3, String stringDate) {
        Intrinsics.checkNotNullParameter(stringDate, "stringDate");
        this.day = i;
        this.month = i2;
        this.year = i3;
        this.stringDate = stringDate;
    }

    public final int getDay() {
        return this.day;
    }

    public final int getMonth() {
        return this.month;
    }

    public final int getYear() {
        return this.year;
    }

    public final String getStringDate() {
        return this.stringDate;
    }
}
