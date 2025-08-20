package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.InterfaceC0428o;
import v0.AbstractC0813i;
/* loaded from: classes.dex */
final class zzcv implements InterfaceC0428o {
    final /* synthetic */ zzcw zza;

    public zzcv(zzcw zzcwVar) {
        this.zza = zzcwVar;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0428o
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        zzcs zzcsVar;
        AbstractC0813i abstractC0813i = (AbstractC0813i) obj;
        zzcsVar = this.zza.zza;
        zzcsVar.zzb();
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0428o
    public final void onNotifyListenerFailed() {
    }
}
