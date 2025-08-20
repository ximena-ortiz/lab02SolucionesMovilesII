package C1;

import M0.AbstractC0065o;
import M0.C0066p;
import N0.C0073e;
import Q1.C0096m;
import Q1.C0098o;
import T0.C0116n;
import T0.C0118p;
import T0.C0120s;
import T0.P;
import T0.Q;
import T0.d0;
import W0.C0129b;
import Y0.C0180g;
import Y0.C0186m;
import Y0.C0190q;
import Y0.W;
import a.AbstractC0221a;
import a1.AbstractC0230h;
import a1.C0234l;
import a1.C0235m;
import android.view.KeyEvent;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import g1.C0568a;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import n1.A0;
import n1.H0;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
import y.V;
/* loaded from: classes.dex */
public final /* synthetic */ class B implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f238a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f239b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f240c;
    public final /* synthetic */ Object d;

    public /* synthetic */ B(Object obj, Object obj2, Object obj3, int i3) {
        this.f238a = i3;
        this.f239b = obj;
        this.f240c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r19v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, R1.j] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        Task e3;
        ?? r12;
        Throwable th;
        String str;
        ?? r13;
        V0.e eVar;
        String str2;
        String str3;
        ?? r19;
        String str4;
        B b3 = this;
        ?? r22 = 2;
        ?? r23 = 2;
        switch (b3.f238a) {
            case 0:
                C c3 = (C) b3.f239b;
                c3.getClass();
                I i3 = (I) b3.f240c;
                c3.c(false, Long.valueOf(i3.f249b), Long.valueOf(i3.f248a), ((KeyEvent) b3.d).getEventTime());
                return;
            case 1:
                Boolean bool = (Boolean) b3.d;
                AbstractC0065o l3 = j1.c.l((C0096m) b3.f239b);
                C0098o c0098o = (C0098o) b3.f240c;
                if (l3 == null) {
                    c0098o.a(AbstractC0822g.p());
                    return;
                }
                try {
                    c0098o.c(AbstractC0221a.B((C0066p) Tasks.await(FirebaseAuth.getInstance(J0.h.e(((C0073e) l3).f1144c)).i(l3, bool.booleanValue()))));
                    return;
                } catch (Exception e4) {
                    c0098o.a(AbstractC0822g.q(e4));
                    return;
                }
            case 2:
                J0.h hVar = (J0.h) b3.f240c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) b3.d;
                HashMap hashMap = R1.e.f1478c;
                ((R1.e) b3.f239b).getClass();
                try {
                    hVar.a();
                    String str5 = hVar.f763b;
                    hVar.a();
                    R1.i a3 = R1.e.a(hVar.f764c);
                    hVar.a();
                    C0568a c0568a = (C0568a) hVar.f767g.get();
                    synchronized (c0568a) {
                        z3 = c0568a.d;
                    }
                    Boolean valueOf = Boolean.valueOf(z3);
                    Map map = (Map) Tasks.await(FlutterFirebasePluginRegistry.getPluginConstantsForFirebaseApp(hVar));
                    ?? obj = new Object();
                    if (str5 != null) {
                        obj.f1498a = str5;
                        obj.f1499b = a3;
                        obj.f1500c = valueOf;
                        if (map != null) {
                            obj.d = map;
                            taskCompletionSource.setResult(obj);
                            return;
                        }
                        throw new IllegalStateException("Nonnull field \"pluginConstants\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"name\" is null.");
                } catch (Exception e5) {
                    taskCompletionSource.setException(e5);
                    return;
                }
            case 3:
                S1.n nVar = (S1.n) b3.f239b;
                String str6 = (String) b3.f240c;
                Q1.x xVar = (Q1.x) b3.d;
                try {
                    Tasks.await(S1.g.i(nVar).i(str6));
                    xVar.a(null);
                    return;
                } catch (Exception e6) {
                    AbstractC0832d.y(xVar, e6);
                    return;
                }
            case 4:
                S1.n nVar2 = (S1.n) b3.f239b;
                S1.k kVar = (S1.k) b3.f240c;
                Q1.x xVar2 = (Q1.x) b3.d;
                try {
                    xVar2.a((Void) Tasks.await(S1.g.i(nVar2).d(kVar.f1534a).b()));
                    return;
                } catch (Exception e7) {
                    AbstractC0832d.y(xVar2, e7);
                    return;
                }
            case 5:
                S1.n nVar3 = (S1.n) b3.f239b;
                S1.k kVar2 = (S1.k) b3.f240c;
                Q1.x xVar3 = (Q1.x) b3.d;
                try {
                    C0116n d = S1.g.i(nVar3).d(kVar2.f1534a);
                    Map map2 = kVar2.f1535b;
                    Objects.requireNonNull(map2);
                    Map map3 = map2;
                    Boolean bool2 = kVar2.f1536c.f1549a;
                    if (bool2 != null && bool2.booleanValue()) {
                        e3 = d.e(map3, d0.d);
                    } else {
                        List list = kVar2.f1536c.f1550b;
                        if (list != null) {
                            e3 = d.e(map3, d0.a(AbstractC0221a.v(list)));
                        } else {
                            e3 = d.e(map3, d0.f1644c);
                        }
                    }
                    xVar3.a((Void) Tasks.await(e3));
                    return;
                } catch (Exception e8) {
                    AbstractC0832d.y(xVar3, e8);
                    return;
                }
            case 6:
                S1.k kVar3 = (S1.k) b3.f239b;
                S1.n nVar4 = (S1.n) b3.f240c;
                Q1.x xVar4 = (Q1.x) b3.d;
                HashMap hashMap2 = S1.g.f1520h;
                try {
                    xVar4.a(AbstractC0221a.H((C0118p) Tasks.await(S1.g.i(nVar4).d(kVar3.f1534a).c(AbstractC0221a.z(kVar3.d))), AbstractC0221a.y(kVar3.f1537e)));
                    return;
                } catch (Exception e9) {
                    AbstractC0832d.y(xVar4, e9);
                    return;
                }
            case 7:
                S1.n nVar5 = (S1.n) b3.f239b;
                List<S1.x> list2 = (List) b3.f240c;
                Q1.x xVar5 = (Q1.x) b3.d;
                try {
                    FirebaseFirestore i4 = S1.g.i(nVar5);
                    i4.f4395k.M();
                    F.f fVar = new F.f(i4);
                    ArrayList arrayList = (ArrayList) fVar.f558c;
                    FirebaseFirestore firebaseFirestore = (FirebaseFirestore) fVar.f557b;
                    for (S1.x xVar6 : list2) {
                        int i5 = xVar6.f1573a;
                        if (i5 != 0) {
                            String str7 = xVar6.f1574b;
                            Objects.requireNonNull(str7);
                            Map map4 = xVar6.f1575c;
                            C0116n d3 = i4.d(str7);
                            int g3 = V.g(i5);
                            Z0.h hVar2 = d3.f1670a;
                            if (g3 != 1) {
                                if (g3 != 2) {
                                    if (g3 == 3) {
                                        firebaseFirestore.k(d3);
                                        fVar.q();
                                        arrayList.add(new AbstractC0230h(hVar2, C0235m.f2706c));
                                    }
                                } else {
                                    S1.q qVar = xVar6.d;
                                    Objects.requireNonNull(qVar);
                                    Boolean bool3 = qVar.f1549a;
                                    if (bool3 != null && bool3.booleanValue()) {
                                        Objects.requireNonNull(map4);
                                        fVar.k(d3, map4, d0.d);
                                    } else {
                                        List list3 = qVar.f1550b;
                                        if (list3 != null) {
                                            ArrayList v3 = AbstractC0221a.v(list3);
                                            Objects.requireNonNull(map4);
                                            fVar.k(d3, map4, d0.a(v3));
                                        } else {
                                            Objects.requireNonNull(map4);
                                            fVar.k(d3, map4, d0.f1644c);
                                        }
                                    }
                                }
                            } else {
                                Objects.requireNonNull(map4);
                                W0.L x3 = firebaseFirestore.f4392h.x(map4);
                                firebaseFirestore.k(d3);
                                fVar.q();
                                arrayList.add(new C0234l(hVar2, x3.f1820a, x3.f1821b, C0235m.a(true), x3.f1822c));
                            }
                        } else {
                            throw null;
                        }
                    }
                    Tasks.await(fVar.d());
                    xVar5.a(null);
                    return;
                } catch (Exception e10) {
                    AbstractC0832d.y(xVar5, e10);
                    return;
                }
            case 8:
                S1.n nVar6 = (S1.n) b3.f239b;
                S1.k kVar4 = (S1.k) b3.f240c;
                Q1.x xVar7 = (Q1.x) b3.d;
                try {
                    C0116n d4 = S1.g.i(nVar6).d(kVar4.f1534a);
                    Map map5 = kVar4.f1535b;
                    Objects.requireNonNull(map5);
                    Map map6 = map5;
                    HashMap hashMap3 = new HashMap();
                    for (Object obj2 : map6.keySet()) {
                        if (obj2 instanceof String) {
                            hashMap3.put(C0120s.b((String) obj2), map6.get(obj2));
                        } else if (obj2 instanceof C0120s) {
                            hashMap3.put((C0120s) obj2, map6.get(obj2));
                        } else {
                            throw new IllegalArgumentException("Invalid key type in update data. Supported types are String and FieldPath.");
                        }
                    }
                    C0120s c0120s = (C0120s) hashMap3.keySet().iterator().next();
                    Object obj3 = hashMap3.get(c0120s);
                    ArrayList arrayList2 = new ArrayList();
                    for (C0120s c0120s2 : hashMap3.keySet()) {
                        if (!c0120s2.equals(c0120s)) {
                            arrayList2.add(c0120s2);
                            arrayList2.add(hashMap3.get(c0120s2));
                        }
                    }
                    xVar7.a((Void) Tasks.await(d4.f(c0120s, obj3, arrayList2.toArray())));
                    return;
                } catch (Exception e11) {
                    AbstractC0832d.y(xVar7, e11);
                    return;
                }
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                C0129b c0129b = (C0129b) b3.f239b;
                Object obj4 = b3.f240c;
                T0.H h3 = (T0.H) b3.d;
                if (!c0129b.f1841c) {
                    c0129b.f1840b.a(obj4, h3);
                    return;
                }
                return;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                W0.H h4 = ((W0.s) b3.f239b).f1896i;
                h4.a("writeMutations");
                C0186m c0186m = h4.f1792a;
                J0.q qVar2 = new J0.q(new Date());
                HashSet hashSet = new HashSet();
                List<AbstractC0230h> list4 = (List) b3.f240c;
                for (AbstractC0230h abstractC0230h : list4) {
                    hashSet.add(abstractC0230h.f2696a);
                }
                C0180g c0180g = (C0180g) c0186m.f2353a.R("Locally write mutations", new W0.q(c0186m, hashSet, list4, qVar2));
                int i6 = c0180g.f2336a;
                HashMap hashMap4 = h4.f1799i;
                Map map7 = (Map) hashMap4.get(h4.f1802l);
                if (map7 == null) {
                    map7 = new HashMap();
                    hashMap4.put(h4.f1802l, map7);
                }
                map7.put(Integer.valueOf(i6), (TaskCompletionSource) b3.d);
                h4.b(c0180g.f2337b, null);
                h4.f1793b.c();
                return;
            case 11:
                C0186m c0186m2 = ((W0.s) b3.f239b).f1894g;
                c0186m2.getClass();
                V0.i iVar = (V0.i) c0186m2.f2353a.R("Get named query", new A1.g(9, c0186m2, (String) b3.f240c));
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) b3.d;
                if (iVar != null) {
                    V0.h hVar3 = iVar.f1756b;
                    W0.I i7 = hVar3.f1753a;
                    taskCompletionSource2.setResult(new W0.C(i7.d, i7.f1807e, i7.f1806c, i7.f1805b, i7.f1808f, hVar3.f1754b, i7.f1809g, i7.f1810h));
                    return;
                }
                taskCompletionSource2.setResult(null);
                return;
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                V0.f fVar2 = (V0.f) b3.f240c;
                ByteArrayInputStream byteArrayInputStream = fVar2.f1747b;
                P p3 = (P) b3.d;
                W0.H h5 = ((W0.s) b3.f239b).f1896i;
                C0186m c0186m3 = h5.f1792a;
                AbstractC0708h abstractC0708h = c0186m3.f2353a;
                Object obj5 = "Exception while closing bundle";
                String str8 = "SyncEngine";
                try {
                    try {
                        try {
                            eVar = fVar2.f1748c;
                            str2 = "Expected first element in bundle to be a metadata object";
                            try {
                                if (eVar == null) {
                                    V0.c c4 = fVar2.c();
                                    if (c4 instanceof V0.e) {
                                        eVar = (V0.e) c4;
                                        fVar2.f1748c = eVar;
                                        fVar2.f1749e = 0L;
                                    } else {
                                        fVar2.a("Expected first element in bundle to be a metadata object");
                                        throw null;
                                    }
                                }
                            } catch (Exception e12) {
                                e = e12;
                                r12 = b3;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        r12 = "Exception while closing bundle";
                        r23 = "SyncEngine";
                    }
                    if (((Boolean) abstractC0708h.R("Has newer bundle", new A1.g(12, c0186m3, eVar))).booleanValue()) {
                        try {
                            int i8 = eVar.d;
                            long j3 = eVar.f1744e;
                            p3.c(new Q(i8, i8, j3, j3, null, 3));
                            try {
                                byteArrayInputStream.close();
                                return;
                            } catch (IOException e14) {
                                AbstractC0832d.s(2, "SyncEngine", "Exception while closing bundle", e14);
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r13 = "Exception while closing bundle";
                            str = "SyncEngine";
                        }
                    } else {
                        p3.d(new Q(0, eVar.d, 0L, eVar.f1744e, null, 2));
                        V0.d dVar = new V0.d(c0186m3, eVar);
                        long j4 = 0;
                        while (true) {
                            if (fVar2.f1748c != null) {
                                str3 = str2;
                            } else {
                                V0.c c5 = fVar2.c();
                                if (c5 instanceof V0.e) {
                                    fVar2.f1748c = (V0.e) c5;
                                    str3 = str2;
                                    fVar2.f1749e = 0L;
                                } else {
                                    fVar2.a(str2);
                                    throw null;
                                }
                            }
                            V0.c c6 = fVar2.c();
                            if (c6 != null) {
                                r19 = obj5;
                                str4 = str8;
                                try {
                                    try {
                                        long j5 = fVar2.f1749e;
                                        Q a4 = dVar.a(c6, j5 - j4);
                                        if (a4 != null) {
                                            p3.d(a4);
                                        }
                                        str2 = str3;
                                        j4 = j5;
                                        obj5 = r19;
                                        str8 = str4;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        r13 = r19;
                                        str = str4;
                                    }
                                } catch (Exception e15) {
                                    e = e15;
                                    r12 = r19;
                                    r23 = str4;
                                }
                            } else {
                                r19 = obj5;
                                str4 = str8;
                                try {
                                    h5.b(dVar.b(), null);
                                    abstractC0708h.S("Save bundle", new E.g(22, c0186m3, eVar));
                                    int i9 = eVar.d;
                                    long j6 = eVar.f1744e;
                                    p3.c(new Q(i9, i9, j6, j6, null, 3));
                                    try {
                                        byteArrayInputStream.close();
                                        return;
                                    } catch (IOException e16) {
                                        AbstractC0832d.s(2, str4, r19, e16);
                                        return;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    b3 = r19;
                                    r22 = str4;
                                    th = th;
                                    r13 = b3;
                                    str = r22;
                                    byteArrayInputStream.close();
                                    throw th;
                                }
                            }
                            e = e15;
                            r12 = r19;
                            r23 = str4;
                            AbstractC0832d.s(2, "Firestore", "Loading bundle failed : %s", e);
                            p3.b(new T0.H("Bundle failed to load", T0.G.INVALID_ARGUMENT, e));
                            try {
                                byteArrayInputStream.close();
                                return;
                            } catch (IOException e17) {
                                AbstractC0832d.s(2, r23, r12, e17);
                                return;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    b3 = obj5;
                    r22 = str8;
                }
                try {
                    byteArrayInputStream.close();
                } catch (IOException e18) {
                    AbstractC0832d.s(2, str, r13, e18);
                }
                throw th;
            case 13:
                C0186m c0186m4 = (C0186m) b3.f239b;
                D d5 = c0186m4.f2364m;
                int i10 = d5.f244a;
                d5.f244a = 2 + i10;
                C0190q c0190q = (C0190q) b3.f240c;
                c0190q.f2371a = i10;
                W w3 = new W((W0.I) b3.d, i10, c0186m4.f2353a.y().o(), Y0.A.f2256a);
                c0190q.f2372b = w3;
                c0186m4.f2360i.d(w3);
                return;
            default:
                P0.f fVar3 = (P0.f) b3.f239b;
                Executor executor = (Executor) b3.f240c;
                TaskCompletionSource taskCompletionSource3 = (TaskCompletionSource) b3.d;
                try {
                    ((Task) fVar3.call()).continueWith(executor, new W0.p(taskCompletionSource3));
                    return;
                } catch (Exception e19) {
                    taskCompletionSource3.setException(e19);
                    return;
                } catch (Throwable th7) {
                    taskCompletionSource3.setException(new IllegalStateException("Unhandled throwable in callTask.", th7));
                    return;
                }
        }
    }
}
