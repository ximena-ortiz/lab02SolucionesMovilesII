package d1;

import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import p0.AbstractC0708h;
/* renamed from: d1.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC0516h implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final Semaphore f4653a = new Semaphore(0);

    /* renamed from: b  reason: collision with root package name */
    public int f4654b = 0;

    public final void a() {
        try {
            this.f4653a.acquire(this.f4654b);
            this.f4654b = 0;
        } catch (InterruptedException e3) {
            Thread.currentThread().interrupt();
            AbstractC0708h.r("Interrupted while waiting for background task", e3);
            throw null;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f4654b++;
        m.f4667c.execute(new RunnableC0515g(0, this, runnable));
    }
}
