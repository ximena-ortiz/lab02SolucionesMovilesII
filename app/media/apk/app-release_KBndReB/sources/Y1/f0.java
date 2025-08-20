package Y1;

import java.util.Arrays;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    public final m0 f2480a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2481b;

    public f0(Object obj) {
        this.f2481b = obj;
        this.f2480a = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f0.class != obj.getClass()) {
            return false;
        }
        f0 f0Var = (f0) obj;
        if (AbstractC0822g.e(this.f2480a, f0Var.f2480a) && AbstractC0822g.e(this.f2481b, f0Var.f2481b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2480a, this.f2481b});
    }

    public final String toString() {
        Object obj = this.f2481b;
        if (obj != null) {
            E0.f X2 = AbstractC0708h.X(this);
            X2.a(obj, "config");
            return X2.toString();
        }
        E0.f X3 = AbstractC0708h.X(this);
        X3.a(this.f2480a, "error");
        return X3.toString();
    }

    public f0(m0 m0Var) {
        this.f2481b = null;
        AbstractC0832d.h(m0Var, "status");
        this.f2480a = m0Var;
        AbstractC0832d.c(m0Var, "cannot use OK status: %s", !m0Var.e());
    }
}
