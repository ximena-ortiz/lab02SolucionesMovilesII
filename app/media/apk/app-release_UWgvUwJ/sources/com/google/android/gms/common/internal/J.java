package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.internal.InterfaceC0421h;
import e0.C0537a;
/* loaded from: classes.dex */
public final class J extends C {

    /* renamed from: g  reason: collision with root package name */
    public final IBinder f4082g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ AbstractC0444f f4083h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(AbstractC0444f abstractC0444f, int i3, IBinder iBinder, Bundle bundle) {
        super(abstractC0444f, i3, bundle);
        this.f4083h = abstractC0444f;
        this.f4082g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.C
    public final void a(C0537a c0537a) {
        InterfaceC0441c interfaceC0441c;
        InterfaceC0441c interfaceC0441c2;
        AbstractC0444f abstractC0444f = this.f4083h;
        interfaceC0441c = abstractC0444f.zzx;
        if (interfaceC0441c != null) {
            interfaceC0441c2 = abstractC0444f.zzx;
            ((com.google.android.gms.common.api.internal.r) ((C0457t) interfaceC0441c2).f4155a).c(c0537a);
        }
        abstractC0444f.onConnectionFailed(c0537a);
    }

    @Override // com.google.android.gms.common.internal.C
    public final boolean b() {
        InterfaceC0440b interfaceC0440b;
        InterfaceC0440b interfaceC0440b2;
        IBinder iBinder = this.f4082g;
        try {
            F.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC0444f abstractC0444f = this.f4083h;
            if (!abstractC0444f.getServiceDescriptor().equals(interfaceDescriptor)) {
                String serviceDescriptor = abstractC0444f.getServiceDescriptor();
                Log.w("GmsClient", "service descriptor mismatch: " + serviceDescriptor + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface createServiceInterface = abstractC0444f.createServiceInterface(iBinder);
            if (createServiceInterface != null && (AbstractC0444f.zzn(abstractC0444f, 2, 4, createServiceInterface) || AbstractC0444f.zzn(abstractC0444f, 3, 4, createServiceInterface))) {
                abstractC0444f.zzB = null;
                abstractC0444f.getConnectionHint();
                interfaceC0440b = abstractC0444f.zzw;
                if (interfaceC0440b != null) {
                    interfaceC0440b2 = abstractC0444f.zzw;
                    ((InterfaceC0421h) ((C0457t) interfaceC0440b2).f4155a).b();
                    return true;
                }
                return true;
            }
            return false;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
