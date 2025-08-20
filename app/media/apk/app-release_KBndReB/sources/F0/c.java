package F0;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class c extends q implements ListIterator {

    /* renamed from: a  reason: collision with root package name */
    public final int f563a;

    /* renamed from: b  reason: collision with root package name */
    public int f564b;

    /* renamed from: c  reason: collision with root package name */
    public final e f565c;

    public c(e eVar, int i3) {
        int size = eVar.size();
        AbstractC0832d.i(i3, size);
        this.f563a = size;
        this.f564b = i3;
        this.f565c = eVar;
    }

    public final Object a(int i3) {
        return this.f565c.get(i3);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        if (this.f564b < this.f563a) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.f564b > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext()) {
            int i3 = this.f564b;
            this.f564b = i3 + 1;
            return a(i3);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f564b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i3 = this.f564b - 1;
            this.f564b = i3;
            return a(i3);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f564b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
