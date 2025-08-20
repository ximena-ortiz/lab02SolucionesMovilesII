package B2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class K extends G2.t {

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f96e = AtomicIntegerFieldUpdater.newUpdater(K.class, "_decision");
    private volatile int _decision;

    @Override // G2.t, B2.r0
    public final void g(Object obj) {
        h(obj);
    }

    @Override // G2.t, B2.r0
    public final void h(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f96e;
            int i3 = atomicIntegerFieldUpdater.get(this);
            if (i3 != 0) {
                if (i3 == 1) {
                    G2.a.h(AbstractC0832d.t(this.d), E.r(obj), null);
                    return;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
