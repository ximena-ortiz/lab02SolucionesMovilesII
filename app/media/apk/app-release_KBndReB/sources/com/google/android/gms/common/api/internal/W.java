package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public final class W extends com.google.android.gms.common.api.v implements com.google.android.gms.common.api.t {

    /* renamed from: a  reason: collision with root package name */
    public W f3992a = null;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3993b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final WeakReference f3994c;

    public W(WeakReference weakReference) {
        Looper mainLooper;
        com.google.android.gms.common.internal.F.i(weakReference, "GoogleApiClient reference must not be null");
        this.f3994c = weakReference;
        com.google.android.gms.common.api.o oVar = (com.google.android.gms.common.api.o) weakReference.get();
        if (oVar != null) {
            mainLooper = ((I) oVar).f3967b.getLooper();
        } else {
            mainLooper = Looper.getMainLooper();
        }
        new V(this, mainLooper);
    }

    public final W a() {
        W w3;
        synchronized (this.f3993b) {
            w3 = new W(this.f3994c);
            this.f3992a = w3;
        }
        return w3;
    }

    public final void b(com.google.android.gms.common.api.q qVar) {
        synchronized (this.f3993b) {
        }
    }

    public final void c(Status status) {
        synchronized (this.f3993b) {
            d();
        }
    }

    public final void d() {
        synchronized (this.f3993b) {
            com.google.android.gms.common.api.o oVar = (com.google.android.gms.common.api.o) this.f3994c.get();
        }
    }
}
