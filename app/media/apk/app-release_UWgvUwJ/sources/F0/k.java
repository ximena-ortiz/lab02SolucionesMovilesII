package F0;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public final class k extends g {
    public final transient n d;

    /* renamed from: e  reason: collision with root package name */
    public final transient Object[] f579e;

    /* renamed from: f  reason: collision with root package name */
    public final transient int f580f;

    public k(n nVar, Object[] objArr, int i3) {
        this.d = nVar;
        this.f579e = objArr;
        this.f580f = i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        if (value == null || !value.equals(this.d.get(key))) {
            return false;
        }
        return true;
    }

    @Override // F0.a
    public final int g(int i3, Object[] objArr) {
        return f().g(i3, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // F0.a
    public final boolean k() {
        return true;
    }

    @Override // F0.g
    public final e n() {
        return new j(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f580f;
    }
}
