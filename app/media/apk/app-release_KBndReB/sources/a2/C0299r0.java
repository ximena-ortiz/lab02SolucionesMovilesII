package a2;

import Y1.C0212q;
import Y1.C0213s;
import Y1.InterfaceC0205j;
import f2.C0560a;
import p0.AbstractC0708h;
/* renamed from: a2.r0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0299r0 implements InterfaceC0310v {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InterfaceC0310v f3262a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0302s0 f3263b;

    public C0299r0(C0302s0 c0302s0, InterfaceC0310v interfaceC0310v) {
        this.f3263b = c0302s0;
        this.f3262a = interfaceC0310v;
    }

    @Override // a2.InterfaceC0310v
    public final void a(int i3) {
        this.f3262a.a(i3);
    }

    @Override // a2.g2
    public final void b(InterfaceC0205j interfaceC0205j) {
        this.f3262a.b(interfaceC0205j);
    }

    @Override // a2.g2
    public final boolean c() {
        return this.f3262a.c();
    }

    @Override // a2.InterfaceC0310v
    public final void d(C0212q c0212q) {
        this.f3262a.d(c0212q);
    }

    @Override // a2.InterfaceC0310v
    public final void e(j1.c cVar) {
        this.f3262a.e(cVar);
    }

    @Override // a2.g2
    public final void f(int i3) {
        this.f3262a.f(i3);
    }

    @Override // a2.g2
    public final void flush() {
        this.f3262a.flush();
    }

    @Override // a2.InterfaceC0310v
    public final void g(Y1.m0 m0Var) {
        this.f3262a.g(m0Var);
    }

    @Override // a2.InterfaceC0310v
    public final void h(int i3) {
        this.f3262a.h(i3);
    }

    @Override // a2.g2
    public final void i() {
        this.f3262a.i();
    }

    @Override // a2.InterfaceC0310v
    public final void j() {
        this.f3262a.j();
    }

    @Override // a2.g2
    public final void k(C0560a c0560a) {
        this.f3262a.k(c0560a);
    }

    @Override // a2.InterfaceC0310v
    public final void l(C0213s c0213s) {
        this.f3262a.l(c0213s);
    }

    @Override // a2.InterfaceC0310v
    public final void m(InterfaceC0316x interfaceC0316x) {
        L1.m mVar = this.f3263b.f3267b;
        ((E0) mVar.f882c).e();
        ((h2) mVar.f881b).c();
        this.f3262a.m(new j2(2, this, interfaceC0316x));
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f3262a, "delegate");
        return X2.toString();
    }
}
