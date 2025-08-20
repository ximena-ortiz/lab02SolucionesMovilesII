package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
import y0.C0866F;
/* loaded from: classes.dex */
public final class LatLng extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLng> CREATOR = new C0866F(4);

    /* renamed from: a  reason: collision with root package name */
    public final double f4225a;

    /* renamed from: b  reason: collision with root package name */
    public final double f4226b;

    public LatLng(double d, double d3) {
        if (d3 >= -180.0d && d3 < 180.0d) {
            this.f4226b = d3;
        } else {
            this.f4226b = ((((d3 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d;
        }
        this.f4225a = Math.max(-90.0d, Math.min(90.0d, d));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLng)) {
            return false;
        }
        LatLng latLng = (LatLng) obj;
        if (Double.doubleToLongBits(this.f4225a) == Double.doubleToLongBits(latLng.f4225a) && Double.doubleToLongBits(this.f4226b) == Double.doubleToLongBits(latLng.f4226b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f4225a);
        long j3 = doubleToLongBits ^ (doubleToLongBits >>> 32);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f4226b);
        return ((((int) j3) + 31) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
    }

    public final String toString() {
        return "lat/lng: (" + this.f4225a + "," + this.f4226b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 2, 8);
        parcel.writeDouble(this.f4225a);
        AbstractC0822g.N(parcel, 3, 8);
        parcel.writeDouble(this.f4226b);
        AbstractC0822g.L(H2, parcel);
    }
}
