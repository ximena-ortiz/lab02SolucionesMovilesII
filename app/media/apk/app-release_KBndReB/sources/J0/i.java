package J0;

import C1.B;
import N0.w;
import Q1.x;
import S1.t;
import S1.u;
import T0.AbstractC0106d;
import T0.C0107e;
import T0.C0120s;
import T0.G;
import T0.H;
import T0.J;
import T0.S;
import T0.V;
import T0.Y;
import T0.b0;
import W0.y;
import a.AbstractC0221a;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.firestore.FirestoreRegistrar;
import f1.InterfaceC0559a;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import n1.A0;
import n1.H0;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final /* synthetic */ class i implements InterfaceC0559a, O0.e, M1.b, d1.o, Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f771a;

    public /* synthetic */ i(int i3) {
        this.f771a = i3;
    }

    @Override // f1.InterfaceC0559a
    public void a(f1.b bVar) {
    }

    @Override // d1.o
    public Object apply(Object obj) {
        boolean z3;
        J j3 = (J) obj;
        S s2 = j3.f1608e;
        if (s2 != null) {
            z3 = s2 instanceof V;
        } else {
            z3 = j3.f1607c;
        }
        if (z3) {
            return new y(j3);
        }
        return new y(j3);
    }

    @Override // O0.e
    public Object c(w wVar) {
        switch (this.f771a) {
            case 5:
                return (ScheduledExecutorService) ExecutorsRegistrar.f4383a.get();
            case 6:
                return (ScheduledExecutorService) ExecutorsRegistrar.f4385c.get();
            case 7:
                return (ScheduledExecutorService) ExecutorsRegistrar.f4384b.get();
            case 8:
                O0.n nVar = ExecutorsRegistrar.f4383a;
                return P0.j.f1279a;
            default:
                return FirestoreRegistrar.a(wVar);
        }
    }

    /* JADX WARN: Type inference failed for: r1v47, types: [T0.X, java.util.AbstractCollection, java.util.ArrayList] */
    @Override // M1.b
    public void e(Object obj, B.d dVar) {
        switch (this.f771a) {
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                ArrayList arrayList = (ArrayList) obj;
                FlutterFirebasePlugin.cachedThreadPool.execute(new B((S1.n) arrayList.get(0), (List) arrayList.get(1), new x(new ArrayList(), dVar, 17), 7));
                return;
            case 11:
                ArrayList arrayList2 = (ArrayList) obj;
                FlutterFirebasePlugin.cachedThreadPool.execute(new R1.c((S1.n) arrayList2.get(0), (String) arrayList2.get(1), new x(new ArrayList(), dVar, 19), (t) arrayList2.get(2)));
                return;
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = (ArrayList) obj;
                FlutterFirebasePlugin.cachedThreadPool.execute(new E.a((S1.n) arrayList4.get(0), y.V.h(3)[((Integer) arrayList4.get(1)).intValue()], 1, new x(arrayList3, dVar, 18)));
                return;
            case 13:
                FlutterFirebasePlugin.cachedThreadPool.execute(new E.g(7, (S1.n) ((ArrayList) obj).get(0), new x(new ArrayList(), dVar, 20)));
                return;
            case 14:
                FlutterFirebasePlugin.cachedThreadPool.execute(new E.g(8, (S1.n) ((ArrayList) obj).get(0), new x(new ArrayList(), dVar, 21)));
                return;
            case 15:
                FlutterFirebasePlugin.cachedThreadPool.execute(new E.g(11, (S1.n) ((ArrayList) obj).get(0), new x(new ArrayList(), dVar, 22)));
                return;
            case 16:
                FlutterFirebasePlugin.cachedThreadPool.execute(new E.g(13, (S1.n) ((ArrayList) obj).get(0), new x(new ArrayList(), dVar, 23)));
                return;
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                FlutterFirebasePlugin.cachedThreadPool.execute(new E.g(12, (S1.n) ((ArrayList) obj).get(0), new x(new ArrayList(), dVar, 24)));
                return;
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                ArrayList arrayList5 = (ArrayList) obj;
                FlutterFirebasePlugin.cachedThreadPool.execute(new B((S1.n) arrayList5.get(0), (String) arrayList5.get(1), new x(new ArrayList(), dVar, 25), 3));
                return;
            case 19:
                FlutterFirebasePlugin.cachedThreadPool.execute(new E.g(9, (Boolean) ((ArrayList) obj).get(0), new x(new ArrayList(), dVar, 26)));
                return;
            case 20:
                ArrayList arrayList6 = (ArrayList) obj;
                FlutterFirebasePlugin.cachedThreadPool.execute(new B((S1.n) arrayList6.get(0), (S1.k) arrayList6.get(1), new x(new ArrayList(), dVar, 11), 5));
                return;
            case 21:
                ArrayList arrayList7 = (ArrayList) obj;
                FlutterFirebasePlugin.cachedThreadPool.execute(new B((S1.n) arrayList7.get(0), (S1.k) arrayList7.get(1), new x(new ArrayList(), dVar, 12), 8));
                return;
            case 22:
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = (ArrayList) obj;
                FlutterFirebasePlugin.cachedThreadPool.execute(new B((S1.k) arrayList9.get(1), (S1.n) arrayList9.get(0), new x(arrayList8, dVar, 13), 6));
                return;
            case 23:
                ArrayList arrayList10 = (ArrayList) obj;
                FlutterFirebasePlugin.cachedThreadPool.execute(new B((S1.n) arrayList10.get(0), (S1.k) arrayList10.get(1), new x(new ArrayList(), dVar, 14), 4));
                return;
            case 24:
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = (ArrayList) obj;
                final S1.n nVar = (S1.n) arrayList12.get(0);
                final String str = (String) arrayList12.get(1);
                final Boolean bool = (Boolean) arrayList12.get(2);
                final u uVar = (u) arrayList12.get(3);
                final t tVar = (t) arrayList12.get(4);
                final x xVar = new x(arrayList11, dVar, 15);
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: S1.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        t tVar2 = t.this;
                        n nVar2 = nVar;
                        String str2 = str;
                        Boolean bool2 = bool;
                        u uVar2 = uVar;
                        Q1.x xVar2 = xVar;
                        HashMap hashMap = g.f1520h;
                        try {
                            int z3 = AbstractC0221a.z(tVar2.f1558a);
                            Y A3 = AbstractC0221a.A(g.i(nVar2), str2, bool2.booleanValue(), uVar2);
                            if (A3 == null) {
                                xVar2.c(new o("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
                            } else {
                                xVar2.a(AbstractC0221a.I((b0) Tasks.await(A3.c(z3)), AbstractC0221a.y(tVar2.f1559b)));
                            }
                        } catch (Exception e3) {
                            AbstractC0832d.y(xVar2, e3);
                        }
                    }
                });
                return;
            default:
                ArrayList arrayList13 = new ArrayList();
                ArrayList arrayList14 = (ArrayList) obj;
                int i3 = y.V.h(1)[((Integer) arrayList14.get(3)).intValue()];
                List<S1.i> list = (List) arrayList14.get(4);
                x xVar2 = new x(arrayList13, dVar, 16);
                Y A3 = AbstractC0221a.A(S1.g.i((S1.n) arrayList14.get(0)), (String) arrayList14.get(1), ((Boolean) arrayList14.get(5)).booleanValue(), (u) arrayList14.get(2));
                ArrayList arrayList15 = new ArrayList();
                for (S1.i iVar : list) {
                    int g3 = y.V.g(iVar.f1529a);
                    if (g3 != 0) {
                        if (g3 != 1) {
                            if (g3 == 2) {
                                arrayList15.add(new AbstractC0106d(C0120s.a(iVar.f1530b), "average"));
                            }
                        } else {
                            arrayList15.add(new AbstractC0106d(C0120s.a(iVar.f1530b), "sum"));
                        }
                    } else {
                        arrayList15.add(new AbstractC0106d(null, "count"));
                    }
                }
                A3.getClass();
                ?? arrayList16 = new ArrayList();
                arrayList16.add((AbstractC0106d) arrayList15.get(0));
                arrayList16.addAll(Arrays.asList((AbstractC0106d[]) arrayList15.subList(1, arrayList15.size()).toArray(new AbstractC0106d[0])));
                FlutterFirebasePlugin.cachedThreadPool.execute(new S1.f(new C0107e(A3, arrayList16), i3, list, xVar2));
                return;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f771a) {
            case 28:
                Z0.k kVar = (Z0.k) task.getResult();
                if (!kVar.d()) {
                    if (kVar.e()) {
                        return null;
                    }
                    throw new H("Failed to get document from cache. (However, this document may exist on the server. Run again without setting source to CACHE to attempt to retrieve the document from the server.)", G.UNAVAILABLE);
                }
                return kVar;
            default:
                if (task.isSuccessful()) {
                    return Tasks.forResult(null);
                }
                return Tasks.forException(task.getException());
        }
    }

    public /* synthetic */ i(S1.g gVar, int i3) {
        this.f771a = i3;
    }
}
