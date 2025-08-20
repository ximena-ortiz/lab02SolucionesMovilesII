package q1;

import W1.C0166s;
import com.google.android.gms.maps.model.LatLng;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import p1.InterfaceC0711a;
import v1.C0814a;
import w1.InterfaceC0826a;
/* renamed from: q1.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0723a implements InterfaceC0826a, InterfaceC0711a {

    /* renamed from: a  reason: collision with root package name */
    public final C0166s f5594a;

    /* renamed from: b  reason: collision with root package name */
    public final C0814a f5595b;

    /* renamed from: c  reason: collision with root package name */
    public final LatLng f5596c;
    public final Set d;

    public C0723a(C0166s c0166s) {
        this.f5594a = c0166s;
        LatLng latLng = c0166s.f2167a.f6238a;
        this.f5596c = latLng;
        double sin = Math.sin(Math.toRadians(latLng.f4225a));
        this.f5595b = new C0814a(((latLng.f4226b / 360.0d) + 0.5d) * 1.0d, (((Math.log((sin + 1.0d) / (1.0d - sin)) * 0.5d) / (-6.283185307179586d)) + 0.5d) * 1.0d);
        this.d = Collections.singleton(c0166s);
    }

    @Override // w1.InterfaceC0826a
    public final C0814a a() {
        return this.f5595b;
    }

    @Override // p1.InterfaceC0711a
    public final Collection b() {
        return this.d;
    }

    @Override // p1.InterfaceC0711a
    public final int c() {
        return 1;
    }

    @Override // p1.InterfaceC0711a
    public final LatLng d() {
        return this.f5596c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0723a)) {
            return false;
        }
        return ((C0723a) obj).f5594a.equals(this.f5594a);
    }

    public final int hashCode() {
        return this.f5594a.hashCode();
    }
}
