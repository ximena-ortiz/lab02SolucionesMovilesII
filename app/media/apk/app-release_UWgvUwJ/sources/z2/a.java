package z2;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class a implements b {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference f6306a;

    public a(e eVar) {
        this.f6306a = new AtomicReference(eVar);
    }

    @Override // z2.b
    public final Iterator iterator() {
        b bVar = (b) this.f6306a.getAndSet(null);
        if (bVar != null) {
            return bVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
