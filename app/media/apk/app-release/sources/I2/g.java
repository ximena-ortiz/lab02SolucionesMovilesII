package I2;

import B2.Y;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public abstract class g extends Y {

    /* renamed from: c  reason: collision with root package name */
    public b f728c;

    @Override // B2.A
    public final void e(InterfaceC0630i interfaceC0630i, Runnable runnable) {
        b bVar = this.f728c;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f716j;
        bVar.d(runnable, j.f737g, false);
    }
}
