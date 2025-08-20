package d1;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
/* renamed from: d1.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0510b extends ScheduledThreadPoolExecutor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExecutorC0512d f4630a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0510b(ExecutorC0512d executorC0512d, RunnableC0511c runnableC0511c) {
        super(1, runnableC0511c);
        this.f4630a = executorC0512d;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute(runnable, th);
        if (th == null && (runnable instanceof Future)) {
            Future future = (Future) runnable;
            try {
                if (future.isDone()) {
                    future.get();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (CancellationException unused2) {
            } catch (ExecutionException e3) {
                th = e3.getCause();
            }
        }
        if (th != null) {
            this.f4630a.d.c(th);
        }
    }
}
