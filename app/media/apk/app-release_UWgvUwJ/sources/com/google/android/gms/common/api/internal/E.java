package com.google.android.gms.common.api.internal;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.internal.common.zzi;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
/* loaded from: classes.dex */
public final /* synthetic */ class E implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3950a;

    /* renamed from: b  reason: collision with root package name */
    public final Handler f3951b;

    public /* synthetic */ E(Handler handler, int i3) {
        this.f3950a = i3;
        this.f3951b = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f3950a) {
            case 0:
                ((zau) this.f3951b).post(runnable);
                return;
            case 1:
                ((zzi) this.f3951b).post(runnable);
                return;
            default:
                runnable.getClass();
                Handler handler = this.f3951b;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
        }
    }

    public E(Looper looper) {
        this.f3950a = 1;
        this.f3951b = new zzi(looper);
    }
}
