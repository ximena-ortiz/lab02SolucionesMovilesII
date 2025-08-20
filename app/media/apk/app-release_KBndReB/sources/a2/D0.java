package a2;

import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class D0 implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public static final Logger f2740b = Logger.getLogger(D0.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final Runnable f2741a;

    public D0(Runnable runnable) {
        this.f2741a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f2741a;
        try {
            runnable.run();
        } catch (Throwable th) {
            Level level = Level.SEVERE;
            f2740b.log(level, "Exception while executing runnable " + runnable, (Throwable) th);
            Object obj = E0.j.f499a;
            if (!(th instanceof RuntimeException)) {
                if (!(th instanceof Error)) {
                    throw new AssertionError(th);
                }
                throw th;
            }
            throw ((RuntimeException) th);
        }
    }

    public final String toString() {
        return "LogExceptionRunnable(" + this.f2741a + ")";
    }
}
