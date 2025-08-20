package x2;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class b implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public final int f5952a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5953b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f5954c;
    public int d;

    public b(char c3, char c4, int i3) {
        this.f5952a = i3;
        this.f5953b = c4;
        boolean z3 = false;
        if (i3 <= 0 ? c3 >= c4 : c3 < c4 || c3 == c4) {
            z3 = true;
        }
        this.f5954c = z3;
        this.d = z3 ? c3 : c4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5954c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i3 = this.d;
        if (i3 == this.f5953b) {
            if (this.f5954c) {
                this.f5954c = false;
            } else {
                throw new NoSuchElementException();
            }
        } else {
            this.d = this.f5952a + i3;
        }
        return Character.valueOf((char) i3);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
