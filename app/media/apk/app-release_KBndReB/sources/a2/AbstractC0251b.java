package a2;

import Y1.AbstractC0203h;
import Y1.C0204i;
import Y1.C0213s;
import Y1.InterfaceC0205j;
import b2.C0353i;
import x0.AbstractC0832d;
/* renamed from: a2.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0251b {

    /* renamed from: a  reason: collision with root package name */
    public C0262e1 f3071a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3072b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final j2 f3073c;
    public final C0262e1 d;

    /* renamed from: e  reason: collision with root package name */
    public int f3074e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3075f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3076g;

    /* renamed from: h  reason: collision with root package name */
    public final f2 f3077h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3078i;

    /* renamed from: j  reason: collision with root package name */
    public InterfaceC0316x f3079j;

    /* renamed from: k  reason: collision with root package name */
    public C0213s f3080k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f3081l;

    /* renamed from: m  reason: collision with root package name */
    public RunnableC0248a f3082m;

    /* renamed from: n  reason: collision with root package name */
    public volatile boolean f3083n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f3084o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f3085p;

    public AbstractC0251b(int i3, f2 f2Var, j2 j2Var) {
        AbstractC0832d.h(j2Var, "transportTracer");
        this.f3073c = j2Var;
        C0262e1 c0262e1 = new C0262e1(this, i3, f2Var, j2Var);
        this.d = c0262e1;
        this.f3071a = c0262e1;
        this.f3080k = C0213s.d;
        this.f3081l = false;
        this.f3077h = f2Var;
    }

    public abstract void a(int i3);

    public final void b(Y1.m0 m0Var, EnumC0313w enumC0313w, Y1.b0 b0Var) {
        if (!this.f3078i) {
            this.f3078i = true;
            f2 f2Var = this.f3077h;
            if (f2Var.f3133b.compareAndSet(false, true)) {
                for (AbstractC0203h abstractC0203h : f2Var.f3132a) {
                    abstractC0203h.m(m0Var);
                }
            }
            if (this.f3073c != null) {
                m0Var.e();
            }
            this.f3079j.C(m0Var, enumC0313w, b0Var);
        }
    }

    public abstract void c(boolean z3);

    public final void d(Y1.b0 b0Var) {
        InterfaceC0205j interfaceC0205j;
        AbstractC0832d.l("Received headers on closed stream", !this.f3084o);
        for (AbstractC0203h abstractC0203h : this.f3077h.f3132a) {
            abstractC0203h.b();
        }
        String str = (String) b0Var.c(AbstractC0270h0.f3147f);
        C0204i c0204i = C0204i.f2486b;
        String str2 = (String) b0Var.c(AbstractC0270h0.d);
        if (str2 != null) {
            Y1.r rVar = (Y1.r) this.f3080k.f2563a.get(str2);
            if (rVar != null) {
                interfaceC0205j = rVar.f2557a;
            } else {
                interfaceC0205j = null;
            }
            if (interfaceC0205j == null) {
                ((C0353i) this).n(new Y1.o0(Y1.m0.f2531m.g("Can't find decompressor for ".concat(str2))));
                return;
            } else if (interfaceC0205j != c0204i) {
                C0262e1 c0262e1 = this.f3071a;
                c0262e1.getClass();
                AbstractC0832d.l("Already set full stream decompressor", true);
                c0262e1.f3110e = interfaceC0205j;
            }
        }
        this.f3079j.e(b0Var);
    }

    public final boolean e() {
        boolean z3;
        synchronized (this.f3072b) {
            try {
                if (this.f3075f && this.f3074e < 32768 && !this.f3076g) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } finally {
            }
        }
        return z3;
    }

    public final void f() {
        boolean e3;
        synchronized (this.f3072b) {
            e3 = e();
        }
        if (e3) {
            this.f3079j.f();
        }
    }

    public final void g(Y1.m0 m0Var, EnumC0313w enumC0313w, boolean z3, Y1.b0 b0Var) {
        boolean z4;
        AbstractC0832d.h(m0Var, "status");
        if (this.f3084o && !z3) {
            return;
        }
        this.f3084o = true;
        this.f3085p = m0Var.e();
        synchronized (this.f3072b) {
            this.f3076g = true;
        }
        if (this.f3081l) {
            this.f3082m = null;
            b(m0Var, enumC0313w, b0Var);
            return;
        }
        this.f3082m = new RunnableC0248a(this, m0Var, enumC0313w, b0Var, 0);
        if (z3) {
            this.f3071a.close();
            return;
        }
        C0262e1 c0262e1 = this.f3071a;
        if (!c0262e1.d()) {
            if (c0262e1.f3117n.f2724c == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                c0262e1.close();
            } else {
                c0262e1.f3122s = true;
            }
        }
    }

    public final void h(Y1.m0 m0Var, boolean z3, Y1.b0 b0Var) {
        g(m0Var, EnumC0313w.f3302a, z3, b0Var);
    }
}
