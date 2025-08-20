package F0;

import java.util.Iterator;
/* loaded from: classes.dex */
public final class l extends g {
    public final transient n d;

    /* renamed from: e  reason: collision with root package name */
    public final transient m f581e;

    public l(n nVar, m mVar) {
        this.d = nVar;
        this.f581e = mVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // F0.g, F0.a
    public final e f() {
        return this.f581e;
    }

    @Override // F0.a
    public final int g(int i3, Object[] objArr) {
        return this.f581e.g(i3, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return this.f581e.listIterator(0);
    }

    @Override // F0.a
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.f589f;
    }
}
