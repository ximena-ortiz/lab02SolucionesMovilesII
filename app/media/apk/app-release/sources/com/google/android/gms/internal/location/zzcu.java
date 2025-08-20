package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.InterfaceC0428o;
import com.google.android.gms.location.LocationAvailability;
import v0.AbstractC0813i;
/* loaded from: classes.dex */
final class zzcu implements InterfaceC0428o {
    final /* synthetic */ LocationAvailability zza;

    public zzcu(zzcw zzcwVar, LocationAvailability locationAvailability) {
        this.zza = locationAvailability;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0428o
    public final /* synthetic */ void notifyListener(Object obj) {
        ((AbstractC0813i) obj).onLocationAvailability(this.zza);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0428o
    public final void onNotifyListenerFailed() {
    }
}
