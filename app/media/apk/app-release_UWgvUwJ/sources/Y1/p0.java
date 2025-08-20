package Y1;

import W1.C0173z;
import a2.AbstractC0270h0;
import a2.C0242D;
import a2.C0243E;
import a2.M0;
import a2.Q0;
import a2.U0;
import a2.b2;
import android.os.Bundle;
import b2.AbstractC0363s;
import b2.C0347c;
import b2.C0357m;
import b2.RunnableC0356l;
import c1.RunnableC0398p;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import d2.C0528h;
import d2.EnumC0521a;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class p0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2545a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2546b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f2547c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p0(Object obj, Object obj2, Object obj3, int i3) {
        this.f2545a = i3;
        this.d = obj;
        this.f2546b = obj2;
        this.f2547c = obj3;
    }

    /* JADX WARN: Type inference failed for: r3v10, types: [L2.o, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        C0357m c0357m;
        RunnableC0356l runnableC0356l;
        Socket socket;
        SSLSocket sSLSocket;
        L2.i iVar;
        j0 j0Var;
        int i3;
        F0.c cVar;
        double d;
        h2.m mVar;
        p0 p0Var = this;
        SSLSession sSLSession = null;
        Bundle bundle = null;
        Bundle bundle2 = null;
        switch (p0Var.f2545a) {
            case 0:
                ((s0) p0Var.d).execute((r0) p0Var.f2546b);
                return;
            case 1:
                ((Q0) p0Var.d).f2866f.e((AbstractC0218x) p0Var.f2546b, (b0) p0Var.f2547c);
                return;
            case 2:
                ((a2.L) p0Var.d).f2813a.g((m0) p0Var.f2546b, (b0) p0Var.f2547c);
                return;
            case 3:
                U0 u02 = (U0) p0Var.d;
                C0243E c0243e = u02.u;
                RunnableC0398p runnableC0398p = (RunnableC0398p) p0Var.f2546b;
                Executor executor = u02.f2954k;
                EnumC0207l enumC0207l = (EnumC0207l) p0Var.f2547c;
                c0243e.getClass();
                AbstractC0832d.h(executor, "executor");
                AbstractC0832d.h(enumC0207l, "source");
                C0242D c0242d = new C0242D(runnableC0398p, executor);
                if (((EnumC0207l) c0243e.f2746a) != enumC0207l) {
                    executor.execute(runnableC0398p);
                    return;
                } else {
                    ((ArrayList) c0243e.f2747b).add(c0242d);
                    return;
                }
            case 4:
                M0 m0 = (M0) p0Var.d;
                U0 u03 = m0.f2821e;
                if (m0 == u03.f2918A) {
                    L l3 = (L) p0Var.f2546b;
                    u03.f2919B = l3;
                    u03.f2925H.i(l3);
                    EnumC0207l enumC0207l2 = EnumC0207l.f2501e;
                    EnumC0207l enumC0207l3 = (EnumC0207l) p0Var.f2547c;
                    if (enumC0207l3 != enumC0207l2) {
                        m0.f2821e.f2934R.m(2, "Entering {0} state with picker: {1}", enumC0207l3, l3);
                        m0.f2821e.u.b(enumC0207l3);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                try {
                    ((CountDownLatch) p0Var.f2546b).await();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                L2.i iVar2 = new L2.i(new Object());
                try {
                    try {
                        C0357m c0357m2 = (C0357m) p0Var.d;
                        C0219y c0219y = c0357m2.f3546N;
                        if (c0219y == null) {
                            socket = c0357m2.f3534A.createSocket(c0357m2.f3548a.getAddress(), ((C0357m) p0Var.d).f3548a.getPort());
                        } else {
                            InetSocketAddress inetSocketAddress = c0219y.f2577a;
                            if (inetSocketAddress instanceof InetSocketAddress) {
                                socket = C0357m.h(c0357m2, c0219y.f2578b, inetSocketAddress, c0219y.f2579c, c0219y.d);
                            } else {
                                m0 m0Var = m0.f2531m;
                                throw new n0(m0Var.g("Unsupported SocketAddress implementation " + ((C0357m) p0Var.d).f3546N.f2577a.getClass()));
                            }
                        }
                        C0357m c0357m3 = (C0357m) p0Var.d;
                        SSLSocketFactory sSLSocketFactory = c0357m3.f3535B;
                        sSLSocket = socket;
                        if (sSLSocketFactory != null) {
                            String str = c0357m3.f3549b;
                            URI a3 = AbstractC0270h0.a(str);
                            if (a3.getHost() != null) {
                                str = a3.getHost();
                            }
                            SSLSocket a4 = AbstractC0363s.a(sSLSocketFactory, socket, str, ((C0357m) p0Var.d).l(), ((C0357m) p0Var.d).f3538E);
                            sSLSession = a4.getSession();
                            sSLSocket = a4;
                        }
                        sSLSocket.setTcpNoDelay(true);
                        iVar = new L2.i(AbstractC0832d.A(sSLSocket));
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (n0 e3) {
                    e = e3;
                } catch (Exception e4) {
                    e = e4;
                }
                try {
                    ((C0347c) p0Var.f2547c).a(AbstractC0832d.z(sSLSocket), sSLSocket);
                    C0357m c0357m4 = (C0357m) p0Var.d;
                    C0197b c0197b = c0357m4.u;
                    c0197b.getClass();
                    C0173z c0173z = new C0173z(c0197b);
                    c0173z.i0(AbstractC0200e.f2471a, sSLSocket.getRemoteSocketAddress());
                    c0173z.i0(AbstractC0200e.f2472b, sSLSocket.getLocalSocketAddress());
                    c0173z.i0(AbstractC0200e.f2473c, sSLSession);
                    C0196a c0196a = b2.f3089a;
                    if (sSLSession == null) {
                        j0Var = j0.f2493a;
                    } else {
                        j0Var = j0.f2494b;
                    }
                    c0173z.i0(c0196a, j0Var);
                    c0357m4.u = c0173z.i();
                    C0357m c0357m5 = (C0357m) p0Var.d;
                    c0357m5.f3553g.getClass();
                    c0357m5.f3566t = new RunnableC0356l(c0357m5, new C0528h(iVar));
                    synchronized (((C0357m) p0Var.d).f3557k) {
                        try {
                            ((C0357m) p0Var.d).getClass();
                            if (sSLSession != null) {
                                new C0204i(sSLSession);
                                ((C0357m) p0Var.d).getClass();
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (n0 e5) {
                    e = e5;
                    iVar2 = iVar;
                    ((C0357m) p0Var.d).u(0, EnumC0521a.INTERNAL_ERROR, e.f2539a);
                    c0357m = (C0357m) p0Var.d;
                    c0357m.f3553g.getClass();
                    runnableC0356l = new RunnableC0356l(c0357m, new C0528h(iVar2));
                    c0357m.f3566t = runnableC0356l;
                    return;
                } catch (Exception e6) {
                    e = e6;
                    iVar2 = iVar;
                    ((C0357m) p0Var.d).q(e);
                    c0357m = (C0357m) p0Var.d;
                    c0357m.f3553g.getClass();
                    runnableC0356l = new RunnableC0356l(c0357m, new C0528h(iVar2));
                    c0357m.f3566t = runnableC0356l;
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    iVar2 = iVar;
                    C0357m c0357m6 = (C0357m) p0Var.d;
                    c0357m6.f3553g.getClass();
                    c0357m6.f3566t = new RunnableC0356l(c0357m6, new C0528h(iVar2));
                    throw th;
                }
            case 6:
                com.google.android.gms.common.api.internal.g0 g0Var = (com.google.android.gms.common.api.internal.g0) p0Var.d;
                int i4 = g0Var.f4015b;
                LifecycleCallback lifecycleCallback = (LifecycleCallback) p0Var.f2546b;
                if (i4 > 0) {
                    Bundle bundle3 = g0Var.f4016c;
                    if (bundle3 != null) {
                        bundle2 = bundle3.getBundle((String) p0Var.f2547c);
                    }
                    lifecycleCallback.onCreate(bundle2);
                }
                if (g0Var.f4015b >= 2) {
                    lifecycleCallback.onStart();
                }
                if (g0Var.f4015b >= 3) {
                    lifecycleCallback.onResume();
                }
                if (g0Var.f4015b >= 4) {
                    lifecycleCallback.onStop();
                }
                if (g0Var.f4015b >= 5) {
                    lifecycleCallback.onDestroy();
                    return;
                }
                return;
            case 7:
                com.google.android.gms.common.api.internal.h0 h0Var = (com.google.android.gms.common.api.internal.h0) p0Var.d;
                int i5 = h0Var.f4018T;
                LifecycleCallback lifecycleCallback2 = (LifecycleCallback) p0Var.f2546b;
                if (i5 > 0) {
                    Bundle bundle4 = h0Var.f4019U;
                    if (bundle4 != null) {
                        bundle = bundle4.getBundle((String) p0Var.f2547c);
                    }
                    lifecycleCallback2.onCreate(bundle);
                }
                if (h0Var.f4018T >= 2) {
                    lifecycleCallback2.onStart();
                }
                if (h0Var.f4018T >= 3) {
                    lifecycleCallback2.onResume();
                }
                if (h0Var.f4018T >= 4) {
                    lifecycleCallback2.onStop();
                }
                if (h0Var.f4018T >= 5) {
                    lifecycleCallback2.onDestroy();
                    return;
                }
                return;
            default:
                h2.t tVar = (h2.t) p0Var.d;
                tVar.f4886l = Long.valueOf(tVar.f4883i.c());
                for (h2.k kVar : ((h2.t) p0Var.d).f4880f.f4855a.values()) {
                    C0173z c0173z2 = kVar.f4852c;
                    ((AtomicLong) c0173z2.f2207b).set(0L);
                    ((AtomicLong) c0173z2.f2208c).set(0L);
                    C0173z c0173z3 = kVar.f4851b;
                    kVar.f4851b = kVar.f4852c;
                    kVar.f4852c = c0173z3;
                }
                h2.o oVar = (h2.o) p0Var.f2546b;
                AbstractC0200e abstractC0200e = (AbstractC0200e) p0Var.f2547c;
                F0.c cVar2 = F0.e.f568b;
                F0.b bVar = new F0.b();
                n1.C.h(4, "initialCapacity");
                bVar.d = new Object[4];
                bVar.f561b = 0;
                if (oVar.f4865e != null) {
                    bVar.a(new h2.m(oVar, abstractC0200e, 1));
                }
                if (oVar.f4866f != null) {
                    bVar.a(new h2.m(oVar, abstractC0200e, 0));
                }
                bVar.f562c = true;
                F0.c listIterator = F0.e.l(bVar.f561b, (Object[]) bVar.d).listIterator(0);
                while (listIterator.hasNext()) {
                    h2.m mVar2 = (h2.m) listIterator.next();
                    h2.t tVar2 = (h2.t) p0Var.d;
                    h2.l lVar = tVar2.f4880f;
                    long longValue = tVar2.f4886l.longValue();
                    switch (mVar2.f4856a) {
                        case 0:
                            cVar = listIterator;
                            h2.o oVar2 = mVar2.f4857b;
                            ArrayList h3 = h2.t.h(lVar, oVar2.f4866f.d.intValue());
                            int size = h3.size();
                            h2.n nVar = oVar2.f4866f;
                            if (size >= nVar.f4861c.intValue() && h3.size() != 0) {
                                Iterator it = h3.iterator();
                                while (it.hasNext()) {
                                    h2.k kVar2 = (h2.k) it.next();
                                    if (lVar.a() >= oVar2.d.intValue()) {
                                        break;
                                    } else if (kVar2.c() >= nVar.d.intValue() && ((AtomicLong) kVar2.f4852c.f2208c).get() / kVar2.c() > nVar.f4859a.intValue() / 100.0d) {
                                        mVar2.f4858c.m(1, "FailurePercentage algorithm detected outlier: {0}, failureRate={1}", kVar2, Double.valueOf(((AtomicLong) kVar2.f4852c.f2208c).get() / kVar2.c()));
                                        if (new Random().nextInt(100) < nVar.f4860b.intValue()) {
                                            kVar2.b(longValue);
                                        }
                                    }
                                }
                                break;
                            }
                            break;
                        default:
                            h2.o oVar3 = mVar2.f4857b;
                            ArrayList h4 = h2.t.h(lVar, oVar3.f4865e.d.intValue());
                            int size2 = h4.size();
                            h2.n nVar2 = oVar3.f4865e;
                            if (size2 >= nVar2.f4861c.intValue() && h4.size() != 0) {
                                ArrayList arrayList = new ArrayList();
                                Iterator it2 = h4.iterator();
                                while (it2.hasNext()) {
                                    h2.k kVar3 = (h2.k) it2.next();
                                    ArrayList arrayList2 = arrayList;
                                    arrayList2.add(Double.valueOf(((AtomicLong) kVar3.f4852c.f2207b).get() / kVar3.c()));
                                    arrayList = arrayList2;
                                    mVar2 = mVar2;
                                }
                                ArrayList arrayList3 = arrayList;
                                h2.m mVar3 = mVar2;
                                Iterator it3 = arrayList3.iterator();
                                double d3 = 0.0d;
                                while (it3.hasNext()) {
                                    d3 = ((Double) it3.next()).doubleValue() + d3;
                                }
                                double size3 = d3 / arrayList3.size();
                                Iterator it4 = arrayList3.iterator();
                                double d4 = 0.0d;
                                while (it4.hasNext()) {
                                    double doubleValue = ((Double) it4.next()).doubleValue() - size3;
                                    d4 = (doubleValue * doubleValue) + d4;
                                }
                                double sqrt = Math.sqrt(d4 / arrayList3.size());
                                double intValue = size3 - ((nVar2.f4859a.intValue() / 1000.0f) * sqrt);
                                Iterator it5 = h4.iterator();
                                while (it5.hasNext()) {
                                    h2.k kVar4 = (h2.k) it5.next();
                                    if (lVar.a() < oVar3.d.intValue()) {
                                        F0.c cVar3 = listIterator;
                                        if (((AtomicLong) kVar4.f4852c.f2207b).get() / kVar4.c() < intValue) {
                                            d = sqrt;
                                            mVar = mVar3;
                                            mVar.f4858c.m(1, "SuccessRate algorithm detected outlier: {0}. Parameters: successRate={1}, mean={2}, stdev={3}, requiredSuccessRate={4}", kVar4, Double.valueOf(((AtomicLong) kVar4.f4852c.f2207b).get() / kVar4.c()), Double.valueOf(size3), Double.valueOf(sqrt), Double.valueOf(intValue));
                                            if (new Random().nextInt(100) < nVar2.f4860b.intValue()) {
                                                kVar4.b(longValue);
                                            }
                                        } else {
                                            d = sqrt;
                                            mVar = mVar3;
                                        }
                                        mVar3 = mVar;
                                        listIterator = cVar3;
                                        sqrt = d;
                                    }
                                }
                            }
                            cVar = listIterator;
                            break;
                    }
                    p0Var = this;
                    listIterator = cVar;
                }
                h2.t tVar3 = (h2.t) p0Var.d;
                h2.l lVar2 = tVar3.f4880f;
                Long l4 = tVar3.f4886l;
                for (h2.k kVar5 : lVar2.f4855a.values()) {
                    if (!kVar5.d()) {
                        int i6 = kVar5.f4853e;
                        if (i6 == 0) {
                            i3 = 0;
                        } else {
                            i3 = i6 - 1;
                        }
                        kVar5.f4853e = i3;
                    }
                    if (kVar5.d()) {
                        if (l4.longValue() > Math.min(kVar5.f4850a.f4863b.longValue() * kVar5.f4853e, Math.max(kVar5.f4850a.f4863b.longValue(), kVar5.f4850a.f4864c.longValue())) + kVar5.d.longValue()) {
                            kVar5.e();
                        }
                    }
                }
                return;
        }
    }

    public String toString() {
        switch (this.f2545a) {
            case 0:
                return ((Runnable) this.f2547c).toString() + "(scheduled in SynchronizationContext)";
            default:
                return super.toString();
        }
    }
}
