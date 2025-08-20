package F0;

import java.util.Iterator;
import y.V;
/* loaded from: classes.dex */
public final class p extends g {
    public final transient Object d;

    public p(Object obj) {
        this.d = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.equals(obj);
    }

    @Override // F0.g, F0.a
    public final e f() {
        Object[] objArr = {this.d};
        c cVar = e.f568b;
        for (int i3 = 0; i3 < 1; i3++) {
            if (objArr[i3] == null) {
                throw new NullPointerException(V.d(i3, "at index "));
            }
        }
        return e.l(1, objArr);
    }

    @Override // F0.a
    public final int g(int i3, Object[] objArr) {
        objArr[i3] = this.d;
        return i3 + 1;
    }

    @Override // F0.g, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new h(this.d);
    }

    @Override // F0.a
    public final boolean k() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.d.toString() + ']';
    }
}
