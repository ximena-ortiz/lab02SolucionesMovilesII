package a2;

import Y1.AbstractC0201f;
import Y1.AbstractC0203h;
import Y1.AbstractC0218x;
import Y1.C0199d;
import Y1.C0211p;
import Y1.C0212q;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class Q0 extends AbstractC0201f {

    /* renamed from: o  reason: collision with root package name */
    public static final C0247I f2861o;

    /* renamed from: a  reason: collision with root package name */
    public final ScheduledFuture f2862a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f2863b;

    /* renamed from: c  reason: collision with root package name */
    public final C0211p f2864c;
    public volatile boolean d;

    /* renamed from: e  reason: collision with root package name */
    public AbstractC0218x f2865e;

    /* renamed from: f  reason: collision with root package name */
    public AbstractC0201f f2866f;

    /* renamed from: g  reason: collision with root package name */
    public Y1.m0 f2867g;

    /* renamed from: h  reason: collision with root package name */
    public List f2868h;

    /* renamed from: i  reason: collision with root package name */
    public L f2869i;

    /* renamed from: j  reason: collision with root package name */
    public final C0211p f2870j;

    /* renamed from: k  reason: collision with root package name */
    public final Y1.d0 f2871k;

    /* renamed from: l  reason: collision with root package name */
    public final C0199d f2872l;

    /* renamed from: m  reason: collision with root package name */
    public final long f2873m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ R0 f2874n;

    static {
        Logger.getLogger(Q0.class.getName());
        f2861o = new C0247I(0);
    }

    public Q0(R0 r02, C0211p c0211p, Y1.d0 d0Var, C0199d c0199d) {
        ScheduledFuture<?> schedule;
        this.f2874n = r02;
        U0 u02 = r02.f2880g;
        Logger logger = U0.f2911g0;
        u02.getClass();
        Executor executor = c0199d.f2459b;
        executor = executor == null ? u02.f2954k : executor;
        U0 u03 = r02.f2880g;
        S0 s02 = u03.f2953j;
        this.f2868h = new ArrayList();
        AbstractC0832d.h(executor, "callExecutor");
        this.f2863b = executor;
        AbstractC0832d.h(s02, "scheduler");
        C0211p b3 = C0211p.b();
        this.f2864c = b3;
        b3.getClass();
        C0212q c0212q = c0199d.f2458a;
        if (c0212q == null) {
            schedule = null;
        } else {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long b4 = c0212q.b(timeUnit);
            long abs = Math.abs(b4);
            TimeUnit timeUnit2 = TimeUnit.SECONDS;
            long nanos = abs / timeUnit2.toNanos(1L);
            long abs2 = Math.abs(b4) % timeUnit2.toNanos(1L);
            StringBuilder sb = new StringBuilder();
            if (b4 < 0) {
                sb.append("ClientCall started after CallOptions deadline was exceeded. Deadline has been exceeded for ");
            } else {
                sb.append("Deadline CallOptions will be exceeded in ");
            }
            sb.append(nanos);
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(abs2)));
            sb.append("s. ");
            schedule = s02.f2889a.schedule(new RunnableC0245G(0, this, sb), b4, timeUnit);
        }
        this.f2862a = schedule;
        this.f2870j = c0211p;
        this.f2871k = d0Var;
        this.f2872l = c0199d;
        u03.f2943b0.getClass();
        this.f2873m = System.nanoTime();
    }

    @Override // Y1.AbstractC0201f
    public final void a(String str, Throwable th) {
        Y1.m0 g3;
        Y1.m0 m0Var = Y1.m0.f2524f;
        if (str != null) {
            g3 = m0Var.g(str);
        } else {
            g3 = m0Var.g("Call cancelled without message");
        }
        if (th != null) {
            g3 = g3.f(th);
        }
        f(g3, false);
    }

    @Override // Y1.AbstractC0201f
    public final void b() {
        g(new RunnableC0246H(this, 0));
    }

    @Override // Y1.AbstractC0201f
    public final void c(int i3) {
        if (this.d) {
            this.f2866f.c(i3);
        } else {
            g(new RunnableC0260e(this, i3, 1));
        }
    }

    @Override // Y1.AbstractC0201f
    public final void d(com.google.protobuf.G g3) {
        if (this.d) {
            this.f2866f.d(g3);
        } else {
            g(new RunnableC0245G(2, this, g3));
        }
    }

    @Override // Y1.AbstractC0201f
    public final void e(AbstractC0218x abstractC0218x, Y1.b0 b0Var) {
        boolean z3;
        Y1.m0 m0Var;
        boolean z4;
        if (this.f2865e == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("already started", z3);
        synchronized (this) {
            try {
                this.f2865e = abstractC0218x;
                m0Var = this.f2867g;
                z4 = this.d;
                if (!z4) {
                    L l3 = new L(abstractC0218x);
                    this.f2869i = l3;
                    abstractC0218x = l3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (m0Var != null) {
            this.f2863b.execute(new J(this, abstractC0218x, m0Var));
        } else if (z4) {
            this.f2866f.e(abstractC0218x, b0Var);
        } else {
            g(new Y1.p0(this, abstractC0218x, b0Var, 1));
        }
    }

    public final void f(Y1.m0 m0Var, boolean z3) {
        AbstractC0218x abstractC0218x;
        synchronized (this) {
            try {
                AbstractC0201f abstractC0201f = this.f2866f;
                boolean z4 = true;
                if (abstractC0201f == null) {
                    C0247I c0247i = f2861o;
                    if (abstractC0201f != null) {
                        z4 = false;
                    }
                    AbstractC0832d.k(abstractC0201f, "realCall already set to %s", z4);
                    ScheduledFuture scheduledFuture = this.f2862a;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f2866f = c0247i;
                    abstractC0218x = this.f2865e;
                    this.f2867g = m0Var;
                    z4 = false;
                } else if (z3) {
                    return;
                } else {
                    abstractC0218x = null;
                }
                if (z4) {
                    g(new RunnableC0245G(1, this, m0Var));
                } else {
                    if (abstractC0218x != null) {
                        this.f2863b.execute(new J(this, abstractC0218x, m0Var));
                    }
                    h();
                }
                this.f2874n.f2880g.f2959p.execute(new RunnableC0246H(this, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(Runnable runnable) {
        synchronized (this) {
            try {
                if (!this.d) {
                    this.f2868h.add(runnable);
                } else {
                    runnable.run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
        if (r0.hasNext() == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List r1 = r3.f2868h     // Catch: java.lang.Throwable -> L24
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L26
            r0 = 0
            r3.f2868h = r0     // Catch: java.lang.Throwable -> L24
            r0 = 1
            r3.d = r0     // Catch: java.lang.Throwable -> L24
            a2.L r0 = r3.f2869i     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L23
            java.util.concurrent.Executor r1 = r3.f2863b
            a2.s r2 = new a2.s
            r2.<init>(r3, r0)
            r1.execute(r2)
        L23:
            return
        L24:
            r0 = move-exception
            goto L44
        L26:
            java.util.List r1 = r3.f2868h     // Catch: java.lang.Throwable -> L24
            r3.f2868h = r0     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            java.util.Iterator r0 = r1.iterator()
        L2f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L2f
        L3f:
            r1.clear()
            r0 = r1
            goto L5
        L44:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.Q0.h():void");
    }

    public final void i() {
        boolean z3;
        C0301s c0301s;
        C0211p a3 = this.f2870j.a();
        try {
            C0199d c0199d = this.f2872l;
            D1.i iVar = AbstractC0203h.f2485a;
            this.f2874n.f2880g.f2943b0.getClass();
            AbstractC0201f s2 = this.f2874n.s(this.f2871k, c0199d.c(iVar, Long.valueOf(System.nanoTime() - this.f2873m)));
            synchronized (this) {
                try {
                    AbstractC0201f abstractC0201f = this.f2866f;
                    if (abstractC0201f != null) {
                        c0301s = null;
                    } else {
                        if (abstractC0201f == null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        AbstractC0832d.k(abstractC0201f, "realCall already set to %s", z3);
                        ScheduledFuture scheduledFuture = this.f2862a;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        this.f2866f = s2;
                        c0301s = new C0301s(this, this.f2864c);
                    }
                } finally {
                }
            }
            if (c0301s == null) {
                this.f2874n.f2880g.f2959p.execute(new RunnableC0246H(this, 1));
                return;
            }
            U0 u02 = this.f2874n.f2880g;
            C0199d c0199d2 = this.f2872l;
            u02.getClass();
            Executor executor = c0199d2.f2459b;
            if (executor == null) {
                executor = u02.f2954k;
            }
            executor.execute(new RunnableC0245G(19, this, c0301s));
        } finally {
            this.f2870j.c(a3);
        }
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f2866f, "realCall");
        return X2.toString();
    }
}
