package B2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* renamed from: B2.d0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0009d0 extends AbstractC0015g0 {

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f124f = AtomicIntegerFieldUpdater.newUpdater(C0009d0.class, "_invoked");
    private volatile int _invoked;

    /* renamed from: e  reason: collision with root package name */
    public final u2.l f125e;

    public C0009d0(u2.l lVar) {
        this.f125e = lVar;
    }

    @Override // u2.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        j((Throwable) obj);
        return j2.i.f5311a;
    }

    @Override // B2.i0
    public final void j(Throwable th) {
        if (f124f.compareAndSet(this, 0, 1)) {
            this.f125e.invoke(th);
        }
    }
}
