package a1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
/* renamed from: a1.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0234l extends AbstractC0230h {
    public final Z0.l d;

    /* renamed from: e  reason: collision with root package name */
    public final C0228f f2705e;

    public C0234l(Z0.h hVar, Z0.l lVar, C0228f c0228f, C0235m c0235m) {
        this(hVar, lVar, c0228f, c0235m, new ArrayList());
    }

    @Override // a1.AbstractC0230h
    public final C0228f a(Z0.k kVar, C0228f c0228f, J0.q qVar) {
        j(kVar);
        if (!this.f2697b.b(kVar)) {
            return c0228f;
        }
        HashMap h3 = h(qVar, kVar);
        HashMap k3 = k();
        Z0.l lVar = kVar.f2656e;
        lVar.h(k3);
        lVar.h(h3);
        kVar.a(kVar.f2655c, kVar.f2656e);
        kVar.f2657f = 1;
        kVar.f2655c = Z0.n.f2661b;
        if (c0228f == null) {
            return null;
        }
        HashSet hashSet = new HashSet(c0228f.f2693a);
        hashSet.addAll(this.f2705e.f2693a);
        ArrayList arrayList = new ArrayList();
        for (C0229g c0229g : this.f2698c) {
            arrayList.add(c0229g.f2694a);
        }
        hashSet.addAll(arrayList);
        return new C0228f(hashSet);
    }

    @Override // a1.AbstractC0230h
    public final void b(Z0.k kVar, C0232j c0232j) {
        j(kVar);
        if (!this.f2697b.b(kVar)) {
            kVar.f2655c = c0232j.f2702a;
            kVar.f2654b = 4;
            kVar.f2656e = new Z0.l();
            kVar.f2657f = 2;
            return;
        }
        HashMap i3 = i(kVar, c0232j.f2703b);
        Z0.l lVar = kVar.f2656e;
        lVar.h(k());
        lVar.h(i3);
        kVar.a(c0232j.f2702a, kVar.f2656e);
        kVar.f2657f = 2;
    }

    @Override // a1.AbstractC0230h
    public final C0228f d() {
        return this.f2705e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0234l.class != obj.getClass()) {
            return false;
        }
        C0234l c0234l = (C0234l) obj;
        if (e(c0234l) && this.d.equals(c0234l.d) && this.f2698c.equals(c0234l.f2698c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + (f() * 31);
    }

    public final HashMap k() {
        HashMap hashMap = new HashMap();
        Iterator it = this.f2705e.f2693a.iterator();
        while (it.hasNext()) {
            Z0.j jVar = (Z0.j) it.next();
            if (!jVar.h()) {
                hashMap.put(jVar, this.d.f(jVar));
            }
        }
        return hashMap;
    }

    public final String toString() {
        return "PatchMutation{" + g() + ", mask=" + this.f2705e + ", value=" + this.d + "}";
    }

    public C0234l(Z0.h hVar, Z0.l lVar, C0228f c0228f, C0235m c0235m, List list) {
        super(hVar, c0235m, list);
        this.d = lVar;
        this.f2705e = c0228f;
    }
}
