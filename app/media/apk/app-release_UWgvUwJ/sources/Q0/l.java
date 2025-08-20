package Q0;

import java.util.Comparator;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class l extends c {

    /* renamed from: a  reason: collision with root package name */
    public final h f1321a;

    /* renamed from: b  reason: collision with root package name */
    public final Comparator f1322b;

    public l(h hVar, Comparator comparator) {
        this.f1321a = hVar;
        this.f1322b = comparator;
    }

    @Override // Q0.c
    public final boolean f(Object obj) {
        if (o(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // Q0.c
    public final Object g(Z0.h hVar) {
        h o3 = o(hVar);
        if (o3 != null) {
            return o3.getValue();
        }
        return null;
    }

    @Override // Q0.c
    public final Comparator h() {
        return this.f1322b;
    }

    @Override // Q0.c
    public final Object i() {
        return this.f1321a.h().getKey();
    }

    @Override // Q0.c
    public final boolean isEmpty() {
        return this.f1321a.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new d(this.f1321a, null, this.f1322b);
    }

    @Override // Q0.c
    public final Object j() {
        return this.f1321a.f().getKey();
    }

    @Override // Q0.c
    public final int k(Z0.k kVar) {
        h hVar = this.f1321a;
        int i3 = 0;
        while (!hVar.isEmpty()) {
            int compare = this.f1322b.compare(kVar, hVar.getKey());
            if (compare == 0) {
                return hVar.b().size() + i3;
            }
            if (compare < 0) {
                hVar = hVar.b();
            } else {
                hVar = hVar.a();
                i3 = hVar.b().size() + 1 + i3;
            }
        }
        return -1;
    }

    @Override // Q0.c
    public final c l(Object obj, Object obj2) {
        h hVar = this.f1321a;
        Comparator comparator = this.f1322b;
        return new l(((j) hVar.c(obj, obj2, comparator)).e(2, null, null), comparator);
    }

    @Override // Q0.c
    public final Iterator m(Object obj) {
        return new d(this.f1321a, obj, this.f1322b);
    }

    @Override // Q0.c
    public final c n(Object obj) {
        if (!f(obj)) {
            return this;
        }
        h hVar = this.f1321a;
        Comparator comparator = this.f1322b;
        return new l(hVar.d(obj, comparator).e(2, null, null), comparator);
    }

    public final h o(Object obj) {
        h hVar = this.f1321a;
        while (!hVar.isEmpty()) {
            int compare = this.f1322b.compare(obj, hVar.getKey());
            if (compare < 0) {
                hVar = hVar.b();
            } else if (compare == 0) {
                return hVar;
            } else {
                hVar = hVar.a();
            }
        }
        return null;
    }

    @Override // Q0.c
    public final int size() {
        return this.f1321a.size();
    }
}
