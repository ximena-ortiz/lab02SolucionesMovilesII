package W0;

import Y0.C0180g;
import Y0.C0186m;
import Y0.InterfaceC0175b;
import a1.AbstractC0230h;
import a1.C0228f;
import a1.C0229g;
import a1.C0231i;
import a1.C0234l;
import a1.C0235m;
import com.google.android.gms.tasks.TaskCompletionSource;
import d1.C0514f;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import n1.H0;
import p0.AbstractC0708h;
import y.V;
/* loaded from: classes.dex */
public final /* synthetic */ class q implements d1.p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f1884a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Serializable f1885b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1886c;
    public final /* synthetic */ Object d;

    public /* synthetic */ q(Object obj, Serializable serializable, Object obj2, Object obj3) {
        this.f1884a = obj;
        this.f1885b = serializable;
        this.f1886c = obj2;
        this.d = obj3;
    }

    public void a(U0.e eVar) {
        s sVar = (s) this.f1884a;
        sVar.getClass();
        if (((AtomicBoolean) this.f1885b).compareAndSet(false, true)) {
            TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f1886c;
            AbstractC0708h.B("Already fulfilled first user task", !taskCompletionSource.getTask().isComplete(), new Object[0]);
            taskCompletionSource.setResult(eVar);
            return;
        }
        ((C0514f) this.d).a(new E.g(20, sVar, eVar));
    }

    @Override // d1.p
    public Object get() {
        C0186m c0186m = (C0186m) this.f1884a;
        HashMap D3 = c0186m.f2356e.D((HashSet) this.f1885b);
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : D3.entrySet()) {
            if (V.c(((Z0.k) entry.getValue()).f2654b, 1)) {
                hashSet.add((Z0.h) entry.getKey());
            }
        }
        L1.m mVar = c0186m.f2357f;
        mVar.getClass();
        HashMap hashMap = new HashMap();
        mVar.s(hashMap, D3.keySet());
        HashMap e3 = mVar.e(D3, hashMap, new HashSet());
        ArrayList arrayList = new ArrayList();
        List list = (List) this.f1886c;
        Iterator it = list.iterator();
        while (true) {
            Z0.l lVar = null;
            if (!it.hasNext()) {
                break;
            }
            AbstractC0230h abstractC0230h = (AbstractC0230h) it.next();
            Z0.k kVar = ((Y0.z) e3.get(abstractC0230h.f2696a)).f2397a;
            for (C0229g c0229g : abstractC0230h.f2698c) {
                H0 c3 = c0229g.f2695b.c(kVar.f2656e.f(c0229g.f2694a));
                if (c3 != null) {
                    if (lVar == null) {
                        lVar = new Z0.l();
                    }
                    lVar.g(c0229g.f2694a, c3);
                }
            }
            if (lVar != null) {
                arrayList.add(new C0234l(abstractC0230h.f2696a, lVar, Z0.l.c(lVar.b().N()), C0235m.a(true)));
            }
        }
        C0231i c4 = c0186m.f2355c.c((J0.q) this.d, arrayList, list);
        HashMap hashMap2 = new HashMap();
        Iterator it2 = c4.b().iterator();
        while (it2.hasNext()) {
            Z0.h hVar = (Z0.h) it2.next();
            Z0.k kVar2 = ((Y0.z) e3.get(hVar)).f2397a;
            C0228f a3 = c4.a(kVar2, ((Y0.z) e3.get(hVar)).f2398b);
            if (hashSet.contains(hVar)) {
                a3 = null;
            }
            AbstractC0230h c5 = AbstractC0230h.c(kVar2, a3);
            if (c5 != null) {
                hashMap2.put(hVar, c5);
            }
            if (V.c(kVar2.f2654b, 1)) {
                kVar2.b(Z0.n.f2661b);
            }
        }
        InterfaceC0175b interfaceC0175b = c0186m.d;
        int i3 = c4.f2699a;
        interfaceC0175b.b(i3, hashMap2);
        return C0180g.a(i3, e3);
    }
}
