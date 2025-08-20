package V0;

import W0.I;
import y.V;
/* loaded from: classes.dex */
public final class h implements c {

    /* renamed from: a  reason: collision with root package name */
    public final I f1753a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1754b;

    public h(I i3, int i4) {
        this.f1753a = i3;
        this.f1754b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f1753a.equals(hVar.f1753a) && this.f1754b == hVar.f1754b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return V.g(this.f1754b) + (this.f1753a.hashCode() * 31);
    }
}
