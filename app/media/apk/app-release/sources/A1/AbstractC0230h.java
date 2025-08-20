package a1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import n1.H0;
import p0.AbstractC0708h;
/* renamed from: a1.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0230h {

    /* renamed from: a  reason: collision with root package name */
    public final Z0.h f2696a;

    /* renamed from: b  reason: collision with root package name */
    public final C0235m f2697b;

    /* renamed from: c  reason: collision with root package name */
    public final List f2698c;

    public AbstractC0230h(Z0.h hVar, C0235m c0235m) {
        this(hVar, c0235m, new ArrayList());
    }

    public static AbstractC0230h c(Z0.k kVar, C0228f c0228f) {
        if (kVar.c()) {
            if (c0228f == null || !c0228f.f2693a.isEmpty()) {
                Z0.h hVar = kVar.f2653a;
                if (c0228f == null) {
                    if (kVar.e()) {
                        return new AbstractC0230h(hVar, C0235m.f2706c);
                    }
                    return new C0237o(hVar, kVar.f2656e, C0235m.f2706c, new ArrayList());
                }
                Z0.l lVar = kVar.f2656e;
                Z0.l lVar2 = new Z0.l();
                HashSet hashSet = new HashSet();
                Iterator it = c0228f.f2693a.iterator();
                while (it.hasNext()) {
                    Z0.j jVar = (Z0.j) it.next();
                    if (!hashSet.contains(jVar)) {
                        if (lVar.f(jVar) == null && jVar.f2642a.size() > 1) {
                            jVar = (Z0.j) jVar.k();
                        }
                        lVar2.g(jVar, lVar.f(jVar));
                        hashSet.add(jVar);
                    }
                }
                return new C0234l(hVar, lVar2, new C0228f(hashSet), C0235m.f2706c);
            }
            return null;
        }
        return null;
    }

    public abstract C0228f a(Z0.k kVar, C0228f c0228f, J0.q qVar);

    public abstract void b(Z0.k kVar, C0232j c0232j);

    public abstract C0228f d();

    public final boolean e(AbstractC0230h abstractC0230h) {
        if (this.f2696a.equals(abstractC0230h.f2696a) && this.f2697b.equals(abstractC0230h.f2697b)) {
            return true;
        }
        return false;
    }

    public final int f() {
        return this.f2697b.hashCode() + (this.f2696a.f2648a.hashCode() * 31);
    }

    public final String g() {
        return "key=" + this.f2696a + ", precondition=" + this.f2697b;
    }

    public final HashMap h(J0.q qVar, Z0.k kVar) {
        List<C0229g> list = this.f2698c;
        HashMap hashMap = new HashMap(list.size());
        for (C0229g c0229g : list) {
            InterfaceC0238p interfaceC0238p = c0229g.f2695b;
            Z0.l lVar = kVar.f2656e;
            Z0.j jVar = c0229g.f2694a;
            hashMap.put(jVar, interfaceC0238p.a(lVar.f(jVar), qVar));
        }
        return hashMap;
    }

    public final HashMap i(Z0.k kVar, ArrayList arrayList) {
        boolean z3;
        List list = this.f2698c;
        HashMap hashMap = new HashMap(list.size());
        if (list.size() == arrayList.size()) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("server transform count (%d) should match field transform count (%d)", z3, Integer.valueOf(arrayList.size()), Integer.valueOf(list.size()));
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            C0229g c0229g = (C0229g) list.get(i3);
            InterfaceC0238p interfaceC0238p = c0229g.f2695b;
            Z0.l lVar = kVar.f2656e;
            Z0.j jVar = c0229g.f2694a;
            hashMap.put(jVar, interfaceC0238p.b(lVar.f(jVar), (H0) arrayList.get(i3)));
        }
        return hashMap;
    }

    public final void j(Z0.k kVar) {
        AbstractC0708h.B("Can only apply a mutation to a document with the same key", kVar.f2653a.equals(this.f2696a), new Object[0]);
    }

    public AbstractC0230h(Z0.h hVar, C0235m c0235m, List list) {
        this.f2696a = hVar;
        this.f2697b = c0235m;
        this.f2698c = list;
    }
}
