package Y1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class K {

    /* renamed from: a  reason: collision with root package name */
    public final List f2421a;

    /* renamed from: b  reason: collision with root package name */
    public final C0197b f2422b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f2423c;

    public K(List list, C0197b c0197b, Object obj) {
        AbstractC0832d.h(list, "addresses");
        this.f2421a = Collections.unmodifiableList(new ArrayList(list));
        AbstractC0832d.h(c0197b, "attributes");
        this.f2422b = c0197b;
        this.f2423c = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof K)) {
            return false;
        }
        K k3 = (K) obj;
        if (!AbstractC0822g.e(this.f2421a, k3.f2421a) || !AbstractC0822g.e(this.f2422b, k3.f2422b) || !AbstractC0822g.e(this.f2423c, k3.f2423c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2421a, this.f2422b, this.f2423c});
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f2421a, "addresses");
        X2.a(this.f2422b, "attributes");
        X2.a(this.f2423c, "loadBalancingPolicyConfig");
        return X2.toString();
    }
}
