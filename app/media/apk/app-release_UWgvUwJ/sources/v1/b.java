package v1;

import com.google.android.gms.maps.model.LatLng;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final double f5910a;

    public b(double d) {
        this.f5910a = d;
    }

    public final LatLng a(C0814a c0814a) {
        double d = c0814a.f5908a;
        double d3 = this.f5910a;
        return new LatLng(90.0d - Math.toDegrees(Math.atan(Math.exp(((-(0.5d - (c0814a.f5909b / d3))) * 2.0d) * 3.141592653589793d)) * 2.0d), ((d / d3) - 0.5d) * 360.0d);
    }

    public final C0814a b(LatLng latLng) {
        double sin = Math.sin(Math.toRadians(latLng.f4225a));
        double d = this.f5910a;
        return new C0814a(((latLng.f4226b / 360.0d) + 0.5d) * d, (((Math.log((sin + 1.0d) / (1.0d - sin)) * 0.5d) / (-6.283185307179586d)) + 0.5d) * d);
    }
}
