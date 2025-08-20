package a2;

import W1.C0173z;
import Y1.AbstractC0200e;
import Y1.C0197b;
import Y1.C0208m;
import Y1.C0214t;
import Y1.C0219y;
import Y1.EnumC0207l;
import b2.C0350f;
import b2.C0357m;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* renamed from: a2.w0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0314w0 implements Y1.D {

    /* renamed from: a  reason: collision with root package name */
    public final Y1.E f3306a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3307b;

    /* renamed from: c  reason: collision with root package name */
    public final h2 f3308c;
    public final j2 d;

    /* renamed from: e  reason: collision with root package name */
    public final C0284m f3309e;

    /* renamed from: f  reason: collision with root package name */
    public final ScheduledExecutorService f3310f;

    /* renamed from: g  reason: collision with root package name */
    public final Y1.B f3311g;

    /* renamed from: h  reason: collision with root package name */
    public final L1.m f3312h;

    /* renamed from: i  reason: collision with root package name */
    public final AbstractC0200e f3313i;

    /* renamed from: j  reason: collision with root package name */
    public final ArrayList f3314j;

    /* renamed from: k  reason: collision with root package name */
    public final Y1.s0 f3315k;

    /* renamed from: l  reason: collision with root package name */
    public final C0305t0 f3316l;

    /* renamed from: m  reason: collision with root package name */
    public volatile List f3317m;

    /* renamed from: n  reason: collision with root package name */
    public Z f3318n;

    /* renamed from: o  reason: collision with root package name */
    public final E0.i f3319o;

    /* renamed from: p  reason: collision with root package name */
    public C0173z f3320p;

    /* renamed from: q  reason: collision with root package name */
    public C0173z f3321q;

    /* renamed from: r  reason: collision with root package name */
    public InterfaceC0256c1 f3322r;
    public C0302s0 u;

    /* renamed from: v  reason: collision with root package name */
    public volatile C0302s0 f3325v;

    /* renamed from: x  reason: collision with root package name */
    public Y1.m0 f3327x;

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList f3323s = new ArrayList();

    /* renamed from: t  reason: collision with root package name */
    public final C0288n0 f3324t = new C0288n0(this, 0);

    /* renamed from: w  reason: collision with root package name */
    public volatile C0208m f3326w = C0208m.a(EnumC0207l.d);

    /* JADX WARN: Type inference failed for: r4v9, types: [a2.t0, java.lang.Object] */
    public C0314w0(List list, String str, h2 h2Var, C0284m c0284m, ScheduledExecutorService scheduledExecutorService, h2 h2Var2, Y1.s0 s0Var, j2 j2Var, Y1.B b3, L1.m mVar, C0293p c0293p, Y1.E e3, AbstractC0200e abstractC0200e, ArrayList arrayList) {
        AbstractC0832d.h(list, "addressGroups");
        AbstractC0832d.d("addressGroups is empty", !list.isEmpty());
        for (Object obj : list) {
            AbstractC0832d.h(obj, "addressGroups contains null entry");
        }
        List unmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f3317m = unmodifiableList;
        ?? obj2 = new Object();
        obj2.f3273a = unmodifiableList;
        this.f3316l = obj2;
        this.f3307b = str;
        this.f3308c = h2Var;
        this.f3309e = c0284m;
        this.f3310f = scheduledExecutorService;
        h2Var2.getClass();
        this.f3319o = new E0.i();
        this.f3315k = s0Var;
        this.d = j2Var;
        this.f3311g = b3;
        this.f3312h = mVar;
        AbstractC0832d.h(c0293p, "channelTracer");
        AbstractC0832d.h(e3, "logId");
        this.f3306a = e3;
        AbstractC0832d.h(abstractC0200e, "channelLogger");
        this.f3313i = abstractC0200e;
        this.f3314j = arrayList;
    }

    public static void g(C0314w0 c0314w0, EnumC0207l enumC0207l) {
        c0314w0.f3315k.d();
        c0314w0.i(C0208m.a(enumC0207l));
    }

    /* JADX WARN: Type inference failed for: r4v8, types: [a2.v0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [a2.z, java.lang.Object] */
    public static void h(C0314w0 c0314w0) {
        boolean z3;
        SocketAddress socketAddress;
        C0219y c0219y;
        Y1.s0 s0Var = c0314w0.f3315k;
        s0Var.d();
        if (c0314w0.f3320p == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("Should have no reconnectTask scheduled", z3);
        C0305t0 c0305t0 = c0314w0.f3316l;
        if (c0305t0.f3274b == 0 && c0305t0.f3275c == 0) {
            E0.i iVar = c0314w0.f3319o;
            iVar.f497b = false;
            iVar.b();
        }
        SocketAddress socketAddress2 = (SocketAddress) ((C0214t) ((List) c0305t0.f3273a).get(c0305t0.f3274b)).f2568a.get(c0305t0.f3275c);
        if (socketAddress2 instanceof C0219y) {
            c0219y = (C0219y) socketAddress2;
            socketAddress = c0219y.f2578b;
        } else {
            socketAddress = socketAddress2;
            c0219y = null;
        }
        C0197b c0197b = ((C0214t) ((List) c0305t0.f3273a).get(c0305t0.f3274b)).f2569b;
        String str = (String) c0197b.f2442a.get(C0214t.d);
        ?? obj = new Object();
        obj.f3338a = "unknown-authority";
        obj.f3339b = C0197b.f2441b;
        if (str == null) {
            str = c0314w0.f3307b;
        }
        AbstractC0832d.h(str, "authority");
        obj.f3338a = str;
        obj.f3339b = c0197b;
        obj.f3340c = c0219y;
        ?? obj2 = new Object();
        obj2.d = c0314w0.f3306a;
        C0284m c0284m = c0314w0.f3309e;
        C0350f c0350f = c0284m.f3216a;
        if (!c0350f.f3488p) {
            C0266g c0266g = c0350f.f3484l;
            long j3 = c0266g.f3136b.get();
            C0357m c0357m = new C0357m(c0350f, (InetSocketAddress) socketAddress, obj.f3338a, obj.f3339b, obj.f3340c, new K(new C0263f(c0266g, j3), 13));
            if (c0350f.f3483k) {
                c0357m.f3540G = true;
                c0357m.f3541H = j3;
                c0357m.f3542I = c0350f.f3485m;
            }
            C0302s0 c0302s0 = new C0302s0(new C0281l(c0284m, c0357m, obj.f3338a), c0314w0.f3312h);
            obj2.d = c0302s0.a();
            Y1.D d = (Y1.D) c0314w0.f3311g.f2405c.put(Long.valueOf(c0302s0.a().f2409c), c0302s0);
            c0314w0.u = c0302s0;
            c0314w0.f3323s.add(c0302s0);
            Runnable b3 = c0302s0.b(new F.f(c0314w0, c0302s0));
            if (b3 != null) {
                s0Var.b(b3);
            }
            c0314w0.f3313i.m(2, "Started transport {0}", obj2.d);
            return;
        }
        throw new IllegalStateException("The transport factory is closed.");
    }

    public static String j(Y1.m0 m0Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(m0Var.f2535a);
        String str = m0Var.f2536b;
        if (str != null) {
            sb.append("(");
            sb.append(str);
            sb.append(")");
        }
        Throwable th = m0Var.f2537c;
        if (th != null) {
            sb.append("[");
            sb.append(th);
            sb.append("]");
        }
        return sb.toString();
    }

    @Override // Y1.D
    public final Y1.E a() {
        return this.f3306a;
    }

    public final void i(C0208m c0208m) {
        boolean z3;
        this.f3315k.d();
        if (this.f3326w.f2521a != c0208m.f2521a) {
            if (this.f3326w.f2521a != EnumC0207l.f2501e) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC0832d.l("Cannot transition out of SHUTDOWN to " + c0208m, z3);
            this.f3326w = c0208m;
            ((Y1.M) this.d.f3193b).a(c0208m);
        }
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.b("logId", this.f3306a.f2409c);
        X2.a(this.f3317m, "addressGroups");
        return X2.toString();
    }
}
