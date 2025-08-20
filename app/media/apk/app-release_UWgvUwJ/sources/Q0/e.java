package Q0;

import L1.m;
import Y0.C0177d;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class e implements Iterable {

    /* renamed from: a  reason: collision with root package name */
    public final c f1313a;

    public e(List list, Comparator comparator) {
        c c3;
        Map emptyMap = Collections.emptyMap();
        if (list.size() < 25) {
            Collections.sort(list, comparator);
            int size = list.size();
            Object[] objArr = new Object[size];
            Object[] objArr2 = new Object[size];
            int i3 = 0;
            for (Object obj : list) {
                objArr[i3] = obj;
                objArr2[i3] = emptyMap.get(obj);
                i3++;
            }
            c3 = new b(comparator, objArr, objArr2);
        } else {
            c3 = m.c(list, emptyMap, comparator);
        }
        this.f1313a = c3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        return this.f1313a.equals(((e) obj).f1313a);
    }

    public final e f(Object obj) {
        return new e(this.f1313a.l(obj, null));
    }

    public final d g(C0177d c0177d) {
        return new d(this.f1313a.m(c0177d));
    }

    public final e h(Object obj) {
        c cVar = this.f1313a;
        c n3 = cVar.n(obj);
        if (n3 == cVar) {
            return this;
        }
        return new e(n3);
    }

    public final int hashCode() {
        return this.f1313a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new d(this.f1313a.iterator());
    }

    public e(c cVar) {
        this.f1313a = cVar;
    }
}
