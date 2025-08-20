package I2;

import B2.A;
import B2.Y;
import G2.w;
import java.util.concurrent.Executor;
import l2.C0631j;
import l2.InterfaceC0630i;
import y.V;
/* loaded from: classes.dex */
public final class c extends Y implements Executor {

    /* renamed from: c  reason: collision with root package name */
    public static final c f726c = new A();
    public static final A d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [B2.A, I2.c] */
    /* JADX WARN: Type inference failed for: r2v3, types: [G2.i] */
    static {
        k kVar = k.f739c;
        int i3 = w.f674a;
        if (64 >= i3) {
            i3 = 64;
        }
        int k3 = G2.a.k("kotlinx.coroutines.io.parallelism", i3, 0, 0, 12);
        kVar.getClass();
        if (k3 >= 1) {
            if (k3 < j.d) {
                if (k3 >= 1) {
                    kVar = new G2.i(kVar, k3);
                } else {
                    throw new IllegalArgumentException(V.d(k3, "Expected positive parallelism level, but got ").toString());
                }
            }
            d = kVar;
            return;
        }
        throw new IllegalArgumentException(V.d(k3, "Expected positive parallelism level, but got ").toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // B2.A
    public final void e(InterfaceC0630i interfaceC0630i, Runnable runnable) {
        d.e(interfaceC0630i, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        e(C0631j.f5426a, runnable);
    }

    @Override // B2.A
    public final String toString() {
        return "Dispatchers.IO";
    }
}
