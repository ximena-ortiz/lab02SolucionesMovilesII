package d1;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadFactory;
import p0.AbstractC0708h;
/* renamed from: d1.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0511c implements Runnable, ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final CountDownLatch f4631a = new CountDownLatch(1);

    /* renamed from: b  reason: collision with root package name */
    public Runnable f4632b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ExecutorC0512d f4633c;

    public RunnableC0511c(ExecutorC0512d executorC0512d) {
        this.f4633c = executorC0512d;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        boolean z3;
        if (this.f4632b == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Only one thread may be created in an AsyncQueue.", z3, new Object[0]);
        this.f4632b = runnable;
        this.f4631a.countDown();
        return this.f4633c.f4636c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f4631a.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        this.f4632b.run();
    }
}
