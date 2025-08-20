package S1;

import C1.AbstractActivityC0042e;
import T0.C0116n;
import T0.EnumC0117o;
import T0.I;
import T0.J;
import T0.U;
import T0.V;
import T0.Y;
import W0.z;
import a.AbstractC0221a;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.FirebaseFirestore;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public class g implements FlutterFirebasePlugin, I1.a, J1.a {

    /* renamed from: h  reason: collision with root package name */
    public static final HashMap f1520h = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    public static final HashMap f1521i = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public M1.f f1523b;

    /* renamed from: a  reason: collision with root package name */
    public final M1.s f1522a = new M1.s(c.d);

    /* renamed from: c  reason: collision with root package name */
    public final AtomicReference f1524c = new AtomicReference(null);
    public final HashMap d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f1525e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f1526f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f1527g = new HashMap();

    public static void a(FirebaseFirestore firebaseFirestore) {
        HashMap hashMap = f1520h;
        synchronized (hashMap) {
            try {
                if (((b) hashMap.get(firebaseFirestore)) != null) {
                    hashMap.remove(firebaseFirestore);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static b h(FirebaseFirestore firebaseFirestore) {
        b bVar;
        HashMap hashMap = f1520h;
        synchronized (hashMap) {
            bVar = (b) hashMap.get(firebaseFirestore);
        }
        return bVar;
    }

    public static FirebaseFirestore i(n nVar) {
        synchronized (f1520h) {
            try {
                FirebaseFirestore j3 = j(nVar.f1541a, nVar.f1543c);
                if (j3 != null) {
                    return j3;
                }
                FirebaseFirestore e3 = FirebaseFirestore.e(J0.h.e(nVar.f1541a), nVar.f1543c);
                e3.h(k(nVar));
                o(e3, nVar.f1543c);
                return e3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static FirebaseFirestore j(String str, String str2) {
        HashMap hashMap = f1520h;
        synchronized (hashMap) {
            try {
                for (Map.Entry entry : hashMap.entrySet()) {
                    J0.h hVar = ((b) entry.getValue()).f1504a.f4391g;
                    hVar.a();
                    if (hVar.f763b.equals(str) && ((b) entry.getValue()).f1505b.equals(str2)) {
                        return (FirebaseFirestore) entry.getKey();
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [T0.T, T0.S, java.lang.Object] */
    public static J k(n nVar) {
        long j3;
        I i3 = new I();
        String str = nVar.f1542b.f1555b;
        if (str != null) {
            i3.f1601a = str;
        }
        Boolean bool = nVar.f1542b.f1556c;
        if (bool != null) {
            i3.f1602b = bool.booleanValue();
        }
        Boolean bool2 = nVar.f1542b.f1554a;
        if (bool2 != null) {
            if (bool2.booleanValue()) {
                Long l3 = nVar.f1542b.d;
                if (l3 != null && l3.longValue() != -1) {
                    j3 = l3.longValue();
                } else {
                    j3 = 104857600;
                }
                i3.b(new V(j3));
            } else {
                U u = new U(0);
                ?? obj = new Object();
                obj.f1628a = u;
                i3.b(obj);
            }
        }
        return i3.a();
    }

    public static void o(FirebaseFirestore firebaseFirestore, String str) {
        HashMap hashMap = f1520h;
        synchronized (hashMap) {
            try {
                if (((b) hashMap.get(firebaseFirestore)) == null) {
                    hashMap.put(firebaseFirestore, new b(firebaseFirestore, str));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // I1.a
    public final void b(A1.b bVar) {
        n();
        this.f1523b = null;
    }

    @Override // J1.a
    public final void c(D1.d dVar) {
        this.f1524c.set((AbstractActivityC0042e) dVar.f371a);
    }

    @Override // J1.a
    public final void d(D1.d dVar) {
        this.f1524c.set((AbstractActivityC0042e) dVar.f371a);
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task didReinitializeFirebaseCore() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new E.g(10, this, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @Override // J1.a
    public final void e() {
        this.f1524c.set(null);
    }

    @Override // J1.a
    public final void f() {
        this.f1524c.set(null);
    }

    @Override // I1.a
    public final void g(A1.b bVar) {
        this.f1523b = (M1.f) bVar.f6b;
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_firestore", this);
        M1.f fVar = this.f1523b;
        m mVar = m.f1540e;
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.loadBundle", (Object) mVar).i0(new M1.b(this) { // from class: S1.l

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ g f1539b;

            {
                this.f1539b = this;
            }

            @Override // M1.b
            public final void e(Object obj, B.d dVar) {
                Long valueOf;
                switch (r2) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = (ArrayList) obj;
                        arrayList.add(0, this.f1539b.l("plugins.flutter.io/firebase_firestore/loadBundle", new T1.b(g.i((n) arrayList2.get(0)), (byte[]) arrayList2.get(1))));
                        dVar.b(arrayList);
                        return;
                    case 1:
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = (ArrayList) obj;
                        int i3 = 1;
                        t tVar = (t) arrayList4.get(4);
                        Boolean bool = (Boolean) arrayList4.get(5);
                        int i4 = y.V.h(2)[((Integer) arrayList4.get(6)).intValue()];
                        g gVar = this.f1539b;
                        Y A3 = AbstractC0221a.A(g.i((n) arrayList4.get(0)), (String) arrayList4.get(1), ((Boolean) arrayList4.get(2)).booleanValue(), (u) arrayList4.get(3));
                        if (A3 == null) {
                            dVar.b(AbstractC0708h.a0(new o("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null)));
                            return;
                        }
                        EnumC0117o y3 = AbstractC0221a.y(tVar.f1559b);
                        int x3 = AbstractC0221a.x(i4);
                        T1.a aVar = new T1.a(1);
                        aVar.f1693f = A3;
                        if (bool.booleanValue()) {
                            i3 = 2;
                        }
                        aVar.f1690b = i3;
                        aVar.f1691c = y3;
                        aVar.d = x3;
                        arrayList3.add(0, gVar.l("plugins.flutter.io/firebase_firestore/query", aVar));
                        dVar.b(arrayList3);
                        return;
                    case 2:
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = (ArrayList) obj;
                        n nVar = (n) arrayList6.get(0);
                        int i5 = 1;
                        k kVar = (k) arrayList6.get(1);
                        int i6 = y.V.h(2)[((Integer) arrayList6.get(3)).intValue()];
                        g gVar2 = this.f1539b;
                        g.i(nVar);
                        C0116n d = g.i(nVar).d(kVar.f1534a);
                        EnumC0117o y4 = AbstractC0221a.y(kVar.f1537e);
                        int x4 = AbstractC0221a.x(i6);
                        T1.a aVar2 = new T1.a(0);
                        aVar2.f1693f = d;
                        if (((Boolean) arrayList6.get(2)).booleanValue()) {
                            i5 = 2;
                        }
                        aVar2.f1690b = i5;
                        aVar2.f1691c = y4;
                        aVar2.d = x4;
                        arrayList5.add(0, gVar2.l("plugins.flutter.io/firebase_firestore/document", aVar2));
                        dVar.b(arrayList5);
                        return;
                    case 3:
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = (ArrayList) obj;
                        n nVar2 = (n) arrayList8.get(0);
                        Number number = (Number) arrayList8.get(1);
                        Number number2 = (Number) arrayList8.get(2);
                        Long l3 = null;
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l3 = Long.valueOf(number2.longValue());
                        }
                        g gVar3 = this.f1539b;
                        FirebaseFirestore i7 = g.i(nVar2);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        T1.e eVar = new T1.e(new A1.g(3, gVar3, lowerCase), i7, valueOf, l3);
                        gVar3.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, eVar);
                        gVar3.f1527g.put(lowerCase, eVar);
                        arrayList7.add(0, lowerCase);
                        dVar.b(arrayList7);
                        return;
                    case 4:
                        ArrayList arrayList9 = new ArrayList();
                        g gVar4 = this.f1539b;
                        FirebaseFirestore i8 = g.i((n) ((ArrayList) obj).get(0));
                        A1.p pVar = new A1.p(3);
                        pVar.f46c = i8;
                        arrayList9.add(0, gVar4.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", pVar));
                        dVar.b(arrayList9);
                        return;
                    case 5:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        int i9 = y.V.h(2)[((Integer) arrayList11.get(1)).intValue()];
                        T1.e eVar2 = (T1.e) this.f1539b.f1527g.get((String) arrayList11.get(0));
                        Objects.requireNonNull(eVar2);
                        eVar2.f1706f = i9;
                        eVar2.f1707g = (List) arrayList11.get(2);
                        eVar2.f1705e.release();
                        arrayList10.add(0, null);
                        dVar.b(arrayList10);
                        return;
                    default:
                        ArrayList arrayList12 = new ArrayList();
                        ArrayList arrayList13 = (ArrayList) obj;
                        FlutterFirebasePlugin.cachedThreadPool.execute(new d(this.f1539b, (n) arrayList13.get(0), (String) arrayList13.get(2), (String) arrayList13.get(1), new Q1.x(arrayList12, dVar, 10), 0));
                        return;
                }
            }
        });
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.namedQueryGet", (Object) mVar).i0(new J0.i(this, 11));
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.clearPersistence", (Object) mVar).i0(new J0.i(this, 13));
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.disableNetwork", (Object) mVar).i0(new J0.i(this, 14));
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.enableNetwork", (Object) mVar).i0(new J0.i(this, 15));
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.terminate", (Object) mVar).i0(new J0.i(this, 16));
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.waitForPendingWrites", (Object) mVar).i0(new J0.i(this, 17));
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.setIndexConfiguration", (Object) mVar).i0(new J0.i(this, 18));
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.setLoggingEnabled", (Object) mVar).i0(new J0.i(this, 19));
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.snapshotsInSyncSetup", (Object) mVar).i0(new M1.b(this) { // from class: S1.l

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ g f1539b;

            {
                this.f1539b = this;
            }

            @Override // M1.b
            public final void e(Object obj, B.d dVar) {
                Long valueOf;
                switch (r2) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = (ArrayList) obj;
                        arrayList.add(0, this.f1539b.l("plugins.flutter.io/firebase_firestore/loadBundle", new T1.b(g.i((n) arrayList2.get(0)), (byte[]) arrayList2.get(1))));
                        dVar.b(arrayList);
                        return;
                    case 1:
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = (ArrayList) obj;
                        int i3 = 1;
                        t tVar = (t) arrayList4.get(4);
                        Boolean bool = (Boolean) arrayList4.get(5);
                        int i4 = y.V.h(2)[((Integer) arrayList4.get(6)).intValue()];
                        g gVar = this.f1539b;
                        Y A3 = AbstractC0221a.A(g.i((n) arrayList4.get(0)), (String) arrayList4.get(1), ((Boolean) arrayList4.get(2)).booleanValue(), (u) arrayList4.get(3));
                        if (A3 == null) {
                            dVar.b(AbstractC0708h.a0(new o("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null)));
                            return;
                        }
                        EnumC0117o y3 = AbstractC0221a.y(tVar.f1559b);
                        int x3 = AbstractC0221a.x(i4);
                        T1.a aVar = new T1.a(1);
                        aVar.f1693f = A3;
                        if (bool.booleanValue()) {
                            i3 = 2;
                        }
                        aVar.f1690b = i3;
                        aVar.f1691c = y3;
                        aVar.d = x3;
                        arrayList3.add(0, gVar.l("plugins.flutter.io/firebase_firestore/query", aVar));
                        dVar.b(arrayList3);
                        return;
                    case 2:
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = (ArrayList) obj;
                        n nVar = (n) arrayList6.get(0);
                        int i5 = 1;
                        k kVar = (k) arrayList6.get(1);
                        int i6 = y.V.h(2)[((Integer) arrayList6.get(3)).intValue()];
                        g gVar2 = this.f1539b;
                        g.i(nVar);
                        C0116n d = g.i(nVar).d(kVar.f1534a);
                        EnumC0117o y4 = AbstractC0221a.y(kVar.f1537e);
                        int x4 = AbstractC0221a.x(i6);
                        T1.a aVar2 = new T1.a(0);
                        aVar2.f1693f = d;
                        if (((Boolean) arrayList6.get(2)).booleanValue()) {
                            i5 = 2;
                        }
                        aVar2.f1690b = i5;
                        aVar2.f1691c = y4;
                        aVar2.d = x4;
                        arrayList5.add(0, gVar2.l("plugins.flutter.io/firebase_firestore/document", aVar2));
                        dVar.b(arrayList5);
                        return;
                    case 3:
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = (ArrayList) obj;
                        n nVar2 = (n) arrayList8.get(0);
                        Number number = (Number) arrayList8.get(1);
                        Number number2 = (Number) arrayList8.get(2);
                        Long l3 = null;
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l3 = Long.valueOf(number2.longValue());
                        }
                        g gVar3 = this.f1539b;
                        FirebaseFirestore i7 = g.i(nVar2);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        T1.e eVar = new T1.e(new A1.g(3, gVar3, lowerCase), i7, valueOf, l3);
                        gVar3.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, eVar);
                        gVar3.f1527g.put(lowerCase, eVar);
                        arrayList7.add(0, lowerCase);
                        dVar.b(arrayList7);
                        return;
                    case 4:
                        ArrayList arrayList9 = new ArrayList();
                        g gVar4 = this.f1539b;
                        FirebaseFirestore i8 = g.i((n) ((ArrayList) obj).get(0));
                        A1.p pVar = new A1.p(3);
                        pVar.f46c = i8;
                        arrayList9.add(0, gVar4.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", pVar));
                        dVar.b(arrayList9);
                        return;
                    case 5:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        int i9 = y.V.h(2)[((Integer) arrayList11.get(1)).intValue()];
                        T1.e eVar2 = (T1.e) this.f1539b.f1527g.get((String) arrayList11.get(0));
                        Objects.requireNonNull(eVar2);
                        eVar2.f1706f = i9;
                        eVar2.f1707g = (List) arrayList11.get(2);
                        eVar2.f1705e.release();
                        arrayList10.add(0, null);
                        dVar.b(arrayList10);
                        return;
                    default:
                        ArrayList arrayList12 = new ArrayList();
                        ArrayList arrayList13 = (ArrayList) obj;
                        FlutterFirebasePlugin.cachedThreadPool.execute(new d(this.f1539b, (n) arrayList13.get(0), (String) arrayList13.get(2), (String) arrayList13.get(1), new Q1.x(arrayList12, dVar, 10), 0));
                        return;
                }
            }
        });
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.transactionCreate", (Object) mVar).i0(new M1.b(this) { // from class: S1.l

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ g f1539b;

            {
                this.f1539b = this;
            }

            @Override // M1.b
            public final void e(Object obj, B.d dVar) {
                Long valueOf;
                switch (r2) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = (ArrayList) obj;
                        arrayList.add(0, this.f1539b.l("plugins.flutter.io/firebase_firestore/loadBundle", new T1.b(g.i((n) arrayList2.get(0)), (byte[]) arrayList2.get(1))));
                        dVar.b(arrayList);
                        return;
                    case 1:
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = (ArrayList) obj;
                        int i3 = 1;
                        t tVar = (t) arrayList4.get(4);
                        Boolean bool = (Boolean) arrayList4.get(5);
                        int i4 = y.V.h(2)[((Integer) arrayList4.get(6)).intValue()];
                        g gVar = this.f1539b;
                        Y A3 = AbstractC0221a.A(g.i((n) arrayList4.get(0)), (String) arrayList4.get(1), ((Boolean) arrayList4.get(2)).booleanValue(), (u) arrayList4.get(3));
                        if (A3 == null) {
                            dVar.b(AbstractC0708h.a0(new o("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null)));
                            return;
                        }
                        EnumC0117o y3 = AbstractC0221a.y(tVar.f1559b);
                        int x3 = AbstractC0221a.x(i4);
                        T1.a aVar = new T1.a(1);
                        aVar.f1693f = A3;
                        if (bool.booleanValue()) {
                            i3 = 2;
                        }
                        aVar.f1690b = i3;
                        aVar.f1691c = y3;
                        aVar.d = x3;
                        arrayList3.add(0, gVar.l("plugins.flutter.io/firebase_firestore/query", aVar));
                        dVar.b(arrayList3);
                        return;
                    case 2:
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = (ArrayList) obj;
                        n nVar = (n) arrayList6.get(0);
                        int i5 = 1;
                        k kVar = (k) arrayList6.get(1);
                        int i6 = y.V.h(2)[((Integer) arrayList6.get(3)).intValue()];
                        g gVar2 = this.f1539b;
                        g.i(nVar);
                        C0116n d = g.i(nVar).d(kVar.f1534a);
                        EnumC0117o y4 = AbstractC0221a.y(kVar.f1537e);
                        int x4 = AbstractC0221a.x(i6);
                        T1.a aVar2 = new T1.a(0);
                        aVar2.f1693f = d;
                        if (((Boolean) arrayList6.get(2)).booleanValue()) {
                            i5 = 2;
                        }
                        aVar2.f1690b = i5;
                        aVar2.f1691c = y4;
                        aVar2.d = x4;
                        arrayList5.add(0, gVar2.l("plugins.flutter.io/firebase_firestore/document", aVar2));
                        dVar.b(arrayList5);
                        return;
                    case 3:
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = (ArrayList) obj;
                        n nVar2 = (n) arrayList8.get(0);
                        Number number = (Number) arrayList8.get(1);
                        Number number2 = (Number) arrayList8.get(2);
                        Long l3 = null;
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l3 = Long.valueOf(number2.longValue());
                        }
                        g gVar3 = this.f1539b;
                        FirebaseFirestore i7 = g.i(nVar2);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        T1.e eVar = new T1.e(new A1.g(3, gVar3, lowerCase), i7, valueOf, l3);
                        gVar3.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, eVar);
                        gVar3.f1527g.put(lowerCase, eVar);
                        arrayList7.add(0, lowerCase);
                        dVar.b(arrayList7);
                        return;
                    case 4:
                        ArrayList arrayList9 = new ArrayList();
                        g gVar4 = this.f1539b;
                        FirebaseFirestore i8 = g.i((n) ((ArrayList) obj).get(0));
                        A1.p pVar = new A1.p(3);
                        pVar.f46c = i8;
                        arrayList9.add(0, gVar4.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", pVar));
                        dVar.b(arrayList9);
                        return;
                    case 5:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        int i9 = y.V.h(2)[((Integer) arrayList11.get(1)).intValue()];
                        T1.e eVar2 = (T1.e) this.f1539b.f1527g.get((String) arrayList11.get(0));
                        Objects.requireNonNull(eVar2);
                        eVar2.f1706f = i9;
                        eVar2.f1707g = (List) arrayList11.get(2);
                        eVar2.f1705e.release();
                        arrayList10.add(0, null);
                        dVar.b(arrayList10);
                        return;
                    default:
                        ArrayList arrayList12 = new ArrayList();
                        ArrayList arrayList13 = (ArrayList) obj;
                        FlutterFirebasePlugin.cachedThreadPool.execute(new d(this.f1539b, (n) arrayList13.get(0), (String) arrayList13.get(2), (String) arrayList13.get(1), new Q1.x(arrayList12, dVar, 10), 0));
                        return;
                }
            }
        });
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.transactionStoreResult", (Object) mVar).i0(new M1.b(this) { // from class: S1.l

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ g f1539b;

            {
                this.f1539b = this;
            }

            @Override // M1.b
            public final void e(Object obj, B.d dVar) {
                Long valueOf;
                switch (r2) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = (ArrayList) obj;
                        arrayList.add(0, this.f1539b.l("plugins.flutter.io/firebase_firestore/loadBundle", new T1.b(g.i((n) arrayList2.get(0)), (byte[]) arrayList2.get(1))));
                        dVar.b(arrayList);
                        return;
                    case 1:
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = (ArrayList) obj;
                        int i3 = 1;
                        t tVar = (t) arrayList4.get(4);
                        Boolean bool = (Boolean) arrayList4.get(5);
                        int i4 = y.V.h(2)[((Integer) arrayList4.get(6)).intValue()];
                        g gVar = this.f1539b;
                        Y A3 = AbstractC0221a.A(g.i((n) arrayList4.get(0)), (String) arrayList4.get(1), ((Boolean) arrayList4.get(2)).booleanValue(), (u) arrayList4.get(3));
                        if (A3 == null) {
                            dVar.b(AbstractC0708h.a0(new o("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null)));
                            return;
                        }
                        EnumC0117o y3 = AbstractC0221a.y(tVar.f1559b);
                        int x3 = AbstractC0221a.x(i4);
                        T1.a aVar = new T1.a(1);
                        aVar.f1693f = A3;
                        if (bool.booleanValue()) {
                            i3 = 2;
                        }
                        aVar.f1690b = i3;
                        aVar.f1691c = y3;
                        aVar.d = x3;
                        arrayList3.add(0, gVar.l("plugins.flutter.io/firebase_firestore/query", aVar));
                        dVar.b(arrayList3);
                        return;
                    case 2:
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = (ArrayList) obj;
                        n nVar = (n) arrayList6.get(0);
                        int i5 = 1;
                        k kVar = (k) arrayList6.get(1);
                        int i6 = y.V.h(2)[((Integer) arrayList6.get(3)).intValue()];
                        g gVar2 = this.f1539b;
                        g.i(nVar);
                        C0116n d = g.i(nVar).d(kVar.f1534a);
                        EnumC0117o y4 = AbstractC0221a.y(kVar.f1537e);
                        int x4 = AbstractC0221a.x(i6);
                        T1.a aVar2 = new T1.a(0);
                        aVar2.f1693f = d;
                        if (((Boolean) arrayList6.get(2)).booleanValue()) {
                            i5 = 2;
                        }
                        aVar2.f1690b = i5;
                        aVar2.f1691c = y4;
                        aVar2.d = x4;
                        arrayList5.add(0, gVar2.l("plugins.flutter.io/firebase_firestore/document", aVar2));
                        dVar.b(arrayList5);
                        return;
                    case 3:
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = (ArrayList) obj;
                        n nVar2 = (n) arrayList8.get(0);
                        Number number = (Number) arrayList8.get(1);
                        Number number2 = (Number) arrayList8.get(2);
                        Long l3 = null;
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l3 = Long.valueOf(number2.longValue());
                        }
                        g gVar3 = this.f1539b;
                        FirebaseFirestore i7 = g.i(nVar2);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        T1.e eVar = new T1.e(new A1.g(3, gVar3, lowerCase), i7, valueOf, l3);
                        gVar3.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, eVar);
                        gVar3.f1527g.put(lowerCase, eVar);
                        arrayList7.add(0, lowerCase);
                        dVar.b(arrayList7);
                        return;
                    case 4:
                        ArrayList arrayList9 = new ArrayList();
                        g gVar4 = this.f1539b;
                        FirebaseFirestore i8 = g.i((n) ((ArrayList) obj).get(0));
                        A1.p pVar = new A1.p(3);
                        pVar.f46c = i8;
                        arrayList9.add(0, gVar4.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", pVar));
                        dVar.b(arrayList9);
                        return;
                    case 5:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        int i9 = y.V.h(2)[((Integer) arrayList11.get(1)).intValue()];
                        T1.e eVar2 = (T1.e) this.f1539b.f1527g.get((String) arrayList11.get(0));
                        Objects.requireNonNull(eVar2);
                        eVar2.f1706f = i9;
                        eVar2.f1707g = (List) arrayList11.get(2);
                        eVar2.f1705e.release();
                        arrayList10.add(0, null);
                        dVar.b(arrayList10);
                        return;
                    default:
                        ArrayList arrayList12 = new ArrayList();
                        ArrayList arrayList13 = (ArrayList) obj;
                        FlutterFirebasePlugin.cachedThreadPool.execute(new d(this.f1539b, (n) arrayList13.get(0), (String) arrayList13.get(2), (String) arrayList13.get(1), new Q1.x(arrayList12, dVar, 10), 0));
                        return;
                }
            }
        });
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.transactionGet", (Object) mVar).i0(new M1.b(this) { // from class: S1.l

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ g f1539b;

            {
                this.f1539b = this;
            }

            @Override // M1.b
            public final void e(Object obj, B.d dVar) {
                Long valueOf;
                switch (r2) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = (ArrayList) obj;
                        arrayList.add(0, this.f1539b.l("plugins.flutter.io/firebase_firestore/loadBundle", new T1.b(g.i((n) arrayList2.get(0)), (byte[]) arrayList2.get(1))));
                        dVar.b(arrayList);
                        return;
                    case 1:
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = (ArrayList) obj;
                        int i3 = 1;
                        t tVar = (t) arrayList4.get(4);
                        Boolean bool = (Boolean) arrayList4.get(5);
                        int i4 = y.V.h(2)[((Integer) arrayList4.get(6)).intValue()];
                        g gVar = this.f1539b;
                        Y A3 = AbstractC0221a.A(g.i((n) arrayList4.get(0)), (String) arrayList4.get(1), ((Boolean) arrayList4.get(2)).booleanValue(), (u) arrayList4.get(3));
                        if (A3 == null) {
                            dVar.b(AbstractC0708h.a0(new o("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null)));
                            return;
                        }
                        EnumC0117o y3 = AbstractC0221a.y(tVar.f1559b);
                        int x3 = AbstractC0221a.x(i4);
                        T1.a aVar = new T1.a(1);
                        aVar.f1693f = A3;
                        if (bool.booleanValue()) {
                            i3 = 2;
                        }
                        aVar.f1690b = i3;
                        aVar.f1691c = y3;
                        aVar.d = x3;
                        arrayList3.add(0, gVar.l("plugins.flutter.io/firebase_firestore/query", aVar));
                        dVar.b(arrayList3);
                        return;
                    case 2:
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = (ArrayList) obj;
                        n nVar = (n) arrayList6.get(0);
                        int i5 = 1;
                        k kVar = (k) arrayList6.get(1);
                        int i6 = y.V.h(2)[((Integer) arrayList6.get(3)).intValue()];
                        g gVar2 = this.f1539b;
                        g.i(nVar);
                        C0116n d = g.i(nVar).d(kVar.f1534a);
                        EnumC0117o y4 = AbstractC0221a.y(kVar.f1537e);
                        int x4 = AbstractC0221a.x(i6);
                        T1.a aVar2 = new T1.a(0);
                        aVar2.f1693f = d;
                        if (((Boolean) arrayList6.get(2)).booleanValue()) {
                            i5 = 2;
                        }
                        aVar2.f1690b = i5;
                        aVar2.f1691c = y4;
                        aVar2.d = x4;
                        arrayList5.add(0, gVar2.l("plugins.flutter.io/firebase_firestore/document", aVar2));
                        dVar.b(arrayList5);
                        return;
                    case 3:
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = (ArrayList) obj;
                        n nVar2 = (n) arrayList8.get(0);
                        Number number = (Number) arrayList8.get(1);
                        Number number2 = (Number) arrayList8.get(2);
                        Long l3 = null;
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l3 = Long.valueOf(number2.longValue());
                        }
                        g gVar3 = this.f1539b;
                        FirebaseFirestore i7 = g.i(nVar2);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        T1.e eVar = new T1.e(new A1.g(3, gVar3, lowerCase), i7, valueOf, l3);
                        gVar3.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, eVar);
                        gVar3.f1527g.put(lowerCase, eVar);
                        arrayList7.add(0, lowerCase);
                        dVar.b(arrayList7);
                        return;
                    case 4:
                        ArrayList arrayList9 = new ArrayList();
                        g gVar4 = this.f1539b;
                        FirebaseFirestore i8 = g.i((n) ((ArrayList) obj).get(0));
                        A1.p pVar = new A1.p(3);
                        pVar.f46c = i8;
                        arrayList9.add(0, gVar4.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", pVar));
                        dVar.b(arrayList9);
                        return;
                    case 5:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        int i9 = y.V.h(2)[((Integer) arrayList11.get(1)).intValue()];
                        T1.e eVar2 = (T1.e) this.f1539b.f1527g.get((String) arrayList11.get(0));
                        Objects.requireNonNull(eVar2);
                        eVar2.f1706f = i9;
                        eVar2.f1707g = (List) arrayList11.get(2);
                        eVar2.f1705e.release();
                        arrayList10.add(0, null);
                        dVar.b(arrayList10);
                        return;
                    default:
                        ArrayList arrayList12 = new ArrayList();
                        ArrayList arrayList13 = (ArrayList) obj;
                        FlutterFirebasePlugin.cachedThreadPool.execute(new d(this.f1539b, (n) arrayList13.get(0), (String) arrayList13.get(2), (String) arrayList13.get(1), new Q1.x(arrayList12, dVar, 10), 0));
                        return;
                }
            }
        });
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceSet", (Object) mVar).i0(new J0.i(this, 20));
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceUpdate", (Object) mVar).i0(new J0.i(this, 21));
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceGet", (Object) mVar).i0(new J0.i(this, 22));
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceDelete", (Object) mVar).i0(new J0.i(this, 23));
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.queryGet", (Object) mVar).i0(new J0.i(this, 24));
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.aggregateQuery", (Object) mVar).i0(new J0.i(this, 25));
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.writeBatchCommit", (Object) mVar).i0(new J0.i(this, 10));
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.querySnapshot", (Object) mVar).i0(new M1.b(this) { // from class: S1.l

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ g f1539b;

            {
                this.f1539b = this;
            }

            @Override // M1.b
            public final void e(Object obj, B.d dVar) {
                Long valueOf;
                switch (r2) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = (ArrayList) obj;
                        arrayList.add(0, this.f1539b.l("plugins.flutter.io/firebase_firestore/loadBundle", new T1.b(g.i((n) arrayList2.get(0)), (byte[]) arrayList2.get(1))));
                        dVar.b(arrayList);
                        return;
                    case 1:
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = (ArrayList) obj;
                        int i3 = 1;
                        t tVar = (t) arrayList4.get(4);
                        Boolean bool = (Boolean) arrayList4.get(5);
                        int i4 = y.V.h(2)[((Integer) arrayList4.get(6)).intValue()];
                        g gVar = this.f1539b;
                        Y A3 = AbstractC0221a.A(g.i((n) arrayList4.get(0)), (String) arrayList4.get(1), ((Boolean) arrayList4.get(2)).booleanValue(), (u) arrayList4.get(3));
                        if (A3 == null) {
                            dVar.b(AbstractC0708h.a0(new o("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null)));
                            return;
                        }
                        EnumC0117o y3 = AbstractC0221a.y(tVar.f1559b);
                        int x3 = AbstractC0221a.x(i4);
                        T1.a aVar = new T1.a(1);
                        aVar.f1693f = A3;
                        if (bool.booleanValue()) {
                            i3 = 2;
                        }
                        aVar.f1690b = i3;
                        aVar.f1691c = y3;
                        aVar.d = x3;
                        arrayList3.add(0, gVar.l("plugins.flutter.io/firebase_firestore/query", aVar));
                        dVar.b(arrayList3);
                        return;
                    case 2:
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = (ArrayList) obj;
                        n nVar = (n) arrayList6.get(0);
                        int i5 = 1;
                        k kVar = (k) arrayList6.get(1);
                        int i6 = y.V.h(2)[((Integer) arrayList6.get(3)).intValue()];
                        g gVar2 = this.f1539b;
                        g.i(nVar);
                        C0116n d = g.i(nVar).d(kVar.f1534a);
                        EnumC0117o y4 = AbstractC0221a.y(kVar.f1537e);
                        int x4 = AbstractC0221a.x(i6);
                        T1.a aVar2 = new T1.a(0);
                        aVar2.f1693f = d;
                        if (((Boolean) arrayList6.get(2)).booleanValue()) {
                            i5 = 2;
                        }
                        aVar2.f1690b = i5;
                        aVar2.f1691c = y4;
                        aVar2.d = x4;
                        arrayList5.add(0, gVar2.l("plugins.flutter.io/firebase_firestore/document", aVar2));
                        dVar.b(arrayList5);
                        return;
                    case 3:
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = (ArrayList) obj;
                        n nVar2 = (n) arrayList8.get(0);
                        Number number = (Number) arrayList8.get(1);
                        Number number2 = (Number) arrayList8.get(2);
                        Long l3 = null;
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l3 = Long.valueOf(number2.longValue());
                        }
                        g gVar3 = this.f1539b;
                        FirebaseFirestore i7 = g.i(nVar2);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        T1.e eVar = new T1.e(new A1.g(3, gVar3, lowerCase), i7, valueOf, l3);
                        gVar3.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, eVar);
                        gVar3.f1527g.put(lowerCase, eVar);
                        arrayList7.add(0, lowerCase);
                        dVar.b(arrayList7);
                        return;
                    case 4:
                        ArrayList arrayList9 = new ArrayList();
                        g gVar4 = this.f1539b;
                        FirebaseFirestore i8 = g.i((n) ((ArrayList) obj).get(0));
                        A1.p pVar = new A1.p(3);
                        pVar.f46c = i8;
                        arrayList9.add(0, gVar4.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", pVar));
                        dVar.b(arrayList9);
                        return;
                    case 5:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        int i9 = y.V.h(2)[((Integer) arrayList11.get(1)).intValue()];
                        T1.e eVar2 = (T1.e) this.f1539b.f1527g.get((String) arrayList11.get(0));
                        Objects.requireNonNull(eVar2);
                        eVar2.f1706f = i9;
                        eVar2.f1707g = (List) arrayList11.get(2);
                        eVar2.f1705e.release();
                        arrayList10.add(0, null);
                        dVar.b(arrayList10);
                        return;
                    default:
                        ArrayList arrayList12 = new ArrayList();
                        ArrayList arrayList13 = (ArrayList) obj;
                        FlutterFirebasePlugin.cachedThreadPool.execute(new d(this.f1539b, (n) arrayList13.get(0), (String) arrayList13.get(2), (String) arrayList13.get(1), new Q1.x(arrayList12, dVar, 10), 0));
                        return;
                }
            }
        });
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceSnapshot", (Object) mVar).i0(new M1.b(this) { // from class: S1.l

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ g f1539b;

            {
                this.f1539b = this;
            }

            @Override // M1.b
            public final void e(Object obj, B.d dVar) {
                Long valueOf;
                switch (r2) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = (ArrayList) obj;
                        arrayList.add(0, this.f1539b.l("plugins.flutter.io/firebase_firestore/loadBundle", new T1.b(g.i((n) arrayList2.get(0)), (byte[]) arrayList2.get(1))));
                        dVar.b(arrayList);
                        return;
                    case 1:
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = (ArrayList) obj;
                        int i3 = 1;
                        t tVar = (t) arrayList4.get(4);
                        Boolean bool = (Boolean) arrayList4.get(5);
                        int i4 = y.V.h(2)[((Integer) arrayList4.get(6)).intValue()];
                        g gVar = this.f1539b;
                        Y A3 = AbstractC0221a.A(g.i((n) arrayList4.get(0)), (String) arrayList4.get(1), ((Boolean) arrayList4.get(2)).booleanValue(), (u) arrayList4.get(3));
                        if (A3 == null) {
                            dVar.b(AbstractC0708h.a0(new o("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null)));
                            return;
                        }
                        EnumC0117o y3 = AbstractC0221a.y(tVar.f1559b);
                        int x3 = AbstractC0221a.x(i4);
                        T1.a aVar = new T1.a(1);
                        aVar.f1693f = A3;
                        if (bool.booleanValue()) {
                            i3 = 2;
                        }
                        aVar.f1690b = i3;
                        aVar.f1691c = y3;
                        aVar.d = x3;
                        arrayList3.add(0, gVar.l("plugins.flutter.io/firebase_firestore/query", aVar));
                        dVar.b(arrayList3);
                        return;
                    case 2:
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = (ArrayList) obj;
                        n nVar = (n) arrayList6.get(0);
                        int i5 = 1;
                        k kVar = (k) arrayList6.get(1);
                        int i6 = y.V.h(2)[((Integer) arrayList6.get(3)).intValue()];
                        g gVar2 = this.f1539b;
                        g.i(nVar);
                        C0116n d = g.i(nVar).d(kVar.f1534a);
                        EnumC0117o y4 = AbstractC0221a.y(kVar.f1537e);
                        int x4 = AbstractC0221a.x(i6);
                        T1.a aVar2 = new T1.a(0);
                        aVar2.f1693f = d;
                        if (((Boolean) arrayList6.get(2)).booleanValue()) {
                            i5 = 2;
                        }
                        aVar2.f1690b = i5;
                        aVar2.f1691c = y4;
                        aVar2.d = x4;
                        arrayList5.add(0, gVar2.l("plugins.flutter.io/firebase_firestore/document", aVar2));
                        dVar.b(arrayList5);
                        return;
                    case 3:
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = (ArrayList) obj;
                        n nVar2 = (n) arrayList8.get(0);
                        Number number = (Number) arrayList8.get(1);
                        Number number2 = (Number) arrayList8.get(2);
                        Long l3 = null;
                        if (number == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(number.longValue());
                        }
                        if (number2 != null) {
                            l3 = Long.valueOf(number2.longValue());
                        }
                        g gVar3 = this.f1539b;
                        FirebaseFirestore i7 = g.i(nVar2);
                        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
                        T1.e eVar = new T1.e(new A1.g(3, gVar3, lowerCase), i7, valueOf, l3);
                        gVar3.m("plugins.flutter.io/firebase_firestore/transaction", lowerCase, eVar);
                        gVar3.f1527g.put(lowerCase, eVar);
                        arrayList7.add(0, lowerCase);
                        dVar.b(arrayList7);
                        return;
                    case 4:
                        ArrayList arrayList9 = new ArrayList();
                        g gVar4 = this.f1539b;
                        FirebaseFirestore i8 = g.i((n) ((ArrayList) obj).get(0));
                        A1.p pVar = new A1.p(3);
                        pVar.f46c = i8;
                        arrayList9.add(0, gVar4.l("plugins.flutter.io/firebase_firestore/snapshotsInSync", pVar));
                        dVar.b(arrayList9);
                        return;
                    case 5:
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = (ArrayList) obj;
                        int i9 = y.V.h(2)[((Integer) arrayList11.get(1)).intValue()];
                        T1.e eVar2 = (T1.e) this.f1539b.f1527g.get((String) arrayList11.get(0));
                        Objects.requireNonNull(eVar2);
                        eVar2.f1706f = i9;
                        eVar2.f1707g = (List) arrayList11.get(2);
                        eVar2.f1705e.release();
                        arrayList10.add(0, null);
                        dVar.b(arrayList10);
                        return;
                    default:
                        ArrayList arrayList12 = new ArrayList();
                        ArrayList arrayList13 = (ArrayList) obj;
                        FlutterFirebasePlugin.cachedThreadPool.execute(new d(this.f1539b, (n) arrayList13.get(0), (String) arrayList13.get(2), (String) arrayList13.get(1), new Q1.x(arrayList12, dVar, 10), 0));
                        return;
                }
            }
        });
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.persistenceCacheIndexManagerRequest", (Object) mVar).i0(new J0.i(this, 12));
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task getPluginConstantsForFirebaseApp(J0.h hVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new R1.f(1, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    public final String l(String str, M1.h hVar) {
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        m(str, lowerCase, hVar);
        return lowerCase;
    }

    public final void m(String str, String str2, M1.h hVar) {
        M1.i iVar = new M1.i(this.f1523b, z.g(str, "/", str2), this.f1522a);
        iVar.a(hVar);
        this.f1525e.put(str2, iVar);
        this.f1526f.put(str2, hVar);
    }

    public final void n() {
        synchronized (this.f1525e) {
            try {
                for (String str : this.f1525e.keySet()) {
                    M1.i iVar = (M1.i) this.f1525e.get(str);
                    Objects.requireNonNull(iVar);
                    iVar.a(null);
                }
                this.f1525e.clear();
            } finally {
            }
        }
        synchronized (this.f1526f) {
            try {
                for (String str2 : this.f1526f.keySet()) {
                    M1.h hVar = (M1.h) this.f1526f.get(str2);
                    Objects.requireNonNull(hVar);
                    hVar.b();
                }
                this.f1526f.clear();
            } finally {
            }
        }
        this.f1527g.clear();
    }
}
