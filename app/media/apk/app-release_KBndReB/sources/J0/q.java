package J0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;
/* loaded from: classes.dex */
public final class q implements Comparable, Parcelable {
    public static final Parcelable.Creator<q> CREATOR = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final long f780a;

    /* renamed from: b  reason: collision with root package name */
    public final int f781b;

    public q(int i3, long j3) {
        b.a(i3, j3);
        this.f780a = j3;
        this.f781b = i3;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(q other) {
        int compareTo;
        kotlin.jvm.internal.i.e(other, "other");
        u2.l[] lVarArr = {o.f778b, p.f779b};
        for (int i3 = 0; i3 < 2; i3++) {
            u2.l lVar = lVarArr[i3];
            Comparable comparable = (Comparable) lVar.invoke(this);
            Comparable comparable2 = (Comparable) lVar.invoke(other);
            if (comparable == comparable2) {
                compareTo = 0;
            } else if (comparable == null) {
                compareTo = -1;
            } else if (comparable2 == null) {
                compareTo = 1;
            } else {
                compareTo = comparable.compareTo(comparable2);
            }
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj != this && (!(obj instanceof q) || compareTo((q) obj) != 0)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j3 = this.f780a;
        return (((((int) j3) * 1369) + ((int) (j3 >> 32))) * 37) + this.f781b;
    }

    public final String toString() {
        return "Timestamp(seconds=" + this.f780a + ", nanoseconds=" + this.f781b + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        kotlin.jvm.internal.i.e(dest, "dest");
        dest.writeLong(this.f780a);
        dest.writeInt(this.f781b);
    }

    public q(Date date) {
        j2.d dVar;
        kotlin.jvm.internal.i.e(date, "date");
        long j3 = 1000;
        long time = date.getTime() / j3;
        int time2 = (int) ((date.getTime() % j3) * 1000000);
        if (time2 < 0) {
            dVar = new j2.d(Long.valueOf(time - 1), Integer.valueOf(time2 + 1000000000));
        } else {
            dVar = new j2.d(Long.valueOf(time), Integer.valueOf(time2));
        }
        long longValue = ((Number) dVar.f5303a).longValue();
        int intValue = ((Number) dVar.f5304b).intValue();
        b.a(intValue, longValue);
        this.f780a = longValue;
        this.f781b = intValue;
    }
}
