package a2;

import java.lang.Thread;
/* loaded from: classes.dex */
public final class C1 implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        throw new Y1.o0(Y1.m0.d(th).g("Uncaught exception in the SynchronizationContext. Re-thrown."));
    }
}
