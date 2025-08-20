package a2;

import W1.C0173z;
import Y1.AbstractC0200e;
import Y1.AbstractC0218x;
import Y1.C0208m;
import Y1.C0214t;
import Y1.EnumC0207l;
import a.AbstractC0221a;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* renamed from: a2.p1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0295p1 extends Y1.N {

    /* renamed from: o  reason: collision with root package name */
    public static final Logger f3243o = Logger.getLogger(C0295p1.class.getName());

    /* renamed from: f  reason: collision with root package name */
    public final AbstractC0200e f3244f;

    /* renamed from: h  reason: collision with root package name */
    public C0305t0 f3246h;

    /* renamed from: k  reason: collision with root package name */
    public C0173z f3249k;

    /* renamed from: l  reason: collision with root package name */
    public EnumC0207l f3250l;

    /* renamed from: m  reason: collision with root package name */
    public EnumC0207l f3251m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f3252n;

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f3245g = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    public int f3247i = 0;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3248j = true;

    public C0295p1(AbstractC0200e abstractC0200e) {
        boolean z3 = false;
        EnumC0207l enumC0207l = EnumC0207l.d;
        this.f3250l = enumC0207l;
        this.f3251m = enumC0207l;
        Logger logger = AbstractC0270h0.f3143a;
        String str = System.getenv("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS");
        str = str == null ? System.getProperty("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS") : str;
        if (!AbstractC0221a.o(str) && Boolean.parseBoolean(str)) {
            z3 = true;
        }
        this.f3252n = z3;
        this.f3244f = abstractC0200e;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012c A[LOOP:1: B:49:0x0126->B:51:0x012c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0142  */
    /* JADX WARN: Type inference failed for: r0v12, types: [a2.t0, java.lang.Object] */
    @Override // Y1.N
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Y1.m0 a(Y1.K r7) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.C0295p1.a(Y1.K):Y1.m0");
    }

    @Override // Y1.N
    public final void c(Y1.m0 m0Var) {
        HashMap hashMap = this.f3245g;
        for (C0292o1 c0292o1 : hashMap.values()) {
            c0292o1.f3234a.m();
        }
        hashMap.clear();
        i(EnumC0207l.f2500c, new C0286m1(Y1.J.a(m0Var)));
    }

    @Override // Y1.N
    public final void e() {
        int i3;
        final AbstractC0218x g3;
        C0305t0 c0305t0 = this.f3246h;
        if (c0305t0 != null && c0305t0.c() && this.f3250l != EnumC0207l.f2501e) {
            SocketAddress a3 = this.f3246h.a();
            HashMap hashMap = this.f3245g;
            boolean containsKey = hashMap.containsKey(a3);
            Logger logger = f3243o;
            if (containsKey) {
                g3 = ((C0292o1) hashMap.get(a3)).f3234a;
            } else {
                C0283l1 c0283l1 = new C0283l1(this);
                Y1.I d = Y1.I.d();
                C0214t[] c0214tArr = {new C0214t(a3)};
                n1.C.h(1, "arraySize");
                long j3 = 1 + 5 + 0;
                if (j3 > 2147483647L) {
                    i3 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                } else if (j3 < -2147483648L) {
                    i3 = Integer.MIN_VALUE;
                } else {
                    i3 = (int) j3;
                }
                ArrayList arrayList = new ArrayList(i3);
                Collections.addAll(arrayList, c0214tArr);
                d.e(arrayList);
                d.a(c0283l1);
                g3 = this.f3244f.g(d.b());
                if (g3 != null) {
                    C0292o1 c0292o1 = new C0292o1(g3, c0283l1);
                    c0283l1.f3214b = c0292o1;
                    hashMap.put(a3, c0292o1);
                    if (g3.c().f2442a.get(Y1.N.d) == null) {
                        c0283l1.f3213a = C0208m.a(EnumC0207l.f2499b);
                    }
                    g3.o(new Y1.M() { // from class: a2.k1
                        @Override // Y1.M
                        public final void a(C0208m c0208m) {
                            AbstractC0218x abstractC0218x;
                            int i4;
                            int i5;
                            C0295p1 c0295p1 = C0295p1.this;
                            c0295p1.getClass();
                            EnumC0207l enumC0207l = c0208m.f2521a;
                            HashMap hashMap2 = c0295p1.f3245g;
                            AbstractC0218x abstractC0218x2 = g3;
                            C0292o1 c0292o12 = (C0292o1) hashMap2.get((SocketAddress) abstractC0218x2.a().f2568a.get(0));
                            if (c0292o12 != null && (abstractC0218x = c0292o12.f3234a) == abstractC0218x2 && enumC0207l != EnumC0207l.f2501e) {
                                EnumC0207l enumC0207l2 = EnumC0207l.d;
                                AbstractC0200e abstractC0200e = c0295p1.f3244f;
                                if (enumC0207l == enumC0207l2) {
                                    abstractC0200e.q();
                                }
                                C0292o1.a(c0292o12, enumC0207l);
                                EnumC0207l enumC0207l3 = c0295p1.f3250l;
                                EnumC0207l enumC0207l4 = EnumC0207l.f2500c;
                                EnumC0207l enumC0207l5 = EnumC0207l.f2498a;
                                if (enumC0207l3 == enumC0207l4 || c0295p1.f3251m == enumC0207l4) {
                                    if (enumC0207l != enumC0207l5) {
                                        if (enumC0207l == enumC0207l2) {
                                            c0295p1.e();
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                int ordinal = enumC0207l.ordinal();
                                if (ordinal != 0) {
                                    if (ordinal != 1) {
                                        if (ordinal != 2) {
                                            if (ordinal == 3) {
                                                C0305t0 c0305t02 = c0295p1.f3246h;
                                                c0305t02.f3274b = 0;
                                                c0305t02.f3275c = 0;
                                                c0295p1.f3250l = enumC0207l2;
                                                c0295p1.i(enumC0207l2, new C0289n1(c0295p1, c0295p1));
                                                return;
                                            }
                                            throw new IllegalArgumentException("Unsupported state:" + enumC0207l);
                                        }
                                        if (c0295p1.f3246h.c() && ((C0292o1) hashMap2.get(c0295p1.f3246h.a())).f3234a == abstractC0218x2 && c0295p1.f3246h.b()) {
                                            c0295p1.g();
                                            c0295p1.e();
                                        }
                                        C0305t0 c0305t03 = c0295p1.f3246h;
                                        if (c0305t03 != null && !c0305t03.c()) {
                                            int size = hashMap2.size();
                                            List list = (List) c0295p1.f3246h.f3273a;
                                            if (list != null) {
                                                i4 = list.size();
                                            } else {
                                                i4 = 0;
                                            }
                                            if (size >= i4) {
                                                for (C0292o1 c0292o13 : hashMap2.values()) {
                                                    if (!c0292o13.d) {
                                                        return;
                                                    }
                                                }
                                                c0295p1.f3250l = enumC0207l4;
                                                c0295p1.i(enumC0207l4, new C0286m1(Y1.J.a(c0208m.f2522b)));
                                                int i6 = c0295p1.f3247i + 1;
                                                c0295p1.f3247i = i6;
                                                List list2 = (List) c0295p1.f3246h.f3273a;
                                                if (list2 != null) {
                                                    i5 = list2.size();
                                                } else {
                                                    i5 = 0;
                                                }
                                                if (i6 >= i5 || c0295p1.f3248j) {
                                                    c0295p1.f3248j = false;
                                                    c0295p1.f3247i = 0;
                                                    abstractC0200e.q();
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    c0295p1.g();
                                    for (C0292o1 c0292o14 : hashMap2.values()) {
                                        if (!c0292o14.f3234a.equals(abstractC0218x)) {
                                            c0292o14.f3234a.m();
                                        }
                                    }
                                    hashMap2.clear();
                                    EnumC0207l enumC0207l6 = EnumC0207l.f2499b;
                                    C0292o1.a(c0292o12, enumC0207l6);
                                    hashMap2.put((SocketAddress) abstractC0218x.a().f2568a.get(0), c0292o12);
                                    c0295p1.f3246h.e((SocketAddress) abstractC0218x2.a().f2568a.get(0));
                                    c0295p1.f3250l = enumC0207l6;
                                    c0295p1.j(c0292o12);
                                    return;
                                }
                                c0295p1.f3250l = enumC0207l5;
                                c0295p1.i(enumC0207l5, new C0286m1(Y1.J.f2417e));
                            }
                        }
                    });
                } else {
                    logger.warning("Was not able to create subchannel for " + a3);
                    throw new IllegalStateException("Can't create subchannel");
                }
            }
            int ordinal = ((C0292o1) hashMap.get(a3)).f3235b.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal == 3) {
                            g3.l();
                            C0292o1.a((C0292o1) hashMap.get(a3), EnumC0207l.f2498a);
                            h();
                            return;
                        }
                        return;
                    }
                    this.f3246h.b();
                    e();
                    return;
                }
                logger.warning("Requesting a connection even though we have a READY subchannel");
            } else if (this.f3252n) {
                h();
            } else {
                g3.l();
            }
        }
    }

    @Override // Y1.N
    public final void f() {
        Level level = Level.FINE;
        HashMap hashMap = this.f3245g;
        f3243o.log(level, "Shutting down, currently have {} subchannels created", Integer.valueOf(hashMap.size()));
        EnumC0207l enumC0207l = EnumC0207l.f2501e;
        this.f3250l = enumC0207l;
        this.f3251m = enumC0207l;
        g();
        for (C0292o1 c0292o1 : hashMap.values()) {
            c0292o1.f3234a.m();
        }
        hashMap.clear();
    }

    public final void g() {
        C0173z c0173z = this.f3249k;
        if (c0173z != null) {
            c0173z.k();
            this.f3249k = null;
        }
    }

    public final void h() {
        if (this.f3252n) {
            C0173z c0173z = this.f3249k;
            if (c0173z != null) {
                Y1.r0 r0Var = (Y1.r0) c0173z.f2207b;
                if (!r0Var.f2561c && !r0Var.f2560b) {
                    return;
                }
            }
            AbstractC0200e abstractC0200e = this.f3244f;
            this.f3249k = abstractC0200e.j().c(new K(this, 6), 250L, TimeUnit.MILLISECONDS, abstractC0200e.i());
        }
    }

    public final void i(EnumC0207l enumC0207l, Y1.L l3) {
        if (enumC0207l == this.f3251m && (enumC0207l == EnumC0207l.d || enumC0207l == EnumC0207l.f2498a)) {
            return;
        }
        this.f3251m = enumC0207l;
        this.f3244f.r(enumC0207l, l3);
    }

    public final void j(C0292o1 c0292o1) {
        EnumC0207l enumC0207l = c0292o1.f3235b;
        EnumC0207l enumC0207l2 = EnumC0207l.f2499b;
        if (enumC0207l != enumC0207l2) {
            return;
        }
        C0208m c0208m = c0292o1.f3236c.f3213a;
        EnumC0207l enumC0207l3 = c0208m.f2521a;
        if (enumC0207l3 == enumC0207l2) {
            i(enumC0207l2, new H0(Y1.J.b(c0292o1.f3234a, null)));
            return;
        }
        EnumC0207l enumC0207l4 = EnumC0207l.f2500c;
        if (enumC0207l3 == enumC0207l4) {
            i(enumC0207l4, new C0286m1(Y1.J.a(c0208m.f2522b)));
        } else if (this.f3251m != enumC0207l4) {
            i(enumC0207l3, new C0286m1(Y1.J.f2417e));
        }
    }
}
