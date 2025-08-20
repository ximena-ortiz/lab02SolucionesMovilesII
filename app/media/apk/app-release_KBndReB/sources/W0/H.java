package W0;

import W1.C0173z;
import Y0.C0176c;
import Y0.C0177d;
import Y0.C0186m;
import Y0.C0187n;
import Y0.RunnableC0184k;
import Y0.RunnableC0185l;
import Y0.W;
import Y1.l0;
import Y1.m0;
import c1.C0402t;
import c1.C0405w;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class H {

    /* renamed from: a  reason: collision with root package name */
    public final C0186m f1792a;

    /* renamed from: b  reason: collision with root package name */
    public final C0402t f1793b;

    /* renamed from: l  reason: collision with root package name */
    public U0.e f1802l;

    /* renamed from: m  reason: collision with root package name */
    public C0136i f1803m;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f1794c = new HashMap();
    public final HashMap d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final LinkedHashSet f1795e = new LinkedHashSet();

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f1796f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f1797g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    public final C0173z f1798h = new C0173z(4);

    /* renamed from: i  reason: collision with root package name */
    public final HashMap f1799i = new HashMap();

    /* renamed from: k  reason: collision with root package name */
    public final C1.D f1801k = new C1.D(1, 1);

    /* renamed from: j  reason: collision with root package name */
    public final HashMap f1800j = new HashMap();

    public H(C0186m c0186m, C0402t c0402t, U0.e eVar) {
        this.f1792a = c0186m;
        this.f1793b = c0402t;
        this.f1802l = eVar;
    }

    public static void e(m0 m0Var, String str, Object... objArr) {
        l0 l0Var = m0Var.f2535a;
        String str2 = m0Var.f2536b;
        if (str2 == null) {
            str2 = "";
        }
        if ((l0Var == l0.FAILED_PRECONDITION && str2.contains("requires an index")) || l0Var == l0.PERMISSION_DENIED) {
            AbstractC0832d.s(2, "Firestore", "%s: %s", String.format(str, objArr), m0Var);
        }
    }

    public final void a(String str) {
        boolean z3;
        if (this.f1803m != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Trying to call %s before setting callback", z3, str);
    }

    public final void b(Q0.c cVar, M0.I i3) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.f1794c.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            C0186m c0186m = this.f1792a;
            if (hasNext) {
                E e3 = (E) ((Map.Entry) it.next()).getValue();
                N n3 = e3.f1789c;
                C0405w c0405w = null;
                E0.f c3 = n3.c(cVar, null);
                boolean z3 = false;
                if (c3.f492c) {
                    c3 = n3.c((Q0.c) c0186m.b(e3.f1787a, false).f2207b, c3);
                }
                int i4 = e3.f1788b;
                if (i3 != null) {
                    c0405w = (C0405w) ((Map) i3.f958c).get(Integer.valueOf(i4));
                }
                if (i3 != null) {
                    if (((Map) i3.d).get(Integer.valueOf(i4)) != null) {
                        z3 = true;
                    }
                }
                B.d a3 = e3.f1789c.a(c3, c0405w, z3);
                l(i4, (List) a3.f60c);
                O o3 = (O) a3.f59b;
                if (o3 != null) {
                    arrayList.add(o3);
                    ArrayList arrayList3 = new ArrayList();
                    C0176c c0176c = Z0.h.f2646b;
                    Q0.e eVar = new Q0.e(arrayList3, c0176c);
                    Q0.e eVar2 = new Q0.e(new ArrayList(), c0176c);
                    Iterator it2 = o3.d.iterator();
                    while (it2.hasNext()) {
                        C0133f c0133f = (C0133f) it2.next();
                        int ordinal = c0133f.f1851a.ordinal();
                        Z0.k kVar = c0133f.f1852b;
                        if (ordinal != 0) {
                            if (ordinal == 1) {
                                eVar = eVar.f(kVar.f2653a);
                            }
                        } else {
                            eVar2 = eVar2.f(kVar.f2653a);
                        }
                    }
                    arrayList2.add(new C0187n(i4, o3.f1834e, eVar, eVar2));
                }
            } else {
                this.f1803m.c(arrayList);
                c0186m.f2353a.S("notifyLocalViewChanges", new RunnableC0185l(c0186m, arrayList2, 0));
                return;
            }
        }
    }

    public final void c(M0.I i3) {
        boolean z3;
        a("handleRemoteEvent");
        for (Map.Entry entry : ((Map) i3.f958c).entrySet()) {
            C0405w c0405w = (C0405w) entry.getValue();
            G g3 = (G) this.f1797g.get((Integer) entry.getKey());
            if (g3 != null) {
                int size = c0405w.f3783c.f1313a.size();
                Q0.e eVar = c0405w.d;
                int size2 = eVar.f1313a.size() + size;
                Q0.e eVar2 = c0405w.f3784e;
                if (eVar2.f1313a.size() + size2 <= 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0708h.B("Limbo resolution for single document contains multiple changes.", z3, new Object[0]);
                if (c0405w.f3783c.f1313a.size() > 0) {
                    g3.f1791b = true;
                } else if (eVar.f1313a.size() > 0) {
                    AbstractC0708h.B("Received change for limbo target document without add.", g3.f1791b, new Object[0]);
                } else if (eVar2.f1313a.size() > 0) {
                    AbstractC0708h.B("Received remove for limbo target document without add.", g3.f1791b, new Object[0]);
                    g3.f1791b = false;
                }
            }
        }
        C0186m c0186m = this.f1792a;
        b((Q0.c) c0186m.f2353a.R("Apply remote event", new T0.E(c0186m, i3, (Z0.n) i3.f957b, 1)), i3);
    }

    public final int d(C c3, boolean z3) {
        int i3;
        boolean z4;
        a("listen");
        HashMap hashMap = this.f1794c;
        AbstractC0708h.B("We already listen to query: %s", !hashMap.containsKey(c3), c3);
        I i4 = c3.i();
        C0186m c0186m = this.f1792a;
        W a3 = c0186m.a(i4);
        int i5 = a3.f2320b;
        C0173z b3 = c0186m.b(c3, true);
        HashMap hashMap2 = this.d;
        if (hashMap2.get(Integer.valueOf(i5)) != null) {
            i3 = ((E) hashMap.get((C) ((List) hashMap2.get(Integer.valueOf(i5))).get(0))).f1789c.f1826b;
        } else {
            i3 = 1;
        }
        if (i3 == 3) {
            z4 = true;
        } else {
            z4 = false;
        }
        Q0.e eVar = Z0.h.f2647c;
        C0405w c0405w = new C0405w(a3.f2324g, z4, eVar, eVar, eVar);
        N n3 = new N(c3, (Q0.e) b3.f2208c);
        B.d a4 = n3.a(n3.c((Q0.c) b3.f2207b, null), c0405w, false);
        l(i5, (List) a4.f60c);
        hashMap.put(c3, new E(c3, i5, n3));
        if (!hashMap2.containsKey(Integer.valueOf(i5))) {
            hashMap2.put(Integer.valueOf(i5), new ArrayList(1));
        }
        ((List) hashMap2.get(Integer.valueOf(i5))).add(c3);
        this.f1803m.c(Collections.singletonList((O) a4.f59b));
        if (z3) {
            this.f1793b.d(a3);
        }
        return a3.f2320b;
    }

    public final void f(int i3, m0 m0Var) {
        Map map = (Map) this.f1799i.get(this.f1802l);
        if (map != null) {
            Integer valueOf = Integer.valueOf(i3);
            TaskCompletionSource taskCompletionSource = (TaskCompletionSource) map.get(valueOf);
            if (taskCompletionSource != null) {
                if (m0Var != null) {
                    taskCompletionSource.setException(d1.r.h(m0Var));
                } else {
                    taskCompletionSource.setResult(null);
                }
                map.remove(valueOf);
            }
        }
    }

    public final void g() {
        while (true) {
            LinkedHashSet linkedHashSet = this.f1795e;
            if (!linkedHashSet.isEmpty()) {
                HashMap hashMap = this.f1796f;
                if (hashMap.size() < 100) {
                    Iterator it = linkedHashSet.iterator();
                    Z0.h hVar = (Z0.h) it.next();
                    it.remove();
                    C1.D d = this.f1801k;
                    int i3 = d.f244a;
                    d.f244a = i3 + 2;
                    this.f1797g.put(Integer.valueOf(i3), new G(hVar));
                    hashMap.put(hVar, Integer.valueOf(i3));
                    this.f1793b.d(new W(new C(hVar.f2648a, null).i(), i3, -1L, Y0.A.d));
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void h(int i3, m0 m0Var) {
        HashMap hashMap = this.d;
        for (C c3 : (List) hashMap.get(Integer.valueOf(i3))) {
            this.f1794c.remove(c3);
            if (!m0Var.e()) {
                HashMap hashMap2 = (HashMap) this.f1803m.f1860c;
                C0135h c0135h = (C0135h) hashMap2.get(c3);
                if (c0135h != null) {
                    Iterator it = c0135h.f1856a.iterator();
                    while (it.hasNext()) {
                        ((D) it.next()).f1784c.a(null, d1.r.h(m0Var));
                    }
                }
                hashMap2.remove(c3);
                e(m0Var, "Listen for %s failed", c3);
            }
        }
        hashMap.remove(Integer.valueOf(i3));
        C0173z c0173z = this.f1798h;
        Q0.e f02 = c0173z.f0(i3);
        c0173z.g0(i3);
        Iterator it2 = f02.iterator();
        while (true) {
            Q0.d dVar = (Q0.d) it2;
            if (((Iterator) dVar.f1312b).hasNext()) {
                Z0.h hVar = (Z0.h) dVar.next();
                if (!c0173z.n(hVar)) {
                    i(hVar);
                }
            } else {
                return;
            }
        }
    }

    public final void i(Z0.h hVar) {
        this.f1795e.remove(hVar);
        HashMap hashMap = this.f1796f;
        Integer num = (Integer) hashMap.get(hVar);
        if (num != null) {
            this.f1793b.j(num.intValue());
            hashMap.remove(hVar);
            this.f1797g.remove(num);
            g();
        }
    }

    public final void j(int i3) {
        HashMap hashMap = this.f1800j;
        if (hashMap.containsKey(Integer.valueOf(i3))) {
            for (TaskCompletionSource taskCompletionSource : (List) hashMap.get(Integer.valueOf(i3))) {
                taskCompletionSource.setResult(null);
            }
            hashMap.remove(Integer.valueOf(i3));
        }
    }

    public final void k(C c3, boolean z3) {
        boolean z4;
        a("stopListening");
        HashMap hashMap = this.f1794c;
        E e3 = (E) hashMap.get(c3);
        if (e3 != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        AbstractC0708h.B("Trying to stop listening to a query not found", z4, new Object[0]);
        hashMap.remove(c3);
        int i3 = e3.f1788b;
        List list = (List) this.d.get(Integer.valueOf(i3));
        list.remove(c3);
        if (list.isEmpty()) {
            C0186m c0186m = this.f1792a;
            c0186m.f2353a.S("Release target", new RunnableC0184k(c0186m, i3, 0));
            if (z3) {
                this.f1793b.j(i3);
            }
            h(i3, m0.f2523e);
        }
    }

    public final void l(int i3, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            int ordinal = wVar.f1904a.ordinal();
            C0173z c0173z = this.f1798h;
            Z0.h hVar = wVar.f1905b;
            if (ordinal != 0) {
                if (ordinal == 1) {
                    AbstractC0832d.s(1, "H", "Document no longer in limbo: %s", hVar);
                    c0173z.getClass();
                    C0177d c0177d = new C0177d(hVar, i3);
                    c0173z.f2207b = ((Q0.e) c0173z.f2207b).h(c0177d);
                    c0173z.f2208c = ((Q0.e) c0173z.f2208c).h(c0177d);
                    if (!c0173z.n(hVar)) {
                        i(hVar);
                    }
                } else {
                    AbstractC0708h.r("Unknown limbo change type: %s", wVar.f1904a);
                    throw null;
                }
            } else {
                c0173z.getClass();
                C0177d c0177d2 = new C0177d(hVar, i3);
                c0173z.f2207b = ((Q0.e) c0173z.f2207b).f(c0177d2);
                c0173z.f2208c = ((Q0.e) c0173z.f2208c).f(c0177d2);
                if (!this.f1796f.containsKey(hVar)) {
                    LinkedHashSet linkedHashSet = this.f1795e;
                    if (!linkedHashSet.contains(hVar)) {
                        AbstractC0832d.s(1, "H", "New document in limbo: %s", hVar);
                        linkedHashSet.add(hVar);
                        g();
                    }
                }
            }
        }
    }
}
