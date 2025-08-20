package k2;

import C1.AbstractC0046i;
import java.util.ListIterator;
import java.util.NoSuchElementException;
/* renamed from: k2.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0598a extends Q0.a implements ListIterator {
    public final /* synthetic */ AbstractC0600c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0598a(AbstractC0600c abstractC0600c, int i3) {
        super(abstractC0600c);
        this.d = abstractC0600c;
        int f3 = abstractC0600c.f();
        if (i3 >= 0 && i3 <= f3) {
            this.f1306b = i3;
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0046i.d("index: ", i3, f3, ", size: "));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.f1306b > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f1306b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i3 = this.f1306b - 1;
            this.f1306b = i3;
            return this.d.get(i3);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f1306b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
