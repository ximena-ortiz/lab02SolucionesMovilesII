package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import u0.i;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class LocationResult extends AbstractC0557a implements ReflectedParcelable {

    /* renamed from: a  reason: collision with root package name */
    public final List f4204a;

    /* renamed from: b  reason: collision with root package name */
    public static final List f4203b = Collections.emptyList();
    public static final Parcelable.Creator<LocationResult> CREATOR = new i(15);

    public LocationResult(List list) {
        this.f4204a = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.google.android.gms.location.LocationResult
            r1 = 0
            if (r0 == 0) goto L88
            com.google.android.gms.location.LocationResult r9 = (com.google.android.gms.location.LocationResult) r9
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            java.util.List r3 = r8.f4204a
            if (r0 < r2) goto L16
            java.util.List r9 = r9.f4204a
            boolean r9 = r3.equals(r9)
            return r9
        L16:
            int r0 = r3.size()
            java.util.List r2 = r9.f4204a
            int r2 = r2.size()
            if (r0 == r2) goto L23
            return r1
        L23:
            java.util.Iterator r0 = r3.iterator()
            java.util.List r9 = r9.f4204a
            java.util.Iterator r9 = r9.iterator()
        L2d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L86
            java.lang.Object r2 = r0.next()
            android.location.Location r2 = (android.location.Location) r2
            java.lang.Object r3 = r9.next()
            android.location.Location r3 = (android.location.Location) r3
            double r4 = r2.getLatitude()
            double r6 = r3.getLatitude()
            int r4 = java.lang.Double.compare(r4, r6)
            if (r4 == 0) goto L4e
            return r1
        L4e:
            double r4 = r2.getLongitude()
            double r6 = r3.getLongitude()
            int r4 = java.lang.Double.compare(r4, r6)
            if (r4 == 0) goto L5d
            return r1
        L5d:
            long r4 = r2.getTime()
            long r6 = r3.getTime()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L6a
            return r1
        L6a:
            long r4 = r2.getElapsedRealtimeNanos()
            long r6 = r3.getElapsedRealtimeNanos()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L77
            return r1
        L77:
            java.lang.String r2 = r2.getProvider()
            java.lang.String r3 = r3.getProvider()
            boolean r2 = com.google.android.gms.common.internal.F.k(r2, r3)
            if (r2 != 0) goto L2d
            return r1
        L86:
            r9 = 1
            return r9
        L88:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.location.LocationResult.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4204a});
    }

    public final String toString() {
        return "LocationResult".concat(String.valueOf(this.f4204a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.G(parcel, 1, this.f4204a, false);
        AbstractC0822g.L(H2, parcel);
    }
}
