package F0;

import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class h extends q {

    /* renamed from: a  reason: collision with root package name */
    public boolean f574a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f575b;

    public h(Object obj) {
        this.f575b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f574a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f574a) {
            this.f574a = true;
            return this.f575b;
        }
        throw new NoSuchElementException();
    }
}
