package a2;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class Y1 implements Executor, Runnable {
    public static final Logger d = Logger.getLogger(Y1.class.getName());

    /* renamed from: e  reason: collision with root package name */
    public static final b2 f3046e;

    /* renamed from: a  reason: collision with root package name */
    public final Executor f3047a;

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentLinkedQueue f3048b = new ConcurrentLinkedQueue();

    /* renamed from: c  reason: collision with root package name */
    public volatile int f3049c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [a2.b2] */
    /* JADX WARN: Type inference failed for: r1v6 */
    static {
        W1 w12;
        try {
            w12 = new W1(AtomicIntegerFieldUpdater.newUpdater(Y1.class, "c"));
        } catch (Throwable th) {
            d.log(Level.SEVERE, "FieldUpdaterAtomicHelper failed", th);
            w12 = new Object();
        }
        f3046e = w12;
    }

    public Y1(Executor executor) {
        AbstractC0832d.h(executor, "'executor' must not be null.");
        this.f3047a = executor;
    }

    public final void a(Runnable runnable) {
        b2 b2Var = f3046e;
        if (b2Var.r(this)) {
            try {
                this.f3047a.execute(this);
            } catch (Throwable th) {
                if (runnable != null) {
                    this.f3048b.remove(runnable);
                }
                b2Var.s(this);
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f3048b;
        AbstractC0832d.h(runnable, "'r' must not be null.");
        concurrentLinkedQueue.add(runnable);
        a(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        b2 b2Var = f3046e;
        while (true) {
            concurrentLinkedQueue = this.f3048b;
            try {
                Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                if (runnable == null) {
                    break;
                }
                try {
                    runnable.run();
                } catch (RuntimeException e3) {
                    Logger logger = d;
                    Level level = Level.SEVERE;
                    logger.log(level, "Exception while executing runnable " + runnable, (Throwable) e3);
                }
            } catch (Throwable th) {
                b2Var.s(this);
                throw th;
            }
        }
        b2Var.s(this);
        if (!concurrentLinkedQueue.isEmpty()) {
            a(null);
        }
    }
}
