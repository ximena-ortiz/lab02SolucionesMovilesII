package a2;

import java.util.IdentityHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class e2 {
    public static final e2 d = new e2(new h2(17));

    /* renamed from: a  reason: collision with root package name */
    public final IdentityHashMap f3124a = new IdentityHashMap();

    /* renamed from: b  reason: collision with root package name */
    public final h2 f3125b;

    /* renamed from: c  reason: collision with root package name */
    public ScheduledExecutorService f3126c;

    public e2(h2 h2Var) {
        this.f3125b = h2Var;
    }

    public static Object a(d2 d2Var) {
        Object obj;
        e2 e2Var = d;
        synchronized (e2Var) {
            try {
                c2 c2Var = (c2) e2Var.f3124a.get(d2Var);
                if (c2Var == null) {
                    c2Var = new c2(d2Var.e());
                    e2Var.f3124a.put(d2Var, c2Var);
                }
                ScheduledFuture scheduledFuture = c2Var.f3099c;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    c2Var.f3099c = null;
                }
                c2Var.f3098b++;
                obj = c2Var.f3097a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public static void b(d2 d2Var, Object obj) {
        boolean z3;
        boolean z4;
        e2 e2Var = d;
        synchronized (e2Var) {
            try {
                c2 c2Var = (c2) e2Var.f3124a.get(d2Var);
                if (c2Var != null) {
                    boolean z5 = false;
                    if (obj == c2Var.f3097a) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    AbstractC0832d.d("Releasing the wrong instance", z3);
                    if (c2Var.f3098b > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    AbstractC0832d.l("Refcount has already reached zero", z4);
                    int i3 = c2Var.f3098b - 1;
                    c2Var.f3098b = i3;
                    if (i3 == 0) {
                        if (c2Var.f3099c == null) {
                            z5 = true;
                        }
                        AbstractC0832d.l("Destroy task already scheduled", z5);
                        if (e2Var.f3126c == null) {
                            e2Var.f3125b.getClass();
                            e2Var.f3126c = Executors.newSingleThreadScheduledExecutor(AbstractC0270h0.e("grpc-shared-destroyer-%d"));
                        }
                        c2Var.f3099c = e2Var.f3126c.schedule(new D0(new RunnableC0248a(e2Var, c2Var, d2Var, obj, 3)), 1L, TimeUnit.SECONDS);
                    }
                } else {
                    throw new IllegalArgumentException("No cached instance found for " + d2Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
