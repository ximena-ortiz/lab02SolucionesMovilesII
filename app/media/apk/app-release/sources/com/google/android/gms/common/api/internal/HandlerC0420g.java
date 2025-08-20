package com.google.android.gms.common.api.internal;

import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zau;
/* renamed from: com.google.android.gms.common.api.internal.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class HandlerC0420g extends zau {
    public final void a(com.google.android.gms.common.api.t tVar, com.google.android.gms.common.api.s sVar) {
        int i3 = BasePendingResult.zad;
        com.google.android.gms.common.internal.F.h(tVar);
        sendMessage(obtainMessage(1, new Pair(tVar, sVar)));
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i3 = message.what;
        if (i3 != 1) {
            if (i3 != 2) {
                Log.wtf("BasePendingResult", "Don't know how to handle message: " + i3, new Exception());
                return;
            }
            ((BasePendingResult) message.obj).forceFailureUnlessReady(Status.f3930j);
            return;
        }
        Pair pair = (Pair) message.obj;
        com.google.android.gms.common.api.t tVar = (com.google.android.gms.common.api.t) pair.first;
        com.google.android.gms.common.api.s sVar = (com.google.android.gms.common.api.s) pair.second;
        try {
            W w3 = (W) tVar;
            synchronized (w3.f3993b) {
                if (sVar.getStatus().h()) {
                    com.google.android.gms.common.api.o oVar = (com.google.android.gms.common.api.o) w3.f3994c.get();
                } else {
                    w3.c(sVar.getStatus());
                }
            }
        } catch (RuntimeException e3) {
            BasePendingResult.zal(sVar);
            throw e3;
        }
    }
}
