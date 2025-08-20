package B2;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public final class Z extends Y implements J {

    /* renamed from: c  reason: collision with root package name */
    public final Executor f114c;

    public Z(Executor executor) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        Method method;
        this.f114c = executor;
        Method method2 = G2.c.f641a;
        try {
            if (executor instanceof ScheduledThreadPoolExecutor) {
                scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) executor;
            } else {
                scheduledThreadPoolExecutor = null;
            }
            if (scheduledThreadPoolExecutor != null && (method = G2.c.f641a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // B2.J
    public final void a(long j3, C0021l c0021l) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.f114c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(new x0(this, c0021l), j3, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e3) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e3);
                InterfaceC0011e0 interfaceC0011e0 = (InterfaceC0011e0) c0021l.f148e.get(B.f77b);
                if (interfaceC0011e0 != null) {
                    interfaceC0011e0.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            c0021l.u(new C0018i(scheduledFuture, 0));
        } else {
            F.f91k.a(j3, c0021l);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ExecutorService executorService;
        Executor executor = this.f114c;
        if (executor instanceof ExecutorService) {
            executorService = (ExecutorService) executor;
        } else {
            executorService = null;
        }
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // B2.J
    public final O d(long j3, D0 d02, InterfaceC0630i interfaceC0630i) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.f114c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(d02, j3, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e3) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e3);
                InterfaceC0011e0 interfaceC0011e0 = (InterfaceC0011e0) interfaceC0630i.get(B.f77b);
                if (interfaceC0011e0 != null) {
                    interfaceC0011e0.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new N(scheduledFuture);
        }
        return F.f91k.d(j3, d02, interfaceC0630i);
    }

    @Override // B2.A
    public final void e(InterfaceC0630i interfaceC0630i, Runnable runnable) {
        try {
            this.f114c.execute(runnable);
        } catch (RejectedExecutionException e3) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e3);
            InterfaceC0011e0 interfaceC0011e0 = (InterfaceC0011e0) interfaceC0630i.get(B.f77b);
            if (interfaceC0011e0 != null) {
                interfaceC0011e0.cancel(cancellationException);
            }
            M.f99b.e(interfaceC0630i, runnable);
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Z) && ((Z) obj).f114c == this.f114c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f114c);
    }

    @Override // B2.A
    public final String toString() {
        return this.f114c.toString();
    }
}
