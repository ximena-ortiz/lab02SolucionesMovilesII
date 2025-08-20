package a2;

import Y1.C0197b;
import p0.AbstractC0708h;
/* renamed from: a2.c0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0255c0 implements InterfaceC0241C {
    @Override // Y1.D
    public final Y1.E a() {
        return g().a();
    }

    @Override // a2.InterfaceC0256c1
    public final Runnable b(InterfaceC0253b1 interfaceC0253b1) {
        return g().b(interfaceC0253b1);
    }

    @Override // a2.InterfaceC0256c1
    public void c(Y1.m0 m0Var) {
        g().c(m0Var);
    }

    @Override // a2.InterfaceC0256c1
    public void e(Y1.m0 m0Var) {
        g().e(m0Var);
    }

    @Override // a2.InterfaceC0241C
    public final C0197b f() {
        return g().f();
    }

    public abstract InterfaceC0241C g();

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(g(), "delegate");
        return X2.toString();
    }
}
