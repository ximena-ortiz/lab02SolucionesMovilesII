package x2;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class e implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public final int f5958a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5959b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f5960c;
    public int d;

    public e(int i3, int i4, int i5) {
        this.f5958a = i5;
        this.f5959b = i4;
        boolean z3 = false;
        if (i5 <= 0 ? i3 >= i4 : i3 <= i4) {
            z3 = true;
        }
        this.f5960c = z3;
        this.d = z3 ? i3 : i4;
    }

    public final int a() {
        int i3 = this.d;
        if (i3 == this.f5959b) {
            if (this.f5960c) {
                this.f5960c = false;
            } else {
                throw new NoSuchElementException();
            }
        } else {
            this.d = this.f5958a + i3;
        }
        return i3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5960c;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
