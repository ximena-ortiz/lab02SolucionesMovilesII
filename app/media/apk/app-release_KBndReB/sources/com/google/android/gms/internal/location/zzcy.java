package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.InterfaceC0428o;
/* loaded from: classes.dex */
final class zzcy implements InterfaceC0428o {
    final /* synthetic */ zzcz zza;

    public zzcy(zzcz zzczVar) {
        this.zza = zzczVar;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0428o
    public final /* synthetic */ void notifyListener(Object obj) {
        zzcs zzcsVar;
        if (obj == null) {
            zzcsVar = this.zza.zza;
            zzcsVar.zzb();
            return;
        }
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0428o
    public final void onNotifyListenerFailed() {
    }
}
