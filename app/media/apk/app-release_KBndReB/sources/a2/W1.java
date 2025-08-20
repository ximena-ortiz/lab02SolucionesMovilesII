package a2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* loaded from: classes.dex */
public final class W1 extends b2 {

    /* renamed from: c  reason: collision with root package name */
    public final AtomicIntegerFieldUpdater f3012c;

    public W1(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.f3012c = atomicIntegerFieldUpdater;
    }

    @Override // a2.b2
    public final boolean r(Y1 y12) {
        return this.f3012c.compareAndSet(y12, 0, -1);
    }

    @Override // a2.b2
    public final void s(Y1 y12) {
        this.f3012c.set(y12, 0);
    }
}
