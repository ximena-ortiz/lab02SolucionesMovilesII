package L2;

import a.AbstractC0221a;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
/* loaded from: classes.dex */
public final class n extends AbstractC0221a {

    /* renamed from: c  reason: collision with root package name */
    public static final ReentrantLock f932c;

    /* renamed from: a  reason: collision with root package name */
    public boolean f933a;

    /* renamed from: b  reason: collision with root package name */
    public n f934b;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f932c = reentrantLock;
        kotlin.jvm.internal.i.d(reentrantLock.newCondition(), "lock.newCondition()");
        TimeUnit.MILLISECONDS.toNanos(TimeUnit.SECONDS.toMillis(60L));
    }

    public n(Socket socket) {
    }

    public final boolean M() {
        ReentrantLock reentrantLock = f932c;
        reentrantLock.lock();
        try {
            if (!this.f933a) {
                return false;
            }
            this.f933a = false;
            n nVar = null;
            while (nVar != null) {
                n nVar2 = nVar.f934b;
                if (nVar2 == this) {
                    nVar.f934b = this.f934b;
                    this.f934b = null;
                    return false;
                }
                nVar = nVar2;
            }
            reentrantLock.unlock();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final IOException N(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
