package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import u0.i;
import v0.q;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class LocationAvailability extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new i(13);

    /* renamed from: a  reason: collision with root package name */
    public final int f4185a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4186b;

    /* renamed from: c  reason: collision with root package name */
    public final long f4187c;
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public final q[] f4188e;

    public LocationAvailability(int i3, int i4, int i5, long j3, q[] qVarArr) {
        this.d = i3 < 1000 ? 0 : 1000;
        this.f4185a = i4;
        this.f4186b = i5;
        this.f4187c = j3;
        this.f4188e = qVarArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f4185a == locationAvailability.f4185a && this.f4186b == locationAvailability.f4186b && this.f4187c == locationAvailability.f4187c && this.d == locationAvailability.d && Arrays.equals(this.f4188e, locationAvailability.f4188e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.d)});
    }

    public final String toString() {
        boolean z3;
        if (this.d < 1000) {
            z3 = true;
        } else {
            z3 = false;
        }
        return "LocationAvailability[" + z3 + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        int i4 = 1;
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f4185a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f4186b);
        AbstractC0822g.N(parcel, 3, 8);
        parcel.writeLong(this.f4187c);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.d);
        AbstractC0822g.F(parcel, 5, this.f4188e, i3);
        if (this.d >= 1000) {
            i4 = 0;
        }
        AbstractC0822g.N(parcel, 6, 4);
        parcel.writeInt(i4);
        AbstractC0822g.L(H2, parcel);
    }
}
