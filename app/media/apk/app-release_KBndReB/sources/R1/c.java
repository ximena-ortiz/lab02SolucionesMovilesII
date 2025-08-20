package R1;

import C1.B;
import J0.l;
import Q1.x;
import S1.n;
import S1.t;
import T0.AbstractC0106d;
import T0.C0103a;
import T0.C0104b;
import T0.C0105c;
import T0.E;
import T0.G;
import T0.H;
import T0.X;
import T0.Y;
import T0.b0;
import W0.C;
import W0.I;
import W0.p;
import W0.s;
import W1.C0173z;
import Y1.d0;
import a.AbstractC0221a;
import android.os.Looper;
import c1.C0390h;
import c1.C0396n;
import c1.C0402t;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import d1.C0514f;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import n1.C0666j0;
import n1.C0668k0;
import n1.M;
import n1.N;
import n1.P;
import n1.Q;
import n1.S;
import n1.T;
import n1.U;
import n1.V;
import n1.W;
import n1.u0;
import n1.z0;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1472a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Serializable f1473b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1474c;
    public final /* synthetic */ Object d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f1475e;

    public /* synthetic */ c(n nVar, String str, x xVar, t tVar) {
        this.f1472a = 1;
        this.f1474c = nVar;
        this.f1473b = str;
        this.d = xVar;
        this.f1475e = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Task forException;
        I i3;
        switch (this.f1472a) {
            case 0:
                i iVar = (i) this.d;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f1475e;
                HashMap hashMap = e.f1478c;
                e eVar = (e) this.f1474c;
                eVar.getClass();
                try {
                    String str = iVar.f1485a;
                    F.f(str, "ApiKey must be set.");
                    String str2 = iVar.f1486b;
                    F.f(str2, "ApplicationId must be set.");
                    l lVar = new l(str2, str, iVar.f1489f, iVar.f1492i, iVar.f1487c, iVar.f1490g, iVar.d);
                    try {
                        Looper.prepare();
                    } catch (Exception unused) {
                    }
                    String str3 = iVar.f1488e;
                    String str4 = (String) this.f1473b;
                    if (str3 != null) {
                        e.f1478c.put(str4, str3);
                    }
                    J0.h h3 = J0.h.h(lVar, eVar.f1479a, str4);
                    TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                    FlutterFirebasePlugin.cachedThreadPool.execute(new B(eVar, h3, taskCompletionSource2, 2));
                    taskCompletionSource.setResult((j) Tasks.await(taskCompletionSource2.getTask()));
                    return;
                } catch (Exception e3) {
                    taskCompletionSource.setException(e3);
                    return;
                }
            case 1:
                n nVar = (n) this.f1474c;
                String str5 = (String) this.f1473b;
                x xVar = (x) this.d;
                t tVar = (t) this.f1475e;
                try {
                    Y y3 = (Y) Tasks.await(S1.g.i(nVar).f(str5));
                    if (y3 == null) {
                        xVar.c(new NullPointerException("Named query has not been found. Please check it has been loaded properly via loadBundle()."));
                    } else {
                        xVar.a(AbstractC0221a.I((b0) Tasks.await(y3.c(AbstractC0221a.z(tVar.f1558a))), AbstractC0221a.y(tVar.f1559b)));
                    }
                    return;
                } catch (Exception e4) {
                    AbstractC0832d.y(xVar, e4);
                    return;
                }
            default:
                C c3 = (C) this.d;
                X x3 = (X) this.f1473b;
                TaskCompletionSource taskCompletionSource3 = (TaskCompletionSource) this.f1475e;
                C0402t c0402t = ((s) this.f1474c).f1896i.f1793b;
                if (c0402t.f3770h) {
                    C0390h c0390h = c0402t.d;
                    C0173z c0173z = c0390h.f3723a;
                    synchronized (c3) {
                        try {
                            if (c3.d == null) {
                                c3.d = c3.j(c3.f1772a);
                            }
                            i3 = c3.d;
                        } finally {
                        }
                    }
                    z0 N2 = c0173z.N(i3);
                    HashMap hashMap2 = new HashMap();
                    n1.X x4 = n1.Y.x();
                    u0 z3 = N2.z();
                    x4.d();
                    n1.Y.v((n1.Y) x4.f4420b, z3);
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet = new HashSet();
                    Iterator it = x3.iterator();
                    int i4 = 1;
                    while (it.hasNext()) {
                        AbstractC0106d abstractC0106d = (AbstractC0106d) it.next();
                        if (!hashSet.contains(abstractC0106d.f1643c)) {
                            String str6 = abstractC0106d.f1643c;
                            hashSet.add(str6);
                            StringBuilder sb = new StringBuilder("aggregate_");
                            int i5 = i4 + 1;
                            sb.append(i4);
                            String sb2 = sb.toString();
                            hashMap2.put(sb2, str6);
                            S z4 = W.z();
                            C0666j0 y4 = C0668k0.y();
                            String a3 = abstractC0106d.a();
                            y4.d();
                            C0668k0.v((C0668k0) y4.f4420b, a3);
                            C0668k0 c0668k0 = (C0668k0) y4.b();
                            if (abstractC0106d instanceof C0104b) {
                                T v3 = T.v();
                                z4.d();
                                W.v((W) z4.f4420b, v3);
                            } else if (abstractC0106d instanceof C0105c) {
                                U w3 = V.w();
                                w3.d();
                                V.v((V) w3.f4420b, c0668k0);
                                z4.d();
                                W.w((W) z4.f4420b, (V) w3.b());
                            } else if (abstractC0106d instanceof C0103a) {
                                P w4 = Q.w();
                                w4.d();
                                Q.v((Q) w4.f4420b, c0668k0);
                                z4.d();
                                W.x((W) z4.f4420b, (Q) w4.b());
                            } else {
                                throw new RuntimeException("Unsupported aggregation");
                            }
                            z4.d();
                            W.y((W) z4.f4420b, sb2);
                            arrayList.add((W) z4.b());
                            i4 = i5;
                        }
                    }
                    x4.d();
                    n1.Y.w((n1.Y) x4.f4420b, arrayList);
                    M y5 = N.y();
                    String y6 = N2.y();
                    y5.d();
                    N.v((N) y5.f4420b, y6);
                    y5.d();
                    N.w((N) y5.f4420b, (n1.Y) x4.b());
                    C0396n c0396n = c0390h.f3725c;
                    d0 s2 = n1.C.s();
                    c0396n.getClass();
                    TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                    D1.d dVar = c0396n.d;
                    ((Task) dVar.f371a).continueWithTask(((C0514f) dVar.f372b).f4647a, new A1.g(16, dVar, s2)).addOnCompleteListener(c0396n.f3747a.f4647a, new E(c0396n, taskCompletionSource4, (N) y5.b(), 6));
                    forException = taskCompletionSource4.getTask().continueWith(c0390h.f3724b.f4647a, new A1.g(15, c0390h, hashMap2));
                } else {
                    forException = Tasks.forException(new H("Failed to get result from server.", G.UNAVAILABLE));
                }
                forException.addOnSuccessListener(new p(taskCompletionSource3)).addOnFailureListener(new p(taskCompletionSource3));
                return;
        }
    }

    public /* synthetic */ c(Object obj, Object obj2, Serializable serializable, TaskCompletionSource taskCompletionSource, int i3) {
        this.f1472a = i3;
        this.f1474c = obj;
        this.d = obj2;
        this.f1473b = serializable;
        this.f1475e = taskCompletionSource;
    }
}
