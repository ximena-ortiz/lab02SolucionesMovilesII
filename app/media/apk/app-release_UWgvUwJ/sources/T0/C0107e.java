package T0;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
/* renamed from: T0.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0107e {

    /* renamed from: a  reason: collision with root package name */
    public final Y f1647a;

    /* renamed from: b  reason: collision with root package name */
    public final X f1648b;

    public C0107e(Y y3, X x3) {
        this.f1647a = y3;
        this.f1648b = x3;
    }

    public final Task a() {
        Task task;
        W0.z.j(1, "AggregateSource must not be null");
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        A1.b bVar = this.f1647a.f1632b.f4395k;
        synchronized (bVar) {
            bVar.M();
            W0.s sVar = (W0.s) bVar.f6b;
            W0.C c3 = this.f1647a.f1631a;
            sVar.e();
            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
            sVar.d.a(new R1.c(sVar, c3, this.f1648b, taskCompletionSource2, 2));
            task = taskCompletionSource2.getTask();
        }
        task.continueWith(d1.m.f4666b, new A1.g(4, this, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0107e)) {
            return false;
        }
        C0107e c0107e = (C0107e) obj;
        if (this.f1647a.equals(c0107e.f1647a) && this.f1648b.equals(c0107e.f1648b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1647a, this.f1648b);
    }
}
