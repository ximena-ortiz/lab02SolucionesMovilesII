package h2;

import Y1.AbstractC0203h;
import Y1.C0197b;
import Y1.b0;
import Y1.m0;
import java.util.concurrent.atomic.AtomicLong;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class p extends AbstractC0203h {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AbstractC0203h f4868b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ r f4869c;

    public p(r rVar, AbstractC0203h abstractC0203h) {
        this.f4869c = rVar;
        this.f4868b = abstractC0203h;
    }

    @Override // Y1.AbstractC0203h
    public final void a() {
        this.f4868b.a();
    }

    @Override // Y1.AbstractC0203h
    public final void b() {
        this.f4868b.b();
    }

    @Override // Y1.AbstractC0203h
    public final void c(int i3) {
        this.f4868b.c(i3);
    }

    @Override // Y1.AbstractC0203h
    public final void d(int i3, long j3) {
        this.f4868b.d(i3, j3);
    }

    @Override // Y1.AbstractC0203h
    public final void e(b0 b0Var) {
        this.f4868b.e(b0Var);
    }

    @Override // Y1.AbstractC0203h
    public final void f(long j3) {
        this.f4868b.f(j3);
    }

    @Override // Y1.AbstractC0203h
    public final void g(long j3) {
        this.f4868b.g(j3);
    }

    @Override // Y1.AbstractC0203h
    public final void h() {
        this.f4868b.h();
    }

    @Override // Y1.AbstractC0203h
    public final void i(int i3) {
        this.f4868b.i(i3);
    }

    @Override // Y1.AbstractC0203h
    public final void j(int i3, long j3, long j4) {
        this.f4868b.j(i3, j3, j4);
    }

    @Override // Y1.AbstractC0203h
    public final void k(long j3) {
        this.f4868b.k(j3);
    }

    @Override // Y1.AbstractC0203h
    public final void l(long j3) {
        this.f4868b.l(j3);
    }

    @Override // Y1.AbstractC0203h
    public final void m(m0 m0Var) {
        k kVar = this.f4869c.f4871a;
        boolean e3 = m0Var.e();
        o oVar = kVar.f4850a;
        if (oVar.f4865e != null || oVar.f4866f != null) {
            if (e3) {
                ((AtomicLong) kVar.f4851b.f2207b).getAndIncrement();
            } else {
                ((AtomicLong) kVar.f4851b.f2208c).getAndIncrement();
            }
        }
        this.f4868b.m(m0Var);
    }

    @Override // Y1.AbstractC0203h
    public final void n(C0197b c0197b, b0 b0Var) {
        this.f4868b.n(c0197b, b0Var);
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f4868b, "delegate");
        return X2.toString();
    }
}
