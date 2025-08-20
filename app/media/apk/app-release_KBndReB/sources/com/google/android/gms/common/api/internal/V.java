package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zau;
/* loaded from: classes.dex */
public final class V extends zau {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ W f3991a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(W w3, Looper looper) {
        super(looper);
        this.f3991a = w3;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i3 = message.what;
        if (i3 != 0) {
            if (i3 != 1) {
                Log.e("TransformedResultImpl", "TransformationResultHandler received unknown message type: " + i3);
                return;
            }
            RuntimeException runtimeException = (RuntimeException) message.obj;
            Log.e("TransformedResultImpl", "Runtime exception on the transformation worker thread: ".concat(String.valueOf(runtimeException.getMessage())));
            throw runtimeException;
        }
        com.google.android.gms.common.api.q qVar = (com.google.android.gms.common.api.q) message.obj;
        synchronized (this.f3991a.f3993b) {
            try {
                W w3 = this.f3991a.f3992a;
                com.google.android.gms.common.internal.F.h(w3);
                if (qVar == null) {
                    w3.c(new Status(13, "Transform returned null", null, null));
                } else {
                    w3.b(qVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
