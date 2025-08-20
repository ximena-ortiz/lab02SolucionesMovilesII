package R1;

import L1.m;
import N0.InterfaceC0069a;
import N0.w;
import O0.r;
import Q1.x;
import T0.C0116n;
import T0.C0118p;
import T0.G;
import T0.H;
import T0.Y;
import T0.b0;
import T0.g0;
import W0.J;
import W0.O;
import W1.C0170w;
import W1.C0173z;
import W1.s0;
import Y0.C;
import Y0.C0178e;
import Y0.C0180g;
import Y0.C0186m;
import Y0.InterfaceC0175b;
import Y0.InterfaceC0179f;
import Z0.k;
import Z0.n;
import a1.AbstractC0230h;
import a1.C0226d;
import a1.C0234l;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import androidx.credentials.playservices.HiddenActivity;
import c1.C0390h;
import c1.C0396n;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import d1.p;
import e1.C0549c;
import e1.C0550d;
import f1.InterfaceC0559a;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import n1.C0671m;
import n1.H0;
import p0.AbstractC0708h;
import v.C0803c;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final /* synthetic */ class d implements OnCompleteListener, Continuation, InterfaceC0559a, M1.b, X1.c, p, O0.e, OnSuccessListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1476a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1477b;

    public /* synthetic */ d(Object obj, int i3) {
        this.f1476a = i3;
        this.f1477b = obj;
    }

    private final void d(f1.b bVar) {
        synchronized (((U0.a) this.f1477b)) {
            try {
                if (bVar.get() != null) {
                    throw new ClassCastException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // f1.InterfaceC0559a
    public void a(f1.b bVar) {
        switch (this.f1476a) {
            case 5:
                d(bVar);
                return;
            default:
                U0.d dVar = (U0.d) this.f1477b;
                synchronized (dVar) {
                    dVar.f1726k = (InterfaceC0069a) bVar.get();
                    dVar.S();
                    InterfaceC0069a interfaceC0069a = dVar.f1726k;
                    U0.b bVar2 = dVar.f1725j;
                    FirebaseAuth firebaseAuth = (FirebaseAuth) interfaceC0069a;
                    firebaseAuth.getClass();
                    CopyOnWriteArrayList copyOnWriteArrayList = firebaseAuth.f4355c;
                    copyOnWriteArrayList.add(bVar2);
                    firebaseAuth.s().a(copyOnWriteArrayList.size());
                }
                return;
        }
    }

    @Override // X1.c
    public boolean b(View view) {
        int i3 = 0;
        while (true) {
            Class[] clsArr = (Class[]) this.f1477b;
            if (i3 >= clsArr.length) {
                return false;
            }
            if (clsArr[i3].isInstance(view)) {
                return true;
            }
            i3++;
        }
    }

    @Override // O0.e
    public Object c(w wVar) {
        return new C0549c((Context) wVar.a(Context.class), ((J0.h) wVar.a(J0.h.class)).f(), wVar.m(C0550d.class), wVar.c(j1.b.class), (Executor) wVar.f((r) this.f1477b));
    }

    @Override // M1.b
    public void e(Object obj, B.d dVar) {
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        s0 s0Var = (s0) ((ArrayList) obj).get(0);
        x xVar = new x(arrayList, dVar, 29);
        B.b bVar = (B.b) this.f1477b;
        if (!bVar.f54b && B.b.f52g == null) {
            B.b.f52g = xVar;
            if (s0Var != null) {
                int ordinal = s0Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 1) {
                        i3 = 2;
                    }
                } else {
                    i3 = 1;
                }
            }
            AbstractC0822g.k((Context) bVar.f55c, i3, bVar);
            return;
        }
        xVar.b(new C0170w(null, "Renderer already initialized", "Renderer initialization called multiple times"));
    }

    public void f(Bitmap bitmap) {
        x xVar = (x) this.f1477b;
        if (bitmap == null) {
            xVar.b(new C0170w(null, "Snapshot failure", "Unable to take snapshot"));
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        bitmap.recycle();
        xVar.a(byteArray);
    }

    @Override // d1.p
    public Object get() {
        HashMap hashMap;
        C0178e c0178e;
        k g3;
        char c3 = 0;
        int i3 = 1;
        C0178e c0178e2 = (C0178e) this.f1477b;
        d dVar = c0178e2.f2334c;
        InterfaceC0179f interfaceC0179f = ((C0186m) dVar.f1477b).f2354b;
        HashSet hashSet = new HashSet();
        int i4 = c0178e2.f2335e;
        int i5 = i4;
        while (i5 > 0) {
            String t2 = interfaceC0179f.t();
            if (t2 == null || hashSet.contains(t2)) {
                break;
            }
            Object[] objArr = new Object[i3];
            objArr[c3] = t2;
            AbstractC0832d.s(i3, "IndexBackfiller", "Processing collection: %s", objArr);
            InterfaceC0179f interfaceC0179f2 = ((C0186m) dVar.f1477b).f2354b;
            m mVar = ((C0186m) c0178e2.d.f1477b).f2357f;
            Z0.b d = interfaceC0179f2.d(t2);
            Map j3 = ((C) mVar.f881b).j(t2, d, i5);
            if (i5 - j3.size() > 0) {
                hashMap = ((InterfaceC0175b) mVar.d).q(d.f2637c, i5 - j3.size(), t2);
            } else {
                hashMap = new HashMap();
            }
            Iterator it = hashMap.values().iterator();
            int i6 = -1;
            while (it.hasNext()) {
                Iterator it2 = it;
                C0226d c0226d = (C0226d) it.next();
                if (!j3.containsKey(c0226d.f2691b.f2696a)) {
                    AbstractC0230h abstractC0230h = c0226d.f2691b;
                    c0178e = c0178e2;
                    boolean z3 = abstractC0230h instanceof C0234l;
                    Z0.h hVar = abstractC0230h.f2696a;
                    if (z3) {
                        g3 = ((C) mVar.f881b).m(hVar);
                    } else {
                        g3 = k.g(hVar);
                    }
                    j3.put(hVar, g3);
                } else {
                    c0178e = c0178e2;
                }
                i6 = Math.max(i6, c0226d.f2690a);
                c0178e2 = c0178e;
                it = it2;
            }
            C0178e c0178e3 = c0178e2;
            mVar.s(hashMap, j3.keySet());
            C0180g a3 = C0180g.a(i6, mVar.e(j3, hashMap, Collections.emptySet()));
            Q0.c<Map.Entry> cVar = a3.f2337b;
            interfaceC0179f2.h(cVar);
            Z0.b bVar = d;
            for (Map.Entry entry : cVar) {
                Z0.b b3 = Z0.b.b((k) entry.getValue());
                if (b3.compareTo(bVar) > 0) {
                    bVar = b3;
                }
            }
            Z0.b bVar2 = new Z0.b(bVar.f2635a, bVar.f2636b, Math.max(a3.f2336a, d.f2637c));
            AbstractC0832d.s(1, "IndexBackfiller", "Updating offset: %s", bVar2);
            interfaceC0179f2.a(t2, bVar2);
            i5 -= cVar.size();
            hashSet.add(t2);
            i3 = 1;
            c3 = 0;
            c0178e2 = c0178e3;
        }
        return Integer.valueOf(i4 - i5);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        HashMap hashMap = e.f1478c;
        boolean isSuccessful = task.isSuccessful();
        x xVar = (x) this.f1477b;
        if (isSuccessful) {
            xVar.a(task.getResult());
        } else {
            xVar.c(task.getException());
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        Object obj2 = this.f1477b;
        switch (this.f1476a) {
            case 16:
                int i3 = HiddenActivity.f3361c;
                ((C0803c) obj2).invoke(obj);
                return;
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                int i4 = HiddenActivity.f3361c;
                ((C0803c) obj2).invoke(obj);
                return;
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                int i5 = HiddenActivity.f3361c;
                ((C0803c) obj2).invoke(obj);
                return;
            default:
                int i6 = HiddenActivity.f3361c;
                ((C0803c) obj2).invoke(obj);
                return;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        boolean z3;
        n nVar;
        switch (this.f1476a) {
            case 1:
                C0116n c0116n = (C0116n) this.f1477b;
                c0116n.getClass();
                k kVar = (k) task.getResult();
                if (kVar != null && kVar.c()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return new C0118p(c0116n.f1671b, c0116n.f1670a, kVar, true, z3);
            case 2:
                Y y3 = (Y) this.f1477b;
                W0.C c3 = y3.f1631a;
                FirebaseFirestore firebaseFirestore = y3.f1632b;
                return new b0(new Y(c3, firebaseFirestore), (O) task.getResult(), firebaseFirestore);
            case 3:
                g0 g0Var = (g0) this.f1477b;
                g0Var.getClass();
                if (task.isSuccessful()) {
                    List list = (List) task.getResult();
                    if (list.size() == 1) {
                        k kVar2 = (k) list.get(0);
                        boolean d = kVar2.d();
                        FirebaseFirestore firebaseFirestore2 = g0Var.f1655b;
                        if (d) {
                            return new C0118p(firebaseFirestore2, kVar2.f2653a, kVar2, false, false);
                        }
                        if (kVar2.e()) {
                            return new C0118p(firebaseFirestore2, kVar2.f2653a, null, false, false);
                        }
                        AbstractC0708h.r("BatchGetDocumentsRequest returned unexpected document type: " + k.class.getCanonicalName(), new Object[0]);
                        throw null;
                    }
                    AbstractC0708h.r("Mismatch in docs returned from document lookup.", new Object[0]);
                    throw null;
                }
                throw task.getException();
            case 4:
            case 5:
            case 6:
            default:
                C0390h c0390h = (C0390h) this.f1477b;
                c0390h.getClass();
                if (!task.isSuccessful()) {
                    if ((task.getException() instanceof H) && ((H) task.getException()).f1600a == G.UNAUTHENTICATED) {
                        C0396n c0396n = c0390h.f3725c;
                        c0396n.f3748b.R();
                        synchronized (c0396n.f3749c) {
                        }
                    }
                    throw task.getException();
                }
                C0671m c0671m = (C0671m) task.getResult();
                n u = C0173z.u(c0671m.v());
                int y4 = c0671m.y();
                ArrayList arrayList = new ArrayList(y4);
                for (int i3 = 0; i3 < y4; i3++) {
                    arrayList.add(C0173z.r(c0671m.x(i3), u));
                }
                return arrayList;
            case 7:
                J j3 = (J) this.f1477b;
                j3.getClass();
                if (task.isSuccessful()) {
                    for (k kVar3 : (List) task.getResult()) {
                        if (kVar3.d()) {
                            nVar = kVar3.f2655c;
                        } else if (kVar3.e()) {
                            nVar = n.f2661b;
                        } else {
                            AbstractC0708h.r("Unexpected document type in transaction: " + kVar3, new Object[0]);
                            throw null;
                        }
                        HashMap hashMap = j3.f1813b;
                        Z0.h hVar = kVar3.f2653a;
                        if (hashMap.containsKey(hVar)) {
                            if (!((n) hashMap.get(hVar)).equals(kVar3.f2655c)) {
                                throw new H("Document version changed between two reads.", G.ABORTED);
                            }
                        } else {
                            hashMap.put(hVar, nVar);
                        }
                    }
                }
                return task;
        }
    }
}
