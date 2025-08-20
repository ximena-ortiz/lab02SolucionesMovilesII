package com.google.android.gms.common.internal;

import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;
/* renamed from: com.google.android.gms.common.internal.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0451m {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f4138a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static P f4139b;

    /* renamed from: c  reason: collision with root package name */
    public static HandlerThread f4140c;

    public static HandlerThread a() {
        synchronized (f4138a) {
            try {
                HandlerThread handlerThread = f4140c;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                f4140c = handlerThread2;
                handlerThread2.start();
                return f4140c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(String str, String str2, ServiceConnection serviceConnection, boolean z3) {
        M m3 = new M(str, str2, z3);
        P p3 = (P) this;
        F.i(serviceConnection, "ServiceConnection must not be null");
        synchronized (p3.d) {
            try {
                N n3 = (N) p3.d.get(m3);
                if (n3 != null) {
                    if (n3.f4091a.containsKey(serviceConnection)) {
                        n3.f4091a.remove(serviceConnection);
                        if (n3.f4091a.isEmpty()) {
                            p3.f4099f.sendMessageDelayed(p3.f4099f.obtainMessage(0, m3), p3.f4101h);
                        }
                    } else {
                        throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(m3.toString()));
                    }
                } else {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(m3.toString()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract boolean c(M m3, I i3, String str, Executor executor);
}
