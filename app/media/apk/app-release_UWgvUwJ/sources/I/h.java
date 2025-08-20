package i;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class h implements Set {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4923a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0575a f4924b;

    public /* synthetic */ h(C0575a c0575a, int i3) {
        this.f4923a = i3;
        this.f4924b = c0575a;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f4923a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f4923a) {
            case 0:
                C0575a c0575a = this.f4924b;
                int d = c0575a.d();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    switch (c0575a.d) {
                        case 0:
                            ((C0576b) c0575a.f4903e).put(key, value);
                            break;
                        default:
                            ((C0577c) c0575a.f4903e).add(key);
                            break;
                    }
                }
                if (d != c0575a.d()) {
                    return true;
                }
                return false;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        switch (this.f4923a) {
            case 0:
                this.f4924b.a();
                return;
            default:
                this.f4924b.a();
                return;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f4923a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                C0575a c0575a = this.f4924b;
                int e3 = c0575a.e(key);
                if (e3 < 0) {
                    return false;
                }
                Object b3 = c0575a.b(e3, 1);
                Object value = entry.getValue();
                if (b3 != value && (b3 == null || !b3.equals(value))) {
                    return false;
                }
                return true;
            default:
                if (this.f4924b.e(obj) >= 0) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f4923a) {
            case 0:
                for (Object obj : collection) {
                    if (!contains(obj)) {
                        return false;
                    }
                }
                return true;
            default:
                Map c3 = this.f4924b.c();
                for (Object obj2 : collection) {
                    if (!c3.containsKey(obj2)) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        switch (this.f4923a) {
            case 0:
                return C0575a.h(this, obj);
            default:
                return C0575a.h(this, obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        switch (this.f4923a) {
            case 0:
                C0575a c0575a = this.f4924b;
                int i3 = 0;
                for (int d = c0575a.d() - 1; d >= 0; d--) {
                    Object b3 = c0575a.b(d, 0);
                    Object b4 = c0575a.b(d, 1);
                    if (b3 == null) {
                        hashCode = 0;
                    } else {
                        hashCode = b3.hashCode();
                    }
                    if (b4 == null) {
                        hashCode2 = 0;
                    } else {
                        hashCode2 = b4.hashCode();
                    }
                    i3 += hashCode ^ hashCode2;
                }
                return i3;
            default:
                C0575a c0575a2 = this.f4924b;
                int i4 = 0;
                for (int d3 = c0575a2.d() - 1; d3 >= 0; d3--) {
                    Object b5 = c0575a2.b(d3, 0);
                    if (b5 == null) {
                        hashCode3 = 0;
                    } else {
                        hashCode3 = b5.hashCode();
                    }
                    i4 += hashCode3;
                }
                return i4;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f4923a) {
            case 0:
                if (this.f4924b.d() == 0) {
                    return true;
                }
                return false;
            default:
                if (this.f4924b.d() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f4923a) {
            case 0:
                return new i(this.f4924b);
            default:
                return new g(this.f4924b, 0);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f4923a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                C0575a c0575a = this.f4924b;
                int e3 = c0575a.e(obj);
                if (e3 >= 0) {
                    c0575a.g(e3);
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f4923a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Map c3 = this.f4924b.c();
                int size = c3.size();
                for (Object obj : collection) {
                    c3.remove(obj);
                }
                if (size != c3.size()) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f4923a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Map c3 = this.f4924b.c();
                int size = c3.size();
                Iterator it = c3.keySet().iterator();
                while (it.hasNext()) {
                    if (!collection.contains(it.next())) {
                        it.remove();
                    }
                }
                if (size != c3.size()) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        switch (this.f4923a) {
            case 0:
                return this.f4924b.d();
            default:
                return this.f4924b.d();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f4923a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return this.f4924b.i(0, objArr);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        switch (this.f4923a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                C0575a c0575a = this.f4924b;
                int d = c0575a.d();
                Object[] objArr = new Object[d];
                for (int i3 = 0; i3 < d; i3++) {
                    objArr[i3] = c0575a.b(i3, 0);
                }
                return objArr;
        }
    }
}
