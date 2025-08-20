package Y1;

import W1.C0173z;
import java.lang.Thread;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class s0 implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f2565a;

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentLinkedQueue f2566b = new ConcurrentLinkedQueue();

    /* renamed from: c  reason: collision with root package name */
    public final AtomicReference f2567c = new AtomicReference();

    public s0(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f2565a = uncaughtExceptionHandler;
    }

    public final void a() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        do {
            AtomicReference atomicReference = this.f2567c;
            Thread currentThread = Thread.currentThread();
            while (!atomicReference.compareAndSet(null, currentThread)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            while (true) {
                concurrentLinkedQueue = this.f2566b;
                try {
                    Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                    if (runnable != null) {
                        runnable.run();
                    } else {
                        atomicReference.set(null);
                    }
                } catch (Throwable th) {
                    atomicReference.set(null);
                    throw th;
                }
            }
        } while (!concurrentLinkedQueue.isEmpty());
    }

    public final void b(Runnable runnable) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f2566b;
        AbstractC0832d.h(runnable, "runnable is null");
        concurrentLinkedQueue.add(runnable);
    }

    public final C0173z c(Runnable runnable, long j3, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        r0 r0Var = new r0(runnable);
        return new C0173z(r0Var, scheduledExecutorService.schedule(new p0(this, r0Var, runnable, 0), j3, timeUnit));
    }

    public final void d() {
        boolean z3;
        if (Thread.currentThread() == this.f2567c.get()) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("Not called from the SynchronizationContext", z3);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable);
        a();
    }
}
