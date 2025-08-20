package c1;

import W0.RunnableC0140m;
import Y1.AbstractC0200e;
import Y1.C0198c;
import Y1.C0199d;
import Y1.C0204i;
import Y1.Q;
import Y1.S;
import Y1.T;
import Y1.V;
import android.content.Context;
import d1.C0514f;
import d1.ExecutorC0512d;
import e0.C0542f;
import e0.C0543g;
import g2.AbstractC0571b;
import g2.EnumC0570a;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import x0.AbstractC0832d;
import z0.AbstractC0899a;
/* renamed from: c1.o  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC0397o implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3752a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3753b;

    public /* synthetic */ CallableC0397o(Object obj, int i3) {
        this.f3752a = i3;
        this.f3753b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        V v3;
        switch (this.f3752a) {
            case 0:
                D1.d dVar = (D1.d) this.f3753b;
                Context context = (Context) dVar.f374e;
                E0.f fVar = (E0.f) dVar.f375f;
                try {
                    AbstractC0899a.a(context);
                } catch (C0542f | C0543g | IllegalStateException e3) {
                    AbstractC0832d.s(2, "GrpcCallProvider", "Failed to update ssl context: %s", e3);
                }
                String str = (String) fVar.f493e;
                Logger logger = V.f2432c;
                synchronized (V.class) {
                    try {
                        if (V.d == null) {
                            List<T> k3 = AbstractC0200e.k(T.class, V.b(), T.class.getClassLoader(), new C0204i(7));
                            V.d = new V();
                            for (T t2 : k3) {
                                Logger logger2 = V.f2432c;
                                logger2.fine("Service loader found " + t2);
                                V.d.a(t2);
                            }
                            V.d.d();
                        }
                        v3 = V.d;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                T c3 = v3.c();
                if (c3 != null) {
                    S a3 = c3.a(str);
                    if (!fVar.f492c) {
                        a3.c();
                    }
                    a3.b(TimeUnit.SECONDS);
                    Z1.d dVar2 = new Z1.d(a3);
                    dVar2.f2688b = context;
                    Q a4 = dVar2.a();
                    ((C0514f) dVar.f372b).a(new RunnableC0398p(dVar, (Z1.c) a4, 0));
                    C0198c b3 = C0199d.b(C0199d.f2457i.c(AbstractC0571b.f4806a, EnumC0570a.f4804a));
                    b3.f2449c = (C0392j) dVar.f376g;
                    C0199d c0199d = new C0199d(b3);
                    ExecutorC0512d executorC0512d = ((C0514f) dVar.f372b).f4647a;
                    C0198c b4 = C0199d.b(c0199d);
                    b4.f2448b = executorC0512d;
                    dVar.f373c = new C0199d(b4);
                    AbstractC0832d.s(1, "GrpcCallProvider", "Channel successfully reset.", new Object[0]);
                    return a4;
                }
                throw new RuntimeException("No functional channel service provider found. Try adding a dependency on the grpc-okhttp, grpc-netty, or grpc-netty-shaded artifact");
            case 1:
                ((Runnable) this.f3753b).run();
                return null;
            default:
                ((RunnableC0140m) this.f3753b).run();
                return null;
        }
    }
}
