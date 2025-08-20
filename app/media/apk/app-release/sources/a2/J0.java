package a2;

import Y1.AbstractC0203h;
import Y1.C0198c;
import Y1.C0199d;
import Y1.C0204i;
import Y1.C0211p;
import Y1.C0212q;
import Y1.C0213s;
import Y1.InterfaceC0205j;
import f2.C0560a;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class J0 implements InterfaceC0310v {

    /* renamed from: E  reason: collision with root package name */
    public static final Y1.W f2771E;

    /* renamed from: F  reason: collision with root package name */
    public static final Y1.W f2772F;

    /* renamed from: G  reason: collision with root package name */
    public static final Y1.m0 f2773G;

    /* renamed from: H  reason: collision with root package name */
    public static final Random f2774H;

    /* renamed from: A  reason: collision with root package name */
    public final /* synthetic */ Y1.d0 f2775A;

    /* renamed from: B  reason: collision with root package name */
    public final /* synthetic */ C0199d f2776B;

    /* renamed from: C  reason: collision with root package name */
    public final /* synthetic */ C0211p f2777C;

    /* renamed from: D  reason: collision with root package name */
    public final /* synthetic */ C0243E f2778D;

    /* renamed from: a  reason: collision with root package name */
    public final Y1.d0 f2779a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f2780b;

    /* renamed from: c  reason: collision with root package name */
    public final Y1.s0 f2781c;
    public final ScheduledExecutorService d;

    /* renamed from: e  reason: collision with root package name */
    public final Y1.b0 f2782e;

    /* renamed from: f  reason: collision with root package name */
    public final R1 f2783f;

    /* renamed from: g  reason: collision with root package name */
    public final C0276j0 f2784g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f2785h;

    /* renamed from: i  reason: collision with root package name */
    public final Object f2786i;

    /* renamed from: j  reason: collision with root package name */
    public final j1.c f2787j;

    /* renamed from: k  reason: collision with root package name */
    public final long f2788k;

    /* renamed from: l  reason: collision with root package name */
    public final long f2789l;

    /* renamed from: m  reason: collision with root package name */
    public final Q1 f2790m;

    /* renamed from: n  reason: collision with root package name */
    public final j1.c f2791n;

    /* renamed from: o  reason: collision with root package name */
    public volatile M1 f2792o;

    /* renamed from: p  reason: collision with root package name */
    public final AtomicBoolean f2793p;

    /* renamed from: q  reason: collision with root package name */
    public final AtomicInteger f2794q;

    /* renamed from: r  reason: collision with root package name */
    public final AtomicInteger f2795r;

    /* renamed from: s  reason: collision with root package name */
    public A1.b f2796s;

    /* renamed from: t  reason: collision with root package name */
    public long f2797t;
    public InterfaceC0316x u;

    /* renamed from: v  reason: collision with root package name */
    public F.f f2798v;

    /* renamed from: w  reason: collision with root package name */
    public F.f f2799w;

    /* renamed from: x  reason: collision with root package name */
    public long f2800x;

    /* renamed from: y  reason: collision with root package name */
    public Y1.m0 f2801y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f2802z;

    static {
        C0204i c0204i = Y1.b0.d;
        BitSet bitSet = Y1.Y.d;
        f2771E = new Y1.W("grpc-previous-rpc-attempts", c0204i);
        f2772F = new Y1.W("grpc-retry-pushback-ms", c0204i);
        f2773G = Y1.m0.f2524f.g("Stream thrown away because RetriableStream committed");
        f2774H = new Random();
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Thread$UncaughtExceptionHandler, java.lang.Object] */
    public J0(C0243E c0243e, Y1.d0 d0Var, Y1.b0 b0Var, C0199d c0199d, R1 r12, C0276j0 c0276j0, C0211p c0211p) {
        boolean z3;
        this.f2778D = c0243e;
        this.f2775A = d0Var;
        this.f2776B = c0199d;
        this.f2777C = c0211p;
        U0 u02 = (U0) c0243e.f2747b;
        j1.c cVar = u02.f2939X;
        long j3 = u02.f2940Y;
        long j4 = u02.f2941Z;
        Executor executor = c0199d.f2459b;
        executor = executor == null ? u02.f2954k : executor;
        ScheduledExecutorService scheduledExecutorService = u02.f2952i.f3216a.d;
        Q1 q12 = (Q1) c0243e.f2746a;
        this.f2781c = new Y1.s0(new Object());
        this.f2786i = new Object();
        this.f2791n = new j1.c(14);
        this.f2792o = new M1(new ArrayList(8), Collections.emptyList(), null, null, false, false, false, 0);
        this.f2793p = new AtomicBoolean();
        this.f2794q = new AtomicInteger();
        this.f2795r = new AtomicInteger();
        this.f2779a = d0Var;
        this.f2787j = cVar;
        this.f2788k = j3;
        this.f2789l = j4;
        this.f2780b = executor;
        this.d = scheduledExecutorService;
        this.f2782e = b0Var;
        this.f2783f = r12;
        if (r12 != null) {
            this.f2800x = r12.f2882b;
        }
        this.f2784g = c0276j0;
        if (r12 != null && c0276j0 != null) {
            z3 = false;
        } else {
            z3 = true;
        }
        AbstractC0832d.d("Should not provide both retryPolicy and hedgingPolicy", z3);
        this.f2785h = c0276j0 != null;
        this.f2790m = q12;
    }

    public static void n(J0 j02, Integer num) {
        j02.getClass();
        if (num != null) {
            if (num.intValue() < 0) {
                j02.s();
                return;
            }
            synchronized (j02.f2786i) {
                try {
                    F.f fVar = j02.f2799w;
                    if (fVar != null) {
                        fVar.f556a = true;
                        ScheduledFuture scheduledFuture = (ScheduledFuture) fVar.f558c;
                        F.f fVar2 = new F.f(j02.f2786i);
                        j02.f2799w = fVar2;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        fVar2.l(j02.d.schedule(new RunnableC0245G(21, j02, fVar2), num.intValue(), TimeUnit.MILLISECONDS));
                    }
                } finally {
                }
            }
        }
    }

    @Override // a2.InterfaceC0310v
    public final void a(int i3) {
        q(new G1(i3, 1));
    }

    @Override // a2.g2
    public final void b(InterfaceC0205j interfaceC0205j) {
        q(new E1(interfaceC0205j, 0));
    }

    @Override // a2.g2
    public final boolean c() {
        for (P1 p12 : this.f2792o.f2824c) {
            if (p12.f2856a.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // a2.InterfaceC0310v
    public final void d(C0212q c0212q) {
        q(new E1(c0212q, 1));
    }

    @Override // a2.InterfaceC0310v
    public final void e(j1.c cVar) {
        M1 m12;
        synchronized (this.f2786i) {
            cVar.j(this.f2791n, "closed");
            m12 = this.f2792o;
        }
        if (m12.f2826f != null) {
            j1.c cVar2 = new j1.c(14);
            m12.f2826f.f2856a.e(cVar2);
            cVar.j(cVar2, "committed");
            return;
        }
        j1.c cVar3 = new j1.c(14);
        for (P1 p12 : m12.f2824c) {
            j1.c cVar4 = new j1.c(14);
            p12.f2856a.e(cVar4);
            ((ArrayList) cVar3.f5300b).add(String.valueOf(cVar4));
        }
        cVar.j(cVar3, "open");
    }

    @Override // a2.g2
    public final void f(int i3) {
        M1 m12 = this.f2792o;
        if (m12.f2822a) {
            m12.f2826f.f2856a.f(i3);
        } else {
            q(new G1(i3, 2));
        }
    }

    @Override // a2.g2
    public final void flush() {
        M1 m12 = this.f2792o;
        if (m12.f2822a) {
            m12.f2826f.f2856a.flush();
        } else {
            q(new F1(0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [a2.v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10, types: [Y1.b0, java.lang.Object] */
    @Override // a2.InterfaceC0310v
    public final void g(Y1.m0 m0Var) {
        P1 p12;
        P1 p13 = new P1(0);
        p13.f2856a = new Object();
        D1 o3 = o(p13);
        if (o3 != null) {
            synchronized (this.f2786i) {
                this.f2792o = this.f2792o.e(p13);
            }
            o3.run();
            v(m0Var, EnumC0313w.f3302a, new Object());
            return;
        }
        synchronized (this.f2786i) {
            try {
                if (this.f2792o.f2824c.contains(this.f2792o.f2826f)) {
                    p12 = this.f2792o.f2826f;
                } else {
                    this.f2801y = m0Var;
                    p12 = null;
                }
                M1 m12 = this.f2792o;
                this.f2792o = new M1(m12.f2823b, m12.f2824c, m12.d, m12.f2826f, true, m12.f2822a, m12.f2828h, m12.f2825e);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (p12 != null) {
            p12.f2856a.g(m0Var);
        }
    }

    @Override // a2.InterfaceC0310v
    public final void h(int i3) {
        q(new G1(i3, 0));
    }

    @Override // a2.g2
    public final void i() {
        q(new F1(2));
    }

    @Override // a2.InterfaceC0310v
    public final void j() {
        q(new F1(1));
    }

    @Override // a2.g2
    public final void k(C0560a c0560a) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    @Override // a2.InterfaceC0310v
    public final void l(C0213s c0213s) {
        q(new E1(c0213s, 2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
        if (r7 != false) goto L27;
     */
    @Override // a2.InterfaceC0310v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(a2.InterfaceC0316x r7) {
        /*
            r6 = this;
            r6.u = r7
            Y1.m0 r7 = r6.u()
            if (r7 == 0) goto Lc
            r6.g(r7)
            return
        Lc:
            java.lang.Object r7 = r6.f2786i
            monitor-enter(r7)
            a2.M1 r0 = r6.f2792o     // Catch: java.lang.Throwable -> L79
            java.util.List r0 = r0.f2823b     // Catch: java.lang.Throwable -> L79
            a2.L1 r1 = new a2.L1     // Catch: java.lang.Throwable -> L79
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L79
            r0.add(r1)     // Catch: java.lang.Throwable -> L79
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L79
            r7 = 0
            a2.P1 r0 = r6.p(r7, r7)
            if (r0 != 0) goto L24
            return
        L24:
            boolean r1 = r6.f2785h
            if (r1 == 0) goto L75
            java.lang.Object r1 = r6.f2786i
            monitor-enter(r1)
            a2.M1 r2 = r6.f2792o     // Catch: java.lang.Throwable -> L56
            a2.M1 r2 = r2.a(r0)     // Catch: java.lang.Throwable -> L56
            r6.f2792o = r2     // Catch: java.lang.Throwable -> L56
            a2.M1 r2 = r6.f2792o     // Catch: java.lang.Throwable -> L56
            boolean r2 = r6.t(r2)     // Catch: java.lang.Throwable -> L56
            if (r2 == 0) goto L58
            a2.Q1 r2 = r6.f2790m     // Catch: java.lang.Throwable -> L56
            if (r2 == 0) goto L4c
            java.util.concurrent.atomic.AtomicInteger r3 = r2.d     // Catch: java.lang.Throwable -> L56
            int r3 = r3.get()     // Catch: java.lang.Throwable -> L56
            int r2 = r2.f2876b     // Catch: java.lang.Throwable -> L56
            if (r3 <= r2) goto L4a
            r7 = 1
        L4a:
            if (r7 == 0) goto L58
        L4c:
            F.f r7 = new F.f     // Catch: java.lang.Throwable -> L56
            java.lang.Object r2 = r6.f2786i     // Catch: java.lang.Throwable -> L56
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L56
            r6.f2799w = r7     // Catch: java.lang.Throwable -> L56
            goto L59
        L56:
            r7 = move-exception
            goto L73
        L58:
            r7 = 0
        L59:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L56
            if (r7 == 0) goto L75
            java.util.concurrent.ScheduledExecutorService r1 = r6.d
            a2.G r2 = new a2.G
            r3 = 21
            r2.<init>(r3, r6, r7)
            a2.j0 r3 = r6.f2784g
            long r3 = r3.f3189b
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.NANOSECONDS
            java.util.concurrent.ScheduledFuture r1 = r1.schedule(r2, r3, r5)
            r7.l(r1)
            goto L75
        L73:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L56
            throw r7
        L75:
            r6.r(r0)
            return
        L79:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L79
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.J0.m(a2.x):void");
    }

    public final D1 o(P1 p12) {
        boolean z3;
        Collection emptyList;
        boolean z4;
        List list;
        ScheduledFuture scheduledFuture;
        ScheduledFuture scheduledFuture2;
        synchronized (this.f2786i) {
            try {
                if (this.f2792o.f2826f != null) {
                    return null;
                }
                Collection collection = this.f2792o.f2824c;
                M1 m12 = this.f2792o;
                if (m12.f2826f == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0832d.l("Already committed", z3);
                if (m12.f2824c.contains(p12)) {
                    list = null;
                    emptyList = Collections.singleton(p12);
                    z4 = true;
                } else {
                    emptyList = Collections.emptyList();
                    z4 = false;
                    list = m12.f2823b;
                }
                this.f2792o = new M1(list, emptyList, m12.d, p12, m12.f2827g, z4, m12.f2828h, m12.f2825e);
                ((AtomicLong) this.f2787j.f5300b).addAndGet(-this.f2797t);
                F.f fVar = this.f2798v;
                if (fVar != null) {
                    fVar.f556a = true;
                    this.f2798v = null;
                    scheduledFuture = (ScheduledFuture) fVar.f558c;
                } else {
                    scheduledFuture = null;
                }
                F.f fVar2 = this.f2799w;
                if (fVar2 != null) {
                    fVar2.f556a = true;
                    scheduledFuture2 = (ScheduledFuture) fVar2.f558c;
                    this.f2799w = null;
                } else {
                    scheduledFuture2 = null;
                }
                return new D1(this, collection, p12, scheduledFuture, scheduledFuture2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [Y1.b0, java.lang.Object] */
    public final P1 p(int i3, boolean z3) {
        AtomicInteger atomicInteger;
        int i4;
        do {
            atomicInteger = this.f2795r;
            i4 = atomicInteger.get();
            if (i4 < 0) {
                return null;
            }
        } while (!atomicInteger.compareAndSet(i4, i4 + 1));
        P1 p12 = new P1(i3);
        I1 i12 = new I1(new K1(this, p12));
        ?? obj = new Object();
        obj.d(this.f2782e);
        if (i3 > 0) {
            obj.f(f2771E, String.valueOf(i3));
        }
        C0199d c0199d = this.f2776B;
        c0199d.getClass();
        List list = c0199d.f2461e;
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(i12);
        C0198c b3 = C0199d.b(c0199d);
        b3.f2450e = Collections.unmodifiableList(arrayList);
        C0199d c0199d2 = new C0199d(b3);
        AbstractC0203h[] c3 = AbstractC0270h0.c(c0199d2, obj, i3, z3);
        Y1.d0 d0Var = this.f2775A;
        InterfaceC0319y a3 = this.f2778D.a(new C0312v1(d0Var, obj, c0199d2));
        C0211p c0211p = this.f2777C;
        C0211p a4 = c0211p.a();
        try {
            InterfaceC0310v d = a3.d(d0Var, obj, c0199d2, c3);
            c0211p.c(a4);
            p12.f2856a = d;
            return p12;
        } catch (Throwable th) {
            c0211p.c(a4);
            throw th;
        }
    }

    public final void q(J1 j12) {
        Collection<P1> collection;
        synchronized (this.f2786i) {
            try {
                if (!this.f2792o.f2822a) {
                    this.f2792o.f2823b.add(j12);
                }
                collection = this.f2792o.f2824c;
            } catch (Throwable th) {
                throw th;
            }
        }
        for (P1 p12 : collection) {
            j12.a(p12);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0038, code lost:
        if (r1 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003a, code lost:
        r8.f2781c.execute(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003f, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
        if (r2 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0042, code lost:
        r9.f2856a.m(new a2.j2(4, r8, r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004d, code lost:
        r0 = r9.f2856a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0053, code lost:
        if (r8.f2792o.f2826f != r9) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0055, code lost:
        r9 = r8.f2801y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0058, code lost:
        r9 = a2.J0.f2773G;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005a, code lost:
        r0.g(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005d, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008b, code lost:
        r0 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0093, code lost:
        if (r0.hasNext() == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0095, code lost:
        r4 = (a2.J1) r0.next();
        r4.a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a0, code lost:
        if ((r4 instanceof a2.L1) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a2, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a3, code lost:
        r4 = r8.f2792o;
        r5 = r4.f2826f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a7, code lost:
        if (r5 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a9, code lost:
        if (r5 == r9) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ae, code lost:
        if (r4.f2827g == false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(a2.P1 r9) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            r2 = r0
            r3 = r1
        L4:
            java.lang.Object r4 = r8.f2786i
            monitor-enter(r4)
            a2.M1 r5 = r8.f2792o     // Catch: java.lang.Throwable -> L11
            a2.P1 r6 = r5.f2826f     // Catch: java.lang.Throwable -> L11
            if (r6 == 0) goto L14
            if (r6 == r9) goto L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            goto L38
        L11:
            r9 = move-exception
            goto Lb3
        L14:
            boolean r6 = r5.f2827g     // Catch: java.lang.Throwable -> L11
            if (r6 == 0) goto L1a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            goto L38
        L1a:
            java.util.List r6 = r5.f2823b     // Catch: java.lang.Throwable -> L11
            int r6 = r6.size()     // Catch: java.lang.Throwable -> L11
            if (r0 != r6) goto L5e
            a2.M1 r0 = r5.e(r9)     // Catch: java.lang.Throwable -> L11
            r8.f2792o = r0     // Catch: java.lang.Throwable -> L11
            boolean r0 = r8.c()     // Catch: java.lang.Throwable -> L11
            if (r0 != 0) goto L30
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            return
        L30:
            a2.K r1 = new a2.K     // Catch: java.lang.Throwable -> L11
            r0 = 8
            r1.<init>(r8, r0)     // Catch: java.lang.Throwable -> L11
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
        L38:
            if (r1 == 0) goto L40
            Y1.s0 r9 = r8.f2781c
            r9.execute(r1)
            return
        L40:
            if (r2 != 0) goto L4d
            a2.v r0 = r9.f2856a
            a2.j2 r1 = new a2.j2
            r2 = 4
            r1.<init>(r2, r8, r9)
            r0.m(r1)
        L4d:
            a2.v r0 = r9.f2856a
            a2.M1 r1 = r8.f2792o
            a2.P1 r1 = r1.f2826f
            if (r1 != r9) goto L58
            Y1.m0 r9 = r8.f2801y
            goto L5a
        L58:
            Y1.m0 r9 = a2.J0.f2773G
        L5a:
            r0.g(r9)
            return
        L5e:
            boolean r6 = r9.f2857b     // Catch: java.lang.Throwable -> L11
            if (r6 == 0) goto L64
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            return
        L64:
            int r6 = r0 + 128
            java.util.List r7 = r5.f2823b     // Catch: java.lang.Throwable -> L11
            int r7 = r7.size()     // Catch: java.lang.Throwable -> L11
            int r6 = java.lang.Math.min(r6, r7)     // Catch: java.lang.Throwable -> L11
            if (r3 != 0) goto L7e
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L11
            java.util.List r5 = r5.f2823b     // Catch: java.lang.Throwable -> L11
            java.util.List r0 = r5.subList(r0, r6)     // Catch: java.lang.Throwable -> L11
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L11
            goto L8a
        L7e:
            r3.clear()     // Catch: java.lang.Throwable -> L11
            java.util.List r5 = r5.f2823b     // Catch: java.lang.Throwable -> L11
            java.util.List r0 = r5.subList(r0, r6)     // Catch: java.lang.Throwable -> L11
            r3.addAll(r0)     // Catch: java.lang.Throwable -> L11
        L8a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            java.util.Iterator r0 = r3.iterator()
        L8f:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto Lb0
            java.lang.Object r4 = r0.next()
            a2.J1 r4 = (a2.J1) r4
            r4.a(r9)
            boolean r4 = r4 instanceof a2.L1
            if (r4 == 0) goto La3
            r2 = 1
        La3:
            a2.M1 r4 = r8.f2792o
            a2.P1 r5 = r4.f2826f
            if (r5 == 0) goto Lac
            if (r5 == r9) goto Lac
            goto Lb0
        Lac:
            boolean r4 = r4.f2827g
            if (r4 == 0) goto L8f
        Lb0:
            r0 = r6
            goto L4
        Lb3:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.J0.r(a2.P1):void");
    }

    public final void s() {
        ScheduledFuture scheduledFuture;
        synchronized (this.f2786i) {
            try {
                F.f fVar = this.f2799w;
                scheduledFuture = null;
                if (fVar != null) {
                    fVar.f556a = true;
                    this.f2799w = null;
                    scheduledFuture = (ScheduledFuture) fVar.f558c;
                }
                M1 m12 = this.f2792o;
                if (!m12.f2828h) {
                    m12 = new M1(m12.f2823b, m12.f2824c, m12.d, m12.f2826f, m12.f2827g, m12.f2822a, true, m12.f2825e);
                }
                this.f2792o = m12;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    public final boolean t(M1 m12) {
        if (m12.f2826f == null) {
            if (m12.f2825e < this.f2784g.f3188a && !m12.f2828h) {
                return true;
            }
        }
        return false;
    }

    public final Y1.m0 u() {
        L1.m mVar = ((U0) this.f2778D.f2747b).f2926I;
        synchronized (mVar.f881b) {
            try {
                Y1.m0 m0Var = (Y1.m0) mVar.d;
                if (m0Var == null) {
                    ((HashSet) mVar.f882c).add(this);
                    return null;
                }
                return m0Var;
            } finally {
            }
        }
    }

    public final void v(Y1.m0 m0Var, EnumC0313w enumC0313w, Y1.b0 b0Var) {
        this.f2796s = new A1.b(m0Var, enumC0313w, b0Var);
        if (this.f2795r.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            this.f2781c.execute(new RunnableC0248a(this, m0Var, enumC0313w, b0Var, 2));
        }
    }

    public final void w(com.google.protobuf.G g3) {
        M1 m12 = this.f2792o;
        if (m12.f2822a) {
            m12.f2826f.f2856a.k(this.f2779a.e(g3));
        } else {
            q(new H1(this, g3));
        }
    }
}
