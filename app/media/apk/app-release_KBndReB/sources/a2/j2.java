package a2;

import e0.C0545i;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class j2 implements InterfaceC0316x {
    public static final h2 d = new h2(18);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3192a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3193b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f3194c;

    public /* synthetic */ j2(int i3, Object obj, Object obj2) {
        this.f3192a = i3;
        this.f3194c = obj;
        this.f3193b = obj2;
    }

    @Override // a2.InterfaceC0316x
    public void C(Y1.m0 m0Var, EnumC0313w enumC0313w, Y1.b0 b0Var) {
        boolean z3;
        boolean z4;
        E0.i iVar;
        J0 j02;
        F.f fVar;
        boolean z5;
        switch (this.f3192a) {
            case 2:
                L1.m mVar = ((C0299r0) this.f3194c).f3263b.f3267b;
                if (m0Var.e()) {
                    ((E0) mVar.d).e();
                } else {
                    ((E0) mVar.f883g).e();
                }
                ((InterfaceC0316x) this.f3193b).C(m0Var, enumC0313w, b0Var);
                return;
            default:
                synchronized (((J0) this.f3194c).f2786i) {
                    J0 j03 = (J0) this.f3194c;
                    j03.f2792o = j03.f2792o.d((P1) this.f3193b);
                    ((ArrayList) ((J0) this.f3194c).f2791n.f5300b).add(String.valueOf(m0Var.f2535a));
                }
                if (((J0) this.f3194c).f2795r.decrementAndGet() == Integer.MIN_VALUE) {
                    ((J0) this.f3194c).f2781c.execute(new O1(this, 0));
                    return;
                }
                P1 p12 = (P1) this.f3193b;
                if (p12.f2858c) {
                    J0 j04 = (J0) this.f3194c;
                    D1 o3 = j04.o(p12);
                    if (o3 != null) {
                        j04.f2780b.execute(o3);
                    }
                    if (((J0) this.f3194c).f2792o.f2826f == ((P1) this.f3193b)) {
                        ((J0) this.f3194c).v(m0Var, enumC0313w, b0Var);
                        return;
                    }
                    return;
                }
                EnumC0313w enumC0313w2 = EnumC0313w.d;
                if (enumC0313w == enumC0313w2 && ((J0) this.f3194c).f2794q.incrementAndGet() > 1000) {
                    J0 j05 = (J0) this.f3194c;
                    D1 o4 = j05.o((P1) this.f3193b);
                    if (o4 != null) {
                        j05.f2780b.execute(o4);
                    }
                    if (((J0) this.f3194c).f2792o.f2826f == ((P1) this.f3193b)) {
                        ((J0) this.f3194c).v(Y1.m0.f2531m.g("Too many transparent retries. Might be a bug in gRPC").f(new Y1.o0(m0Var)), enumC0313w, b0Var);
                        return;
                    }
                    return;
                }
                if (((J0) this.f3194c).f2792o.f2826f == null) {
                    boolean z6 = true;
                    if (enumC0313w != enumC0313w2 && (enumC0313w != EnumC0313w.f3303b || !((J0) this.f3194c).f2793p.compareAndSet(false, true))) {
                        if (enumC0313w == EnumC0313w.f3304c) {
                            J0 j06 = (J0) this.f3194c;
                            if (j06.f2785h) {
                                j06.s();
                            }
                        } else {
                            ((J0) this.f3194c).f2793p.set(true);
                            J0 j07 = (J0) this.f3194c;
                            Integer num = null;
                            if (j07.f2785h) {
                                String str = (String) b0Var.c(J0.f2772F);
                                if (str != null) {
                                    try {
                                        num = Integer.valueOf(str);
                                    } catch (NumberFormatException unused) {
                                        num = -1;
                                    }
                                }
                                J0 j08 = (J0) this.f3194c;
                                boolean contains = j08.f2784g.f3190c.contains(m0Var.f2535a);
                                if (j08.f2790m != null && (contains || (num != null && num.intValue() < 0))) {
                                    z5 = !j08.f2790m.a();
                                } else {
                                    z5 = false;
                                }
                                if (contains && !z5 && !m0Var.e() && num != null && num.intValue() > 0) {
                                    num = 0;
                                }
                                if (!contains || z5) {
                                    z6 = false;
                                }
                                if (z6) {
                                    J0.n((J0) this.f3194c, num);
                                }
                                synchronized (((J0) this.f3194c).f2786i) {
                                    try {
                                        J0 j09 = (J0) this.f3194c;
                                        j09.f2792o = j09.f2792o.b((P1) this.f3193b);
                                        if (z6) {
                                            J0 j010 = (J0) this.f3194c;
                                            if (!j010.t(j010.f2792o)) {
                                                if (!((J0) this.f3194c).f2792o.d.isEmpty()) {
                                                }
                                            }
                                            return;
                                        }
                                    } finally {
                                    }
                                }
                            } else {
                                R1 r12 = j07.f2783f;
                                long j3 = 0;
                                if (r12 == null) {
                                    iVar = new E0.i(0L, false);
                                } else {
                                    boolean contains2 = r12.f2885f.contains(m0Var.f2535a);
                                    String str2 = (String) b0Var.c(J0.f2772F);
                                    if (str2 != null) {
                                        try {
                                            num = Integer.valueOf(str2);
                                        } catch (NumberFormatException unused2) {
                                            num = -1;
                                        }
                                    }
                                    if (j07.f2790m != null && (contains2 || (num != null && num.intValue() < 0))) {
                                        z3 = !j07.f2790m.a();
                                    } else {
                                        z3 = false;
                                    }
                                    if (j07.f2783f.f2881a > ((P1) this.f3193b).d + 1 && !z3) {
                                        if (num == null) {
                                            if (contains2) {
                                                j3 = (long) (J0.f2774H.nextDouble() * j07.f2800x);
                                                R1 r13 = j07.f2783f;
                                                j07.f2800x = Math.min((long) (j07.f2800x * r13.d), r13.f2883c);
                                                z4 = true;
                                            }
                                        } else if (num.intValue() >= 0) {
                                            j3 = TimeUnit.MILLISECONDS.toNanos(num.intValue());
                                            j07.f2800x = j07.f2783f.f2882b;
                                            z4 = true;
                                        }
                                        iVar = new E0.i(j3, z4);
                                    }
                                    z4 = false;
                                    iVar = new E0.i(j3, z4);
                                }
                                if (iVar.f497b) {
                                    P1 p3 = ((J0) this.f3194c).p(((P1) this.f3193b).d + 1, false);
                                    if (p3 != null) {
                                        synchronized (((J0) this.f3194c).f2786i) {
                                            j02 = (J0) this.f3194c;
                                            fVar = new F.f(j02.f2786i);
                                            j02.f2798v = fVar;
                                        }
                                        fVar.l(j02.d.schedule(new N1(this, p3, 0), iVar.f498c, TimeUnit.NANOSECONDS));
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    } else {
                        P1 p4 = ((J0) this.f3194c).p(((P1) this.f3193b).d, true);
                        if (p4 != null) {
                            J0 j011 = (J0) this.f3194c;
                            if (j011.f2785h) {
                                synchronized (j011.f2786i) {
                                    J0 j012 = (J0) this.f3194c;
                                    j012.f2792o = j012.f2792o.c((P1) this.f3193b, p4);
                                }
                            }
                            ((J0) this.f3194c).f2780b.execute(new N1(this, p4, 1));
                            return;
                        }
                        return;
                    }
                }
                J0 j013 = (J0) this.f3194c;
                D1 o5 = j013.o((P1) this.f3193b);
                if (o5 != null) {
                    j013.f2780b.execute(o5);
                }
                if (((J0) this.f3194c).f2792o.f2826f == ((P1) this.f3193b)) {
                    ((J0) this.f3194c).v(m0Var, enumC0313w, b0Var);
                    return;
                }
                return;
        }
    }

    @Override // a2.InterfaceC0316x
    public void e(Y1.b0 b0Var) {
        AtomicInteger atomicInteger;
        int i3;
        int i4;
        switch (this.f3192a) {
            case 2:
                ((InterfaceC0316x) this.f3193b).e(b0Var);
                return;
            default:
                if (((P1) this.f3193b).d > 0) {
                    Y1.W w3 = J0.f2771E;
                    b0Var.a(w3);
                    b0Var.f(w3, String.valueOf(((P1) this.f3193b).d));
                }
                J0 j02 = (J0) this.f3194c;
                Y1.W w4 = J0.f2771E;
                D1 o3 = j02.o((P1) this.f3193b);
                if (o3 != null) {
                    j02.f2780b.execute(o3);
                }
                if (((J0) this.f3194c).f2792o.f2826f == ((P1) this.f3193b)) {
                    Q1 q12 = ((J0) this.f3194c).f2790m;
                    if (q12 != null) {
                        do {
                            atomicInteger = q12.d;
                            i3 = atomicInteger.get();
                            i4 = q12.f2875a;
                            if (i3 == i4) {
                            }
                        } while (!atomicInteger.compareAndSet(i3, Math.min(q12.f2877c + i3, i4)));
                    }
                    ((J0) this.f3194c).f2781c.execute(new RunnableC0245G(22, this, b0Var));
                    return;
                }
                return;
        }
    }

    @Override // a2.InterfaceC0316x
    public void f() {
        switch (this.f3192a) {
            case 2:
                ((InterfaceC0316x) this.f3193b).f();
                return;
            default:
                J0 j02 = (J0) this.f3194c;
                if (j02.c()) {
                    j02.f2781c.execute(new O1(this, 1));
                    return;
                }
                return;
        }
    }

    @Override // a2.InterfaceC0316x
    public void p(C0545i c0545i) {
        boolean z3;
        switch (this.f3192a) {
            case 2:
                ((InterfaceC0316x) this.f3193b).p(c0545i);
                return;
            default:
                M1 m12 = ((J0) this.f3194c).f2792o;
                if (m12.f2826f != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0832d.l("Headers should be received prior to messages.", z3);
                if (m12.f2826f != ((P1) this.f3193b)) {
                    Logger logger = AbstractC0270h0.f3143a;
                    while (true) {
                        InputStream x3 = c0545i.x();
                        if (x3 != null) {
                            AbstractC0270h0.b(x3);
                        } else {
                            return;
                        }
                    }
                } else {
                    ((J0) this.f3194c).f2781c.execute(new RunnableC0245G(23, this, c0545i));
                    return;
                }
        }
    }

    public String toString() {
        switch (this.f3192a) {
            case 2:
                E0.f X2 = AbstractC0708h.X(this);
                X2.a((InterfaceC0316x) this.f3193b, "delegate");
                return X2.toString();
            default:
                return super.toString();
        }
    }

    public j2() {
        this.f3192a = 0;
        h2 h2Var = h2.f3171b;
        this.f3194c = b2.n();
        this.f3193b = h2Var;
    }

    public j2(String str) {
        this.f3192a = 1;
        Y1.P b3 = Y1.P.b();
        AbstractC0832d.h(b3, "registry");
        this.f3193b = b3;
        AbstractC0832d.h(str, "defaultPolicy");
        this.f3194c = str;
    }
}
