package a2;

import Y1.AbstractC0200e;
import Y1.AbstractC0201f;
import Y1.C0199d;
import Y1.C0211p;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicReference;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class R0 extends AbstractC0200e {

    /* renamed from: e  reason: collision with root package name */
    public final String f2878e;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ U0 f2880g;
    public final AtomicReference d = new AtomicReference(U0.m0);

    /* renamed from: f  reason: collision with root package name */
    public final O0 f2879f = new O0(this);

    public R0(U0 u02, String str) {
        this.f2880g = u02;
        AbstractC0832d.h(str, "authority");
        this.f2878e = str;
    }

    @Override // Y1.AbstractC0200e
    public final AbstractC0201f n(Y1.d0 d0Var, C0199d c0199d) {
        AtomicReference atomicReference = this.d;
        Object obj = atomicReference.get();
        F0 f02 = U0.m0;
        if (obj != f02) {
            return s(d0Var, c0199d);
        }
        U0 u02 = this.f2880g;
        u02.f2959p.execute(new P0(this, 2));
        if (atomicReference.get() != f02) {
            return s(d0Var, c0199d);
        }
        if (u02.f2927J.get()) {
            return new C0247I(2);
        }
        Q0 q02 = new Q0(this, C0211p.b(), d0Var, c0199d);
        u02.f2959p.execute(new RunnableC0245G(this, q02));
        return q02;
    }

    public final AbstractC0201f s(Y1.d0 d0Var, C0199d c0199d) {
        Y1.C c3 = (Y1.C) this.d.get();
        O0 o02 = this.f2879f;
        if (c3 == null) {
            return o02.n(d0Var, c0199d);
        }
        if (c3 instanceof Z0) {
            C0250a1 c0250a1 = ((Z0) c3).f3054b;
            c0250a1.getClass();
            Y0 y02 = (Y0) c0250a1.f3065b.get((String) d0Var.d);
            if (y02 == null) {
                y02 = (Y0) c0250a1.f3066c.get((String) d0Var.f2468e);
            }
            if (y02 == null) {
                y02 = c0250a1.f3064a;
            }
            if (y02 != null) {
                c0199d = c0199d.c(Y0.f3040g, y02);
            }
            return o02.n(d0Var, c0199d);
        }
        return new K0(c3, o02, this.f2880g.f2954k, d0Var, c0199d);
    }

    public final void t(Y1.C c3) {
        LinkedHashSet<Q0> linkedHashSet;
        AtomicReference atomicReference = this.d;
        Y1.C c4 = (Y1.C) atomicReference.get();
        atomicReference.set(c3);
        if (c4 == U0.m0 && (linkedHashSet = this.f2880g.f2922E) != null) {
            for (Q0 q02 : linkedHashSet) {
                q02.i();
            }
        }
    }
}
