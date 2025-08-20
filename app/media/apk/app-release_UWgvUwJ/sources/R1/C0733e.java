package r1;

import com.google.android.gms.maps.model.LatLng;
import y0.C0881n;
/* renamed from: r1.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0733e {

    /* renamed from: a  reason: collision with root package name */
    public final C0881n f5625a;

    /* renamed from: b  reason: collision with root package name */
    public LatLng f5626b;

    public C0733e(C0881n c0881n) {
        this.f5625a = c0881n;
        this.f5626b = c0881n.b();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0733e) {
            return this.f5625a.equals(((C0733e) obj).f5625a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5625a.hashCode();
    }
}
