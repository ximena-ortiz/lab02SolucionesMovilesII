package a2;

import W1.C0173z;
import Y1.AbstractC0200e;
import Y1.AbstractC0218x;
import Y1.C0197b;
import Y1.EnumC0220z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class T0 extends AbstractC0218x {

    /* renamed from: a  reason: collision with root package name */
    public final Y1.I f2899a;

    /* renamed from: b  reason: collision with root package name */
    public final Y1.E f2900b;

    /* renamed from: c  reason: collision with root package name */
    public final C0287n f2901c;
    public final C0293p d;

    /* renamed from: e  reason: collision with root package name */
    public List f2902e;

    /* renamed from: f  reason: collision with root package name */
    public C0314w0 f2903f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2904g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f2905h;

    /* renamed from: i  reason: collision with root package name */
    public C0173z f2906i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ U0 f2907j;

    public T0(U0 u02, Y1.I i3) {
        this.f2907j = u02;
        List list = i3.f2415b;
        this.f2902e = list;
        u02.getClass();
        this.f2899a = i3;
        Y1.E e3 = new Y1.E("Subchannel", u02.f2965w.f2878e, Y1.E.d.incrementAndGet());
        this.f2900b = e3;
        h2 h2Var = u02.f2958o;
        long c3 = h2Var.c();
        C0293p c0293p = new C0293p(e3, c3, "Subchannel for " + list);
        this.d = c0293p;
        this.f2901c = new C0287n(c0293p, h2Var);
    }

    @Override // Y1.AbstractC0218x
    public final List b() {
        this.f2907j.f2959p.d();
        AbstractC0832d.l("not started", this.f2904g);
        return this.f2902e;
    }

    @Override // Y1.AbstractC0218x
    public final C0197b c() {
        return this.f2899a.f2416c;
    }

    @Override // Y1.AbstractC0218x
    public final AbstractC0200e d() {
        return this.f2901c;
    }

    @Override // Y1.AbstractC0218x
    public final Object e() {
        AbstractC0832d.l("Subchannel is not started", this.f2904g);
        return this.f2903f;
    }

    @Override // Y1.AbstractC0218x
    public final void l() {
        this.f2907j.f2959p.d();
        AbstractC0832d.l("not started", this.f2904g);
        C0314w0 c0314w0 = this.f2903f;
        if (c0314w0.f3325v == null) {
            c0314w0.f3315k.execute(new RunnableC0291o0(c0314w0, 1));
        }
    }

    @Override // Y1.AbstractC0218x
    public final void m() {
        C0173z c0173z;
        U0 u02 = this.f2907j;
        u02.f2959p.d();
        if (this.f2903f == null) {
            this.f2905h = true;
            return;
        }
        if (this.f2905h) {
            if (u02.f2929L && (c0173z = this.f2906i) != null) {
                c0173z.k();
                this.f2906i = null;
            } else {
                return;
            }
        } else {
            this.f2905h = true;
        }
        if (!u02.f2929L) {
            this.f2906i = u02.f2959p.c(new D0(new K(this, 5)), 5L, TimeUnit.SECONDS, u02.f2952i.f3216a.d);
            return;
        }
        C0314w0 c0314w0 = this.f2903f;
        Y1.m0 m0Var = U0.f2914j0;
        c0314w0.getClass();
        c0314w0.f3315k.execute(new RunnableC0294p0(c0314w0, m0Var, 0));
    }

    @Override // Y1.AbstractC0218x
    public final void o(Y1.M m3) {
        U0 u02 = this.f2907j;
        u02.f2959p.d();
        AbstractC0832d.l("already started", !this.f2904g);
        AbstractC0832d.l("already shutdown", !this.f2905h);
        AbstractC0832d.l("Channel is being terminated", !u02.f2929L);
        this.f2904g = true;
        List list = this.f2899a.f2415b;
        String str = u02.f2965w.f2878e;
        C0284m c0284m = u02.f2952i;
        ScheduledExecutorService scheduledExecutorService = c0284m.f3216a.d;
        j2 j2Var = new j2(3, this, m3);
        u02.f2931O.getClass();
        L1.m mVar = new L1.m(7);
        ArrayList arrayList = u02.f2966x;
        C0314w0 c0314w0 = new C0314w0(list, str, u02.f2964v, c0284m, scheduledExecutorService, u02.f2962s, u02.f2959p, j2Var, u02.S, mVar, this.d, this.f2900b, this.f2901c, arrayList);
        u02.f2933Q.b(new Y1.A("Child Subchannel started", EnumC0220z.f2580a, u02.f2958o.c(), c0314w0));
        this.f2903f = c0314w0;
        Y1.D d = (Y1.D) u02.S.f2404b.put(Long.valueOf(c0314w0.a().f2409c), c0314w0);
        u02.f2921D.add(c0314w0);
    }

    @Override // Y1.AbstractC0218x
    public final void p(List list) {
        this.f2907j.f2959p.d();
        this.f2902e = list;
        C0314w0 c0314w0 = this.f2903f;
        c0314w0.getClass();
        for (Object obj : list) {
            AbstractC0832d.h(obj, "newAddressGroups contains null entry");
        }
        AbstractC0832d.d("newAddressGroups is empty", !list.isEmpty());
        c0314w0.f3315k.execute(new RunnableC0245G(14, c0314w0, Collections.unmodifiableList(new ArrayList(list))));
    }

    public final String toString() {
        return this.f2900b.toString();
    }
}
