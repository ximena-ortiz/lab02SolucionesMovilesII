package d0;

import C1.r;
import J0.q;
import M0.AbstractC0065o;
import M0.C0051a;
import M0.C0052b;
import M0.C0066p;
import M1.s;
import N0.C0073e;
import T0.AbstractC0126y;
import T0.C0109g;
import T0.C0116n;
import T0.C0120s;
import T0.C0121t;
import T0.C0122u;
import T0.C0123v;
import T0.C0124w;
import T0.C0125x;
import T0.L;
import T0.i0;
import W0.K;
import W1.InterfaceC0162n;
import Z0.o;
import a1.AbstractC0225c;
import a1.C0228f;
import a1.C0229g;
import a1.C0233k;
import a1.C0236n;
import a2.E0;
import a2.InterfaceC0253b1;
import a2.U0;
import android.content.Context;
import android.util.Log;
import androidx.lifecycle.z;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.fido.zzp;
import com.google.android.gms.internal.fido.zzs;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.F0;
import d1.AbstractC0520l;
import d1.C0519k;
import e.C0532a;
import e.InterfaceC0533b;
import e0.C0545i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import n0.AbstractC0644a;
import n1.A0;
import n1.C0651c;
import n1.C0653d;
import n1.G0;
import n1.H;
import n1.H0;
import p0.AbstractC0708h;
import s0.BinderC0738b;
import s0.C0737a;
import t0.C0793y;
import y.AbstractComponentCallbacksC0856t;
import y.DialogInterface$OnCancelListenerC0853p;
import y.J;
import y0.C0869b;
import y0.C0878k;
import z1.C0900a;
import z1.C0901b;
/* loaded from: classes.dex */
public final class j implements E2.d, M1.m, Continuation, InterfaceC0162n, E0, InterfaceC0253b1, InterfaceC0433u, z, InterfaceC0533b {

    /* renamed from: c  reason: collision with root package name */
    public static j f4625c;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4626a;

    /* renamed from: b  reason: collision with root package name */
    public Object f4627b;

    public /* synthetic */ j(Object obj, int i3) {
        this.f4626a = i3;
        this.f4627b = obj;
    }

    public static synchronized j A(Context context) {
        j C3;
        synchronized (j.class) {
            C3 = C(context.getApplicationContext());
        }
        return C3;
    }

    public static synchronized j C(Context context) {
        synchronized (j.class) {
            j jVar = f4625c;
            if (jVar != null) {
                return jVar;
            }
            j jVar2 = new j(context);
            f4625c = jVar2;
            return jVar2;
        }
    }

    public static H0 w(q qVar) {
        G0 S = H0.S();
        com.google.protobuf.E0 A3 = F0.A();
        A3.f(qVar.f780a);
        A3.d();
        F0.w((F0) A3.f4420b, (qVar.f781b / 1000) * 1000);
        S.l(A3);
        return (H0) S.b();
    }

