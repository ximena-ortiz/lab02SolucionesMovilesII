package W0;

import W1.C0173z;
import Y0.C0178e;
import Y0.C0186m;
import Y0.RunnableC0181h;
import Y0.U;
import android.content.Context;
import c1.C0390h;
import c1.C0391i;
import c1.C0392j;
import c1.C0396n;
import c1.C0402t;
import c1.CallableC0397o;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import d1.C0514f;
import d1.ExecutorC0512d;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final E0.f f1889a;

    /* renamed from: b  reason: collision with root package name */
    public final U0.d f1890b;

    /* renamed from: c  reason: collision with root package name */
    public final U0.a f1891c;
    public final C0514f d;

    /* renamed from: e  reason: collision with root package name */
    public final B.d f1892e;

    /* renamed from: f  reason: collision with root package name */
    public AbstractC0708h f1893f;

    /* renamed from: g  reason: collision with root package name */
    public C0186m f1894g;

    /* renamed from: h  reason: collision with root package name */
    public C0402t f1895h;

    /* renamed from: i  reason: collision with root package name */
    public H f1896i;

    /* renamed from: j  reason: collision with root package name */
    public C0136i f1897j;

    /* renamed from: k  reason: collision with root package name */
    public A1.b f1898k;

    /* renamed from: l  reason: collision with root package name */
    public U f1899l;

    public s(Context context, E0.f fVar, U0.d dVar, U0.a aVar, C0514f c0514f, C0391i c0391i, y yVar) {
        this.f1889a = fVar;
        this.f1890b = dVar;
        this.f1891c = aVar;
        this.d = c0514f;
        this.f1892e = new B.d(new C0173z((Z0.f) fVar.d));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        c0514f.a(new S1.d(this, taskCompletionSource, context, yVar, c0391i, 1));
        dVar.U(new q(this, atomicBoolean, taskCompletionSource, c0514f));
        synchronized (aVar) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, W0.i] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, A1.b] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.Object, F.e] */
    public final void a(Context context, U0.e eVar, y yVar, C0391i c0391i) {
        AbstractC0832d.s(1, "FirestoreClient", "Initializing. user=%s", eVar.f1731a);
        E0.f fVar = this.f1889a;
        U0.d dVar = this.f1890b;
        U0.a aVar = this.f1891c;
        C0514f c0514f = this.d;
        ?? obj = new Object();
        obj.f5a = context;
        obj.f6b = c0514f;
        obj.f7c = fVar;
        M0.I i3 = yVar.f1908b;
        Z0.f fVar2 = (Z0.f) fVar.d;
        i3.f958c = new C0173z(fVar2);
        i3.f957b = new D1.d(c0514f, context, fVar, new C0392j(dVar, aVar));
        D1.d dVar2 = (D1.d) i3.f957b;
        AbstractC0708h.C(dVar2, "grpcCallProvider not initialized yet", new Object[0]);
        i3.d = new C0396n(c0514f, dVar, aVar, fVar2, c0391i, dVar2);
        C0173z c0173z = (C0173z) i3.f958c;
        AbstractC0708h.C(c0173z, "remoteSerializer not initialized yet", new Object[0]);
        C0396n c0396n = (C0396n) i3.d;
        AbstractC0708h.C(c0396n, "firestoreChannel not initialized yet", new Object[0]);
        i3.f959g = new C0390h(c0514f, c0173z, c0396n);
        i3.f960h = new L1.m(context, 9);
        AbstractC0708h c3 = yVar.c(obj);
        yVar.f1909c = c3;
        c3.W();
        AbstractC0708h abstractC0708h = yVar.f1909c;
        AbstractC0708h.C(abstractC0708h, "persistence not initialized yet", new Object[0]);
        ?? obj2 = new Object();
        obj2.f554b = false;
        yVar.d = new C0186m(abstractC0708h, obj2, eVar);
        j1.c cVar = new j1.c(yVar, 11);
        C0186m d = yVar.d();
        C0390h c0390h = (C0390h) i3.f959g;
        AbstractC0708h.C(c0390h, "datastore not initialized yet", new Object[0]);
        L1.m mVar = (L1.m) i3.f960h;
        AbstractC0708h.C(mVar, "connectivityMonitor not initialized yet", new Object[0]);
        yVar.f1911f = new C0402t(fVar2, cVar, d, c0390h, c0514f, mVar);
        C0186m d3 = yVar.d();
        C0402t c0402t = yVar.f1911f;
        AbstractC0708h.C(c0402t, "remoteStore not initialized yet", new Object[0]);
        yVar.f1910e = new H(d3, c0402t, eVar);
        H e3 = yVar.e();
        ?? obj3 = new Object();
        obj3.d = new HashSet();
        obj3.f1858a = 1;
        obj3.f1859b = e3;
        obj3.f1860c = new HashMap();
        e3.f1803m = obj3;
        yVar.f1912g = obj3;
        C0186m c0186m = yVar.d;
        c0186m.f2353a.x().run();
        RunnableC0181h runnableC0181h = new RunnableC0181h(c0186m, 0);
        AbstractC0708h abstractC0708h2 = c0186m.f2353a;
        abstractC0708h2.S("Start IndexManager", runnableC0181h);
        abstractC0708h2.S("Start MutationQueue", new RunnableC0181h(c0186m, 1));
        yVar.f1911f.b();
        yVar.f1914i = yVar.a(obj);
        yVar.f1913h = yVar.b(obj);
        AbstractC0708h abstractC0708h3 = yVar.f1909c;
        AbstractC0708h.C(abstractC0708h3, "persistence not initialized yet", new Object[0]);
        this.f1893f = abstractC0708h3;
        this.f1899l = yVar.f1914i;
        this.f1894g = yVar.d();
        C0402t c0402t2 = yVar.f1911f;
        AbstractC0708h.C(c0402t2, "remoteStore not initialized yet", new Object[0]);
        this.f1895h = c0402t2;
        this.f1896i = yVar.e();
        C0136i c0136i = yVar.f1912g;
        AbstractC0708h.C(c0136i, "eventManager not initialized yet", new Object[0]);
        this.f1897j = c0136i;
        C0178e c0178e = yVar.f1913h;
        U u = this.f1899l;
        if (u != null) {
            u.start();
        }
        if (c0178e != null) {
            A1.b bVar = c0178e.f2332a;
            this.f1898k = bVar;
            bVar.start();
        }
    }

    public final D b(C c3, C0134g c0134g, C0129b c0129b) {
        e();
        D d = new D(c3, c0134g, c0129b);
        this.d.a(new RunnableC0142o(this, d, 1));
        return d;
    }

    public final void c(final boolean z3) {
        e();
        this.d.a(new Runnable() { // from class: W0.r
            @Override // java.lang.Runnable
            public final void run() {
                s.this.f1894g.f2358g.f554b = z3;
            }
        });
    }

    public final Task d() {
        Task a3;
        this.f1890b.T();
        this.f1891c.Q();
        C0514f c0514f = this.d;
        RunnableC0140m runnableC0140m = new RunnableC0140m(this, 0);
        ExecutorC0512d executorC0512d = c0514f.f4647a;
        synchronized (executorC0512d) {
            if (executorC0512d.b()) {
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                taskCompletionSource.setResult(null);
                a3 = taskCompletionSource.getTask();
            } else {
                a3 = executorC0512d.a(new CallableC0397o(runnableC0140m, 2));
                executorC0512d.f4635b = true;
            }
        }
        return a3;
    }

    public final void e() {
        if (!this.d.f4647a.b()) {
            return;
        }
        throw new IllegalStateException("The client has already been terminated");
    }

    public final Task f(List list) {
        e();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d.a(new C1.B(this, list, taskCompletionSource, 10));
        return taskCompletionSource.getTask();
    }
}
