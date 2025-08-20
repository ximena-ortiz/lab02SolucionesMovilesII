package d1;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;
/* loaded from: classes.dex */
public final class q implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f4675a;

    /* renamed from: b  reason: collision with root package name */
    public final Semaphore f4676b = new Semaphore(4);

    public q(Executor executor) {
        this.f4675a = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (this.f4676b.tryAcquire()) {
            try {
                this.f4675a.execute(new RunnableC0515g(2, this, runnable));
                return;
            } catch (RejectedExecutionException unused) {
                runnable.run();
                return;
            }
        }
        runnable.run();
    }
}
