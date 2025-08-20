package y0;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
/* renamed from: y0.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0879l {

    /* renamed from: a  reason: collision with root package name */
    public double f6233a;

    /* renamed from: b  reason: collision with root package name */
    public double f6234b;

    /* renamed from: c  reason: collision with root package name */
    public double f6235c;
    public double d;

    public final LatLngBounds a() {
        com.google.android.gms.common.internal.F.j("no included points", !Double.isNaN(this.f6235c));
        return new LatLngBounds(new LatLng(this.f6233a, this.f6235c), new LatLng(this.f6234b, this.d));
    }

    public final void b(LatLng latLng) {
        com.google.android.gms.common.internal.F.i(latLng, "point must not be null");
        double d = this.f6233a;
        double d3 = latLng.f4225a;
        this.f6233a = Math.min(d, d3);
        this.f6234b = Math.max(this.f6234b, d3);
        boolean isNaN = Double.isNaN(this.f6235c);
        double d4 = latLng.f4226b;
        if (isNaN) {
            this.f6235c = d4;
            this.d = d4;
            return;
        }
        double d5 = this.f6235c;
        double d6 = this.d;
        if (d5 <= d6) {
            if (d5 <= d4 && d4 <= d6) {
                return;
            }
        } else if (d5 <= d4 || d4 <= d6) {
            return;
        }
        if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
            this.f6235c = d4;
        } else {
            this.d = d4;
        }
    }
}
