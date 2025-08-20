package N;

import java.util.List;
import k2.AbstractC0604g;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1092a;

    public k(List list) {
        this.f1092a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class.equals(obj.getClass())) {
            return this.f1092a.equals(((k) obj).f1092a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1092a.hashCode();
    }

    public final String toString() {
        return AbstractC0604g.U((Iterable) this.f1092a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
