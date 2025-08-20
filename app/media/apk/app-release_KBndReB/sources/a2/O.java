package a2;

import Y1.AbstractC0203h;
import Y1.C0199d;
import Y1.C0211p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class O implements InterfaceC0256c1 {

    /* renamed from: c  reason: collision with root package name */
    public final Executor f2840c;
    public final Y1.s0 d;

    /* renamed from: e  reason: collision with root package name */
    public M f2841e;

    /* renamed from: f  reason: collision with root package name */
    public M f2842f;

    /* renamed from: g  reason: collision with root package name */
    public M f2843g;

    /* renamed from: h  reason: collision with root package name */
    public d0.j f2844h;

    /* renamed from: j  reason: collision with root package name */
    public Y1.m0 f2846j;

    /* renamed from: k  reason: collision with root package name */
    public Y1.L f2847k;

    /* renamed from: l  reason: collision with root package name */
    public long f2848l;

    /* renamed from: a  reason: collision with root package name */
    public final Y1.E f2838a = Y1.E.a(O.class, null);

    /* renamed from: b  reason: collision with root package name */
    public final Object f2839b = new Object();

    /* renamed from: i  reason: collision with root package name */
    public Collection f2845i = new LinkedHashSet();

    public O(Executor executor, Y1.s0 s0Var) {
        this.f2840c = executor;
        this.d = s0Var;
    }

    @Override // Y1.D
    public final Y1.E a() {
        return this.f2838a;
    }

    @Override // a2.InterfaceC0256c1
    public final Runnable b(InterfaceC0253b1 interfaceC0253b1) {
        d0.j jVar = (d0.j) interfaceC0253b1;
        this.f2844h = jVar;
        this.f2841e = new M(jVar, 0);
        this.f2842f = new M(jVar, 1);
        this.f2843g = new M(jVar, 2);
        return null;
    }

    @Override // a2.InterfaceC0256c1
    public final void c(Y1.m0 m0Var) {
        Collection<N> collection;
        M m3;
        e(m0Var);
        synchronized (this.f2839b) {
            try {
                collection = this.f2845i;
                m3 = this.f2843g;
                this.f2843g = null;
                if (!collection.isEmpty()) {
                    this.f2845i = Collections.emptyList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (m3 != null) {
            for (N n3 : collection) {
                Q r3 = n3.r(new C0249a0(m0Var, EnumC0313w.f3303b, n3.f2831l));
                if (r3 != null) {
                    r3.run();
                }
            }
            this.d.execute(m3);
        }
    }

    @Override // a2.InterfaceC0319y
    public final InterfaceC0310v d(Y1.d0 d0Var, Y1.b0 b0Var, C0199d c0199d, AbstractC0203h[] abstractC0203hArr) {
        InterfaceC0310v c0249a0;
        try {
            C0312v1 c0312v1 = new C0312v1(d0Var, b0Var, c0199d);
            Y1.L l3 = null;
            long j3 = -1;
            while (true) {
                synchronized (this.f2839b) {
                    Y1.m0 m0Var = this.f2846j;
                    if (m0Var != null) {
                        c0249a0 = new C0249a0(m0Var, EnumC0313w.f3302a, abstractC0203hArr);
                        break;
                    }
                    Y1.L l4 = this.f2847k;
                    if (l4 == null) {
                        c0249a0 = g(c0312v1, abstractC0203hArr);
                        break;
                    } else if (l3 != null && j3 == this.f2848l) {
                        c0249a0 = g(c0312v1, abstractC0203hArr);
                        break;
                    } else {
                        j3 = this.f2848l;
                        InterfaceC0319y f3 = AbstractC0270h0.f(l4.a(c0312v1), Boolean.TRUE.equals(c0199d.f2462f));
                        if (f3 != null) {
                            c0249a0 = f3.d(c0312v1.f3301c, c0312v1.f3300b, c0312v1.f3299a, abstractC0203hArr);
                            break;
                        }
                        l3 = l4;
                    }
                }
            }
            return c0249a0;
        } finally {
            this.d.a();
        }
    }

    @Override // a2.InterfaceC0256c1
    public final void e(Y1.m0 m0Var) {
        M m3;
        synchronized (this.f2839b) {
            try {
                if (this.f2846j != null) {
                    return;
                }
                this.f2846j = m0Var;
                this.d.b(new RunnableC0245G(5, this, m0Var));
                if (!h() && (m3 = this.f2843g) != null) {
                    this.d.b(m3);
                    this.f2843g = null;
                }
                this.d.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final N g(C0312v1 c0312v1, AbstractC0203h[] abstractC0203hArr) {
        int size;
        N n3 = new N(this, c0312v1, abstractC0203hArr);
        this.f2845i.add(n3);
        synchronized (this.f2839b) {
            size = this.f2845i.size();
        }
        if (size == 1) {
            this.d.b(this.f2841e);
        }
        for (AbstractC0203h abstractC0203h : abstractC0203hArr) {
            abstractC0203h.a();
        }
        return n3;
    }

    public final boolean h() {
        boolean z3;
        synchronized (this.f2839b) {
            z3 = !this.f2845i.isEmpty();
        }
        return z3;
    }

    public final void i(Y1.L l3) {
        M m3;
        synchronized (this.f2839b) {
            this.f2847k = l3;
            this.f2848l++;
            if (l3 != null && h()) {
                ArrayList arrayList = new ArrayList(this.f2845i);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    N n3 = (N) it.next();
                    Y1.J a3 = l3.a(n3.f2829j);
                    C0199d c0199d = n3.f2829j.f3299a;
                    InterfaceC0319y f3 = AbstractC0270h0.f(a3, Boolean.TRUE.equals(c0199d.f2462f));
                    if (f3 != null) {
                        Executor executor = this.f2840c;
                        Executor executor2 = c0199d.f2459b;
                        if (executor2 != null) {
                            executor = executor2;
                        }
                        C0211p c0211p = n3.f2830k;
                        C0211p a4 = c0211p.a();
                        try {
                            C0312v1 c0312v1 = n3.f2829j;
                            InterfaceC0310v d = f3.d(c0312v1.f3301c, c0312v1.f3300b, c0312v1.f3299a, n3.f2831l);
                            c0211p.c(a4);
                            Q r3 = n3.r(d);
                            if (r3 != null) {
                                executor.execute(r3);
                            }
                            arrayList2.add(n3);
                        } catch (Throwable th) {
                            c0211p.c(a4);
                            throw th;
                        }
                    }
                }
                synchronized (this.f2839b) {
                    try {
                        if (!h()) {
                            return;
                        }
                        this.f2845i.removeAll(arrayList2);
                        if (this.f2845i.isEmpty()) {
                            this.f2845i = new LinkedHashSet();
                        }
                        if (!h()) {
                            this.d.b(this.f2842f);
                            if (this.f2846j != null && (m3 = this.f2843g) != null) {
                                this.d.b(m3);
                                this.f2843g = null;
                            }
                        }
                        this.d.a();
                    } finally {
                    }
                }
            }
        }
    }
}
