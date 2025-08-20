package a2;

import Y1.AbstractC0200e;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class N0 extends AbstractC0200e {
    public final M0 d;

    /* renamed from: e  reason: collision with root package name */
    public final U1 f2833e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ U0 f2834f;

    public N0(U0 u02, M0 m0, U1 u12) {
        this.f2834f = u02;
        this.d = m0;
        AbstractC0832d.h(u12, "resolver");
        this.f2833e = u12;
    }

    @Override // Y1.AbstractC0200e
    public final void o(Y1.m0 m0Var) {
        AbstractC0832d.d("the error status must not be OK", !m0Var.e());
        this.f2834f.f2959p.execute(new RunnableC0245G(16, this, m0Var));
    }

    @Override // Y1.AbstractC0200e
    public final void p(Y1.g0 g0Var) {
        this.f2834f.f2959p.execute(new RunnableC0245G(17, this, g0Var));
    }
}
