package h2;

import W1.C0173z;
import Y1.AbstractC0200e;
import Y1.C0196a;
import Y1.C0197b;
import Y1.C0214t;
import Y1.K;
import Y1.N;
import Y1.O;
import Y1.m0;
import Y1.p0;
import Y1.q0;
import Y1.r0;
import Y1.s0;
import a2.h2;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class t extends N {

    /* renamed from: n  reason: collision with root package name */
    public static final C0196a f4879n = new C0196a("addressTrackerKey");

    /* renamed from: f  reason: collision with root package name */
    public final l f4880f;

    /* renamed from: g  reason: collision with root package name */
    public final s0 f4881g;

    /* renamed from: h  reason: collision with root package name */
    public final e f4882h;

    /* renamed from: i  reason: collision with root package name */
    public final h2 f4883i;

    /* renamed from: j  reason: collision with root package name */
    public final ScheduledExecutorService f4884j;

    /* renamed from: k  reason: collision with root package name */
    public C0173z f4885k;

    /* renamed from: l  reason: collision with root package name */
    public Long f4886l;

    /* renamed from: m  reason: collision with root package name */
    public final AbstractC0200e f4887m;

    public t(AbstractC0200e abstractC0200e) {
        h2 h2Var = h2.f3171b;
        AbstractC0200e h3 = abstractC0200e.h();
        this.f4887m = h3;
        this.f4882h = new e(new d(this, abstractC0200e));
        this.f4880f = new l();
        s0 j3 = abstractC0200e.j();
        AbstractC0832d.h(j3, "syncContext");
        this.f4881g = j3;
        ScheduledExecutorService i3 = abstractC0200e.i();
        AbstractC0832d.h(i3, "timeService");
        this.f4884j = i3;
        this.f4883i = h2Var;
        h3.l(1, "OutlierDetection lb created.");
    }

    public static boolean g(List list) {
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            i3 += ((C0214t) it.next()).f2568a.size();
            if (i3 > 1) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList h(l lVar, int i3) {
        ArrayList arrayList = new ArrayList();
        for (k kVar : lVar.f4855a.values()) {
            if (kVar.c() >= i3) {
                arrayList.add(kVar);
            }
        }
        return arrayList;
    }

    @Override // Y1.N
    public final m0 a(K k3) {
        Long valueOf;
        AbstractC0200e abstractC0200e = this.f4887m;
        abstractC0200e.m(1, "Received resolution result: {0}", k3);
        o oVar = (o) k3.f2423c;
        ArrayList arrayList = new ArrayList();
        for (C0214t c0214t : k3.f2421a) {
            arrayList.addAll(c0214t.f2568a);
        }
        l lVar = this.f4880f;
        lVar.f4855a.keySet().retainAll(arrayList);
        for (k kVar : lVar.f4855a.values()) {
            kVar.f4850a = oVar;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            SocketAddress socketAddress = (SocketAddress) it.next();
            HashMap hashMap = lVar.f4855a;
            if (!hashMap.containsKey(socketAddress)) {
                hashMap.put(socketAddress, new k(oVar));
            }
        }
        O o3 = oVar.f4867g.f3069a;
        e eVar = this.f4882h;
        eVar.i(o3);
        if (oVar.f4865e == null && oVar.f4866f == null) {
            C0173z c0173z = this.f4885k;
            if (c0173z != null) {
                c0173z.k();
                this.f4886l = null;
                for (k kVar2 : lVar.f4855a.values()) {
                    if (kVar2.d()) {
                        kVar2.e();
                    }
                    kVar2.f4853e = 0;
                }
            }
        } else {
            Long l3 = this.f4886l;
            Long l4 = oVar.f4862a;
            if (l3 == null) {
                valueOf = l4;
            } else {
                valueOf = Long.valueOf(Math.max(0L, l4.longValue() - (this.f4883i.c() - this.f4886l.longValue())));
            }
            C0173z c0173z2 = this.f4885k;
            if (c0173z2 != null) {
                c0173z2.k();
                for (k kVar3 : lVar.f4855a.values()) {
                    C0173z c0173z3 = kVar3.f4851b;
                    ((AtomicLong) c0173z3.f2207b).set(0L);
                    ((AtomicLong) c0173z3.f2208c).set(0L);
                    C0173z c0173z4 = kVar3.f4852c;
                    ((AtomicLong) c0173z4.f2207b).set(0L);
                    ((AtomicLong) c0173z4.f2208c).set(0L);
                }
            }
            p0 p0Var = new p0(this, oVar, abstractC0200e, 8);
            long longValue = valueOf.longValue();
            long longValue2 = l4.longValue();
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            s0 s0Var = this.f4881g;
            s0Var.getClass();
            r0 r0Var = new r0(p0Var);
            this.f4885k = new C0173z(r0Var, this.f4884j.scheduleWithFixedDelay(new q0(s0Var, r0Var, p0Var, longValue2), longValue, longValue2, timeUnit));
        }
        C0197b c0197b = C0197b.f2441b;
        eVar.d(new K(k3.f2421a, k3.f2422b, oVar.f4867g.f3070b));
        return m0.f2523e;
    }

    @Override // Y1.N
    public final void c(m0 m0Var) {
        this.f4882h.c(m0Var);
    }

    @Override // Y1.N
    public final void f() {
        this.f4882h.f();
    }
}
