package W0;

import Y0.C0186m;
import Y0.RunnableC0181h;
import Y0.U;
import Y1.Q;
import c1.C0396n;
import c1.C0402t;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import x0.AbstractC0832d;
/* renamed from: W0.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0140m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1875a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f1876b;

    public /* synthetic */ RunnableC0140m(s sVar, int i3) {
        this.f1875a = i3;
        this.f1876b = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f1876b;
        switch (this.f1875a) {
            case 0:
                C0402t c0402t = sVar.f1895h;
                c0402t.getClass();
                AbstractC0832d.s(1, "RemoteStore", "Shutting down", new Object[0]);
                L1.m mVar = c0402t.f3767e;
                Runnable runnable = (Runnable) mVar.d;
                if (runnable != null) {
                    runnable.run();
                    mVar.d = null;
                }
                c0402t.f3770h = false;
                c0402t.a();
                D1.d dVar = c0402t.d.f3725c.d;
                dVar.getClass();
                try {
                    Q q3 = (Q) Tasks.await((Task) dVar.f371a);
                    q3.w();
                    try {
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        if (!q3.s(1L, timeUnit)) {
                            AbstractC0832d.s(1, C0396n.class.getSimpleName(), "Unable to gracefully shutdown the gRPC ManagedChannel. Will attempt an immediate shutdown.", new Object[0]);
                            q3.x();
                            if (!q3.s(60L, timeUnit)) {
                                AbstractC0832d.s(2, C0396n.class.getSimpleName(), "Unable to forcefully shutdown the gRPC ManagedChannel.", new Object[0]);
                            }
                        }
                    } catch (InterruptedException unused) {
                        q3.x();
                        AbstractC0832d.s(2, C0396n.class.getSimpleName(), "Interrupted while shutting down the gRPC Managed Channel", new Object[0]);
                        Thread.currentThread().interrupt();
                    }
                } catch (InterruptedException unused2) {
                    AbstractC0832d.s(2, C0396n.class.getSimpleName(), "Interrupted while retrieving the gRPC Managed Channel", new Object[0]);
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e3) {
                    AbstractC0832d.s(2, C0396n.class.getSimpleName(), "Channel is not initialized, shutdown will just do nothing. Channel initializing run into exception: %s", e3);
                }
                c0402t.f3769g.e(1);
                sVar.f1893f.T();
                U u = sVar.f1899l;
                if (u != null) {
                    u.g();
                }
                A1.b bVar = sVar.f1898k;
                if (bVar != null) {
                    bVar.g();
                    return;
                }
                return;
            case 1:
                sVar.f1895h.b();
                return;
            case 2:
                C0402t c0402t2 = sVar.f1895h;
                c0402t2.f3770h = false;
                c0402t2.a();
                c0402t2.f3769g.e(3);
                return;
            default:
                C0186m c0186m = sVar.f1894g;
                c0186m.getClass();
                c0186m.f2353a.S("Delete All Indexes", new RunnableC0181h(c0186m, 2));
                return;
        }
    }
}
