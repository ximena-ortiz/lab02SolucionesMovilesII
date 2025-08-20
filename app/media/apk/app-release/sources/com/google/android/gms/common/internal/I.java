package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
/* loaded from: classes.dex */
public final class I implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final int f4080a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AbstractC0444f f4081b;

    public I(AbstractC0444f abstractC0444f, int i3) {
        this.f4081b = abstractC0444f;
        this.f4080a = i3;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC0455q e3;
        AbstractC0444f abstractC0444f = this.f4081b;
        if (iBinder == null) {
            AbstractC0444f.zzk(abstractC0444f, 16);
            return;
        }
        synchronized (AbstractC0444f.zzd(abstractC0444f)) {
            try {
                AbstractC0444f abstractC0444f2 = this.f4081b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC0455q)) {
                    e3 = (InterfaceC0455q) queryLocalInterface;
                } else {
                    e3 = new E(iBinder);
                }
                AbstractC0444f.zzh(abstractC0444f2, e3);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f4081b.zzl(0, null, this.f4080a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (AbstractC0444f.zzd(this.f4081b)) {
            AbstractC0444f.zzh(this.f4081b, null);
        }
        AbstractC0444f abstractC0444f = this.f4081b;
        int i3 = this.f4080a;
        Handler handler = abstractC0444f.zzb;
        handler.sendMessage(handler.obtainMessage(6, i3, 1));
    }
}
