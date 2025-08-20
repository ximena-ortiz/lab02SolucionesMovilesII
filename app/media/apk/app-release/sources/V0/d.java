package V0;

import T0.E;
import T0.Q;
import W0.C;
import Y0.C0186m;
import Y0.W;
import Z0.k;
import Z0.m;
import Z0.n;
import android.util.SparseArray;
import com.google.protobuf.AbstractC0482m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import n0.AbstractC0644a;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final a f1735a;

    /* renamed from: b  reason: collision with root package name */
    public final e f1736b;

    /* renamed from: f  reason: collision with root package name */
    public long f1739f;

    /* renamed from: g  reason: collision with root package name */
    public g f1740g;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f1737c = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public Q0.c f1738e = Z0.g.f2645a;
    public final HashMap d = new HashMap();

    public d(a aVar, e eVar) {
        this.f1735a = aVar;
        this.f1736b = eVar;
    }

    public final Q a(c cVar, long j3) {
        AbstractC0644a.i("Unexpected bundle metadata element.", !(cVar instanceof e), new Object[0]);
        int size = this.f1738e.size();
        if (cVar instanceof i) {
            this.f1737c.add((i) cVar);
        } else if (cVar instanceof g) {
            g gVar = (g) cVar;
            HashMap hashMap = this.d;
            Z0.h hVar = gVar.f1750a;
            hashMap.put(hVar, gVar);
            this.f1740g = gVar;
            if (!gVar.f1752c) {
                Q0.c cVar2 = this.f1738e;
                n nVar = gVar.f1751b;
                k h3 = k.h(hVar, nVar);
                h3.d = nVar;
                this.f1738e = cVar2.l(hVar, h3);
                this.f1740g = null;
            }
        } else if (cVar instanceof b) {
            b bVar = (b) cVar;
            g gVar2 = this.f1740g;
            if (gVar2 != null) {
                if (bVar.f1734a.f2653a.equals(gVar2.f1750a)) {
                    Q0.c cVar3 = this.f1738e;
                    k kVar = bVar.f1734a;
                    kVar.d = this.f1740g.f1751b;
                    this.f1738e = cVar3.l(kVar.f2653a, kVar);
                    this.f1740g = null;
                }
            }
            throw new IllegalArgumentException("The document being added does not match the stored metadata.");
        }
        this.f1739f += j3;
        if (size == this.f1738e.size()) {
            return null;
        }
        int size2 = this.f1738e.size();
        e eVar = this.f1736b;
        return new Q(size2, eVar.d, this.f1739f, eVar.f1744e, null, 2);
    }

    public final Q0.c b() {
        boolean z3;
        boolean z4;
        boolean z5;
        if (this.f1740g == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0644a.i("Bundled documents end with a document metadata element instead of a document.", z3, new Object[0]);
        e eVar = this.f1736b;
        String str = eVar.f1741a;
        if (str != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        AbstractC0644a.i("Bundle ID must be set", z4, new Object[0]);
        int size = this.f1738e.size();
        int i3 = eVar.d;
        if (size == i3) {
            z5 = true;
        } else {
            z5 = false;
        }
        AbstractC0644a.i("Expected %s documents, but loaded %s.", z5, Integer.valueOf(i3), Integer.valueOf(this.f1738e.size()));
        Q0.c cVar = this.f1738e;
        final C0186m c0186m = (C0186m) this.f1735a;
        E e3 = new E(c0186m, cVar, c0186m.a(new C(m.l("__bundle__/docs/" + str), null).i()), 2);
        AbstractC0708h abstractC0708h = c0186m.f2353a;
        Q0.c cVar2 = (Q0.c) abstractC0708h.R("Apply bundle documents", e3);
        HashMap hashMap = new HashMap();
        ArrayList arrayList = this.f1737c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashMap.put(((i) it.next()).f1755a, Z0.h.f2647c);
        }
        for (g gVar : this.d.values()) {
            Iterator it2 = gVar.d.iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                hashMap.put(str2, ((Q0.e) hashMap.get(str2)).f(gVar.f1750a));
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            final i iVar = (i) it3.next();
            final Q0.e eVar2 = (Q0.e) hashMap.get(iVar.f1755a);
            final W a3 = c0186m.a(iVar.f1756b.f1753a);
            final int i4 = a3.f2320b;
            abstractC0708h.S("Saved named query", new Runnable() { // from class: Y0.i
                @Override // java.lang.Runnable
                public final void run() {
                    C0186m c0186m2 = C0186m.this;
                    V0.i iVar2 = iVar;
                    Z0.n nVar = iVar2.f1757c;
                    W w3 = a3;
                    if (nVar.compareTo(w3.f2322e) > 0) {
                        W a4 = w3.a(AbstractC0482m.f4525b, nVar);
                        SparseArray sparseArray = c0186m2.f2362k;
                        int i5 = i4;
                        sparseArray.append(i5, a4);
                        V v3 = c0186m2.f2360i;
                        v3.f(a4);
                        v3.h(i5);
                        v3.b(eVar2, i5);
                    }
                    c0186m2.f2361j.f(iVar2);
                }
            });
        }
        abstractC0708h.S("Save bundle", new E.g(22, c0186m, eVar));
        return cVar2;
    }
}
