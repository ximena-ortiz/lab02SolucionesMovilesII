package T1;

import A1.g;
import C1.B;
import M1.h;
import P0.f;
import T0.E;
import T0.h0;
import W0.J;
import W0.s;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.FirebaseFirestore;
import d1.ExecutorC0512d;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
/* loaded from: classes.dex */
public final class e implements h {

    /* renamed from: a  reason: collision with root package name */
    public final g f1702a;

    /* renamed from: b  reason: collision with root package name */
    public final FirebaseFirestore f1703b;

    /* renamed from: c  reason: collision with root package name */
    public final Long f1704c;
    public final Long d;

    /* renamed from: f  reason: collision with root package name */
    public int f1706f;

    /* renamed from: g  reason: collision with root package name */
    public List f1707g;

    /* renamed from: e  reason: collision with root package name */
    public final Semaphore f1705e = new Semaphore(0);

    /* renamed from: h  reason: collision with root package name */
    public final Handler f1708h = new Handler(Looper.getMainLooper());

    public e(g gVar, FirebaseFirestore firebaseFirestore, Long l3, Long l4) {
        this.f1702a = gVar;
        this.f1703b = firebaseFirestore;
        this.f1704c = l3;
        this.d = l4;
    }

    @Override // M1.h
    public final void a(M1.g gVar) {
        Task task;
        FirebaseFirestore firebaseFirestore = this.f1703b;
        int intValue = this.d.intValue();
        if (intValue >= 1) {
            h0 h0Var = new h0(intValue);
            c cVar = new c(this, gVar);
            firebaseFirestore.getClass();
            ThreadPoolExecutor threadPoolExecutor = J.f1811g;
            firebaseFirestore.f4395k.M();
            E e3 = new E(firebaseFirestore, threadPoolExecutor, cVar, 0);
            A1.b bVar = firebaseFirestore.f4395k;
            synchronized (bVar) {
                bVar.M();
                s sVar = (s) bVar.f6b;
                sVar.e();
                ExecutorC0512d executorC0512d = sVar.d.f4647a;
                f fVar = new f(sVar, h0Var, e3, 2);
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                executorC0512d.execute(new B(fVar, executorC0512d, taskCompletionSource, 14));
                task = taskCompletionSource.getTask();
            }
            task.addOnCompleteListener(new c(this, gVar));
            return;
        }
        throw new IllegalArgumentException("Max attempts must be at least 1");
    }

    @Override // M1.h
    public final void b() {
        this.f1705e.release();
    }
}
