package d1;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.Thread;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import x0.AbstractC0832d;
/* renamed from: d1.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC0512d implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final C0510b f4634a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4635b;

    /* renamed from: c  reason: collision with root package name */
    public final Thread f4636c;
    public final /* synthetic */ C0514f d;

    public ExecutorC0512d(C0514f c0514f) {
        this.d = c0514f;
        RunnableC0511c runnableC0511c = new RunnableC0511c(this);
        Thread newThread = Executors.defaultThreadFactory().newThread(runnableC0511c);
        this.f4636c = newThread;
        newThread.setName("FirestoreWorker");
        newThread.setDaemon(true);
        newThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: d1.a
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                ExecutorC0512d.this.d.c(th);
            }
        });
        C0510b c0510b = new C0510b(this, runnableC0511c);
        this.f4634a = c0510b;
        c0510b.setKeepAliveTime(3L, TimeUnit.SECONDS);
        this.f4635b = false;
    }

    public final Task a(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        try {
            execute(new E.g(29, taskCompletionSource, callable));
        } catch (RejectedExecutionException unused) {
            AbstractC0832d.s(2, C0514f.class.getSimpleName(), "Refused to enqueue task after panic", new Object[0]);
        }
        return taskCompletionSource.getTask();
    }

    public final synchronized boolean b() {
        return this.f4635b;
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        if (!this.f4635b) {
            this.f4634a.execute(runnable);
        }
    }
}
