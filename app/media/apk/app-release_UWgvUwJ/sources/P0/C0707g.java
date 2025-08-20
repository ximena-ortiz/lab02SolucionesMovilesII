package p0;

import android.os.Process;
/* renamed from: p0.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0707g extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(19);
        synchronized (this) {
            while (true) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
    }
}
