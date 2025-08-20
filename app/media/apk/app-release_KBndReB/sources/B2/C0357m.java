package b2;

import C1.J;
import W0.C0136i;
import W1.C0173z;
import Y1.AbstractC0203h;
import Y1.C0196a;
import Y1.C0197b;
import Y1.C0199d;
import Y1.C0219y;
import Y1.E;
import Y1.b0;
import Y1.c0;
import Y1.d0;
import Y1.m0;
import Y1.n0;
import Y1.p0;
import a.AbstractC0221a;
import a2.AbstractC0270h0;
import a2.B0;
import a2.C0;
import a2.C0285m0;
import a2.C0288n0;
import a2.EnumC0313w;
import a2.InterfaceC0241C;
import a2.InterfaceC0253b1;
import a2.InterfaceC0310v;
import a2.K;
import a2.RunnableC0282l0;
import a2.Y1;
import a2.b2;
import a2.f2;
import a2.h2;
import a2.j2;
import c2.C0410b;
import d2.C0529i;
import d2.C0530j;
import d2.EnumC0521a;
import e0.C0545i;
import e2.C0555a;
import java.io.EOFException;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* renamed from: b2.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0357m implements InterfaceC0241C {

    /* renamed from: P  reason: collision with root package name */
    public static final Map f3532P;

    /* renamed from: Q  reason: collision with root package name */
    public static final Logger f3533Q;

    /* renamed from: A  reason: collision with root package name */
    public final SocketFactory f3534A;

    /* renamed from: B  reason: collision with root package name */
    public final SSLSocketFactory f3535B;

    /* renamed from: C  reason: collision with root package name */
    public int f3536C;

    /* renamed from: D  reason: collision with root package name */
    public final LinkedList f3537D;

    /* renamed from: E  reason: collision with root package name */
    public final C0410b f3538E;

    /* renamed from: F  reason: collision with root package name */
    public C0 f3539F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f3540G;

    /* renamed from: H  reason: collision with root package name */
    public long f3541H;

    /* renamed from: I  reason: collision with root package name */
    public long f3542I;

    /* renamed from: J  reason: collision with root package name */
    public final K f3543J;

    /* renamed from: K  reason: collision with root package name */
    public final int f3544K;

    /* renamed from: L  reason: collision with root package name */
    public final j2 f3545L;
    public final C0288n0 M;

    /* renamed from: N  reason: collision with root package name */
    public final C0219y f3546N;

    /* renamed from: O  reason: collision with root package name */
    public final int f3547O;

    /* renamed from: a  reason: collision with root package name */
    public final InetSocketAddress f3548a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3549b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3550c;
    public final Random d;

    /* renamed from: e  reason: collision with root package name */
    public final h2 f3551e;

    /* renamed from: f  reason: collision with root package name */
    public final int f3552f;

    /* renamed from: g  reason: collision with root package name */
    public final C0530j f3553g;

    /* renamed from: h  reason: collision with root package name */
    public F.f f3554h;

    /* renamed from: i  reason: collision with root package name */
    public C0348d f3555i;

    /* renamed from: j  reason: collision with root package name */
    public C0136i f3556j;

    /* renamed from: k  reason: collision with root package name */
    public final Object f3557k;

    /* renamed from: l  reason: collision with root package name */
    public final E f3558l;

    /* renamed from: m  reason: collision with root package name */
    public int f3559m;

    /* renamed from: n  reason: collision with root package name */
    public final HashMap f3560n;

    /* renamed from: o  reason: collision with root package name */
    public final Executor f3561o;

    /* renamed from: p  reason: collision with root package name */
    public final Y1 f3562p;

    /* renamed from: q  reason: collision with root package name */
    public final ScheduledExecutorService f3563q;

    /* renamed from: r  reason: collision with root package name */
    public final int f3564r;

    /* renamed from: s  reason: collision with root package name */
    public int f3565s;

    /* renamed from: t  reason: collision with root package name */
    public RunnableC0356l f3566t;
    public C0197b u;

    /* renamed from: v  reason: collision with root package name */
    public m0 f3567v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f3568w;

    /* renamed from: x  reason: collision with root package name */
    public C0285m0 f3569x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f3570y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f3571z;

    static {
        EnumMap enumMap = new EnumMap(EnumC0521a.class);
        EnumC0521a enumC0521a = EnumC0521a.NO_ERROR;
        m0 m0Var = m0.f2531m;
        enumMap.put((EnumMap) enumC0521a, (EnumC0521a) m0Var.g("No error: A GRPC status of OK should have been sent"));
        enumMap.put((EnumMap) EnumC0521a.PROTOCOL_ERROR, (EnumC0521a) m0Var.g("Protocol error"));
        enumMap.put((EnumMap) EnumC0521a.INTERNAL_ERROR, (EnumC0521a) m0Var.g("Internal error"));
        enumMap.put((EnumMap) EnumC0521a.FLOW_CONTROL_ERROR, (EnumC0521a) m0Var.g("Flow control error"));
        enumMap.put((EnumMap) EnumC0521a.STREAM_CLOSED, (EnumC0521a) m0Var.g("Stream closed"));
        enumMap.put((EnumMap) EnumC0521a.FRAME_TOO_LARGE, (EnumC0521a) m0Var.g("Frame too large"));
        enumMap.put((EnumMap) EnumC0521a.REFUSED_STREAM, (EnumC0521a) m0.f2532n.g("Refused stream"));
        enumMap.put((EnumMap) EnumC0521a.CANCEL, (EnumC0521a) m0.f2524f.g("Cancelled"));
        enumMap.put((EnumMap) EnumC0521a.COMPRESSION_ERROR, (EnumC0521a) m0Var.g("Compression error"));
        enumMap.put((EnumMap) EnumC0521a.CONNECT_ERROR, (EnumC0521a) m0Var.g("Connect error"));
        enumMap.put((EnumMap) EnumC0521a.ENHANCE_YOUR_CALM, (EnumC0521a) m0.f2529k.g("Enhance your calm"));
        enumMap.put((EnumMap) EnumC0521a.INADEQUATE_SECURITY, (EnumC0521a) m0.f2527i.g("Inadequate security"));
        f3532P = Collections.unmodifiableMap(enumMap);
        f3533Q = Logger.getLogger(C0357m.class.getName());
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [d2.j, java.lang.Object] */
    public C0357m(C0350f c0350f, InetSocketAddress inetSocketAddress, String str, C0197b c0197b, C0219y c0219y, K k3) {
        h2 h2Var = AbstractC0270h0.f3159r;
        ?? obj = new Object();
        this.d = new Random();
        Object obj2 = new Object();
        this.f3557k = obj2;
        this.f3560n = new HashMap();
        this.f3536C = 0;
        this.f3537D = new LinkedList();
        this.M = new C0288n0(this, 2);
        this.f3547O = 30000;
        AbstractC0832d.h(inetSocketAddress, "address");
        this.f3548a = inetSocketAddress;
        this.f3549b = str;
        this.f3564r = c0350f.f3482j;
        this.f3552f = c0350f.f3486n;
        Executor executor = c0350f.f3477b;
        AbstractC0832d.h(executor, "executor");
        this.f3561o = executor;
        this.f3562p = new Y1(c0350f.f3477b);
        ScheduledExecutorService scheduledExecutorService = c0350f.d;
        AbstractC0832d.h(scheduledExecutorService, "scheduledExecutorService");
        this.f3563q = scheduledExecutorService;
        this.f3559m = 3;
        this.f3534A = SocketFactory.getDefault();
        this.f3535B = c0350f.f3480f;
        C0410b c0410b = c0350f.f3481i;
        AbstractC0832d.h(c0410b, "connectionSpec");
        this.f3538E = c0410b;
        AbstractC0832d.h(h2Var, "stopwatchFactory");
        this.f3551e = h2Var;
        this.f3553g = obj;
        this.f3550c = "grpc-java-okhttp/1.62.2";
        this.f3546N = c0219y;
        this.f3543J = k3;
        this.f3544K = c0350f.f3487o;
        c0350f.f3479e.getClass();
        this.f3545L = new j2();
        this.f3558l = E.a(C0357m.class, inetSocketAddress.toString());
        C0197b c0197b2 = C0197b.f2441b;
        C0196a c0196a = b2.f3090b;
        IdentityHashMap identityHashMap = new IdentityHashMap(1);
        identityHashMap.put(c0196a, c0197b);
        for (Map.Entry entry : c0197b2.f2442a.entrySet()) {
            if (!identityHashMap.containsKey(entry.getKey())) {
                identityHashMap.put((C0196a) entry.getKey(), entry.getValue());
            }
        }
        this.u = new C0197b(identityHashMap);
        synchronized (obj2) {
        }
    }

    public static void g(C0357m c0357m, String str) {
        EnumC0521a enumC0521a = EnumC0521a.PROTOCOL_ERROR;
        c0357m.getClass();
        c0357m.u(0, enumC0521a, y(enumC0521a).a(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object, L2.d] */
    public static Socket h(C0357m c0357m, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) {
        Socket createSocket;
        String str3;
        int i3;
        String str4;
        c0357m.getClass();
        Socket socket = null;
        try {
            InetAddress address = inetSocketAddress2.getAddress();
            SocketFactory socketFactory = c0357m.f3534A;
            if (address != null) {
                createSocket = socketFactory.createSocket(inetSocketAddress2.getAddress(), inetSocketAddress2.getPort());
            } else {
                createSocket = socketFactory.createSocket(inetSocketAddress2.getHostName(), inetSocketAddress2.getPort());
            }
        } catch (IOException e3) {
            e = e3;
        }
        try {
            createSocket.setTcpNoDelay(true);
            createSocket.setSoTimeout(c0357m.f3547O);
            L2.c A3 = AbstractC0832d.A(createSocket);
            L2.h hVar = new L2.h(AbstractC0832d.z(createSocket));
            C0173z i4 = c0357m.i(inetSocketAddress, str, str2);
            C0545i c0545i = (C0545i) i4.f2208c;
            C0555a c0555a = (C0555a) i4.f2207b;
            Locale locale = Locale.US;
            hVar.g("CONNECT " + c0555a.f4782a + ":" + c0555a.f4783b + " HTTP/1.1");
            hVar.g("\r\n");
            int length = ((String[]) c0545i.f4759b).length / 2;
            for (int i5 = 0; i5 < length; i5++) {
                int i6 = i5 * 2;
                String[] strArr = (String[]) c0545i.f4759b;
                if (i6 >= 0 && i6 < strArr.length) {
                    str3 = strArr[i6];
                    hVar.g(str3);
                    hVar.g(": ");
                    i3 = i6 + 1;
                    if (i3 >= 0 && i3 < strArr.length) {
                        str4 = strArr[i3];
                        hVar.g(str4);
                        hVar.g("\r\n");
                    }
                    str4 = null;
                    hVar.g(str4);
                    hVar.g("\r\n");
                }
                str3 = null;
                hVar.g(str3);
                hVar.g(": ");
                i3 = i6 + 1;
                if (i3 >= 0) {
                    str4 = strArr[i3];
                    hVar.g(str4);
                    hVar.g("\r\n");
                }
                str4 = null;
                hVar.g(str4);
                hVar.g("\r\n");
            }
            hVar.g("\r\n");
            hVar.flush();
            W0.K a3 = W0.K.a(s(A3));
            do {
            } while (!s(A3).equals(""));
            int i7 = a3.f1818b;
            if (i7 >= 200 && i7 < 300) {
                createSocket.setSoTimeout(0);
                return createSocket;
            }
            ?? obj = new Object();
            try {
                createSocket.shutdownOutput();
                A3.b(obj, 1024L);
            } catch (IOException e4) {
                obj.q("Unable to read body: " + e4.toString());
            }
            try {
                createSocket.close();
            } catch (IOException unused) {
            }
            Locale locale2 = Locale.US;
            throw new n0(m0.f2532n.g("Response returned from proxy was not successful (expected 2xx, got " + i7 + " " + ((String) a3.d) + "). Response body:\n" + obj.i(obj.f910b, A2.a.f47a)));
        } catch (IOException e5) {
            e = e5;
            socket = createSocket;
            if (socket != null) {
                AbstractC0270h0.b(socket);
            }
            throw new n0(m0.f2532n.g("Failed trying to connect with proxy").f(e));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, L2.d] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Object, L2.d] */
    public static String s(L2.c cVar) {
        long j3;
        L2.j jVar;
        long j4;
        long j5;
        long j6;
        ?? obj = new Object();
        while (cVar.b(obj, 1L) != -1) {
            if (obj.d(obj.f910b - 1) == 10) {
                long j7 = obj.f910b;
                if (Long.MAX_VALUE > j7) {
                    j3 = j7;
                } else {
                    j3 = Long.MAX_VALUE;
                }
                if (0 == j3 || (jVar = obj.f909a) == null) {
                    j5 = -1;
                    j6 = -1;
                } else if (j7 < 0) {
                    while (j7 > 0) {
                        jVar = jVar.f926g;
                        kotlin.jvm.internal.i.b(jVar);
                        j7 -= jVar.f923c - jVar.f922b;
                    }
                    long j8 = 0;
                    loop4: while (j7 < j3) {
                        int min = (int) Math.min(jVar.f923c, (jVar.f922b + j3) - j7);
                        for (int i3 = (int) ((jVar.f922b + j8) - j7); i3 < min; i3++) {
                            if (jVar.f921a[i3] == 10) {
                                j4 = i3 - jVar.f922b;
                                j6 = j4 + j7;
                                j5 = -1;
                                break loop4;
                            }
                        }
                        j8 = j7 + (jVar.f923c - jVar.f922b);
                        jVar = jVar.f925f;
                        kotlin.jvm.internal.i.b(jVar);
                        j7 = j8;
                    }
                    j5 = -1;
                    j6 = -1;
                } else {
                    j7 = 0;
                    while (true) {
                        long j9 = (jVar.f923c - jVar.f922b) + j7;
                        if (j9 > 0) {
                            break;
                        }
                        jVar = jVar.f925f;
                        kotlin.jvm.internal.i.b(jVar);
                        j7 = j9;
                    }
                    long j10 = 0;
                    loop7: while (j7 < j3) {
                        int min2 = (int) Math.min(jVar.f923c, (jVar.f922b + j3) - j7);
                        for (int i4 = (int) ((jVar.f922b + j10) - j7); i4 < min2; i4++) {
                            if (jVar.f921a[i4] == 10) {
                                j4 = i4 - jVar.f922b;
                                j6 = j4 + j7;
                                j5 = -1;
                                break loop4;
                            }
                        }
                        j10 = (jVar.f923c - jVar.f922b) + j7;
                        jVar = jVar.f925f;
                        kotlin.jvm.internal.i.b(jVar);
                        j7 = j10;
                    }
                    j5 = -1;
                    j6 = -1;
                }
                if (j6 != j5) {
                    return M2.a.a(obj, j6);
                }
                if (Long.MAX_VALUE < obj.f910b && obj.d(9223372036854775806L) == 13 && obj.d(Long.MAX_VALUE) == 10) {
                    return M2.a.a(obj, Long.MAX_VALUE);
                }
                ?? obj2 = new Object();
                long min3 = Math.min(32, obj.f910b);
                long j11 = 0;
                AbstractC0708h.e(obj.f910b, 0L, min3);
                if (min3 != 0) {
                    obj2.f910b += min3;
                    L2.j jVar2 = obj.f909a;
                    while (true) {
                        kotlin.jvm.internal.i.b(jVar2);
                        long j12 = jVar2.f923c - jVar2.f922b;
                        if (j11 < j12) {
                            break;
                        }
                        j11 -= j12;
                        jVar2 = jVar2.f925f;
                    }
                    while (min3 > 0) {
                        kotlin.jvm.internal.i.b(jVar2);
                        L2.j c3 = jVar2.c();
                        int i5 = c3.f922b + ((int) j11);
                        c3.f922b = i5;
                        c3.f923c = Math.min(i5 + ((int) min3), c3.f923c);
                        L2.j jVar3 = obj2.f909a;
                        if (jVar3 == null) {
                            c3.f926g = c3;
                            c3.f925f = c3;
                            obj2.f909a = c3;
                        } else {
                            L2.j jVar4 = jVar3.f926g;
                            kotlin.jvm.internal.i.b(jVar4);
                            jVar4.b(c3);
                        }
                        min3 -= c3.f923c - c3.f922b;
                        jVar2 = jVar2.f925f;
                        j11 = 0;
                    }
                }
                throw new EOFException("\\n not found: limit=" + Math.min(obj.f910b, Long.MAX_VALUE) + " content=" + obj2.h(obj2.f910b).c() + (char) 8230);
            }
        }
        throw new EOFException("\\n not found: " + obj.h(obj.f910b).c());
    }

    public static m0 y(EnumC0521a enumC0521a) {
        m0 m0Var = (m0) f3532P.get(enumC0521a);
        if (m0Var == null) {
            m0 m0Var2 = m0.f2525g;
            return m0Var2.g("Unknown http2 error code: " + enumC0521a.f4690a);
        }
        return m0Var;
    }

    @Override // Y1.D
    public final E a() {
        return this.f3558l;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, W0.i] */
    @Override // a2.InterfaceC0256c1
    public final Runnable b(InterfaceC0253b1 interfaceC0253b1) {
        this.f3554h = (F.f) interfaceC0253b1;
        if (this.f3540G) {
            C0 c02 = new C0(new D1.i(this, 15), this.f3563q, this.f3541H, this.f3542I);
            this.f3539F = c02;
            c02.c();
        }
        C0347c c0347c = new C0347c(this.f3562p, this);
        C0530j c0530j = this.f3553g;
        L2.h hVar = new L2.h(c0347c);
        c0530j.getClass();
        C0346b c0346b = new C0346b(c0347c, new C0529i(hVar));
        synchronized (this.f3557k) {
            C0348d c0348d = new C0348d(this, c0346b);
            this.f3555i = c0348d;
            ?? obj = new Object();
            obj.f1859b = this;
            obj.f1860c = c0348d;
            obj.f1858a = 65535;
            obj.d = new C0366v(obj, 0, 65535, null);
            this.f3556j = obj;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f3562p.execute(new p0(this, countDownLatch, c0347c, 5));
        try {
            t();
            countDownLatch.countDown();
            this.f3562p.execute(new K(this, 14));
            return null;
        } catch (Throwable th) {
            countDownLatch.countDown();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [Y1.b0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [Y1.b0, java.lang.Object] */
    @Override // a2.InterfaceC0256c1
    public final void c(m0 m0Var) {
        e(m0Var);
        synchronized (this.f3557k) {
            try {
                Iterator it = this.f3560n.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    it.remove();
                    ((C0354j) entry.getValue()).f3525n.h(m0Var, false, new Object());
                    p((C0354j) entry.getValue());
                }
                for (C0354j c0354j : this.f3537D) {
                    c0354j.f3525n.g(m0Var, EnumC0313w.d, true, new Object());
                    p(c0354j);
                }
                this.f3537D.clear();
                x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a2.InterfaceC0319y
    public final InterfaceC0310v d(d0 d0Var, b0 b0Var, C0199d c0199d, AbstractC0203h[] abstractC0203hArr) {
        AbstractC0832d.h(d0Var, "method");
        AbstractC0832d.h(b0Var, "headers");
        C0197b c0197b = this.u;
        f2 f2Var = new f2(abstractC0203hArr);
        for (AbstractC0203h abstractC0203h : abstractC0203hArr) {
            abstractC0203h.n(c0197b, b0Var);
        }
        synchronized (this.f3557k) {
            try {
                try {
                    return new C0354j(d0Var, b0Var, this.f3555i, this, this.f3556j, this.f3557k, this.f3564r, this.f3552f, this.f3549b, this.f3550c, f2Var, this.f3545L, c0199d);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    @Override // a2.InterfaceC0256c1
    public final void e(m0 m0Var) {
        synchronized (this.f3557k) {
            try {
                if (this.f3567v != null) {
                    return;
                }
                this.f3567v = m0Var;
                this.f3554h.n(m0Var);
                x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a2.InterfaceC0241C
    public final C0197b f() {
        return this.u;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x0276, code lost:
        if ((r12 - r11) != 0) goto L226;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f2  */
    /* JADX WARN: Type inference failed for: r4v29, types: [java.lang.Object, L2.d] */
    /* JADX WARN: Type inference failed for: r7v38, types: [java.lang.Object, L2.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final W1.C0173z i(java.net.InetSocketAddress r27, java.lang.String r28, java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 1318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C0357m.i(java.net.InetSocketAddress, java.lang.String, java.lang.String):W1.z");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(int i3, m0 m0Var, EnumC0313w enumC0313w, boolean z3, EnumC0521a enumC0521a, b0 b0Var) {
        synchronized (this.f3557k) {
            try {
                C0354j c0354j = (C0354j) this.f3560n.remove(Integer.valueOf(i3));
                if (c0354j != null) {
                    if (enumC0521a != null) {
                        this.f3555i.f(i3, EnumC0521a.CANCEL);
                    }
                    if (m0Var != null) {
                        c0354j.f3525n.g(m0Var, enumC0313w, z3, b0Var != null ? b0Var : new Object());
                    }
                    if (!v()) {
                        x();
                        p(c0354j);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C0366v[] k() {
        C0366v[] c0366vArr;
        synchronized (this.f3557k) {
            try {
                c0366vArr = new C0366v[this.f3560n.size()];
                int i3 = 0;
                for (C0354j c0354j : this.f3560n.values()) {
                    c0366vArr[i3] = c0354j.f3525n.o();
                    i3++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0366vArr;
    }

    public final int l() {
        URI a3 = AbstractC0270h0.a(this.f3549b);
        if (a3.getPort() != -1) {
            return a3.getPort();
        }
        return this.f3548a.getPort();
    }

    public final n0 m() {
        synchronized (this.f3557k) {
            try {
                m0 m0Var = this.f3567v;
                if (m0Var != null) {
                    return new n0(m0Var);
                }
                return new n0(m0.f2532n.g("Connection closed"));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C0354j n(int i3) {
        C0354j c0354j;
        synchronized (this.f3557k) {
            c0354j = (C0354j) this.f3560n.get(Integer.valueOf(i3));
        }
        return c0354j;
    }

    public final boolean o(int i3) {
        boolean z3;
        synchronized (this.f3557k) {
            if (i3 < this.f3559m) {
                z3 = true;
                if ((i3 & 1) == 1) {
                }
            }
            z3 = false;
        }
        return z3;
    }

    public final void p(C0354j c0354j) {
        if (this.f3571z && this.f3537D.isEmpty() && this.f3560n.isEmpty()) {
            this.f3571z = false;
            C0 c02 = this.f3539F;
            if (c02 != null) {
                synchronized (c02) {
                    int i3 = c02.d;
                    if (i3 == 2 || i3 == 3) {
                        c02.d = 1;
                    }
                    if (c02.d == 4) {
                        c02.d = 5;
                    }
                }
            }
        }
        if (c0354j.f3093e) {
            this.M.d(c0354j, false);
        }
    }

    public final void q(Exception exc) {
        u(0, EnumC0521a.INTERNAL_ERROR, m0.f2532n.f(exc));
    }

    public final void r(B0 b02) {
        long nextLong;
        C0285m0 c0285m0;
        boolean z3;
        I0.a aVar = I0.a.f703a;
        synchronized (this.f3557k) {
            try {
                if (this.f3555i != null) {
                    if (this.f3570y) {
                        n0 m3 = m();
                        Logger logger = C0285m0.f3218g;
                        aVar.execute(new RunnableC0282l0(b02, m3));
                        return;
                    }
                    C0285m0 c0285m02 = this.f3569x;
                    if (c0285m02 != null) {
                        nextLong = 0;
                        c0285m0 = c0285m02;
                        z3 = false;
                    } else {
                        nextLong = this.d.nextLong();
                        this.f3551e.getClass();
                        E0.i iVar = new E0.i();
                        iVar.b();
                        c0285m0 = new C0285m0(nextLong, iVar);
                        this.f3569x = c0285m0;
                        this.f3545L.getClass();
                        z3 = true;
                    }
                    if (z3) {
                        this.f3555i.e(false, (int) (nextLong >>> 32), (int) nextLong);
                    }
                    c0285m0.a(b02);
                    return;
                }
                throw new IllegalStateException();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t() {
        synchronized (this.f3557k) {
            try {
                C0348d c0348d = this.f3555i;
                c0348d.getClass();
                try {
                    c0348d.f3469b.d();
                } catch (IOException e3) {
                    c0348d.f3468a.q(e3);
                }
                J j3 = new J();
                j3.b(7, this.f3552f);
                C0348d c0348d2 = this.f3555i;
                c0348d2.f3470c.d0(2, j3);
                try {
                    c0348d2.f3469b.h(j3);
                } catch (IOException e4) {
                    c0348d2.f3468a.q(e4);
                }
                int i3 = this.f3552f;
                if (i3 > 65535) {
                    this.f3555i.h(0, i3 - 65535);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.b("logId", this.f3558l.f2409c);
        X2.a(this.f3548a, "address");
        return X2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [Y1.b0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [Y1.b0, java.lang.Object] */
    public final void u(int i3, EnumC0521a enumC0521a, m0 m0Var) {
        synchronized (this.f3557k) {
            try {
                if (this.f3567v == null) {
                    this.f3567v = m0Var;
                    this.f3554h.n(m0Var);
                }
                if (enumC0521a != null && !this.f3568w) {
                    this.f3568w = true;
                    this.f3555i.d(enumC0521a, new byte[0]);
                }
                Iterator it = this.f3560n.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Integer) entry.getKey()).intValue() > i3) {
                        it.remove();
                        ((C0354j) entry.getValue()).f3525n.g(m0Var, EnumC0313w.f3303b, false, new Object());
                        p((C0354j) entry.getValue());
                    }
                }
                for (C0354j c0354j : this.f3537D) {
                    c0354j.f3525n.g(m0Var, EnumC0313w.d, true, new Object());
                    p(c0354j);
                }
                this.f3537D.clear();
                x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean v() {
        boolean z3 = false;
        while (true) {
            LinkedList linkedList = this.f3537D;
            if (linkedList.isEmpty() || this.f3560n.size() >= this.f3536C) {
                break;
            }
            w((C0354j) linkedList.poll());
            z3 = true;
        }
        return z3;
    }

    public final void w(C0354j c0354j) {
        boolean z3;
        boolean z4;
        if (c0354j.f3525n.f3513K == -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("StreamId already assigned", z3);
        this.f3560n.put(Integer.valueOf(this.f3559m), c0354j);
        if (!this.f3571z) {
            this.f3571z = true;
            C0 c02 = this.f3539F;
            if (c02 != null) {
                c02.b();
            }
        }
        if (c0354j.f3093e) {
            this.M.d(c0354j, true);
        }
        C0353i c0353i = c0354j.f3525n;
        int i3 = this.f3559m;
        if (c0353i.f3513K == -1) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            c0353i.f3513K = i3;
            C0136i c0136i = c0353i.f3508F;
            c0353i.f3512J = new C0366v(c0136i, i3, c0136i.f1858a, c0353i);
            C0353i c0353i2 = c0353i.f3514L.f3525n;
            if (c0353i2.f3079j != null) {
                synchronized (c0353i2.f3072b) {
                    AbstractC0832d.l("Already allocated", !c0353i2.f3075f);
                    c0353i2.f3075f = true;
                }
                c0353i2.f();
                j2 j2Var = c0353i2.f3073c;
                j2Var.getClass();
                ((h2) j2Var.f3193b).c();
                if (c0353i.f3510H) {
                    c0353i.f3507E.g(c0353i.f3514L.f3528q, c0353i.f3513K, c0353i.f3517x);
                    for (AbstractC0203h abstractC0203h : c0353i.f3514L.f3523l.f3132a) {
                        abstractC0203h.h();
                    }
                    c0353i.f3517x = null;
                    L2.d dVar = c0353i.f3518y;
                    if (dVar.f910b > 0) {
                        c0353i.f3508F.b(c0353i.f3519z, c0353i.f3512J, dVar, c0353i.f3503A);
                    }
                    c0353i.f3510H = false;
                }
                c0 c0Var = (c0) c0354j.f3521j.f2467c;
                if ((c0Var != c0.f2454a && c0Var != c0.f2455b) || c0354j.f3528q) {
                    this.f3555i.flush();
                }
                int i4 = this.f3559m;
                if (i4 >= 2147483645) {
                    this.f3559m = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                    u(com.google.android.gms.common.api.f.API_PRIORITY_OTHER, EnumC0521a.NO_ERROR, m0.f2532n.g("Stream ids exhausted"));
                    return;
                }
                this.f3559m = i4 + 2;
                return;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException(AbstractC0221a.q("the stream has been started with id %s", Integer.valueOf(i3)));
    }

    public final void x() {
        if (this.f3567v == null || !this.f3560n.isEmpty() || !this.f3537D.isEmpty() || this.f3570y) {
            return;
        }
        this.f3570y = true;
        C0 c02 = this.f3539F;
        if (c02 != null) {
            synchronized (c02) {
                try {
                    if (c02.d != 6) {
                        c02.d = 6;
                        ScheduledFuture scheduledFuture = c02.f2732e;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        ScheduledFuture scheduledFuture2 = c02.f2733f;
                        if (scheduledFuture2 != null) {
                            scheduledFuture2.cancel(false);
                            c02.f2733f = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C0285m0 c0285m0 = this.f3569x;
        if (c0285m0 != null) {
            c0285m0.c(m());
            this.f3569x = null;
        }
        if (!this.f3568w) {
            this.f3568w = true;
            this.f3555i.d(EnumC0521a.NO_ERROR, new byte[0]);
        }
        this.f3555i.close();
    }
}
