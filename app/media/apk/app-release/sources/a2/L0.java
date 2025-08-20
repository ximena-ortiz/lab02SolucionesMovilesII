package a2;

import a.AbstractC0221a;
import java.util.concurrent.Executor;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class L0 implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final D1.i f2816a;

    /* renamed from: b  reason: collision with root package name */
    public Executor f2817b;

    public L0(D1.i iVar) {
        AbstractC0832d.h(iVar, "executorPool");
        this.f2816a = iVar;
    }

    public final synchronized void a() {
        Executor executor = this.f2817b;
        if (executor != null) {
            e2.b((d2) this.f2816a.f393b, executor);
            this.f2817b = null;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Executor executor;
        synchronized (this) {
            try {
                if (this.f2817b == null) {
                    Executor executor2 = (Executor) e2.a((d2) this.f2816a.f393b);
                    Executor executor3 = this.f2817b;
                    if (executor2 != null) {
                        this.f2817b = executor2;
                    } else {
                        throw new NullPointerException(AbstractC0221a.q("%s.getObject()", executor3));
                    }
                }
                executor = this.f2817b;
            } catch (Throwable th) {
                throw th;
            }
        }
        executor.execute(runnable);
    }
}
