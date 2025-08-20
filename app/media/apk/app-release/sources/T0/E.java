package T0;

import W1.C0173z;
import Y0.C0186m;
import Y1.AbstractC0201f;
import Y1.C0211p;
import Y1.m0;
import a2.C0263f;
import a2.C0274i1;
import a2.InterfaceC0310v;
import android.util.SparseArray;
import c1.C0392j;
import c1.C0393k;
import c1.C0395m;
import c1.C0396n;
import c1.C0405w;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0480l;
import h1.C0574a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;
import n1.C0659g;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final /* synthetic */ class E implements d1.o, d1.p, OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1582a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1583b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1584c;
    public final /* synthetic */ Object d;

    public /* synthetic */ E(Object obj, Object obj2, Object obj3, int i3) {
        this.f1582a = i3;
        this.f1583b = obj;
        this.f1584c = obj2;
        this.d = obj3;
    }

    @Override // d1.o
    public Object apply(Object obj) {
        FirebaseFirestore firebaseFirestore = (FirebaseFirestore) this.f1583b;
        firebaseFirestore.getClass();
        return Tasks.call((ThreadPoolExecutor) this.f1584c, new P0.f(firebaseFirestore, (T1.c) this.d, (W0.J) obj, 1));
    }

    @Override // d1.p
    public Object get() {
        boolean z3;
        C0186m c0186m;
        AbstractC0708h abstractC0708h;
        long j3;
        Iterator it;
        Object obj = this.d;
        Object obj2 = this.f1584c;
        C0186m c0186m2 = (C0186m) this.f1583b;
        switch (this.f1582a) {
            case 1:
                M0.I i3 = (M0.I) obj2;
                AbstractC0708h abstractC0708h2 = c0186m2.f2353a;
                long o3 = abstractC0708h2.y().o();
                Iterator it2 = ((Map) i3.f958c).entrySet().iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    Y0.V v3 = c0186m2.f2360i;
                    if (hasNext) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        Integer num = (Integer) entry.getKey();
                        int intValue = num.intValue();
                        C0405w c0405w = (C0405w) entry.getValue();
                        SparseArray sparseArray = c0186m2.f2362k;
                        Y0.W w3 = (Y0.W) sparseArray.get(intValue);
                        if (w3 != null) {
                            v3.e(c0405w.f3784e, intValue);
                            v3.b(c0405w.f3783c, intValue);
                            Y0.W b3 = w3.b(o3);
                            if (((Map) i3.d).containsKey(num)) {
                                C0480l c0480l = AbstractC0482m.f4525b;
                                Z0.n nVar = Z0.n.f2661b;
                                Y0.W a3 = b3.a(c0480l, nVar);
                                j3 = o3;
                                it = it2;
                                c0186m = c0186m2;
                                abstractC0708h = abstractC0708h2;
                                b3 = new Y0.W(a3.f2319a, a3.f2320b, a3.f2321c, a3.d, a3.f2322e, nVar, a3.f2324g, null);
                            } else {
                                c0186m = c0186m2;
                                abstractC0708h = abstractC0708h2;
                                j3 = o3;
                                it = it2;
                                AbstractC0482m abstractC0482m = c0405w.f3781a;
                                if (!abstractC0482m.isEmpty()) {
                                    b3 = b3.a(abstractC0482m, (Z0.n) i3.f957b);
                                }
                            }
                            sparseArray.put(intValue, b3);
                            if (C0186m.e(w3, b3, c0405w)) {
                                v3.f(b3);
                            }
                            o3 = j3;
                            it2 = it;
                            c0186m2 = c0186m;
                            abstractC0708h2 = abstractC0708h;
                        }
                    } else {
                        C0186m c0186m3 = c0186m2;
                        AbstractC0708h abstractC0708h3 = abstractC0708h2;
                        Map map = (Map) i3.f959g;
                        for (Z0.h hVar : map.keySet()) {
                            if (((Set) i3.f960h).contains(hVar)) {
                                abstractC0708h3.y().u(hVar);
                            }
                        }
                        C0173z d = c0186m3.d(map);
                        Z0.n c3 = v3.c();
                        Z0.n nVar2 = (Z0.n) obj;
                        if (!nVar2.equals(Z0.n.f2661b)) {
                            if (nVar2.compareTo(c3) >= 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            AbstractC0708h.B("Watch stream reverted to previous snapshot?? (%s < %s)", z3, nVar2, c3);
                            v3.g(nVar2);
                        }
                        return c0186m3.f2357f.n((HashMap) d.f2207b, (HashSet) d.f2208c);
                    }
                }
            default:
                Q0.e eVar = Z0.h.f2647c;
                HashMap hashMap = new HashMap();
                for (Map.Entry entry2 : (Q0.c) obj2) {
                    Z0.h hVar2 = (Z0.h) entry2.getKey();
                    Z0.k kVar = (Z0.k) entry2.getValue();
                    if (kVar.d()) {
                        eVar = eVar.f(hVar2);
                    }
                    hashMap.put(hVar2, kVar);
                }
                Y0.W w4 = (Y0.W) obj;
                int i4 = w4.f2320b;
                Y0.V v4 = c0186m2.f2360i;
                v4.h(i4);
                v4.b(eVar, w4.f2320b);
                C0173z d3 = c0186m2.d(hashMap);
                return c0186m2.f2357f.n((HashMap) d3.f2207b, (HashSet) d3.f2208c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [Y1.b0, java.lang.Object] */
    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        Object obj = this.d;
        Object obj2 = this.f1584c;
        Object obj3 = this.f1583b;
        switch (this.f1582a) {
            case 3:
                ?? obj4 = new Object();
                Task task2 = (Task) obj3;
                C0274i1 c0274i1 = (C0274i1) obj2;
                if (task2.isSuccessful()) {
                    String str = (String) task2.getResult();
                    AbstractC0832d.s(1, "FirestoreCallCredentials", "Successfully fetched auth token.", new Object[0]);
                    if (str != null) {
                        obj4.f(C0392j.f3731c, "Bearer ".concat(str));
                    }
                } else {
                    Exception exception = task2.getException();
                    if (exception instanceof J0.c) {
                        AbstractC0832d.s(1, "FirestoreCallCredentials", "Firebase Auth API not available, not using authentication.", new Object[0]);
                    } else if (exception instanceof C0574a) {
                        AbstractC0832d.s(1, "FirestoreCallCredentials", "No user signed in, not using authentication.", new Object[0]);
                    } else {
                        AbstractC0832d.s(2, "FirestoreCallCredentials", "Failed to get auth token: %s.", exception);
                        c0274i1.a(m0.f2528j.f(exception));
                        return;
                    }
                }
                Task task3 = (Task) obj;
                if (task3.isSuccessful()) {
                    String str2 = (String) task3.getResult();
                    if (str2 != null && !str2.isEmpty()) {
                        AbstractC0832d.s(1, "FirestoreCallCredentials", "Successfully fetched AppCheck token.", new Object[0]);
                        obj4.f(C0392j.d, str2);
                    }
                } else {
                    Exception exception2 = task3.getException();
                    if (exception2 instanceof J0.c) {
                        AbstractC0832d.s(1, "FirestoreCallCredentials", "Firebase AppCheck API not available.", new Object[0]);
                    } else {
                        AbstractC0832d.s(2, "FirestoreCallCredentials", "Failed to get AppCheck token: %s.", exception2);
                        c0274i1.a(m0.f2528j.f(exception2));
                        return;
                    }
                }
                AbstractC0832d.l("apply() or fail() already called", !c0274i1.f3184j);
                Y1.b0 b0Var = c0274i1.f3178c;
                b0Var.d(obj4);
                C0211p c0211p = c0274i1.f3179e;
                C0211p a3 = c0211p.a();
                try {
                    InterfaceC0310v d = c0274i1.f3176a.d(c0274i1.f3177b, b0Var, c0274i1.d, c0274i1.f3181g);
                    c0211p.c(a3);
                    c0274i1.b(d);
                    return;
                } catch (Throwable th) {
                    c0211p.c(a3);
                    throw th;
                }
            case 4:
                C0396n c0396n = (C0396n) obj3;
                c0396n.getClass();
                AbstractC0201f abstractC0201f = (AbstractC0201f) task.getResult();
                abstractC0201f.e(new C0395m((L1.m) obj2, abstractC0201f), c0396n.a());
                abstractC0201f.c(1);
                abstractC0201f.d((C0659g) obj);
                abstractC0201f.b();
                return;
            case 5:
                C0396n c0396n2 = (C0396n) obj3;
                c0396n2.getClass();
                AbstractC0201f abstractC0201f2 = (AbstractC0201f) task.getResult();
                AbstractC0201f[] abstractC0201fArr = (AbstractC0201f[]) obj2;
                abstractC0201fArr[0] = abstractC0201f2;
                W0.K k3 = (W0.K) obj;
                abstractC0201f2.e(new C0393k(c0396n2, k3, abstractC0201fArr), c0396n2.a());
                ((C0263f) k3.f1819c).a(new G1.b(k3, 14));
                abstractC0201fArr[0].c(1);
                return;
            default:
                C0396n c0396n3 = (C0396n) obj3;
                c0396n3.getClass();
                AbstractC0201f abstractC0201f3 = (AbstractC0201f) task.getResult();
                abstractC0201f3.e(new C0395m(c0396n3, (TaskCompletionSource) obj2), c0396n3.a());
                abstractC0201f3.c(2);
                abstractC0201f3.d((com.google.protobuf.G) obj);
                abstractC0201f3.b();
                return;
        }
    }
}
