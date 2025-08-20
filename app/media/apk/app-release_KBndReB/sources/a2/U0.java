package a2;

import Y1.AbstractC0201f;
import Y1.C0199d;
import Y1.C0204i;
import Y1.C0206k;
import Y1.C0212q;
import Y1.C0213s;
import Y1.EnumC0207l;
import a.AbstractC0221a;
import b2.C0350f;
import b2.C0351g;
import c1.RunnableC0398p;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class U0 extends Y1.Q implements Y1.D {

    /* renamed from: g0  reason: collision with root package name */
    public static final Logger f2911g0 = Logger.getLogger(U0.class.getName());

    /* renamed from: h0  reason: collision with root package name */
    public static final Pattern f2912h0 = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");

    /* renamed from: i0  reason: collision with root package name */
    public static final Y1.m0 f2913i0;

    /* renamed from: j0  reason: collision with root package name */
    public static final Y1.m0 f2914j0;

    /* renamed from: k0  reason: collision with root package name */
    public static final Y1.m0 f2915k0;

    /* renamed from: l0  reason: collision with root package name */
    public static final C0250a1 f2916l0;
    public static final F0 m0;

    /* renamed from: n0  reason: collision with root package name */
    public static final C0247I f2917n0;

    /* renamed from: A  reason: collision with root package name */
    public M0 f2918A;

    /* renamed from: B  reason: collision with root package name */
    public volatile Y1.L f2919B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f2920C;

    /* renamed from: D  reason: collision with root package name */
    public final HashSet f2921D;

    /* renamed from: E  reason: collision with root package name */
    public LinkedHashSet f2922E;

    /* renamed from: F  reason: collision with root package name */
    public final Object f2923F;

    /* renamed from: G  reason: collision with root package name */
    public final HashSet f2924G;

    /* renamed from: H  reason: collision with root package name */
    public final O f2925H;

    /* renamed from: I  reason: collision with root package name */
    public final L1.m f2926I;

    /* renamed from: J  reason: collision with root package name */
    public final AtomicBoolean f2927J;

    /* renamed from: K  reason: collision with root package name */
    public boolean f2928K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f2929L;
    public volatile boolean M;

    /* renamed from: N  reason: collision with root package name */
    public final CountDownLatch f2930N;

    /* renamed from: O  reason: collision with root package name */
    public final h2 f2931O;

    /* renamed from: P  reason: collision with root package name */
    public final L1.m f2932P;

    /* renamed from: Q  reason: collision with root package name */
    public final C0293p f2933Q;

    /* renamed from: R  reason: collision with root package name */
    public final C0287n f2934R;
    public final Y1.B S;

    /* renamed from: T  reason: collision with root package name */
    public final R0 f2935T;

    /* renamed from: U  reason: collision with root package name */
    public C0250a1 f2936U;

    /* renamed from: V  reason: collision with root package name */
    public boolean f2937V;

    /* renamed from: W  reason: collision with root package name */
    public final boolean f2938W;

    /* renamed from: X  reason: collision with root package name */
    public final j1.c f2939X;

    /* renamed from: Y  reason: collision with root package name */
    public final long f2940Y;

    /* renamed from: Z  reason: collision with root package name */
    public final long f2941Z;

    /* renamed from: a0  reason: collision with root package name */
    public final boolean f2942a0;

    /* renamed from: b0  reason: collision with root package name */
    public final C0204i f2943b0;

    /* renamed from: c0  reason: collision with root package name */
    public final C0288n0 f2944c0;
    public final Y1.E d;

    /* renamed from: d0  reason: collision with root package name */
    public final C0243E f2945d0;

    /* renamed from: e  reason: collision with root package name */
    public final String f2946e;

    /* renamed from: e0  reason: collision with root package name */
    public final G1.e f2947e0;

    /* renamed from: f  reason: collision with root package name */
    public final Y1.i0 f2948f;

    /* renamed from: f0  reason: collision with root package name */
    public int f2949f0;

    /* renamed from: g  reason: collision with root package name */
    public final Y1.e0 f2950g;

    /* renamed from: h  reason: collision with root package name */
    public final j2 f2951h;

    /* renamed from: i  reason: collision with root package name */
    public final C0284m f2952i;

    /* renamed from: j  reason: collision with root package name */
    public final S0 f2953j;

    /* renamed from: k  reason: collision with root package name */
    public final Executor f2954k;

    /* renamed from: l  reason: collision with root package name */
    public final D1.i f2955l;

    /* renamed from: m  reason: collision with root package name */
    public final L0 f2956m;

    /* renamed from: n  reason: collision with root package name */
    public final L0 f2957n;

    /* renamed from: o  reason: collision with root package name */
    public final h2 f2958o;

    /* renamed from: p  reason: collision with root package name */
    public final Y1.s0 f2959p;

    /* renamed from: q  reason: collision with root package name */
    public final C0213s f2960q;

    /* renamed from: r  reason: collision with root package name */
    public final C0206k f2961r;

    /* renamed from: s  reason: collision with root package name */
    public final h2 f2962s;

    /* renamed from: t  reason: collision with root package name */
    public final long f2963t;
    public final C0243E u;

    /* renamed from: v  reason: collision with root package name */
    public final h2 f2964v;

    /* renamed from: w  reason: collision with root package name */
    public final R0 f2965w;

    /* renamed from: x  reason: collision with root package name */
    public final ArrayList f2966x;

    /* renamed from: y  reason: collision with root package name */
    public U1 f2967y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f2968z;

    /* JADX WARN: Type inference failed for: r0v8, types: [a2.F0, java.lang.Object] */
    static {
        Y1.m0 m0Var = Y1.m0.f2532n;
        f2913i0 = m0Var.g("Channel shutdownNow invoked");
        f2914j0 = m0Var.g("Channel shutdown invoked");
        f2915k0 = m0Var.g("Subchannel shutdown invoked");
        f2916l0 = new C0250a1(null, new HashMap(), new HashMap(), null, null, null);
        m0 = new Object();
        f2917n0 = new C0247I(1);
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [G1.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [a2.E, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13, types: [a2.E, java.lang.Object] */
    public U0(V0 v02, C0350f c0350f, h2 h2Var, D1.i iVar, h2 h2Var2, ArrayList arrayList) {
        int i3;
        boolean z3;
        h2 h2Var3 = h2.f3171b;
        Y1.s0 s0Var = new Y1.s0(new I0(this));
        this.f2959p = s0Var;
        ?? obj = new Object();
        obj.f2747b = new ArrayList();
        obj.f2746a = EnumC0207l.d;
        this.u = obj;
        this.f2921D = new HashSet(16, 0.75f);
        this.f2923F = new Object();
        this.f2924G = new HashSet(1, 0.75f);
        this.f2926I = new L1.m(this);
        this.f2927J = new AtomicBoolean(false);
        this.f2930N = new CountDownLatch(1);
        this.f2949f0 = 1;
        this.f2936U = f2916l0;
        this.f2937V = false;
        this.f2939X = new j1.c(15);
        this.f2943b0 = C0212q.d;
        d0.j jVar = new d0.j(this, 13);
        this.f2944c0 = new C0288n0(this, 1);
        ?? obj2 = new Object();
        obj2.f2747b = this;
        this.f2945d0 = obj2;
        String str = v02.f2985f;
        AbstractC0832d.h(str, "target");
        this.f2946e = str;
        Y1.E e3 = new Y1.E("Channel", str, Y1.E.d.incrementAndGet());
        this.d = e3;
        this.f2958o = h2Var3;
        D1.i iVar2 = v02.f2981a;
        AbstractC0832d.h(iVar2, "executorPool");
        this.f2955l = iVar2;
        Executor executor = (Executor) e2.a((d2) iVar2.f393b);
        AbstractC0832d.h(executor, "executor");
        this.f2954k = executor;
        D1.i iVar3 = v02.f2982b;
        AbstractC0832d.h(iVar3, "offloadExecutorPool");
        L0 l02 = new L0(iVar3);
        this.f2957n = l02;
        C0284m c0284m = new C0284m(c0350f, l02);
        this.f2952i = c0284m;
        S0 s02 = new S0(c0350f.d);
        this.f2953j = s02;
        C0293p c0293p = new C0293p(e3, h2Var3.c(), W0.z.l("Channel for '", str, "'"));
        this.f2933Q = c0293p;
        C0287n c0287n = new C0287n(c0293p, h2Var3);
        this.f2934R = c0287n;
        C0315w1 c0315w1 = AbstractC0270h0.f3154m;
        boolean z4 = v02.f2994o;
        this.f2942a0 = z4;
        j2 j2Var = new j2(v02.f2986g);
        this.f2951h = j2Var;
        Y1.i0 i0Var = v02.d;
        this.f2948f = i0Var;
        L1.b bVar = new L1.b(z4, v02.f2990k, v02.f2991l, j2Var);
        C0351g c0351g = (C0351g) v02.f3002x.f4759b;
        int g3 = y.V.g(c0351g.f3497g);
        if (g3 != 0) {
            if (g3 == 1) {
                i3 = 80;
            } else {
                throw new AssertionError(W0.z.p(c0351g.f3497g).concat(" not handled"));
            }
        } else {
            i3 = 443;
        }
        Integer valueOf = Integer.valueOf(i3);
        c0315w1.getClass();
        Y1.e0 e0Var = new Y1.e0(valueOf, c0315w1, s0Var, bVar, s02, c0287n, l02);
        this.f2950g = e0Var;
        c0284m.f3216a.getClass();
        this.f2967y = D(str, i0Var, e0Var, Collections.singleton(InetSocketAddress.class));
        this.f2956m = new L0(iVar);
        O o3 = new O(executor, s0Var);
        this.f2925H = o3;
        o3.b(jVar);
        this.f2964v = h2Var;
        boolean z5 = v02.f2996q;
        this.f2938W = z5;
        R0 r02 = new R0(this, this.f2967y.f());
        this.f2935T = r02;
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            this.f2965w = r02;
            this.f2966x = new ArrayList(v02.f2984e);
            AbstractC0832d.h(h2Var2, "stopwatchSupplier");
            this.f2962s = h2Var2;
            long j3 = v02.f2989j;
            if (j3 == -1) {
                this.f2963t = j3;
            } else {
                if (j3 >= V0.f2974A) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0832d.f(z3, "invalid idleTimeoutMillis %s", j3);
                this.f2963t = v02.f2989j;
            }
            G0 g02 = new G0(this, 5);
            ScheduledExecutorService scheduledExecutorService = c0350f.d;
            E0.i iVar4 = new E0.i();
            ?? obj3 = new Object();
            obj3.f632e = g02;
            obj3.d = s0Var;
            obj3.f631c = scheduledExecutorService;
            obj3.f633f = iVar4;
            iVar4.b();
            this.f2947e0 = obj3;
            C0213s c0213s = v02.f2987h;
            AbstractC0832d.h(c0213s, "decompressorRegistry");
            this.f2960q = c0213s;
            C0206k c0206k = v02.f2988i;
            AbstractC0832d.h(c0206k, "compressorRegistry");
            this.f2961r = c0206k;
            this.f2941Z = v02.f2992m;
            this.f2940Y = v02.f2993n;
            this.f2931O = new h2(14);
            this.f2932P = new L1.m(7);
            Y1.B b3 = v02.f2995p;
            b3.getClass();
            this.S = b3;
            Y1.D d = (Y1.D) b3.f2403a.put(Long.valueOf(a().f2409c), this);
            if (!z5) {
                this.f2937V = true;
            }
        } else if (it.next() == null) {
            AbstractC0832d.h(null, "interceptor");
            throw null;
        } else {
            throw new ClassCastException();
        }
    }

    public static void A(U0 u02) {
        if (!u02.M && u02.f2927J.get() && u02.f2921D.isEmpty() && u02.f2924G.isEmpty()) {
            u02.f2934R.l(2, "Terminated");
            Y1.D d = (Y1.D) u02.S.f2403a.remove(Long.valueOf(u02.a().f2409c));
            D1.i iVar = u02.f2955l;
            e2.b((d2) iVar.f393b, u02.f2954k);
            L0 l02 = u02.f2956m;
            synchronized (l02) {
                Executor executor = l02.f2817b;
                if (executor != null) {
                    e2.b((d2) l02.f2816a.f393b, executor);
                    l02.f2817b = null;
                }
            }
            u02.f2957n.a();
            u02.f2952i.close();
            u02.M = true;
            u02.f2930N.countDown();
        }
    }

    public static U1 D(String str, Y1.i0 i0Var, Y1.e0 e0Var, Collection collection) {
        URI uri;
        Y1.h0 h0Var;
        String str2;
        String str3;
        String str4;
        StringBuilder sb = new StringBuilder();
        X x3 = null;
        try {
            uri = new URI(str);
        } catch (URISyntaxException e3) {
            sb.append(e3.getMessage());
            uri = null;
        }
        if (uri != null) {
            h0Var = i0Var.b(uri.getScheme());
        } else {
            h0Var = null;
        }
        if (h0Var == null && !f2912h0.matcher(str).matches()) {
            try {
                synchronized (i0Var) {
                    str4 = i0Var.f2490a;
                }
                uri = new URI(str4, "", "/" + str, null);
                h0Var = i0Var.b(uri.getScheme());
            } catch (URISyntaxException e4) {
                throw new IllegalArgumentException(e4);
            }
        }
        if (h0Var == null) {
            if (sb.length() > 0) {
                str3 = " (" + ((Object) sb) + ")";
            } else {
                str3 = "";
            }
            throw new IllegalArgumentException(W0.z.l("Could not find a NameResolverProvider for ", str, str3));
        } else if (collection != null && !collection.containsAll(h0Var.a())) {
            throw new IllegalArgumentException("Address types of NameResolver '" + uri.getScheme() + "' for '" + str + "' not supported by transport");
        } else {
            if ("dns".equals(uri.getScheme())) {
                String path = uri.getPath();
                AbstractC0832d.h(path, "targetPath");
                if (path.startsWith("/")) {
                    String substring = path.substring(1);
                    uri.getAuthority();
                    x3 = new X(substring, e0Var, AbstractC0270h0.f3157p, new E0.i(), Y.f3039a);
                } else {
                    throw new IllegalArgumentException(AbstractC0221a.q("the path component (%s) of the target (%s) must start with '/'", path, uri));
                }
            }
            if (x3 != null) {
                h2 h2Var = new h2(7);
                S0 s02 = e0Var.f2477e;
                if (s02 != null) {
                    Y1.s0 s0Var = e0Var.f2476c;
                    return new U1(x3, new C0278k(h2Var, s02, s0Var), s0Var);
                }
                throw new IllegalStateException("ScheduledExecutorService not set in Builder");
            }
            if (sb.length() > 0) {
                str2 = " (" + ((Object) sb) + ")";
            } else {
                str2 = "";
            }
            throw new IllegalArgumentException(W0.z.l("cannot create a NameResolver for ", str, str2));
        }
    }

    public static void y(U0 u02) {
        u02.G(true);
        O o3 = u02.f2925H;
        o3.i(null);
        u02.f2934R.l(2, "Entering IDLE state");
        u02.u.b(EnumC0207l.d);
        Object[] objArr = {u02.f2923F, o3};
        C0288n0 c0288n0 = u02.f2944c0;
        c0288n0.getClass();
        for (int i3 = 0; i3 < 2; i3++) {
            if (((Set) c0288n0.f1a).contains(objArr[i3])) {
                u02.C();
                return;
            }
        }
    }

    public static void z(U0 u02) {
        if (u02.f2928K) {
            Iterator it = u02.f2921D.iterator();
            while (it.hasNext()) {
                C0314w0 c0314w0 = (C0314w0) it.next();
                c0314w0.getClass();
                Y1.m0 m0Var = f2913i0;
                RunnableC0294p0 runnableC0294p0 = new RunnableC0294p0(c0314w0, m0Var, 0);
                Y1.s0 s0Var = c0314w0.f3315k;
                s0Var.execute(runnableC0294p0);
                s0Var.execute(new RunnableC0294p0(c0314w0, m0Var, 1));
            }
            Iterator it2 = u02.f2924G.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                throw new ClassCastException();
            }
        }
    }

    public final void B(boolean z3) {
        ScheduledFuture scheduledFuture;
        G1.e eVar = this.f2947e0;
        eVar.f630b = false;
        if (z3 && (scheduledFuture = (ScheduledFuture) eVar.f634g) != null) {
            scheduledFuture.cancel(false);
            eVar.f634g = null;
        }
    }

    public final void C() {
        this.f2959p.d();
        if (!this.f2927J.get() && !this.f2920C) {
            if (!((Set) this.f2944c0.f1a).isEmpty()) {
                B(false);
            } else {
                E();
            }
            if (this.f2918A != null) {
                return;
            }
            this.f2934R.l(2, "Exiting idle mode");
            M0 m02 = new M0(this);
            j2 j2Var = this.f2951h;
            j2Var.getClass();
            m02.d = new L1.m(j2Var, m02);
            this.f2918A = m02;
            this.f2967y.n(new N0(this, m02, this.f2967y));
            this.f2968z = true;
        }
    }

    public final void E() {
        long j3 = this.f2963t;
        if (j3 == -1) {
            return;
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        G1.e eVar = this.f2947e0;
        eVar.getClass();
        long nanos = timeUnit.toNanos(j3);
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long a3 = ((E0.i) eVar.f633f).a(timeUnit2) + nanos;
        eVar.f630b = true;
        if (a3 - eVar.f629a < 0 || ((ScheduledFuture) eVar.f634g) == null) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) eVar.f634g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            eVar.f634g = ((ScheduledExecutorService) eVar.f631c).schedule(new B1(eVar, 1), nanos, timeUnit2);
        }
        eVar.f629a = a3;
    }

    public final void F() {
        this.f2934R.l(1, "shutdown() called");
        if (!this.f2927J.compareAndSet(false, true)) {
            return;
        }
        G0 g02 = new G0(this, 3);
        Y1.s0 s0Var = this.f2959p;
        s0Var.execute(g02);
        R0 r02 = this.f2935T;
        r02.f2880g.f2959p.execute(new P0(r02, 0));
        s0Var.execute(new G0(this, 0));
    }

    public final void G(boolean z3) {
        boolean z4;
        this.f2959p.d();
        if (z3) {
            AbstractC0832d.l("nameResolver is not started", this.f2968z);
            if (this.f2918A != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            AbstractC0832d.l("lbHelper is null", z4);
        }
        U1 u12 = this.f2967y;
        if (u12 != null) {
            u12.m();
            this.f2968z = false;
            if (z3) {
                String str = this.f2946e;
                Y1.i0 i0Var = this.f2948f;
                Y1.e0 e0Var = this.f2950g;
                this.f2952i.f3216a.getClass();
                this.f2967y = D(str, i0Var, e0Var, Collections.singleton(InetSocketAddress.class));
            } else {
                this.f2967y = null;
            }
        }
        M0 m02 = this.f2918A;
        if (m02 != null) {
            L1.m mVar = m02.d;
            ((Y1.N) mVar.f882c).f();
            mVar.f882c = null;
            this.f2918A = null;
        }
        this.f2919B = null;
    }

    @Override // Y1.D
    public final Y1.E a() {
        return this.d;
    }

    @Override // Y1.AbstractC0200e
    public final AbstractC0201f n(Y1.d0 d0Var, C0199d c0199d) {
        return this.f2965w.n(d0Var, c0199d);
    }

    @Override // Y1.Q
    public final boolean s(long j3, TimeUnit timeUnit) {
        return this.f2930N.await(j3, timeUnit);
    }

    @Override // Y1.Q
    public final void t() {
        this.f2959p.execute(new G0(this, 1));
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.b("logId", this.d.f2409c);
        X2.a(this.f2946e, "target");
        return X2.toString();
    }

    @Override // Y1.Q
    public final EnumC0207l u() {
        EnumC0207l enumC0207l = (EnumC0207l) this.u.f2746a;
        if (enumC0207l != null) {
            if (enumC0207l == EnumC0207l.d) {
                this.f2959p.execute(new G0(this, 2));
            }
            return enumC0207l;
        }
        throw new UnsupportedOperationException("Channel state API is not implemented");
    }

    @Override // Y1.Q
    public final void v(EnumC0207l enumC0207l, RunnableC0398p runnableC0398p) {
        this.f2959p.execute(new Y1.p0(this, runnableC0398p, enumC0207l, 3));
    }

    @Override // Y1.Q
    public final /* bridge */ /* synthetic */ Y1.Q w() {
        F();
        return this;
    }

    @Override // Y1.Q
    public final Y1.Q x() {
        this.f2934R.l(1, "shutdownNow() called");
        F();
        R0 r02 = this.f2935T;
        r02.f2880g.f2959p.execute(new P0(r02, 1));
        this.f2959p.execute(new G0(this, 4));
        return this;
    }
}
