package a2;

import W1.C0173z;
import Y1.AbstractC0201f;
import Y1.AbstractC0217w;
import Y1.AbstractC0218x;
import Y1.C0198c;
import Y1.C0199d;
import Y1.C0211p;
import java.util.concurrent.Executor;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class K0 extends AbstractC0217w {

    /* renamed from: a  reason: collision with root package name */
    public final Y1.C f2805a;

    /* renamed from: b  reason: collision with root package name */
    public final O0 f2806b;

    /* renamed from: c  reason: collision with root package name */
    public final Executor f2807c;
    public final Y1.d0 d;

    /* renamed from: e  reason: collision with root package name */
    public final C0211p f2808e;

    /* renamed from: f  reason: collision with root package name */
    public C0199d f2809f;

    /* renamed from: g  reason: collision with root package name */
    public AbstractC0201f f2810g;

    public K0(Y1.C c3, O0 o02, Executor executor, Y1.d0 d0Var, C0199d c0199d) {
        this.f2805a = c3;
        this.f2806b = o02;
        this.d = d0Var;
        Executor executor2 = c0199d.f2459b;
        executor = executor2 != null ? executor2 : executor;
        this.f2807c = executor;
        C0198c b3 = C0199d.b(c0199d);
        b3.f2448b = executor;
        this.f2809f = new C0199d(b3);
        this.f2808e = C0211p.b();
    }

    @Override // Y1.AbstractC0217w, Y1.AbstractC0201f
    public final void a(String str, Throwable th) {
        AbstractC0201f abstractC0201f = this.f2810g;
        if (abstractC0201f != null) {
            abstractC0201f.a(str, th);
        }
    }

    @Override // Y1.AbstractC0217w, Y1.AbstractC0201f
    public final void e(AbstractC0218x abstractC0218x, Y1.b0 b0Var) {
        C0199d c0199d = this.f2809f;
        Y1.d0 d0Var = this.d;
        AbstractC0832d.h(d0Var, "method");
        AbstractC0832d.h(c0199d, "callOptions");
        C0173z a3 = this.f2805a.a();
        Y1.m0 m0Var = (Y1.m0) a3.f2207b;
        if (!m0Var.e()) {
            this.f2807c.execute(new J(this, abstractC0218x, AbstractC0270h0.h(m0Var)));
            this.f2810g = U0.f2917n0;
            return;
        }
        C0250a1 c0250a1 = (C0250a1) a3.f2208c;
        c0250a1.getClass();
        Y0 y02 = (Y0) c0250a1.f3065b.get((String) d0Var.d);
        if (y02 == null) {
            y02 = (Y0) c0250a1.f3066c.get((String) d0Var.f2468e);
        }
        if (y02 == null) {
            y02 = c0250a1.f3064a;
        }
        if (y02 != null) {
            this.f2809f = this.f2809f.c(Y0.f3040g, y02);
        }
        AbstractC0201f n3 = this.f2806b.n(d0Var, this.f2809f);
        this.f2810g = n3;
        n3.e(abstractC0218x, b0Var);
    }

    @Override // Y1.AbstractC0217w
    public final AbstractC0201f f() {
        return this.f2810g;
    }
}
