package com.google.android.gms.maps.model;

import W1.C0173z;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import u0.i;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class CameraPosition extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new i(23);

    /* renamed from: a  reason: collision with root package name */
    public final LatLng f4222a;

    /* renamed from: b  reason: collision with root package name */
    public final float f4223b;

    /* renamed from: c  reason: collision with root package name */
    public final float f4224c;
    public final float d;

    public CameraPosition(LatLng latLng, float f3, float f4, float f5) {
        boolean z3;
        F.i(latLng, "camera target must not be null.");
        if (f4 >= 0.0f && f4 <= 90.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.b("Tilt needs to be between 0 and 90 inclusive: %s", z3, Float.valueOf(f4));
        this.f4222a = latLng;
        this.f4223b = f3;
        this.f4224c = f4 + 0.0f;
        this.d = (((double) f5) <= 0.0d ? (f5 % 360.0f) + 360.0f : f5) % 360.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        if (this.f4222a.equals(cameraPosition.f4222a) && Float.floatToIntBits(this.f4223b) == Float.floatToIntBits(cameraPosition.f4223b) && Float.floatToIntBits(this.f4224c) == Float.floatToIntBits(cameraPosition.f4224c) && Float.floatToIntBits(this.d) == Float.floatToIntBits(cameraPosition.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4222a, Float.valueOf(this.f4223b), Float.valueOf(this.f4224c), Float.valueOf(this.d)});
    }

    public final String toString() {
        C0173z c0173z = new C0173z(this);
        c0173z.g(this.f4222a, "target");
        c0173z.g(Float.valueOf(this.f4223b), "zoom");
        c0173z.g(Float.valueOf(this.f4224c), "tilt");
        c0173z.g(Float.valueOf(this.d), "bearing");
        return c0173z.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 2, this.f4222a, i3, false);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeFloat(this.f4223b);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeFloat(this.f4224c);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeFloat(this.d);
        AbstractC0822g.L(H2, parcel);
    }
}
