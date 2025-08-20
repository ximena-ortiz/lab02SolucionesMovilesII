package h2;

import Y1.EnumC0207l;
import Y1.K;
import Y1.L;
import Y1.N;
import Y1.O;
import Y1.m0;
import a2.C0269h;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class e extends N {

    /* renamed from: o  reason: collision with root package name */
    public static final C0269h f4826o = new C0269h(1);

    /* renamed from: f  reason: collision with root package name */
    public final c f4827f;

    /* renamed from: g  reason: collision with root package name */
    public final a f4828g;

    /* renamed from: h  reason: collision with root package name */
    public O f4829h;

    /* renamed from: i  reason: collision with root package name */
    public N f4830i;

    /* renamed from: j  reason: collision with root package name */
    public O f4831j;

    /* renamed from: k  reason: collision with root package name */
    public N f4832k;

    /* renamed from: l  reason: collision with root package name */
    public EnumC0207l f4833l;

    /* renamed from: m  reason: collision with root package name */
    public L f4834m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f4835n;

    public e(a aVar) {
        c cVar = new c(this);
        this.f4827f = cVar;
        this.f4830i = cVar;
        this.f4832k = cVar;
        this.f4828g = aVar;
    }

    @Override // Y1.N
    public final boolean b() {
        return g().b();
    }

    @Override // Y1.N
    public final void c(m0 m0Var) {
        g().c(m0Var);
    }

    @Override // Y1.N
    public final void d(K k3) {
        g().d(k3);
    }

    @Override // Y1.N
    public final void e() {
        g().e();
    }

    @Override // Y1.N
    public final void f() {
        this.f4832k.f();
        this.f4830i.f();
    }

    public final N g() {
        N n3 = this.f4832k;
        if (n3 == this.f4827f) {
            return this.f4830i;
        }
        return n3;
    }

    public final void h() {
        this.f4828g.r(this.f4833l, this.f4834m);
        this.f4830i.f();
        this.f4830i = this.f4832k;
        this.f4829h = this.f4831j;
        this.f4832k = this.f4827f;
        this.f4831j = null;
    }

    public final void i(O o3) {
        AbstractC0832d.h(o3, "newBalancerFactory");
        if (o3.equals(this.f4831j)) {
            return;
        }
        this.f4832k.f();
        this.f4832k = this.f4827f;
        this.f4831j = null;
        this.f4833l = EnumC0207l.f2498a;
        this.f4834m = f4826o;
        if (o3.equals(this.f4829h)) {
            return;
        }
        d dVar = new d(this);
        N d = o3.d(dVar);
        dVar.f4824e = d;
        this.f4832k = d;
        this.f4831j = o3;
        if (!this.f4835n) {
            h();
        }
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(g(), "delegate");
        return X2.toString();
    }
}
