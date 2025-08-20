package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
/* loaded from: classes.dex */
public final class O implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ P f4097a;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i3 = message.what;
        if (i3 != 0) {
            if (i3 != 1) {
                return false;
            }
            synchronized (this.f4097a.d) {
                try {
                    M m3 = (M) message.obj;
                    N n3 = (N) this.f4097a.d.get(m3);
                    if (n3 != null && n3.f4092b == 3) {
                        Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(String.valueOf(m3)), new Exception());
                        ComponentName componentName = n3.f4095f;
                        if (componentName == null) {
                            m3.getClass();
                            componentName = null;
                        }
                        if (componentName == null) {
                            String str = m3.f4089b;
                            F.h(str);
                            componentName = new ComponentName(str, "unknown");
                        }
                        n3.onServiceDisconnected(componentName);
                    }
                } finally {
                }
            }
            return true;
        }
        synchronized (this.f4097a.d) {
            try {
                M m4 = (M) message.obj;
                N n4 = (N) this.f4097a.d.get(m4);
                if (n4 != null && n4.f4091a.isEmpty()) {
                    if (n4.f4093c) {
                        n4.f4096g.f4099f.removeMessages(1, n4.f4094e);
                        P p3 = n4.f4096g;
                        p3.f4100g.a(p3.f4098e, n4);
                        n4.f4093c = false;
                        n4.f4092b = 2;
                    }
                    this.f4097a.d.remove(m4);
                }
            } finally {
            }
        }
        return true;
    }
}
