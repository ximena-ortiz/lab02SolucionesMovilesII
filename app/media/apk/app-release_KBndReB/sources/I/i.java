package i;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class i implements Iterator, Map.Entry {

    /* renamed from: a  reason: collision with root package name */
    public int f4925a;
    public final /* synthetic */ C0575a d;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4927c = false;

    /* renamed from: b  reason: collision with root package name */
    public int f4926b = -1;

    public i(C0575a c0575a) {
        this.d = c0575a;
        this.f4925a = c0575a.d() - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this.f4927c) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i3 = this.f4926b;
            C0575a c0575a = this.d;
            Object b3 = c0575a.b(i3, 0);
            if (key != b3 && (key == null || !key.equals(b3))) {
                return false;
            }
            Object value = entry.getValue();
            Object b4 = c0575a.b(this.f4926b, 1);
            if (value != b4 && (value == null || !value.equals(b4))) {
                return false;
            }
            return true;
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f4927c) {
            return this.d.b(this.f4926b, 0);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f4927c) {
            return this.d.b(this.f4926b, 1);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4926b < this.f4925a) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int hashCode;
        if (this.f4927c) {
            int i3 = this.f4926b;
            C0575a c0575a = this.d;
            int i4 = 0;
            Object b3 = c0575a.b(i3, 0);
            Object b4 = c0575a.b(this.f4926b, 1);
            if (b3 == null) {
                hashCode = 0;
            } else {
                hashCode = b3.hashCode();
            }
            if (b4 != null) {
                i4 = b4.hashCode();
            }
            return hashCode ^ i4;
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.f4926b++;
            this.f4927c = true;
            return this;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f4927c) {
            this.d.g(this.f4926b);
            this.f4926b--;
            this.f4925a--;
            this.f4927c = false;
            return;
        }
        throw new IllegalStateException();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f4927c) {
            C0575a c0575a = this.d;
            int i3 = this.f4926b;
            switch (c0575a.d) {
                case 0:
                    int i4 = (i3 << 1) + 1;
                    Object[] objArr = ((C0576b) c0575a.f4903e).f4933b;
                    Object obj2 = objArr[i4];
                    objArr[i4] = obj;
                    return obj2;
                default:
                    throw new UnsupportedOperationException("not a map");
            }
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
