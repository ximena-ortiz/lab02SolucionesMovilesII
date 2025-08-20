package i;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class g implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public final int f4919a;

    /* renamed from: b  reason: collision with root package name */
    public int f4920b;

    /* renamed from: c  reason: collision with root package name */
    public int f4921c;
    public boolean d = false;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0575a f4922e;

    public g(C0575a c0575a, int i3) {
        this.f4922e = c0575a;
        this.f4919a = i3;
        this.f4920b = c0575a.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4921c < this.f4920b) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            Object b3 = this.f4922e.b(this.f4921c, this.f4919a);
            this.f4921c++;
            this.d = true;
            return b3;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.d) {
            int i3 = this.f4921c - 1;
            this.f4921c = i3;
            this.f4920b--;
            this.d = false;
            this.f4922e.g(i3);
            return;
        }
        throw new IllegalStateException();
    }
}
