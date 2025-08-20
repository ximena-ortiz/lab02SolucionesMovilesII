package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.InterfaceC0428o;
import com.google.android.gms.location.LocationResult;
import v0.AbstractC0813i;
/* loaded from: classes.dex */
final class zzct implements InterfaceC0428o {
    final /* synthetic */ LocationResult zza;

    public zzct(zzcw zzcwVar, LocationResult locationResult) {
        this.zza = locationResult;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0428o
    public final /* synthetic */ void notifyListener(Object obj) {
        ((AbstractC0813i) obj).onLocationResult(this.zza);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0428o
    public final void onNotifyListenerFailed() {
    }
}
