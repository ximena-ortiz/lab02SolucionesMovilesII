package a2;

import Y1.AbstractC0200e;
import Y1.AbstractC0218x;
import Y1.C0196a;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class U1 extends AbstractC0218x {
    public static final C0196a d = new C0196a("io.grpc.internal.RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY");

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0218x f2969a;

    /* renamed from: b  reason: collision with root package name */
    public final C0278k f2970b;

    /* renamed from: c  reason: collision with root package name */
    public final Y1.s0 f2971c;

    public U1(X x3, C0278k c0278k, Y1.s0 s0Var) {
        this.f2969a = x3;
        this.f2970b = c0278k;
        this.f2971c = s0Var;
    }

    @Override // Y1.AbstractC0218x
    public String f() {
        return this.f2969a.f();
    }

    @Override // Y1.AbstractC0218x
    public final void k() {
        this.f2969a.k();
    }

    @Override // Y1.AbstractC0218x
    public final void m() {
        this.f2969a.m();
        C0278k c0278k = this.f2970b;
        Y1.s0 s0Var = c0278k.f3197b;
        s0Var.d();
        s0Var.execute(new G1.b(c0278k, 7));
    }

    @Override // Y1.AbstractC0218x
    public final void n(AbstractC0200e abstractC0200e) {
        this.f2969a.n(new T1(this, abstractC0200e));
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f2969a, "delegate");
        return X2.toString();
    }
}
