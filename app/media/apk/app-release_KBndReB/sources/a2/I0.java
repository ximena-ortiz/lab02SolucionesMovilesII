package a2;

import Y1.EnumC0207l;
import java.lang.Thread;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class I0 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ U0 f2767a;

    public I0(U0 u02) {
        this.f2767a = u02;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Logger logger = U0.f2911g0;
        Level level = Level.SEVERE;
        StringBuilder sb = new StringBuilder("[");
        U0 u02 = this.f2767a;
        sb.append(u02.d);
        sb.append("] Uncaught exception in the SynchronizationContext. Panic!");
        logger.log(level, sb.toString(), th);
        if (!u02.f2920C) {
            u02.f2920C = true;
            u02.B(true);
            u02.G(false);
            H0 h02 = new H0(th);
            u02.f2919B = h02;
            u02.f2925H.i(h02);
            u02.f2935T.t(null);
            u02.f2934R.l(4, "PANIC! Entering TRANSIENT_FAILURE");
            u02.u.b(EnumC0207l.f2500c);
        }
    }
}
