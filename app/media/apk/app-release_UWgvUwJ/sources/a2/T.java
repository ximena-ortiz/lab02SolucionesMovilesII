package a2;

import Y1.C0212q;
import Y1.C0213s;
import Y1.InterfaceC0205j;
import f2.C0560a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public class T implements InterfaceC0310v {

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f2891a;

    /* renamed from: b  reason: collision with root package name */
    public InterfaceC0316x f2892b;

    /* renamed from: c  reason: collision with root package name */
    public InterfaceC0310v f2893c;
    public Y1.m0 d;

    /* renamed from: f  reason: collision with root package name */
    public S f2895f;

    /* renamed from: g  reason: collision with root package name */
    public long f2896g;

    /* renamed from: h  reason: collision with root package name */
    public long f2897h;

    /* renamed from: e  reason: collision with root package name */
    public List f2894e = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public ArrayList f2898i = new ArrayList();

    @Override // a2.InterfaceC0310v
    public final void a(int i3) {
        boolean z3;
        if (this.f2892b == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("May only be called before start", z3);
        this.f2898i.add(new P(this, i3, 2));
    }

    @Override // a2.g2
    public final void b(InterfaceC0205j interfaceC0205j) {
        boolean z3;
        if (this.f2892b == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("May only be called before start", z3);
        this.f2898i.add(new RunnableC0245G(6, this, interfaceC0205j));
    }

    @Override // a2.g2
    public final boolean c() {
        if (this.f2891a) {
            return this.f2893c.c();
        }
        return false;
    }

    @Override // a2.InterfaceC0310v
    public final void d(C0212q c0212q) {
        boolean z3;
        if (this.f2892b == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("May only be called before start", z3);
        this.f2898i.add(new RunnableC0245G(8, this, c0212q));
    }

    @Override // a2.InterfaceC0310v
    public void e(j1.c cVar) {
        synchronized (this) {
            try {
                if (this.f2892b == null) {
                    return;
                }
                if (this.f2893c != null) {
                    cVar.j(Long.valueOf(this.f2897h - this.f2896g), "buffered_nanos");
                    this.f2893c.e(cVar);
                } else {
                    cVar.j(Long.valueOf(System.nanoTime() - this.f2896g), "buffered_nanos");
                    ((ArrayList) cVar.f5300b).add("waiting_for_connection");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a2.g2
    public final void f(int i3) {
        boolean z3;
        if (this.f2892b != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("May only be called after start", z3);
        if (this.f2891a) {
            this.f2893c.f(i3);
        } else {
            n(new P(this, i3, 0));
        }
    }

    @Override // a2.g2
    public final void flush() {
        boolean z3;
        if (this.f2892b != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("May only be called after start", z3);
        if (this.f2891a) {
            this.f2893c.flush();
        } else {
            n(new Q(this, 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [Y1.b0, java.lang.Object] */
    @Override // a2.InterfaceC0310v
    public void g(Y1.m0 m0Var) {
        boolean z3;
        boolean z4 = false;
        boolean z5 = true;
        if (this.f2892b != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("May only be called after start", z3);
        AbstractC0832d.h(m0Var, "reason");
        synchronized (this) {
            try {
                InterfaceC0310v interfaceC0310v = this.f2893c;
                if (interfaceC0310v == null) {
                    C0277j1 c0277j1 = C0277j1.f3191a;
                    if (interfaceC0310v != null) {
                        z5 = false;
                    }
                    AbstractC0832d.k(interfaceC0310v, "realStream already set to %s", z5);
                    this.f2893c = c0277j1;
                    this.f2897h = System.nanoTime();
                    this.d = m0Var;
                } else {
                    z4 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z4) {
            n(new RunnableC0245G(10, this, m0Var));
            return;
        }
        o();
        q(m0Var);
        this.f2892b.C(m0Var, EnumC0313w.f3302a, new Object());
    }

    @Override // a2.InterfaceC0310v
    public final void h(int i3) {
        boolean z3;
        if (this.f2892b == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("May only be called before start", z3);
        this.f2898i.add(new P(this, i3, 1));
    }

    @Override // a2.g2
    public final void i() {
        boolean z3;
        if (this.f2892b == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("May only be called before start", z3);
        this.f2898i.add(new Q(this, 0));
    }

    @Override // a2.InterfaceC0310v
    public final void j() {
        boolean z3;
        if (this.f2892b != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("May only be called after start", z3);
        n(new Q(this, 3));
    }

    @Override // a2.g2
    public final void k(C0560a c0560a) {
        boolean z3;
        if (this.f2892b != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("May only be called after start", z3);
        if (this.f2891a) {
            this.f2893c.k(c0560a);
        } else {
            n(new RunnableC0245G(9, this, c0560a));
        }
    }

    @Override // a2.InterfaceC0310v
    public final void l(C0213s c0213s) {
        boolean z3;
        if (this.f2892b == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("May only be called before start", z3);
        AbstractC0832d.h(c0213s, "decompressorRegistry");
        this.f2898i.add(new RunnableC0245G(7, this, c0213s));
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [Y1.b0, java.lang.Object] */
    @Override // a2.InterfaceC0310v
    public final void m(InterfaceC0316x interfaceC0316x) {
        boolean z3;
        Y1.m0 m0Var;
        boolean z4;
        S s2;
        AbstractC0832d.h(interfaceC0316x, "listener");
        if (this.f2892b == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("already started", z3);
        synchronized (this) {
            try {
                m0Var = this.d;
                z4 = this.f2891a;
                s2 = interfaceC0316x;
                if (!z4) {
                    S s3 = new S(interfaceC0316x);
                    this.f2895f = s3;
                    s2 = s3;
                }
                this.f2892b = s2;
                this.f2896g = System.nanoTime();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (m0Var != null) {
            s2.C(m0Var, EnumC0313w.f3302a, new Object());
        } else if (z4) {
            p(s2);
        }
    }

    public final void n(Runnable runnable) {
        boolean z3;
        if (this.f2892b != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("May only be called after start", z3);
        synchronized (this) {
            try {
                if (!this.f2891a) {
                    this.f2894e.add(runnable);
                } else {
                    runnable.run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
        if (r0.hasNext() == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List r1 = r3.f2894e     // Catch: java.lang.Throwable -> L1d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L1f
            r0 = 0
            r3.f2894e = r0     // Catch: java.lang.Throwable -> L1d
            r0 = 1
            r3.f2891a = r0     // Catch: java.lang.Throwable -> L1d
            a2.S r0 = r3.f2895f     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1c
            r0.b()
        L1c:
            return
        L1d:
            r0 = move-exception
            goto L3d
        L1f:
            java.util.List r1 = r3.f2894e     // Catch: java.lang.Throwable -> L1d
            r3.f2894e = r0     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            java.util.Iterator r0 = r1.iterator()
        L28:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L38
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L28
        L38:
            r1.clear()
            r0 = r1
            goto L5
        L3d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.T.o():void");
    }

    public final void p(InterfaceC0316x interfaceC0316x) {
        Iterator it = this.f2898i.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f2898i = null;
        this.f2893c.m(interfaceC0316x);
    }

    public final Q r(InterfaceC0310v interfaceC0310v) {
        boolean z3;
        synchronized (this) {
            try {
                if (this.f2893c != null) {
                    return null;
                }
                AbstractC0832d.h(interfaceC0310v, "stream");
                InterfaceC0310v interfaceC0310v2 = this.f2893c;
                if (interfaceC0310v2 == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0832d.k(interfaceC0310v2, "realStream already set to %s", z3);
                this.f2893c = interfaceC0310v;
                this.f2897h = System.nanoTime();
                InterfaceC0316x interfaceC0316x = this.f2892b;
                if (interfaceC0316x == null) {
                    this.f2894e = null;
                    this.f2891a = true;
                }
                if (interfaceC0316x == null) {
                    return null;
                }
                p(interfaceC0316x);
                return new Q(this, 1);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q(Y1.m0 m0Var) {
    }
}
