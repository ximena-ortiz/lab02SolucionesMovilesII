package C0;

import com.google.android.gms.tasks.TaskCompletionSource;
/* loaded from: classes.dex */
public final class B extends z {

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f201i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ z f202j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ d f203k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(d dVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, z zVar) {
        super(taskCompletionSource);
        this.f203k = dVar;
        this.f201i = taskCompletionSource2;
        this.f202j = zVar;
    }

    @Override // C0.z
    public final void b() {
        synchronized (this.f203k.f215f) {
            try {
                d dVar = this.f203k;
                TaskCompletionSource taskCompletionSource = this.f201i;
                dVar.f214e.add(taskCompletionSource);
                taskCompletionSource.getTask().addOnCompleteListener(new B.d(1, dVar, taskCompletionSource));
                if (this.f203k.f221l.getAndIncrement() > 0) {
                    this.f203k.f212b.b("Already connected to the service.", new Object[0]);
                }
                d.b(this.f203k, this.f202j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
