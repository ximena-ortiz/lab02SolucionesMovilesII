package a2;

import Y1.AbstractC0200e;
import Y1.AbstractC0218x;
import Y1.C0214t;
import a.AbstractC0221a;
import java.io.IOException;
import java.io.StringReader;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import o1.C0696a;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class X extends AbstractC0218x {

    /* renamed from: s  reason: collision with root package name */
    public static final Logger f3013s;

    /* renamed from: t  reason: collision with root package name */
    public static final Set f3014t;
    public static final boolean u;

    /* renamed from: v  reason: collision with root package name */
    public static final boolean f3015v;

    /* renamed from: w  reason: collision with root package name */
    public static final boolean f3016w;

    /* renamed from: x  reason: collision with root package name */
    public static String f3017x;

    /* renamed from: a  reason: collision with root package name */
    public final C0315w1 f3018a;

    /* renamed from: b  reason: collision with root package name */
    public final Random f3019b = new Random();

    /* renamed from: c  reason: collision with root package name */
    public volatile U f3020c = U.f2909a;
    public final AtomicReference d = new AtomicReference();

    /* renamed from: e  reason: collision with root package name */
    public final String f3021e;

    /* renamed from: f  reason: collision with root package name */
    public final String f3022f;

    /* renamed from: g  reason: collision with root package name */
    public final int f3023g;

    /* renamed from: h  reason: collision with root package name */
    public final h2 f3024h;

    /* renamed from: i  reason: collision with root package name */
    public final long f3025i;

    /* renamed from: j  reason: collision with root package name */
    public final Y1.s0 f3026j;

    /* renamed from: k  reason: collision with root package name */
    public final E0.i f3027k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f3028l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f3029m;

    /* renamed from: n  reason: collision with root package name */
    public Executor f3030n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f3031o;

    /* renamed from: p  reason: collision with root package name */
    public final L1.b f3032p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f3033q;

    /* renamed from: r  reason: collision with root package name */
    public AbstractC0200e f3034r;

    static {
        Logger logger = Logger.getLogger(X.class.getName());
        f3013s = logger;
        f3014t = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        u = Boolean.parseBoolean(property);
        f3015v = Boolean.parseBoolean(property2);
        f3016w = Boolean.parseBoolean(property3);
        try {
            try {
                try {
                    if (Class.forName("a2.x0", true, X.class.getClassLoader()).asSubclass(W.class).getConstructor(null).newInstance(null) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (Exception e3) {
                    logger.log(Level.FINE, "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e3);
                }
            } catch (Exception e4) {
                logger.log(Level.FINE, "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e4);
            }
        } catch (ClassCastException e5) {
            logger.log(Level.FINE, "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e5);
        } catch (ClassNotFoundException e6) {
            logger.log(Level.FINE, "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e6);
        }
    }

    public X(String str, Y1.e0 e0Var, h2 h2Var, E0.i iVar, boolean z3) {
        boolean z4;
        AbstractC0832d.h(e0Var, "args");
        this.f3024h = h2Var;
        AbstractC0832d.h(str, "name");
        URI create = URI.create("//".concat(str));
        if (create.getHost() != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        AbstractC0832d.c(str, "Invalid DNS name: %s", z4);
        String authority = create.getAuthority();
        if (authority != null) {
            this.f3021e = authority;
            this.f3022f = create.getHost();
            if (create.getPort() == -1) {
                this.f3023g = e0Var.f2474a;
            } else {
                this.f3023g = create.getPort();
            }
            C0315w1 c0315w1 = e0Var.f2475b;
            AbstractC0832d.h(c0315w1, "proxyDetector");
            this.f3018a = c0315w1;
            long j3 = 0;
            if (!z3) {
                String property = System.getProperty("networkaddress.cache.ttl");
                long j4 = 30;
                if (property != null) {
                    try {
                        j4 = Long.parseLong(property);
                    } catch (NumberFormatException unused) {
                        f3013s.log(Level.WARNING, "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
                    }
                }
                if (j4 > 0) {
                    j3 = TimeUnit.SECONDS.toNanos(j4);
                } else {
                    j3 = j4;
                }
            }
            this.f3025i = j3;
            this.f3027k = iVar;
            Y1.s0 s0Var = e0Var.f2476c;
            AbstractC0832d.h(s0Var, "syncContext");
            this.f3026j = s0Var;
            L0 l02 = e0Var.f2479g;
            this.f3030n = l02;
            this.f3031o = l02 == null;
            L1.b bVar = e0Var.d;
            AbstractC0832d.h(bVar, "serviceConfigParser");
            this.f3032p = bVar;
            return;
        }
        throw new NullPointerException(AbstractC0221a.q("nameUri (%s) doesn't have an authority", create));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map r(java.util.Map r8, java.util.Random r9, java.lang.String r10) {
        /*
            r0 = 0
            r1 = 1
            java.util.Set r2 = r8.entrySet()
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L26
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.util.Set r5 = a2.X.f3014t
            boolean r4 = r5.contains(r4)
            java.lang.String r5 = "Bad key: %s"
            n0.AbstractC0644a.O(r3, r5, r4)
            goto La
        L26:
            java.lang.String r2 = "clientLanguage"
            java.util.List r2 = a2.AbstractC0323z0.d(r8, r2)
            r3 = 0
            if (r2 == 0) goto L4f
            boolean r4 = r2.isEmpty()
            if (r4 != 0) goto L4f
            java.util.Iterator r2 = r2.iterator()
        L39:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L4e
            java.lang.Object r4 = r2.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = "java"
            boolean r4 = r5.equalsIgnoreCase(r4)
            if (r4 == 0) goto L39
            goto L4f
        L4e:
            return r3
        L4f:
            java.lang.String r2 = "percentage"
            java.lang.Double r2 = a2.AbstractC0323z0.e(r8, r2)
            if (r2 == 0) goto L70
            int r4 = r2.intValue()
            r5 = 100
            if (r4 < 0) goto L63
            if (r4 > r5) goto L63
            r6 = r1
            goto L64
        L63:
            r6 = r0
        L64:
            java.lang.String r7 = "Bad percentage: %s"
            n0.AbstractC0644a.O(r2, r7, r6)
            int r9 = r9.nextInt(r5)
            if (r9 < r4) goto L70
            return r3
        L70:
            java.lang.String r9 = "clientHostname"
            java.util.List r9 = a2.AbstractC0323z0.d(r8, r9)
            if (r9 == 0) goto L96
            boolean r2 = r9.isEmpty()
            if (r2 != 0) goto L96
            java.util.Iterator r9 = r9.iterator()
        L82:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L95
            java.lang.Object r2 = r9.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = r2.equals(r10)
            if (r2 == 0) goto L82
            goto L96
        L95:
            return r3
        L96:
            java.lang.String r9 = "serviceConfig"
            java.util.Map r10 = a2.AbstractC0323z0.g(r8, r9)
            if (r10 == 0) goto L9f
            return r10
        L9f:
            B2.w r10 = new B2.w
            java.lang.String r2 = "key '%s' missing in '%s'"
            r3 = 2
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r0] = r8
            r3[r1] = r9
            java.lang.String r8 = java.lang.String.format(r2, r3)
            r10.<init>(r8)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.X.r(java.util.Map, java.util.Random, java.lang.String):java.util.Map");
    }

    public static ArrayList s(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!str.startsWith("grpc_config=")) {
                f3013s.log(Level.FINE, "Ignoring non service config {0}", new Object[]{str});
            } else {
                String substring = str.substring(12);
                Logger logger = AbstractC0320y0.f3334a;
                C0696a c0696a = new C0696a(new StringReader(substring));
                try {
                    Object a3 = AbstractC0320y0.a(c0696a);
                    if (a3 instanceof List) {
                        List list2 = (List) a3;
                        AbstractC0323z0.a(list2);
                        arrayList.addAll(list2);
                    } else {
                        throw new ClassCastException("wrong type " + a3);
                    }
                } finally {
                    try {
                        c0696a.close();
                    } catch (IOException e3) {
                        logger.log(Level.WARNING, "Failed to close", (Throwable) e3);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // Y1.AbstractC0218x
    public final String f() {
        return this.f3021e;
    }

    @Override // Y1.AbstractC0218x
    public final void k() {
        boolean z3;
        if (this.f3034r != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("not started", z3);
        t();
    }

    @Override // Y1.AbstractC0218x
    public final void m() {
        if (this.f3029m) {
            return;
        }
        this.f3029m = true;
        Executor executor = this.f3030n;
        if (executor != null && this.f3031o) {
            e2.b(this.f3024h, executor);
            this.f3030n = null;
        }
    }

    @Override // Y1.AbstractC0218x
    public final void n(AbstractC0200e abstractC0200e) {
        boolean z3;
        if (this.f3034r == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("already started", z3);
        if (this.f3031o) {
            this.f3030n = (Executor) e2.a(this.f3024h);
        }
        this.f3034r = abstractC0200e;
        t();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014e  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, A1.b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final A1.b q() {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.X.q():A1.b");
    }

    public final void t() {
        long j3;
        int i3;
        if (!this.f3033q && !this.f3029m) {
            if (!this.f3028l || (this.f3025i) == 0 || (i3 > 0 && this.f3027k.a(TimeUnit.NANOSECONDS) > j3)) {
                this.f3033q = true;
                this.f3030n.execute(new RunnableC0245G(this, this.f3034r));
            }
        }
    }

    public final List u() {
        try {
            try {
                U u3 = this.f3020c;
                String str = this.f3022f;
                u3.getClass();
                List<InetAddress> unmodifiableList = Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
                ArrayList arrayList = new ArrayList(unmodifiableList.size());
                for (InetAddress inetAddress : unmodifiableList) {
                    arrayList.add(new C0214t(new InetSocketAddress(inetAddress, this.f3023g)));
                }
                return Collections.unmodifiableList(arrayList);
            } catch (Exception e3) {
                Object obj = E0.j.f499a;
                if (!(e3 instanceof RuntimeException)) {
                    throw new RuntimeException(e3);
                }
                throw ((RuntimeException) e3);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                f3013s.log(Level.FINE, "Address resolution failure", (Throwable) null);
            }
            throw th;
        }
    }
}
