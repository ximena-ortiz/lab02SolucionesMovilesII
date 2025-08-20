package G2;

import B2.A;
import B2.C0021l;
import B2.D0;
import B2.G;
import B2.J;
import B2.O;
import B2.x0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public final class i extends A implements J {

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f651j = AtomicIntegerFieldUpdater.newUpdater(i.class, "runningWorkers");

    /* renamed from: c  reason: collision with root package name */
    public final I2.k f652c;
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ J f653e;

    /* renamed from: f  reason: collision with root package name */
    public final l f654f;

    /* renamed from: i  reason: collision with root package name */
    public final Object f655i;
    private volatile int runningWorkers;

    public i(I2.k kVar, int i3) {
        J j3;
        this.f652c = kVar;
        this.d = i3;
        if (kVar instanceof J) {
            j3 = (J) kVar;
        } else {
            j3 = null;
        }
        this.f653e = j3 == null ? G.f94a : j3;
        this.f654f = new l();
        this.f655i = new Object();
    }

    @Override // B2.J
    public final void a(long j3, C0021l c0021l) {
        this.f653e.a(j3, c0021l);
    }

    @Override // B2.J
    public final O d(long j3, D0 d02, InterfaceC0630i interfaceC0630i) {
        return this.f653e.d(j3, d02, interfaceC0630i);
    }

    @Override // B2.A
    public final void e(InterfaceC0630i interfaceC0630i, Runnable runnable) {
        this.f654f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f651j;
        if (atomicIntegerFieldUpdater.get(this) < this.d) {
            synchronized (this.f655i) {
                if (atomicIntegerFieldUpdater.get(this) < this.d) {
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                    Runnable g3 = g();
                    if (g3 != null) {
                        this.f652c.e(this, new x0(2, this, g3));
                    }
                }
            }
        }
    }

    public final Runnable g() {
        while (true) {
            Runnable runnable = (Runnable) this.f654f.d();
            if (runnable == null) {
                synchronized (this.f655i) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f651j;
                    atomicIntegerFieldUpdater.decrementAndGet(this);
                    if (this.f654f.c() == 0) {
                        return null;
                    }
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                }
            } else {
                return runnable;
            }
        }
    }
}
