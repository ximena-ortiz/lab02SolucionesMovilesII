package Z0;

import java.util.Iterator;
/* loaded from: classes.dex */
public final class i implements Iterable {

    /* renamed from: a  reason: collision with root package name */
    public final Q0.c f2649a;

    /* renamed from: b  reason: collision with root package name */
    public final Q0.e f2650b;

    public i(Q0.c cVar, Q0.e eVar) {
        this.f2649a = cVar;
        this.f2650b = eVar;
    }

    public final boolean equals(Object obj) {
        Q0.d dVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f2649a.size() != iVar.f2649a.size()) {
            return false;
        }
        Iterator it = this.f2650b.iterator();
        Iterator it2 = iVar.f2650b.iterator();
        do {
            dVar = (Q0.d) it;
            if (!((Iterator) dVar.f1312b).hasNext()) {
                return true;
            }
        } while (((k) dVar.next()).equals((k) ((Q0.d) it2).next()));
        return false;
    }

    public final i f(h hVar) {
        Q0.c cVar = this.f2649a;
        k kVar = (k) cVar.g(hVar);
        if (kVar == null) {
            return this;
        }
        return new i(cVar.n(hVar), this.f2650b.h(kVar));
    }

    public final int hashCode() {
        Iterator it = this.f2650b.iterator();
        int i3 = 0;
        while (true) {
            Q0.d dVar = (Q0.d) it;
            if (((Iterator) dVar.f1312b).hasNext()) {
                k kVar = (k) dVar.next();
                int hashCode = kVar.f2653a.f2648a.hashCode();
                i3 = kVar.f2656e.hashCode() + ((hashCode + (i3 * 31)) * 31);
            } else {
                return i3;
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f2650b.iterator();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = this.f2650b.iterator();
        boolean z3 = true;
        while (true) {
            Q0.d dVar = (Q0.d) it;
            if (((Iterator) dVar.f1312b).hasNext()) {
                k kVar = (k) dVar.next();
                if (z3) {
                    z3 = false;
                } else {
                    sb.append(", ");
                }
                sb.append(kVar);
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
