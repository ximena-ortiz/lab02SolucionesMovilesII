package Y1;

import java.util.Arrays;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class J {

    /* renamed from: e  reason: collision with root package name */
    public static final J f2417e = new J(null, null, m0.f2523e, false);

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0218x f2418a;

    /* renamed from: b  reason: collision with root package name */
    public final h2.r f2419b;

    /* renamed from: c  reason: collision with root package name */
    public final m0 f2420c;
    public final boolean d;

    public J(AbstractC0218x abstractC0218x, h2.r rVar, m0 m0Var, boolean z3) {
        this.f2418a = abstractC0218x;
        this.f2419b = rVar;
        AbstractC0832d.h(m0Var, "status");
        this.f2420c = m0Var;
        this.d = z3;
    }

    public static J a(m0 m0Var) {
        AbstractC0832d.d("error status shouldn't be OK", !m0Var.e());
        return new J(null, null, m0Var, false);
    }

    public static J b(AbstractC0218x abstractC0218x, h2.r rVar) {
        AbstractC0832d.h(abstractC0218x, "subchannel");
        return new J(abstractC0218x, rVar, m0.f2523e, false);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof J)) {
            return false;
        }
        J j3 = (J) obj;
        if (!AbstractC0822g.e(this.f2418a, j3.f2418a) || !AbstractC0822g.e(this.f2420c, j3.f2420c) || !AbstractC0822g.e(this.f2419b, j3.f2419b) || this.d != j3.d) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2418a, this.f2420c, this.f2419b, Boolean.valueOf(this.d)});
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f2418a, "subchannel");
        X2.a(this.f2419b, "streamTracerFactory");
        X2.a(this.f2420c, "status");
        X2.c("drop", this.d);
        return X2.toString();
    }
}
