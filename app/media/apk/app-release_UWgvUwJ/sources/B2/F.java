package B2;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public final class F extends W implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: k  reason: collision with root package name */
    public static final F f91k;

    /* renamed from: l  reason: collision with root package name */
    public static final long f92l;

    /* JADX WARN: Type inference failed for: r0v0, types: [B2.X, B2.F, B2.W] */
    static {
        Long l3;
        ?? w3 = new W();
        f91k = w3;
        w3.i(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l3 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l3 = 1000L;
        }
        f92l = timeUnit.toNanos(l3.longValue());
    }

    @Override // B2.W, B2.J
    public final O d(long j3, D0 d02, InterfaceC0630i interfaceC0630i) {
        long j4 = 0;
        if (j3 > 0) {
            if (j3 >= 9223372036854L) {
                j4 = Long.MAX_VALUE;
            } else {
                j4 = 1000000 * j3;
            }
        }
        if (j4 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            T t2 = new T(j4 + nanoTime, d02);
            p(nanoTime, t2);
            return t2;
        }
        return u0.f173a;
    }

    @Override // B2.X
    public final Thread h() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // B2.X
    public final void k(long j3, U u) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // B2.W
    public final void l(Runnable runnable) {
        if (debugStatus != 4) {
            super.l(runnable);
            return;
        }
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void q() {
        boolean z3;
        int i3 = debugStatus;
        if (i3 != 2 && i3 != 3) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            return;
        }
        debugStatus = 3;
        W.f109f.set(this, null);
        W.f110i.set(this, null);
        notifyAll();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        boolean z4;
        boolean n3;
        B0.f78a.set(this);
        try {
            synchronized (this) {
                int i3 = debugStatus;
                if (i3 != 2 && i3 != 3) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    if (!n3) {
                        return;
                    }
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j3 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long o3 = o();
                    if (o3 == Long.MAX_VALUE) {
                        long nanoTime = System.nanoTime();
                        if (j3 == Long.MAX_VALUE) {
                            j3 = f92l + nanoTime;
                        }
                        long j4 = j3 - nanoTime;
                        if (j4 <= 0) {
                            _thread = null;
                            q();
                            if (!n()) {
                                h();
                                return;
                            }
                            return;
                        } else if (o3 > j4) {
                            o3 = j4;
                        }
                    } else {
                        j3 = Long.MAX_VALUE;
                    }
                    if (o3 > 0) {
                        int i4 = debugStatus;
                        if (i4 != 2 && i4 != 3) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            _thread = null;
                            q();
                            if (!n()) {
                                h();
                                return;
                            }
                            return;
                        }
                        LockSupport.parkNanos(this, o3);
                    }
                }
            }
        } finally {
            _thread = null;
            q();
            if (!n()) {
                h();
            }
        }
    }

    @Override // B2.W, B2.X
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
