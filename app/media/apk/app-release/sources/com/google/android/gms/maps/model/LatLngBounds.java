package com.google.android.gms.maps.model;

import W1.C0173z;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
import y0.C0866F;
/* loaded from: classes.dex */
public final class LatLngBounds extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new C0866F(3);

    /* renamed from: a  reason: collision with root package name */
    public final LatLng f4227a;

    /* renamed from: b  reason: collision with root package name */
    public final LatLng f4228b;

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        F.i(latLng, "southwest must not be null.");
        F.i(latLng2, "northeast must not be null.");
        double d = latLng.f4225a;
        Double valueOf = Double.valueOf(d);
        double d3 = latLng2.f4225a;
        F.b("southern latitude exceeds northern latitude (%s > %s)", d3 >= d, valueOf, Double.valueOf(d3));
        this.f4227a = latLng;
        this.f4228b = latLng2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        if (this.f4227a.equals(latLngBounds.f4227a) && this.f4228b.equals(latLngBounds.f4228b)) {
            return true;
        }
        return false;
    }

    public final boolean h(LatLng latLng) {
        F.i(latLng, "point must not be null.");
        LatLng latLng2 = this.f4227a;
        double d = latLng2.f4225a;
        double d3 = latLng.f4225a;
        if (d <= d3) {
            LatLng latLng3 = this.f4228b;
            if (d3 <= latLng3.f4225a) {
                double d4 = latLng2.f4226b;
                double d5 = latLng3.f4226b;
                int i3 = (d4 > d5 ? 1 : (d4 == d5 ? 0 : -1));
                double d6 = latLng.f4226b;
                int i4 = (d4 > d6 ? 1 : (d4 == d6 ? 0 : -1));
                if (i3 <= 0) {
                    if (i4 <= 0 && d6 <= d5) {
                        return true;
                    }
                    return false;
                } else if (i4 <= 0 || d6 <= d5) {
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4227a, this.f4228b});
    }

    public final String toString() {
        C0173z c0173z = new C0173z(this);
        c0173z.g(this.f4227a, "southwest");
        c0173z.g(this.f4228b, "northeast");
        return c0173z.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 2, this.f4227a, i3, false);
        AbstractC0822g.B(parcel, 3, this.f4228b, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
