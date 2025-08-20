package P0;

import S1.q;
import S1.x;
import T0.C0116n;
import T0.E;
import T0.G;
import T0.H;
import T0.d0;
import T0.g0;
import T0.h0;
import W0.J;
import W0.L;
import W0.s;
import a.AbstractC0221a;
import a1.AbstractC0230h;
import a1.C0234l;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.FirebaseFirestore;
import d1.C0514f;
import d1.EnumC0513e;
import d1.n;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import p0.AbstractC0708h;
import y.V;
/* loaded from: classes.dex */
public final /* synthetic */ class f implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1273a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1274b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1275c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, int i3) {
        this.f1273a = i3;
        this.f1274b = obj;
        this.f1275c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [O0.a, java.lang.Object] */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        Z0.h hVar;
        d0 d0Var;
        switch (this.f1273a) {
            case 0:
                g gVar = (g) this.f1274b;
                gVar.getClass();
                return gVar.f1276a.submit(new E.g(4, (Callable) this.f1275c, (d0.j) this.d));
            case 1:
                FirebaseFirestore firebaseFirestore = (FirebaseFirestore) this.f1274b;
                firebaseFirestore.getClass();
                g0 g0Var = new g0((J) this.d, firebaseFirestore);
                T1.c cVar = (T1.c) this.f1275c;
                T1.e eVar = cVar.f1697a;
                A1.g gVar2 = eVar.f1702a;
                ((S1.g) gVar2.f11b).d.put((String) gVar2.f12c, g0Var);
                HashMap hashMap = new HashMap();
                FirebaseFirestore firebaseFirestore2 = eVar.f1703b;
                J0.h hVar2 = firebaseFirestore2.f4391g;
                hVar2.a();
                hashMap.put("appName", hVar2.f763b);
                eVar.f1708h.post(new T1.d(cVar.f1698b, hashMap, 1));
                try {
                    if (!eVar.f1705e.tryAcquire(eVar.f1704c.longValue(), TimeUnit.MILLISECONDS)) {
                        return new S1.h(new H("timed out", G.DEADLINE_EXCEEDED));
                    }
                    if (eVar.f1707g.isEmpty()) {
                        return new S1.h();
                    }
                    int i3 = 2;
                    if (eVar.f1706f == 2) {
                        return new S1.h();
                    }
                    for (x xVar : eVar.f1707g) {
                        C0116n d = firebaseFirestore2.d(xVar.f1574b);
                        int g3 = V.g(xVar.f1573a);
                        J j3 = g0Var.f1654a;
                        FirebaseFirestore firebaseFirestore3 = g0Var.f1655b;
                        Z0.h hVar3 = d.f1670a;
                        if (g3 != 1) {
                            if (g3 != i3) {
                                if (g3 == 3) {
                                    firebaseFirestore3.k(d);
                                    List singletonList = Collections.singletonList(new AbstractC0230h(hVar3, j3.a(hVar3)));
                                    AbstractC0708h.B("A transaction object cannot be used after its update callback has been invoked.", !j3.d, new Object[0]);
                                    j3.f1814c.addAll(singletonList);
                                    j3.f1816f.add(hVar3);
                                }
                            } else {
                                q qVar = xVar.d;
                                Objects.requireNonNull(qVar);
                                Boolean bool = qVar.f1549a;
                                if (bool != null && bool.booleanValue()) {
                                    d0Var = d0.d;
                                } else {
                                    List list = qVar.f1550b;
                                    if (list != null) {
                                        d0Var = d0.a(AbstractC0221a.v(list));
                                    } else {
                                        d0Var = null;
                                    }
                                }
                                Map map = xVar.f1575c;
                                Objects.requireNonNull(map);
                                Map map2 = map;
                                if (d0Var == null) {
                                    g0Var.c(d, map2, d0.f1644c);
                                } else {
                                    g0Var.c(d, map2, d0Var);
                                }
                            }
                        } else {
                            Map map3 = xVar.f1575c;
                            Objects.requireNonNull(map3);
                            L x3 = firebaseFirestore3.f4392h.x(map3);
                            firebaseFirestore3.k(d);
                            j3.getClass();
                            try {
                                hVar = hVar3;
                            } catch (H e3) {
                                e = e3;
                                hVar = hVar3;
                            }
                            try {
                                List singletonList2 = Collections.singletonList(new C0234l(hVar3, x3.f1820a, x3.f1821b, j3.b(hVar3), x3.f1822c));
                                AbstractC0708h.B("A transaction object cannot be used after its update callback has been invoked.", !j3.d, new Object[0]);
                                j3.f1814c.addAll(singletonList2);
                            } catch (H e4) {
                                e = e4;
                                j3.f1815e = e;
                                j3.f1816f.add(hVar);
                                i3 = 2;
                            }
                            j3.f1816f.add(hVar);
                        }
                        i3 = 2;
                    }
                    return new S1.h();
                } catch (InterruptedException unused) {
                    return new S1.h(new H("interrupted", G.DEADLINE_EXCEEDED));
                }
            default:
                s sVar = (s) this.f1274b;
                W0.H h3 = sVar.f1896i;
                h3.getClass();
                ?? obj = new Object();
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                obj.f1206f = taskCompletionSource;
                C0514f c0514f = sVar.d;
                obj.f1203b = c0514f;
                obj.f1204c = h3.f1793b;
                obj.d = (E) this.d;
                obj.f1202a = ((h0) this.f1275c).f1656a;
                n nVar = new n(c0514f, EnumC0513e.f4643j, 1000L, 60000L);
                obj.f1205e = nVar;
                obj.f1202a--;
                nVar.a(new G1.b(obj, 3));
                return taskCompletionSource.getTask();
        }
    }
}
