package a2;

import Y1.AbstractC0201f;
import Y1.C0199d;
import Y1.EnumC0207l;
import c1.RunnableC0398p;
import java.util.concurrent.TimeUnit;
import p0.AbstractC0708h;
/* renamed from: a2.d0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0258d0 extends Y1.Q {
    public final U0 d;

    public AbstractC0258d0(U0 u02) {
        this.d = u02;
    }

    @Override // Y1.AbstractC0200e
    public final AbstractC0201f n(Y1.d0 d0Var, C0199d c0199d) {
        return this.d.f2965w.n(d0Var, c0199d);
    }

    @Override // Y1.Q
    public final boolean s(long j3, TimeUnit timeUnit) {
        return this.d.f2930N.await(j3, timeUnit);
    }

    @Override // Y1.Q
    public final void t() {
        this.d.t();
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.d, "delegate");
        return X2.toString();
    }

    @Override // Y1.Q
    public final EnumC0207l u() {
        return this.d.u();
    }

    @Override // Y1.Q
    public final void v(EnumC0207l enumC0207l, RunnableC0398p runnableC0398p) {
        this.d.v(enumC0207l, runnableC0398p);
    }
}
