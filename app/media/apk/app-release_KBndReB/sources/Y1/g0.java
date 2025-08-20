package Y1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a  reason: collision with root package name */
    public final List f2482a;

    /* renamed from: b  reason: collision with root package name */
    public final C0197b f2483b;

    /* renamed from: c  reason: collision with root package name */
    public final f0 f2484c;

    public g0(List list, C0197b c0197b, f0 f0Var) {
        this.f2482a = Collections.unmodifiableList(new ArrayList(list));
        AbstractC0832d.h(c0197b, "attributes");
        this.f2483b = c0197b;
        this.f2484c = f0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (!AbstractC0822g.e(this.f2482a, g0Var.f2482a) || !AbstractC0822g.e(this.f2483b, g0Var.f2483b) || !AbstractC0822g.e(this.f2484c, g0Var.f2484c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2482a, this.f2483b, this.f2484c});
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f2482a, "addresses");
        X2.a(this.f2483b, "attributes");
        X2.a(this.f2484c, "serviceConfig");
        return X2.toString();
    }
}
