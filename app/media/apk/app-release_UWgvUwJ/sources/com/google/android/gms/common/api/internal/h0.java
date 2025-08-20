package com.google.android.gms.common.api.internal;

import Y1.p0;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.internal.common.zzi;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import y.AbstractComponentCallbacksC0856t;
import y.C0858v;
/* loaded from: classes.dex */
public final class h0 extends AbstractComponentCallbacksC0856t implements InterfaceC0426m {

    /* renamed from: V  reason: collision with root package name */
    public static final WeakHashMap f4017V = new WeakHashMap();
    public final Map S = Collections.synchronizedMap(new i.k());

    /* renamed from: T  reason: collision with root package name */
    public int f4018T = 0;

    /* renamed from: U  reason: collision with root package name */
    public Bundle f4019U;

    @Override // y.AbstractComponentCallbacksC0856t
    public final void C() {
        this.f6138D = true;
        this.f4018T = 3;
        for (LifecycleCallback lifecycleCallback : this.S.values()) {
            lifecycleCallback.onResume();
        }
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void D(Bundle bundle) {
        for (Map.Entry entry : this.S.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) entry.getValue()).onSaveInstanceState(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void E() {
        this.f6138D = true;
        this.f4018T = 2;
        for (LifecycleCallback lifecycleCallback : this.S.values()) {
            lifecycleCallback.onStart();
        }
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void F() {
        this.f6138D = true;
        this.f4018T = 4;
        for (LifecycleCallback lifecycleCallback : this.S.values()) {
            lifecycleCallback.onStop();
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0426m
    public final void d(String str, LifecycleCallback lifecycleCallback) {
        Map map = this.S;
        if (!map.containsKey(str)) {
            map.put(str, lifecycleCallback);
            if (this.f4018T > 0) {
                new zzi(Looper.getMainLooper()).post(new p0(this, lifecycleCallback, str, 7));
                return;
            }
            return;
        }
        throw new IllegalArgumentException(W0.z.l("LifecycleCallback with tag ", str, " already added to this fragment."));
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0426m
    public final LifecycleCallback e(Class cls, String str) {
        return (LifecycleCallback) cls.cast(this.S.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0426m
    public final Activity h() {
        C0858v c0858v = this.f6169t;
        if (c0858v == null) {
            return null;
        }
        return c0858v.f6177g;
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void k(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.k(str, fileDescriptor, printWriter, strArr);
        for (LifecycleCallback lifecycleCallback : this.S.values()) {
            lifecycleCallback.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void v(int i3, int i4, Intent intent) {
        super.v(i3, i4, intent);
        for (LifecycleCallback lifecycleCallback : this.S.values()) {
            lifecycleCallback.onActivityResult(i3, i4, intent);
        }
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void x(Bundle bundle) {
        Bundle bundle2;
        super.x(bundle);
        this.f4018T = 1;
        this.f4019U = bundle;
        for (Map.Entry entry : this.S.entrySet()) {
            LifecycleCallback lifecycleCallback = (LifecycleCallback) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            lifecycleCallback.onCreate(bundle2);
        }
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void y() {
        this.f6138D = true;
        this.f4018T = 5;
        for (LifecycleCallback lifecycleCallback : this.S.values()) {
            lifecycleCallback.onDestroy();
        }
    }
}
