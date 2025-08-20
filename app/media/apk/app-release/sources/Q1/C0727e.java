package q1;

import com.google.android.gms.maps.model.LatLng;
import java.util.Collection;
import java.util.LinkedHashSet;
import p1.InterfaceC0711a;
/* renamed from: q1.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0727e implements InterfaceC0711a {

    /* renamed from: a  reason: collision with root package name */
    public final LatLng f5603a;

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashSet f5604b = new LinkedHashSet();

    public C0727e(LatLng latLng) {
        this.f5603a = latLng;
    }

    @Override // p1.InterfaceC0711a
    public final Collection b() {
        return this.f5604b;
    }

    @Override // p1.InterfaceC0711a
    public final int c() {
        return this.f5604b.size();
    }

    @Override // p1.InterfaceC0711a
    public final LatLng d() {
        return this.f5603a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0727e)) {
            return false;
        }
        C0727e c0727e = (C0727e) obj;
        if (!c0727e.f5603a.equals(this.f5603a) || !c0727e.f5604b.equals(this.f5604b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f5604b.hashCode() + this.f5603a.hashCode();
    }

    public final String toString() {
        return "StaticCluster{mCenter=" + this.f5603a + ", mItems.size=" + this.f5604b.size() + '}';
    }
}
