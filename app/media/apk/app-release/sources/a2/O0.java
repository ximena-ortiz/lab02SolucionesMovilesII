package a2;

import Y1.AbstractC0200e;
import Y1.AbstractC0201f;
import Y1.C0199d;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class O0 extends AbstractC0200e {
    public final /* synthetic */ R0 d;

    public O0(R0 r02) {
        this.d = r02;
    }

    @Override // Y1.AbstractC0200e
    public final AbstractC0201f n(Y1.d0 d0Var, C0199d c0199d) {
        Executor executor;
        ScheduledExecutorService scheduledExecutorService;
        U0 u02 = this.d.f2880g;
        Logger logger = U0.f2911g0;
        u02.getClass();
        Executor executor2 = c0199d.f2459b;
        if (executor2 == null) {
            executor = u02.f2954k;
        } else {
            executor = executor2;
        }
        U0 u03 = this.d.f2880g;
        C0243E c0243e = u03.f2945d0;
        if (u03.M) {
            scheduledExecutorService = null;
        } else {
            scheduledExecutorService = this.d.f2880g.f2952i.f3216a.d;
        }
        C0307u c0307u = new C0307u(d0Var, executor, c0199d, c0243e, scheduledExecutorService, this.d.f2880g.f2932P);
        this.d.f2880g.getClass();
        c0307u.f3295p = this.d.f2880g.f2960q;
        return c0307u;
    }
}
