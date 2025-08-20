package C0;

import com.google.android.gms.tasks.TaskCompletionSource;
/* loaded from: classes.dex */
public abstract class z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final TaskCompletionSource f234a;

    public z() {
        this.f234a = null;
    }

    public void a(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f234a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    public abstract void b();

    public final TaskCompletionSource c() {
        return this.f234a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e3) {
            a(e3);
        }
    }

    public z(TaskCompletionSource taskCompletionSource) {
        this.f234a = taskCompletionSource;
    }
}
