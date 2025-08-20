package i;

import java.util.Collection;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class j implements Collection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0575a f4928a;

    public j(C0575a c0575a) {
        this.f4928a = c0575a;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f4928a.a();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (this.f4928a.f(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        for (Object obj : collection) {
            if (!contains(obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        if (this.f4928a.d() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new g(this.f4928a, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C0575a c0575a = this.f4928a;
        int f3 = c0575a.f(obj);
        if (f3 >= 0) {
            c0575a.g(f3);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C0575a c0575a = this.f4928a;
        int d = c0575a.d();
        int i3 = 0;
        boolean z3 = false;
        while (i3 < d) {
            if (collection.contains(c0575a.b(i3, 1))) {
                c0575a.g(i3);
                i3--;
                d--;
                z3 = true;
            }
            i3++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C0575a c0575a = this.f4928a;
        int d = c0575a.d();
        int i3 = 0;
        boolean z3 = false;
        while (i3 < d) {
            if (!collection.contains(c0575a.b(i3, 1))) {
                c0575a.g(i3);
                i3--;
                d--;
                z3 = true;
            }
            i3++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f4928a.d();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C0575a c0575a = this.f4928a;
        int d = c0575a.d();
        Object[] objArr = new Object[d];
        for (int i3 = 0; i3 < d; i3++) {
            objArr[i3] = c0575a.b(i3, 1);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f4928a.i(1, objArr);
    }
}
