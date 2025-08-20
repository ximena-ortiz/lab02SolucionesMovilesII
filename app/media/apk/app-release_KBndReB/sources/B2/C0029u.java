package B2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* renamed from: B2.u  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0029u {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f171b = AtomicIntegerFieldUpdater.newUpdater(C0029u.class, "_handled");
    private volatile int _handled;

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f172a;

    public C0029u(Throwable th, boolean z3) {
        this.f172a = th;
        this._handled = z3 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f172a + ']';
    }
}
