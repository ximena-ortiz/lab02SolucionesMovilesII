package y0;

import W1.C0173z;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: y0.D  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0864D extends AbstractC0557a {
    public static final Parcelable.Creator<C0864D> CREATOR = new u0.i(28);

    /* renamed from: a  reason: collision with root package name */
    public final LatLng f6199a;

    /* renamed from: b  reason: collision with root package name */
    public final LatLng f6200b;

    /* renamed from: c  reason: collision with root package name */
    public final LatLng f6201c;
    public final LatLng d;

    /* renamed from: e  reason: collision with root package name */
    public final LatLngBounds f6202e;

    public C0864D(LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4, LatLngBounds latLngBounds) {
        this.f6199a = latLng;
        this.f6200b = latLng2;
        this.f6201c = latLng3;
        this.d = latLng4;
        this.f6202e = latLngBounds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0864D)) {
            return false;
        }
        C0864D c0864d = (C0864D) obj;
        if (this.f6199a.equals(c0864d.f6199a) && this.f6200b.equals(c0864d.f6200b) && this.f6201c.equals(c0864d.f6201c) && this.d.equals(c0864d.d) && this.f6202e.equals(c0864d.f6202e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6199a, this.f6200b, this.f6201c, this.d, this.f6202e});
    }

    public final String toString() {
        C0173z c0173z = new C0173z(this);
        c0173z.g(this.f6199a, "nearLeft");
        c0173z.g(this.f6200b, "nearRight");
        c0173z.g(this.f6201c, "farLeft");
        c0173z.g(this.d, "farRight");
        c0173z.g(this.f6202e, "latLngBounds");
        return c0173z.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 2, this.f6199a, i3, false);
        AbstractC0822g.B(parcel, 3, this.f6200b, i3, false);
        AbstractC0822g.B(parcel, 4, this.f6201c, i3, false);
        AbstractC0822g.B(parcel, 5, this.d, i3, false);
        AbstractC0822g.B(parcel, 6, this.f6202e, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
