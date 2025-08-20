package Y0;

import a1.AbstractC0230h;
import a1.C0231i;
import c1.C0382E;
import com.google.protobuf.AbstractC0482m;
import e0.C0545i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p0.AbstractC0708h;
/* renamed from: Y0.u  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0193u implements x {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f2380a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public Q0.e f2381b = new Q0.e(Collections.emptyList(), C0177d.f2327c);

    /* renamed from: c  reason: collision with root package name */
    public int f2382c = 1;
    public AbstractC0482m d = C0382E.u;

    /* renamed from: e  reason: collision with root package name */
    public final C0194v f2383e;

    /* renamed from: f  reason: collision with root package name */
    public final C0545i f2384f;

    public C0193u(C0194v c0194v) {
        this.f2383e = c0194v;
        this.f2384f = c0194v.f2386f;
    }

    @Override // Y0.x
    public final AbstractC0482m a() {
        return this.d;
    }

    @Override // Y0.x
    public final void b() {
        if (this.f2380a.isEmpty()) {
            AbstractC0708h.B("Document leak -- detected dangling mutation references when queue is empty.", this.f2381b.f1313a.isEmpty(), new Object[0]);
        }
    }

    @Override // Y0.x
    public final C0231i c(J0.q qVar, ArrayList arrayList, List list) {
        boolean z3 = true;
        AbstractC0708h.B("Mutation batches should not be empty", !list.isEmpty(), new Object[0]);
        int i3 = this.f2382c;
        this.f2382c = i3 + 1;
        ArrayList arrayList2 = this.f2380a;
        int size = arrayList2.size();
        if (size > 0) {
            if (((C0231i) arrayList2.get(size - 1)).f2699a >= i3) {
                z3 = false;
            }
            AbstractC0708h.B("Mutation batchIds must be monotonically increasing order", z3, new Object[0]);
        }
        C0231i c0231i = new C0231i(i3, qVar, arrayList, list);
        arrayList2.add(c0231i);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC0230h abstractC0230h = (AbstractC0230h) it.next();
            this.f2381b = this.f2381b.f(new C0177d(abstractC0230h.f2696a, i3));
            ((d0.j) this.f2384f.f4759b).o(abstractC0230h.f2696a.d());
        }
        return c0231i;
    }

    @Override // Y0.x
    public final C0231i d(int i3) {
        int l3 = l(i3 + 1);
        if (l3 < 0) {
            l3 = 0;
        }
        ArrayList arrayList = this.f2380a;
        if (arrayList.size() > l3) {
            return (C0231i) arrayList.get(l3);
        }
        return null;
    }

    @Override // Y0.x
    public final int e() {
        if (this.f2380a.isEmpty()) {
            return -1;
        }
        return this.f2382c - 1;
    }

    @Override // Y0.x
    public final void f(C0231i c0231i) {
        boolean z3;
        boolean z4 = true;
        int l3 = l(c0231i.f2699a);
        ArrayList arrayList = this.f2380a;
        if (l3 >= 0 && l3 < arrayList.size()) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Batches must exist to be %s", z3, "removed");
        if (l3 != 0) {
            z4 = false;
        }
        AbstractC0708h.B("Can only remove the first entry of the mutation queue", z4, new Object[0]);
        arrayList.remove(0);
        Q0.e eVar = this.f2381b;
        for (AbstractC0230h abstractC0230h : c0231i.d) {
            Z0.h hVar = abstractC0230h.f2696a;
            this.f2383e.f2390j.z(hVar);
            eVar = eVar.h(new C0177d(hVar, c0231i.f2699a));
        }
        this.f2381b = eVar;
    }

    @Override // Y0.x
    public final void g(AbstractC0482m abstractC0482m) {
        abstractC0482m.getClass();
        this.d = abstractC0482m;
    }

    @Override // Y0.x
    public final List h() {
        return Collections.unmodifiableList(this.f2380a);
    }

    @Override // Y0.x
    public final ArrayList i(Set set) {
        List emptyList = Collections.emptyList();
        X1.b bVar = d1.r.f4677a;
        Q0.e eVar = new Q0.e(emptyList, new C0176c(9));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Z0.h hVar = (Z0.h) it.next();
            Q0.d g3 = this.f2381b.g(new C0177d(hVar, 0));
            while (((Iterator) g3.f1312b).hasNext()) {
                C0177d c0177d = (C0177d) g3.next();
                if (!hVar.equals(c0177d.f2328a)) {
                    break;
                }
                eVar = eVar.f(Integer.valueOf(c0177d.f2329b));
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = eVar.iterator();
        while (true) {
            Q0.d dVar = (Q0.d) it2;
            if (((Iterator) dVar.f1312b).hasNext()) {
                C0231i j3 = j(((Integer) dVar.next()).intValue());
                if (j3 != null) {
                    arrayList.add(j3);
                }
            } else {
                return arrayList;
            }
        }
    }

    @Override // Y0.x
    public final C0231i j(int i3) {
        boolean z3;
        int l3 = l(i3);
        if (l3 >= 0) {
            ArrayList arrayList = this.f2380a;
            if (l3 < arrayList.size()) {
                C0231i c0231i = (C0231i) arrayList.get(l3);
                if (c0231i.f2699a == i3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0708h.B("If found batch must match", z3, new Object[0]);
                return c0231i;
            }
            return null;
        }
        return null;
    }

    @Override // Y0.x
    public final void k(C0231i c0231i, AbstractC0482m abstractC0482m) {
        boolean z3;
        boolean z4;
        boolean z5;
        int i3 = c0231i.f2699a;
        int l3 = l(i3);
        ArrayList arrayList = this.f2380a;
        if (l3 >= 0 && l3 < arrayList.size()) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Batches must exist to be %s", z3, "acknowledged");
        if (l3 == 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        AbstractC0708h.B("Can only acknowledge the first batch in the mutation queue", z4, new Object[0]);
        C0231i c0231i2 = (C0231i) arrayList.get(l3);
        if (i3 == c0231i2.f2699a) {
            z5 = true;
        } else {
            z5 = false;
        }
        AbstractC0708h.B("Queue ordering failure: expected batch %d, got batch %d", z5, Integer.valueOf(i3), Integer.valueOf(c0231i2.f2699a));
        abstractC0482m.getClass();
        this.d = abstractC0482m;
    }

    public final int l(int i3) {
        ArrayList arrayList = this.f2380a;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return i3 - ((C0231i) arrayList.get(0)).f2699a;
    }

    @Override // Y0.x
    public final void start() {
        if (this.f2380a.isEmpty()) {
            this.f2382c = 1;
        }
    }
}
