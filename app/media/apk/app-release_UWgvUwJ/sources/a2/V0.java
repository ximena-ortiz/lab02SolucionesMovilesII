package a2;

import Y1.AbstractC0200e;
import Y1.AbstractC0218x;
import Y1.C0204i;
import Y1.C0206k;
import Y1.C0213s;
import b2.C0350f;
import b2.C0351g;
import e0.C0545i;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class V0 extends Y1.S {

    /* renamed from: E  reason: collision with root package name */
    public static final Method f2978E;

    /* renamed from: a  reason: collision with root package name */
    public final D1.i f2981a;

    /* renamed from: b  reason: collision with root package name */
    public final D1.i f2982b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f2983c;
    public final Y1.i0 d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f2984e;

    /* renamed from: f  reason: collision with root package name */
    public final String f2985f;

    /* renamed from: g  reason: collision with root package name */
    public final String f2986g;

    /* renamed from: h  reason: collision with root package name */
    public final C0213s f2987h;

    /* renamed from: i  reason: collision with root package name */
    public final C0206k f2988i;

    /* renamed from: j  reason: collision with root package name */
    public final long f2989j;

    /* renamed from: k  reason: collision with root package name */
    public final int f2990k;

    /* renamed from: l  reason: collision with root package name */
    public final int f2991l;

    /* renamed from: m  reason: collision with root package name */
    public final long f2992m;

    /* renamed from: n  reason: collision with root package name */
    public final long f2993n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f2994o;

    /* renamed from: p  reason: collision with root package name */
    public final Y1.B f2995p;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f2996q;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f2997r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f2998s;

    /* renamed from: t  reason: collision with root package name */
    public final boolean f2999t;
    public final boolean u;

    /* renamed from: v  reason: collision with root package name */
    public final boolean f3000v;

    /* renamed from: w  reason: collision with root package name */
    public final j1.c f3001w;

    /* renamed from: x  reason: collision with root package name */
    public final C0545i f3002x;

    /* renamed from: y  reason: collision with root package name */
    public static final Logger f2979y = Logger.getLogger(V0.class.getName());

    /* renamed from: z  reason: collision with root package name */
    public static final long f2980z = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: A  reason: collision with root package name */
    public static final long f2974A = TimeUnit.SECONDS.toMillis(1);

    /* renamed from: B  reason: collision with root package name */
    public static final D1.i f2975B = new D1.i(AbstractC0270h0.f3157p, 16);

    /* renamed from: C  reason: collision with root package name */
    public static final C0213s f2976C = C0213s.d;

    /* renamed from: D  reason: collision with root package name */
    public static final C0206k f2977D = C0206k.f2496b;

    static {
        Method method;
        try {
            Class<?> cls = Class.forName("io.grpc.census.InternalCensusStatsAccessor");
            Class<?> cls2 = Boolean.TYPE;
            method = cls.getDeclaredMethod("getClientInterceptor", cls2, cls2, cls2, cls2);
        } catch (ClassNotFoundException e3) {
            f2979y.log(Level.FINE, "Unable to apply census stats", (Throwable) e3);
            method = null;
            f2978E = method;
        } catch (NoSuchMethodException e4) {
            f2979y.log(Level.FINE, "Unable to apply census stats", (Throwable) e4);
            method = null;
            f2978E = method;
        }
        f2978E = method;
    }

    public V0(String str, j1.c cVar, C0545i c0545i) {
        Y1.i0 i0Var;
        D1.i iVar = f2975B;
        this.f2981a = iVar;
        this.f2982b = iVar;
        this.f2983c = new ArrayList();
        Logger logger = Y1.i0.d;
        synchronized (Y1.i0.class) {
            try {
                if (Y1.i0.f2489e == null) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        boolean z3 = Y.f3039a;
                        arrayList.add(Y.class);
                    } catch (ClassNotFoundException e3) {
                        Y1.i0.d.log(Level.FINE, "Unable to find DNS NameResolver", (Throwable) e3);
                    }
                    List<Y1.h0> k3 = AbstractC0200e.k(Y1.h0.class, Collections.unmodifiableList(arrayList), Y1.h0.class.getClassLoader(), new C0204i(9));
                    if (k3.isEmpty()) {
                        Y1.i0.d.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                    }
                    Y1.i0.f2489e = new Y1.i0();
                    for (Y1.h0 h0Var : k3) {
                        Logger logger2 = Y1.i0.d;
                        logger2.fine("Service loader found " + h0Var);
                        Y1.i0.f2489e.a(h0Var);
                    }
                    Y1.i0.f2489e.c();
                }
                i0Var = Y1.i0.f2489e;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.d = i0Var;
        this.f2984e = new ArrayList();
        this.f2986g = "pick_first";
        this.f2987h = f2976C;
        this.f2988i = f2977D;
        this.f2989j = f2980z;
        this.f2990k = 5;
        this.f2991l = 5;
        this.f2992m = 16777216L;
        this.f2993n = 1048576L;
        this.f2994o = true;
        this.f2995p = Y1.B.f2402e;
        this.f2996q = true;
        this.f2997r = true;
        this.f2998s = true;
        this.f2999t = true;
        this.u = true;
        this.f3000v = true;
        AbstractC0832d.h(str, "target");
        this.f2985f = str;
        this.f3001w = cVar;
        this.f3002x = c0545i;
    }

    @Override // Y1.S
    public final Y1.Q a() {
        boolean z3;
        SSLSocketFactory sSLSocketFactory;
        Method method;
        C0351g c0351g = (C0351g) this.f3001w.f5300b;
        if (c0351g.f3498h != Long.MAX_VALUE) {
            z3 = true;
        } else {
            z3 = false;
        }
        int g3 = y.V.g(c0351g.f3497g);
        if (g3 != 0) {
            if (g3 == 1) {
                sSLSocketFactory = null;
            } else {
                throw new RuntimeException("Unknown negotiation type: ".concat(W0.z.p(c0351g.f3497g)));
            }
        } else {
            try {
                if (c0351g.f3495e == null) {
                    c0351g.f3495e = SSLContext.getInstance("Default", c2.j.d.f3841a).getSocketFactory();
                }
                sSLSocketFactory = c0351g.f3495e;
            } catch (GeneralSecurityException e3) {
                throw new RuntimeException("TLS Provider failure", e3);
            }
        }
        C0350f c0350f = new C0350f(c0351g.f3494c, c0351g.d, sSLSocketFactory, c0351g.f3496f, c0351g.f3501k, z3, c0351g.f3498h, c0351g.f3499i, c0351g.f3500j, c0351g.f3502l, c0351g.f3493b);
        h2 h2Var = new h2(7);
        D1.i iVar = new D1.i(AbstractC0270h0.f3157p, 16);
        h2 h2Var2 = AbstractC0270h0.f3159r;
        ArrayList arrayList = new ArrayList(this.f2983c);
        synchronized (AbstractC0218x.class) {
        }
        if (this.f2997r && (method = f2978E) != null) {
            try {
                if (method.invoke(null, Boolean.valueOf(this.f2998s), Boolean.valueOf(this.f2999t), Boolean.FALSE, Boolean.valueOf(this.u)) != null) {
                    throw new ClassCastException();
                }
            } catch (IllegalAccessException e4) {
                f2979y.log(Level.FINE, "Unable to apply census stats", (Throwable) e4);
            } catch (InvocationTargetException e5) {
                f2979y.log(Level.FINE, "Unable to apply census stats", (Throwable) e5);
            }
        }
        if (this.f3000v) {
            try {
                if (Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getClientInterceptor", null).invoke(null, null) != null) {
                    throw new ClassCastException();
                }
            } catch (ClassNotFoundException e6) {
                f2979y.log(Level.FINE, "Unable to apply census stats", (Throwable) e6);
            } catch (IllegalAccessException e7) {
                f2979y.log(Level.FINE, "Unable to apply census stats", (Throwable) e7);
            } catch (NoSuchMethodException e8) {
                f2979y.log(Level.FINE, "Unable to apply census stats", (Throwable) e8);
            } catch (InvocationTargetException e9) {
                f2979y.log(Level.FINE, "Unable to apply census stats", (Throwable) e9);
            }
        }
        return new X0(new U0(this, c0350f, h2Var, iVar, h2Var2, arrayList));
    }
}
