package a2;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class W0 extends WeakReference {

    /* renamed from: f  reason: collision with root package name */
    public static final boolean f3006f = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));

    /* renamed from: g  reason: collision with root package name */
    public static final RuntimeException f3007g;

    /* renamed from: a  reason: collision with root package name */
    public final ReferenceQueue f3008a;

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f3009b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3010c;
    public final SoftReference d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f3011e;

    static {
        RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
        runtimeException.setStackTrace(new StackTraceElement[0]);
        f3007g = runtimeException;
    }

    public W0(X0 x02, U0 u02, ReferenceQueue referenceQueue, ConcurrentHashMap concurrentHashMap) {
        super(x02, referenceQueue);
        RuntimeException runtimeException;
        this.f3011e = new AtomicBoolean();
        if (f3006f) {
            runtimeException = new RuntimeException("ManagedChannel allocation site");
        } else {
            runtimeException = f3007g;
        }
        this.d = new SoftReference(runtimeException);
        this.f3010c = u02.toString();
        this.f3008a = referenceQueue;
        this.f3009b = concurrentHashMap;
        concurrentHashMap.put(this, this);
        a(referenceQueue);
    }

    public static void a(ReferenceQueue referenceQueue) {
        while (true) {
            W0 w02 = (W0) referenceQueue.poll();
            if (w02 != null) {
                SoftReference softReference = w02.d;
                RuntimeException runtimeException = (RuntimeException) softReference.get();
                super.clear();
                w02.f3009b.remove(w02);
                softReference.clear();
                if (!w02.f3011e.get()) {
                    Level level = Level.SEVERE;
                    Logger logger = X0.f3037h;
                    if (logger.isLoggable(level)) {
                        LogRecord logRecord = new LogRecord(level, "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*" + System.getProperty("line.separator") + "    Make sure to call shutdown()/shutdownNow()");
                        logRecord.setLoggerName(logger.getName());
                        logRecord.setParameters(new Object[]{w02.f3010c});
                        logRecord.setThrown(runtimeException);
                        logger.log(logRecord);
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // java.lang.ref.Reference
    public final void clear() {
        super.clear();
        this.f3009b.remove(this);
        this.d.clear();
        a(this.f3008a);
    }
}
