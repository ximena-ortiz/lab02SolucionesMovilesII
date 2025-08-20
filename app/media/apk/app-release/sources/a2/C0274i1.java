package a2;

import Y1.AbstractC0203h;
import Y1.C0199d;
import Y1.C0211p;
import e0.C0545i;
import x0.AbstractC0832d;
/* renamed from: a2.i1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0274i1 {

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC0319y f3176a;

    /* renamed from: b  reason: collision with root package name */
    public final Y1.d0 f3177b;

    /* renamed from: c  reason: collision with root package name */
    public final Y1.b0 f3178c;
    public final C0199d d;

    /* renamed from: f  reason: collision with root package name */
    public final C0545i f3180f;

    /* renamed from: g  reason: collision with root package name */
    public final AbstractC0203h[] f3181g;

    /* renamed from: i  reason: collision with root package name */
    public InterfaceC0310v f3183i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3184j;

    /* renamed from: k  reason: collision with root package name */
    public T f3185k;

    /* renamed from: h  reason: collision with root package name */
    public final Object f3182h = new Object();

    /* renamed from: e  reason: collision with root package name */
    public final C0211p f3179e = C0211p.b();

    public C0274i1(InterfaceC0319y interfaceC0319y, Y1.d0 d0Var, Y1.b0 b0Var, C0199d c0199d, C0545i c0545i, AbstractC0203h[] abstractC0203hArr) {
        this.f3176a = interfaceC0319y;
        this.f3177b = d0Var;
        this.f3178c = b0Var;
        this.d = c0199d;
        this.f3180f = c0545i;
        this.f3181g = abstractC0203hArr;
    }

    public final void a(Y1.m0 m0Var) {
        AbstractC0832d.d("Cannot fail with OK status", !m0Var.e());
        AbstractC0832d.l("apply() or fail() already called", !this.f3184j);
        b(new C0249a0(AbstractC0270h0.h(m0Var), EnumC0313w.f3302a, this.f3181g));
    }

    public final void b(InterfaceC0310v interfaceC0310v) {
        boolean z3;
        boolean z4 = true;
        AbstractC0832d.l("already finalized", !this.f3184j);
        this.f3184j = true;
        synchronized (this.f3182h) {
            try {
                if (this.f3183i == null) {
                    this.f3183i = interfaceC0310v;
                    z3 = true;
                } else {
                    z3 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z3) {
            C0281l c0281l = (C0281l) this.f3180f.f4759b;
            if (c0281l.f3206b.decrementAndGet() == 0) {
                C0281l.h(c0281l);
                return;
            }
            return;
        }
        if (this.f3185k == null) {
            z4 = false;
        }
        AbstractC0832d.l("delayedStream is null", z4);
        Q r3 = this.f3185k.r(interfaceC0310v);
        if (r3 != null) {
            r3.run();
        }
        C0281l c0281l2 = (C0281l) this.f3180f.f4759b;
        if (c0281l2.f3206b.decrementAndGet() == 0) {
            C0281l.h(c0281l2);
        }
    }
}
