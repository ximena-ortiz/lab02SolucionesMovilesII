package a2;

import Y1.AbstractC0203h;
import Y1.C0199d;
import c1.C0392j;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import e0.C0545i;
import java.util.concurrent.atomic.AtomicInteger;
import x0.AbstractC0832d;
/* renamed from: a2.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0281l extends AbstractC0255c0 {

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC0241C f3205a;

    /* renamed from: c  reason: collision with root package name */
    public volatile Y1.m0 f3207c;
    public Y1.m0 d;

    /* renamed from: e  reason: collision with root package name */
    public Y1.m0 f3208e;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0284m f3210g;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicInteger f3206b = new AtomicInteger(-2147483647);

    /* renamed from: f  reason: collision with root package name */
    public final C0545i f3209f = new C0545i(this, 14);

    public C0281l(C0284m c0284m, InterfaceC0241C interfaceC0241C, String str) {
        this.f3210g = c0284m;
        AbstractC0832d.h(interfaceC0241C, "delegate");
        this.f3205a = interfaceC0241C;
    }

    public static void h(C0281l c0281l) {
        synchronized (c0281l) {
            try {
                if (c0281l.f3206b.get() == 0) {
                    Y1.m0 m0Var = c0281l.d;
                    Y1.m0 m0Var2 = c0281l.f3208e;
                    c0281l.d = null;
                    c0281l.f3208e = null;
                    if (m0Var != null) {
                        super.e(m0Var);
                    }
                    if (m0Var2 != null) {
                        super.c(m0Var2);
                    }
                }
            } finally {
            }
        }
    }

    @Override // a2.AbstractC0255c0, a2.InterfaceC0256c1
    public final void c(Y1.m0 m0Var) {
        AbstractC0832d.h(m0Var, "status");
        synchronized (this) {
            try {
                if (this.f3206b.get() < 0) {
                    this.f3207c = m0Var;
                    this.f3206b.addAndGet(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
                } else if (this.f3208e != null) {
                    return;
                }
                if (this.f3206b.get() != 0) {
                    this.f3208e = m0Var;
                } else {
                    super.c(m0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a2.InterfaceC0319y
    public final InterfaceC0310v d(Y1.d0 d0Var, Y1.b0 b0Var, C0199d c0199d, AbstractC0203h[] abstractC0203hArr) {
        T t2;
        C0392j c0392j = c0199d.f2460c;
        if (c0392j == null) {
            this.f3210g.getClass();
            c0392j = null;
        } else {
            this.f3210g.getClass();
        }
        if (c0392j != null) {
            C0274i1 c0274i1 = new C0274i1(this.f3205a, d0Var, b0Var, c0199d, this.f3209f, abstractC0203hArr);
            if (this.f3206b.incrementAndGet() > 0) {
                C0281l c0281l = (C0281l) this.f3209f.f4759b;
                if (c0281l.f3206b.decrementAndGet() == 0) {
                    h(c0281l);
                }
                return new C0249a0(this.f3207c, abstractC0203hArr);
            }
            try {
                L0 l02 = this.f3210g.f3217b;
                Task P2 = c0392j.f3732a.P();
                Task P3 = c0392j.f3733b.P();
                Tasks.whenAll(P2, P3).addOnCompleteListener(d1.m.f4666b, new T0.E(P2, c0274i1, P3, 3));
            } catch (Throwable th) {
                c0274i1.a(Y1.m0.f2528j.g("Credentials should use fail() instead of throwing exceptions").f(th));
            }
            synchronized (c0274i1.f3182h) {
                try {
                    InterfaceC0310v interfaceC0310v = c0274i1.f3183i;
                    t2 = interfaceC0310v;
                    if (interfaceC0310v == null) {
                        T t3 = new T();
                        c0274i1.f3185k = t3;
                        c0274i1.f3183i = t3;
                    }
                } finally {
                }
            }
            return t2;
        } else if (this.f3206b.get() >= 0) {
            return new C0249a0(this.f3207c, abstractC0203hArr);
        } else {
            return this.f3205a.d(d0Var, b0Var, c0199d, abstractC0203hArr);
        }
    }

    @Override // a2.AbstractC0255c0, a2.InterfaceC0256c1
    public final void e(Y1.m0 m0Var) {
        AbstractC0832d.h(m0Var, "status");
        synchronized (this) {
            try {
                if (this.f3206b.get() < 0) {
                    this.f3207c = m0Var;
                    this.f3206b.addAndGet(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
                    if (this.f3206b.get() != 0) {
                        this.d = m0Var;
                    } else {
                        super.e(m0Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a2.AbstractC0255c0
    public final InterfaceC0241C g() {
        return this.f3205a;
    }
}