    public synchronized void B() {
        b bVar = (b) this.f4627b;
        ReentrantLock reentrantLock = bVar.f4605a;
        reentrantLock.lock();
        bVar.f4606b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override // W1.InterfaceC0162n
    public void a(float f3) {
        ((C0878k) this.f4627b).f6227i = f3;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
    public void accept(Object obj, Object obj2) {
        ((zzs) ((zzp) obj).getService()).zzc(new BinderC0738b((TaskCompletionSource) obj2), (C0793y) this.f4627b);
    }

    @Override // W1.InterfaceC0162n
    public void b(boolean z3) {
        ((C0878k) this.f4627b).f6228j = z3;
    }

    @Override // W1.InterfaceC0162n
    public void c(float f3) {
        C0878k c0878k = (C0878k) this.f4627b;
        boolean z3 = false;
        if (f3 >= 0.0f && f3 <= 1.0f) {
            z3 = true;
        }
        F.a("Transparency must be in the range [0..1]", z3);
        c0878k.f6229k = f3;
    }

    @Override // W1.InterfaceC0162n
    public void d(float f3, float f4) {
        C0878k c0878k = (C0878k) this.f4627b;
        c0878k.f6230l = f3;
        c0878k.f6231m = f4;
    }

    @Override // a2.E0
    public void e() {
        ((AtomicLong) this.f4627b).getAndAdd(1L);
    }

    @Override // W1.InterfaceC0162n
    public void f(boolean z3) {
        ((C0878k) this.f4627b).f6232n = z3;
    }

    @Override // e.InterfaceC0533b
    public void g(Object obj) {
        C0532a c0532a = (C0532a) obj;
        J j3 = (J) this.f4627b;
        y.F f3 = (y.F) j3.f5979E.pollFirst();
        if (f3 == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        L1.m mVar = j3.f5991c;
        String str = f3.f5970a;
        AbstractComponentCallbacksC0856t g3 = mVar.g(str);
        if (g3 == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        g3.v(f3.f5971b, c0532a.f4732a, c0532a.f4733b);
    }

    @Override // W1.InterfaceC0162n
    public void h(LatLng latLng, Float f3, Float f4) {
        boolean z3;
        boolean z4;
        boolean z5;
        C0878k c0878k = (C0878k) this.f4627b;
        boolean z6 = true;
        if (f4 != null) {
            float floatValue = f3.floatValue();
            float floatValue2 = f4.floatValue();
            if (c0878k.f6225e == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            F.j("Position has already been set using positionFromBounds", z4);
            if (floatValue >= 0.0f) {
                z5 = true;
            } else {
                z5 = false;
            }
            F.a("Width must be non-negative", z5);
            if (floatValue2 < 0.0f) {
                z6 = false;
            }
            F.a("Height must be non-negative", z6);
            c0878k.f6223b = latLng;
            c0878k.f6224c = floatValue;
            c0878k.d = floatValue2;
            return;
        }
        float floatValue3 = f3.floatValue();
        if (c0878k.f6225e == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.j("Position has already been set using positionFromBounds", z3);
        if (floatValue3 < 0.0f) {
            z6 = false;
        }
        F.a("Width must be non-negative", z6);
        c0878k.f6223b = latLng;
        c0878k.f6224c = floatValue3;
        c0878k.d = -1.0f;
    }

    @Override // M1.m
    public void i(B.d dVar, L1.i iVar) {
        switch (this.f4626a) {
            case 5:
                B.d dVar2 = (B.d) this.f4627b;
                if (((P1.a) dVar2.f60c) != null) {
                    String str = (String) dVar.f59b;
                    Object obj = dVar.f60c;
                    str.getClass();
                    if (!str.equals("ProcessText.processTextAction")) {
                        if (!str.equals("ProcessText.queryTextActions")) {
                            iVar.b();
                            return;
                        }
                        try {
                            iVar.c(((P1.a) dVar2.f60c).i());
                            return;
                        } catch (IllegalStateException e3) {
                            iVar.a(null, "error", e3.getMessage());
                            return;
                        }
                    }
                    try {
                        ArrayList arrayList = (ArrayList) obj;
                        boolean booleanValue = ((Boolean) arrayList.get(2)).booleanValue();
                        ((P1.a) dVar2.f60c).h((String) arrayList.get(0), (String) arrayList.get(1), booleanValue, iVar);
                        return;
                    } catch (IllegalStateException e4) {
                        iVar.a(null, "error", e4.getMessage());
                        return;
                    }
                }
                return;
            default:
                C0545i c0545i = (C0545i) this.f4627b;
                if (((io.flutter.plugin.editing.g) c0545i.f4759b) != null) {
                    String str2 = (String) dVar.f59b;
                    Object obj2 = dVar.f60c;
                    str2.getClass();
                    if (!str2.equals("SpellCheck.initiateSpellCheck")) {
                        iVar.b();
                        return;
                    }
                    try {
                        ArrayList arrayList2 = (ArrayList) obj2;
                        ((io.flutter.plugin.editing.g) c0545i.f4759b).a((String) arrayList2.get(0), (String) arrayList2.get(1), iVar);
                        return;
                    } catch (IllegalStateException e5) {
                        iVar.a(null, "error", e5.getMessage());
                        return;
                    }
                }
                return;
        }
    }

    @Override // E2.d
    public Object j(Object obj, n2.c cVar) {
        ((r) this.f4627b).accept(obj);
        return j2.i.f5311a;
    }

    @Override // W1.InterfaceC0162n
    public void k(float f3) {
        ((C0878k) this.f4627b).f6226f = ((f3 % 360.0f) + 360.0f) % 360.0f;
    }

    @Override // W1.InterfaceC0162n
    public void l(C0869b c0869b) {
        ((C0878k) this.f4627b).f6222a = c0869b;
    }

    @Override // androidx.lifecycle.z
    public void m(Object obj) {
        if (((androidx.lifecycle.r) obj) != null) {
            DialogInterface$OnCancelListenerC0853p dialogInterface$OnCancelListenerC0853p = (DialogInterface$OnCancelListenerC0853p) this.f4627b;
            if (dialogInterface$OnCancelListenerC0853p.f6114X) {
                dialogInterface$OnCancelListenerC0853p.getClass();
                throw new IllegalStateException("Fragment " + dialogInterface$OnCancelListenerC0853p + " did not return a View from onCreateView() or this was called before onCreateView().");
            }
        }
    }

    @Override // W1.InterfaceC0162n
    public void n(LatLngBounds latLngBounds) {
        boolean z3;
        C0878k c0878k = (C0878k) this.f4627b;
        LatLng latLng = c0878k.f6223b;
        String valueOf = String.valueOf(latLng);
        if (latLng == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.j("Position has already been set using position: ".concat(valueOf), z3);
        c0878k.f6225e = latLngBounds;
    }

    public boolean o(Z0.m mVar) {
        boolean z3 = true;
        if (mVar.f2642a.size() % 2 != 1) {
            z3 = false;
        }
        AbstractC0708h.B("Expected a collection path.", z3, new Object[0]);
        String f3 = mVar.f();
        Z0.m mVar2 = (Z0.m) mVar.k();
        HashMap hashMap = (HashMap) this.f4627b;
        HashSet hashSet = (HashSet) hashMap.get(f3);
        if (hashSet == null) {
            hashSet = new HashSet();
            hashMap.put(f3, hashSet);
        }
        return hashSet.add(mVar2);
    }

    public Z0.l p(Object obj, F.f fVar) {
        if (!obj.getClass().isArray()) {
            H0 s2 = s(AbstractC0520l.b(obj, C0519k.d), fVar);
            if (s2.R() == 11) {
                return new Z0.l(s2);
            }
            X1.b bVar = d1.r.f4677a;
            throw new IllegalArgumentException("Invalid data. Data must be a Map<String, Object> or a suitable POJO object, but it was of type: ".concat(obj.getClass().getName()));
        }
        throw new IllegalArgumentException("Invalid data. Data must be a Map<String, Object> or a suitable POJO object, but it was an array");
    }

    public H0 q(Object obj, F.f fVar) {
        return s(AbstractC0520l.b(obj, C0519k.d), fVar);
    }

    public ArrayList r(List list) {
        K k3 = new K(4);
        ArrayList arrayList = new ArrayList(list.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            arrayList.add(q(list.get(i3), new F.f((K) k3.b().f557b, (Z0.j) null, true)));
        }
        return arrayList;
    }

    public H0 s(Object obj, F.f fVar) {
        Z0.f fVar2;
        String name;
        Z0.j jVar;
        boolean z3 = true;
        boolean z4 = obj instanceof Map;
        K k3 = (K) fVar.f557b;
        Z0.j jVar2 = (Z0.j) fVar.f558c;
        if (z4) {
            Map map = (Map) obj;
            if (map.isEmpty()) {
                if (jVar2 != null && !jVar2.h()) {
                    fVar.a(jVar2);
                }
                G0 S = H0.S();
                S.j(n1.J.w());
                return (H0) S.b();
            }
            H B3 = n1.J.B();
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getKey() instanceof String) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (jVar2 == null) {
                        jVar = null;
                    } else {
                        jVar = (Z0.j) jVar2.b(str);
                    }
                    F.f fVar3 = new F.f(k3, jVar, false);
                    fVar3.p(str);
                    H0 s2 = s(value, fVar3);
                    if (s2 != null) {
                        B3.f(str, s2);
                    }
                } else {
                    throw fVar.e(String.format("Non-String Map key (%s) is not allowed", entry.getValue()));
                }
            }
            G0 S2 = H0.S();
            S2.i(B3);
            return (H0) S2.b();
        } else if (obj instanceof AbstractC0126y) {
            AbstractC0126y abstractC0126y = (AbstractC0126y) obj;
            if (fVar.g()) {
                if (jVar2 != null) {
                    if (abstractC0126y instanceof C0123v) {
                        int i3 = k3.f1818b;
                        if (i3 == 2) {
                            fVar.a(jVar2);
                        } else if (i3 == 3) {
                            if (jVar2.f2642a.size() <= 0) {
                                z3 = false;
                            }
                            AbstractC0708h.B("FieldValue.delete() at the top level should have already been handled.", z3, new Object[0]);
                            throw fVar.e("FieldValue.delete() can only appear at the top level of your update data");
                        } else {
                            throw fVar.e("FieldValue.delete() can only be used with update() and set() with SetOptions.merge()");
                        }
                    } else if (abstractC0126y instanceof C0125x) {
                        fVar.b(jVar2, C0236n.f2709a);
                    } else if (abstractC0126y instanceof C0122u) {
                        fVar.b(jVar2, new AbstractC0225c(r(((C0122u) abstractC0126y).f1683c)));
                    } else if (abstractC0126y instanceof C0121t) {
                        fVar.b(jVar2, new AbstractC0225c(r(((C0121t) abstractC0126y).f1682c)));
                    } else if (abstractC0126y instanceof C0124w) {
                        fVar.b(jVar2, new C0233k(u(((C0124w) abstractC0126y).f1684c, false)));
                    } else {
                        X1.b bVar = d1.r.f4677a;
                        if (abstractC0126y == null) {
                            name = "null";
                        } else {
                            name = abstractC0126y.getClass().getName();
                        }
                        AbstractC0708h.r("Unknown FieldValue type: %s", name);
                        throw null;
                    }
                    return null;
                }
                throw fVar.e(abstractC0126y.a().concat("() is not currently supported inside arrays"));
            }
            throw fVar.e(abstractC0126y.a().concat("() can only be used with set() and update()"));
        } else {
            if (jVar2 != null) {
                fVar.a(jVar2);
            }
            if (obj instanceof List) {
                if (fVar.f556a && k3.f1818b != 5) {
                    throw fVar.e("Nested arrays are not supported");
                }
                C0651c B4 = C0653d.B();
                for (Object obj2 : (List) obj) {
                    H0 s3 = s(obj2, new F.f(k3, (Z0.j) null, true));
                    if (s3 == null) {
                        G0 S3 = H0.S();
                        S3.d();
                        H0.C((H0) S3.f4420b);
                        s3 = (H0) S3.b();
                    }
                    B4.d();
                    C0653d.v((C0653d) B4.f4420b, s3);
                }
                G0 S4 = H0.S();
                S4.f(B4);
                return (H0) S4.b();
            } else if (obj == null) {
                G0 S5 = H0.S();
                S5.d();
                H0.C((H0) S5.f4420b);
                return (H0) S5.b();
            } else if (obj instanceof Integer) {
                G0 S6 = H0.S();
                S6.h(((Integer) obj).intValue());
                return (H0) S6.b();
            } else if (obj instanceof Long) {
                G0 S7 = H0.S();
                S7.h(((Long) obj).longValue());
                return (H0) S7.b();
            } else if (obj instanceof Float) {
                G0 S8 = H0.S();
                S8.g(((Float) obj).doubleValue());
                return (H0) S8.b();
            } else if (obj instanceof Double) {
                G0 S9 = H0.S();
                S9.g(((Double) obj).doubleValue());
                return (H0) S9.b();
            } else if (obj instanceof Boolean) {
                G0 S10 = H0.S();
                boolean booleanValue = ((Boolean) obj).booleanValue();
                S10.d();
                H0.D((H0) S10.f4420b, booleanValue);
                return (H0) S10.b();
            } else if (obj instanceof String) {
                G0 S11 = H0.S();
                S11.k((String) obj);
                return (H0) S11.b();
            } else if (obj instanceof Date) {
                return w(new q((Date) obj));
            } else {
                if (obj instanceof q) {
                    return w((q) obj);
                }
                if (obj instanceof L) {
                    L l3 = (L) obj;
                    G0 S12 = H0.S();
                    C0900a A3 = C0901b.A();
                    A3.d();
                    C0901b.v((C0901b) A3.f4420b, l3.f1614a);
                    A3.d();
                    C0901b.w((C0901b) A3.f4420b, l3.f1615b);
                    S12.d();
                    H0.z((H0) S12.f4420b, (C0901b) A3.b());
                    return (H0) S12.b();
                } else if (obj instanceof C0109g) {
                    G0 S13 = H0.S();
                    AbstractC0482m abstractC0482m = ((C0109g) obj).f1653a;
                    S13.d();
                    H0.x((H0) S13.f4420b, abstractC0482m);
                    return (H0) S13.b();
                } else if (obj instanceof C0116n) {
                    C0116n c0116n = (C0116n) obj;
                    Z0.f fVar4 = (Z0.f) this.f4627b;
                    String str2 = fVar4.f2644b;
                    String str3 = fVar4.f2643a;
                    FirebaseFirestore firebaseFirestore = c0116n.f1671b;
                    if (firebaseFirestore != null) {
                        if (!firebaseFirestore.f4388c.equals(fVar4)) {
                            throw fVar.e("Document reference is for database " + fVar2.f2643a + "/" + fVar2.f2644b + " but should be for database " + str3 + "/" + str2);
                        }
                    }
                    G0 S14 = H0.S();
                    S14.d();
                    H0.y("projects/" + str3 + "/databases/" + str2 + "/documents/" + c0116n.d(), (H0) S14.f4420b);
                    return (H0) S14.b();
                } else if (obj instanceof i0) {
                    H B5 = n1.J.B();
                    B5.f("__type__", o.f2667f);
                    double[] dArr = ((i0) obj).f1660a;
                    ArrayList arrayList = new ArrayList(dArr.length);
                    for (int i4 = 0; i4 < dArr.length; i4++) {
                        arrayList.add(i4, Double.valueOf(dArr[i4]));
                    }
                    B5.f("value", s(arrayList, fVar));
                    G0 S15 = H0.S();
                    S15.i(B5);
                    return (H0) S15.b();
                } else if (!obj.getClass().isArray()) {
                    X1.b bVar2 = d1.r.f4677a;
                    throw fVar.e("Unsupported type: ".concat(obj.getClass().getName()));
                } else {
                    throw fVar.e("Arrays are not supported; use a List instead");
                }
            }
        }
    }

    public W0.L t(Object obj, C0228f c0228f) {
        K k3 = new K(2);
        Z0.l p3 = p(obj, k3.b());
        HashSet hashSet = (HashSet) k3.f1819c;
        ArrayList arrayList = (ArrayList) k3.d;
        if (c0228f != null) {
            HashSet hashSet2 = c0228f.f2693a;
            Iterator it = hashSet2.iterator();
            while (it.hasNext()) {
                Z0.j jVar = (Z0.j) it.next();
                Iterator it2 = hashSet.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (jVar.i((Z0.j) it2.next())) {
                            break;
                        }
                    } else {
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            if (jVar.i(((C0229g) it3.next()).f2694a)) {
                                break;
                            }
                        }
                        throw new IllegalArgumentException("Field '" + jVar.c() + "' is specified in your field mask but not in your input data.");
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                C0229g c0229g = (C0229g) it4.next();
                Z0.j jVar2 = c0229g.f2694a;
                Iterator it5 = hashSet2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    } else if (((Z0.j) it5.next()).i(jVar2)) {
                        arrayList2.add(c0229g);
                        break;
                    }
                }
            }
            return new W0.L(p3, c0228f, Collections.unmodifiableList(arrayList2));
        }
        return new W0.L(p3, new C0228f(hashSet), Collections.unmodifiableList(arrayList));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        C0052b c0052b;
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(J0.h.e(((C0073e) ((AbstractC0065o) this.f4627b)).f1144c));
        String str = ((C0066p) task.getResult()).f1021a;
        F.h(str);
        firebaseAuth.getClass();
        F.e(str);
        String str2 = firebaseAuth.f4360i;
        if (str2 != null) {
            c0052b = new C0052b(new C0051a());
            c0052b.f1001j = str2;
        } else {
            c0052b = null;
        }
        return firebaseAuth.f4356e.zza(firebaseAuth.f4353a, c0052b, str);
    }

    public H0 u(Object obj, boolean z3) {
        int i3;
        boolean z4;
        if (z3) {
            i3 = 5;
        } else {
            i3 = 4;
        }
        K k3 = new K(i3);
        H0 q3 = q(obj, k3.b());
        if (q3 != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        AbstractC0708h.B("Parsed data should not be null.", z4, new Object[0]);
        AbstractC0708h.B("Field transforms should have been disallowed.", ((ArrayList) k3.d).isEmpty(), new Object[0]);
        return q3;
    }

    public W0.L v(Object obj) {
        K k3 = new K(1);
        return new W0.L(p(obj, k3.b()), null, Collections.unmodifiableList((ArrayList) k3.d));
    }

    public W0.L x(Map map) {
        AbstractC0644a.j(map, "Provided update data must not be null.");
        K k3 = new K(3);
        F.f b3 = k3.b();
        Z0.l lVar = new Z0.l();
        for (Map.Entry entry : map.entrySet()) {
            C0120s a3 = C0120s.a((String) entry.getKey());
            Object value = entry.getValue();
            boolean z3 = value instanceof C0123v;
            Z0.j jVar = a3.f1681a;
            if (z3) {
                b3.a(jVar);
            } else {
                H0 q3 = q(value, b3.c(jVar));
                if (q3 != null) {
                    b3.a(jVar);
                    lVar.g(jVar, q3);
                }
            }
        }
        return new W0.L(lVar, new C0228f((HashSet) k3.f1819c), Collections.unmodifiableList((ArrayList) k3.d));
    }

    public void y(Exception exc) {
        P0.i iVar = (P0.i) this.f4627b;
        iVar.getClass();
        if (j.h.f5264f.g(iVar, null, new j.c(exc))) {
            j.h.c(iVar);
        }
    }

    public void z(boolean z3) {
        U0 u02 = (U0) this.f4627b;
        u02.f2944c0.d(u02.f2925H, z3);
    }

    public /* synthetic */ j(C0737a c0737a, C0793y c0793y) {
        this.f4626a = 18;
        this.f4627b = c0793y;
    }

    public j(Context context) {
        this.f4626a = 0;
        b a3 = b.a(context);
        this.f4627b = a3;
        a3.b();
        a3.c();
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [y0.k, java.lang.Object] */
    public j(int i3) {
        this.f4626a = i3;
        switch (i3) {
            case 11:
                this.f4627b = new HashMap();
                return;
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                this.f4627b = new AtomicLong();
                return;
            case 13:
            case 14:
            default:
                ?? obj = new Object();
                obj.f6228j = true;
                obj.f6229k = 0.0f;
                obj.f6230l = 0.5f;
                obj.f6231m = 0.5f;
                obj.f6232n = false;
                this.f4627b = obj;
                return;
            case 15:
                this.f4627b = new ArrayList(20);
                return;
        }
    }

    public j(E1.b bVar) {
        this.f4626a = 4;
        new A1.b((Object) bVar, (Object) "flutter/mousecursor", (Object) s.f1059b).j0(new D1.i(this, 6));
    }

    public j(M1.f fVar) {
        this.f4626a = 3;
        this.f4627b = new A1.b((Object) fVar, (Object) "flutter/keyevent", (Object) M1.k.f1054a);
    }
}
