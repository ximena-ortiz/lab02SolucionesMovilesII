package d1;

import android.os.Handler;
import android.os.Looper;
import c1.CallableC0397o;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p0.AbstractC0708h;
/* renamed from: d1.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0514f {

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f4649c = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f4648b = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public final ExecutorC0512d f4647a = new ExecutorC0512d(this);

    public final Task a(Runnable runnable) {
        return this.f4647a.a(new CallableC0397o(runnable, 1));
    }

    public final A1.b b(EnumC0513e enumC0513e, long j3, Runnable runnable) {
        ScheduledFuture<?> scheduledFuture;
        if (this.f4649c.contains(enumC0513e)) {
            j3 = 0;
        }
        System.currentTimeMillis();
        A1.b bVar = new A1.b((Object) this, (Object) runnable, false);
        ExecutorC0512d executorC0512d = this.f4647a;
        G1.b bVar2 = new G1.b(bVar, 17);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (executorC0512d) {
            if (!executorC0512d.f4635b) {
                scheduledFuture = executorC0512d.f4634a.schedule(bVar2, j3, timeUnit);
            } else {
                scheduledFuture = null;
            }
        }
        bVar.f6b = scheduledFuture;
        this.f4648b.add(bVar);
        return bVar;
    }

    public final void c(Throwable th) {
        this.f4647a.f4634a.shutdownNow();
        new Handler(Looper.getMainLooper()).post(new G1.b(th, 16));
    }

    public final void d() {
        Thread currentThread = Thread.currentThread();
        ExecutorC0512d executorC0512d = this.f4647a;
        Thread thread = executorC0512d.f4636c;
        if (thread == currentThread) {
            return;
        }
        AbstractC0708h.r("We are running on the wrong thread. Expected to be on the AsyncQueue thread %s/%d but was %s/%d", thread.getName(), Long.valueOf(executorC0512d.f4636c.getId()), currentThread.getName(), Long.valueOf(currentThread.getId()));
        throw null;
    }
}
