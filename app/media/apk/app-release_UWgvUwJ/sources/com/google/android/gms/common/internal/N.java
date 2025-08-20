package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.concurrent.Executor;
import k0.C0597a;
/* loaded from: classes.dex */
public final class N implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f4091a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public int f4092b = 2;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4093c;
    public IBinder d;

    /* renamed from: e  reason: collision with root package name */
    public final M f4094e;

    /* renamed from: f  reason: collision with root package name */
    public ComponentName f4095f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ P f4096g;

    public N(P p3, M m3) {
        this.f4096g = p3;
        this.f4094e = m3;
    }

    public final void a(String str, Executor executor) {
        StrictMode.VmPolicy.Builder permitUnsafeIntentLaunch;
        this.f4092b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            permitUnsafeIntentLaunch = new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch();
            StrictMode.setVmPolicy(permitUnsafeIntentLaunch.build());
        }
        try {
            P p3 = this.f4096g;
            C0597a c0597a = p3.f4100g;
            Context context = p3.f4098e;
            boolean b3 = c0597a.b(context, str, this.f4094e.a(context), this, executor);
            this.f4093c = b3;
            if (b3) {
                this.f4096g.f4099f.sendMessageDelayed(this.f4096g.f4099f.obtainMessage(1, this.f4094e), this.f4096g.f4102i);
            } else {
                this.f4092b = 2;
                try {
                    P p4 = this.f4096g;
                    p4.f4100g.a(p4.f4098e, this);
                } catch (IllegalArgumentException unused) {
                }
            }
            StrictMode.setVmPolicy(vmPolicy);
        } catch (Throwable th) {
            StrictMode.setVmPolicy(vmPolicy);
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f4096g.d) {
            try {
                this.f4096g.f4099f.removeMessages(1, this.f4094e);
                this.d = iBinder;
                this.f4095f = componentName;
                for (ServiceConnection serviceConnection : this.f4091a.values()) {
                    serviceConnection.onServiceConnected(componentName, iBinder);
                }
                this.f4092b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f4096g.d) {
            try {
                this.f4096g.f4099f.removeMessages(1, this.f4094e);
                this.d = null;
                this.f4095f = componentName;
                for (ServiceConnection serviceConnection : this.f4091a.values()) {
                    serviceConnection.onServiceDisconnected(componentName);
                }
                this.f4092b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
