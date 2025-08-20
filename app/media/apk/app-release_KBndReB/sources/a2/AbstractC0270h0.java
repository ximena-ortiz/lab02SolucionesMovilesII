package a2;

import Y1.AbstractC0202g;
import Y1.AbstractC0203h;
import Y1.C0199d;
import Y1.C0204i;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
import x0.AbstractC0832d;
/* renamed from: a2.h0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0270h0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f3143a = Logger.getLogger(AbstractC0270h0.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public static final Set f3144b = Collections.unmodifiableSet(EnumSet.of(Y1.l0.OK, Y1.l0.INVALID_ARGUMENT, Y1.l0.NOT_FOUND, Y1.l0.ALREADY_EXISTS, Y1.l0.FAILED_PRECONDITION, Y1.l0.ABORTED, Y1.l0.OUT_OF_RANGE, Y1.l0.DATA_LOSS));

    /* renamed from: c  reason: collision with root package name */
    public static final Y1.W f3145c;
    public static final Y1.W d;

    /* renamed from: e  reason: collision with root package name */
    public static final Y1.Z f3146e;

    /* renamed from: f  reason: collision with root package name */
    public static final Y1.W f3147f;

    /* renamed from: g  reason: collision with root package name */
    public static final Y1.Z f3148g;

    /* renamed from: h  reason: collision with root package name */
    public static final Y1.W f3149h;

    /* renamed from: i  reason: collision with root package name */
    public static final Y1.W f3150i;

    /* renamed from: j  reason: collision with root package name */
    public static final Y1.W f3151j;

    /* renamed from: k  reason: collision with root package name */
    public static final Y1.W f3152k;

    /* renamed from: l  reason: collision with root package name */
    public static final long f3153l;

    /* renamed from: m  reason: collision with root package name */
    public static final C0315w1 f3154m;

    /* renamed from: n  reason: collision with root package name */
    public static final D1.i f3155n;

    /* renamed from: o  reason: collision with root package name */
    public static final C0264f0 f3156o;

    /* renamed from: p  reason: collision with root package name */
    public static final h2 f3157p;

    /* renamed from: q  reason: collision with root package name */
    public static final h2 f3158q;

    /* renamed from: r  reason: collision with root package name */
    public static final h2 f3159r;

    /* JADX WARN: Type inference failed for: r0v11, types: [a2.f0, java.lang.Object] */
    static {
        Charset.forName("US-ASCII");
        f3145c = new Y1.W("grpc-timeout", new h2(12));
        C0204i c0204i = Y1.b0.d;
        d = new Y1.W("grpc-encoding", c0204i);
        f3146e = Y1.F.a("grpc-accept-encoding", new h2(11));
        f3147f = new Y1.W("content-encoding", c0204i);
        f3148g = Y1.F.a("accept-encoding", new h2(11));
        f3149h = new Y1.W("content-length", c0204i);
        f3150i = new Y1.W("content-type", c0204i);
        f3151j = new Y1.W("te", c0204i);
        f3152k = new Y1.W("user-agent", c0204i);
        E0.b.f485c.getClass();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f3153l = timeUnit.toNanos(20L);
        TimeUnit.HOURS.toNanos(2L);
        timeUnit.toNanos(20L);
        f3154m = new C0315w1();
        f3155n = new D1.i("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER", 14);
        f3156o = new Object();
        f3157p = new h2(8);
        f3158q = new h2(9);
        f3159r = new h2(10);
    }

    public static URI a(String str) {
        AbstractC0832d.h(str, "authority");
        try {
            return new URI(null, str, null, null, null);
        } catch (URISyntaxException e3) {
            throw new IllegalArgumentException("Invalid authority: ".concat(str), e3);
        }
    }

    public static void b(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e3) {
            f3143a.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e3);
        }
    }

    public static AbstractC0203h[] c(C0199d c0199d, Y1.b0 b0Var, int i3, boolean z3) {
        List list = c0199d.f2461e;
        int size = list.size();
        AbstractC0203h[] abstractC0203hArr = new AbstractC0203h[size + 1];
        C0199d c0199d2 = C0199d.f2457i;
        F0.b bVar = new F0.b(c0199d, i3, z3);
        for (int i4 = 0; i4 < list.size(); i4++) {
            abstractC0203hArr[i4] = ((AbstractC0202g) list.get(i4)).a(bVar, b0Var);
        }
        abstractC0203hArr[size] = f3156o;
        return abstractC0203hArr;
    }

    public static String d(InetSocketAddress inetSocketAddress) {
        try {
            return (String) InetSocketAddress.class.getMethod("getHostString", null).invoke(inetSocketAddress, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return inetSocketAddress.getHostName();
        }
    }

    public static I0.b e(String str) {
        Boolean bool = Boolean.TRUE;
        String.format(Locale.ROOT, str, 0);
        return new I0.b(Executors.defaultThreadFactory(), str, new AtomicLong(0L), bool);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static a2.InterfaceC0319y f(Y1.J r5, boolean r6) {
        /*
            Y1.x r0 = r5.f2418a
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r0.e()
            a2.w0 r0 = (a2.C0314w0) r0
            a2.s0 r2 = r0.f3325v
            if (r2 == 0) goto L10
            goto L1c
        L10:
            Y1.s0 r2 = r0.f3315k
            a2.o0 r3 = new a2.o0
            r4 = 1
            r3.<init>(r0, r4)
            r2.execute(r3)
        L1b:
            r2 = r1
        L1c:
            if (r2 == 0) goto L29
            h2.r r5 = r5.f2419b
            if (r5 != 0) goto L23
            return r2
        L23:
            a2.b0 r6 = new a2.b0
            r6.<init>(r5, r2)
            return r6
        L29:
            Y1.m0 r0 = r5.f2420c
            boolean r2 = r0.e()
            if (r2 != 0) goto L4f
            boolean r5 = r5.d
            if (r5 == 0) goto L41
            a2.b0 r5 = new a2.b0
            Y1.m0 r6 = h(r0)
            a2.w r0 = a2.EnumC0313w.f3304c
            r5.<init>(r6, r0)
            return r5
        L41:
            if (r6 != 0) goto L4f
            a2.b0 r5 = new a2.b0
            Y1.m0 r6 = h(r0)
            a2.w r0 = a2.EnumC0313w.f3302a
            r5.<init>(r6, r0)
            return r5
        L4f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.AbstractC0270h0.f(Y1.J, boolean):a2.y");
    }

    public static Y1.m0 g(int i3) {
        Y1.l0 l0Var;
        if (i3 >= 100 && i3 < 200) {
            l0Var = Y1.l0.INTERNAL;
        } else {
            if (i3 != 400) {
                if (i3 != 401) {
                    if (i3 != 403) {
                        if (i3 != 404) {
                            if (i3 != 429) {
                                if (i3 != 431) {
                                    switch (i3) {
                                        case 502:
                                        case 503:
                                        case 504:
                                            break;
                                        default:
                                            l0Var = Y1.l0.UNKNOWN;
                                            break;
                                    }
                                }
                            }
                            l0Var = Y1.l0.UNAVAILABLE;
                        } else {
                            l0Var = Y1.l0.UNIMPLEMENTED;
                        }
                    } else {
                        l0Var = Y1.l0.PERMISSION_DENIED;
                    }
                } else {
                    l0Var = Y1.l0.UNAUTHENTICATED;
                }
            }
            l0Var = Y1.l0.INTERNAL;
        }
        Y1.m0 a3 = l0Var.a();
        return a3.g("HTTP status code " + i3);
    }

    public static Y1.m0 h(Y1.m0 m0Var) {
        boolean z3;
        if (m0Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.e(z3);
        if (f3144b.contains(m0Var.f2535a)) {
            Y1.m0 m0Var2 = Y1.m0.f2531m;
            return m0Var2.g("Inappropriate status code from control plane: " + m0Var.f2535a + " " + m0Var.f2536b).f(m0Var.f2537c);
        }
        return m0Var;
    }
}
