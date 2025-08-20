package com.google.android.gms.internal.location;

import com.google.android.gms.tasks.TaskCompletionSource;
import n1.C;
import v0.InterfaceC0804A;
/* loaded from: classes.dex */
final class zzco extends zzj {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ InterfaceC0804A zzb;

    public zzco(TaskCompletionSource taskCompletionSource, InterfaceC0804A interfaceC0804A) {
        this.zza = taskCompletionSource;
        this.zzb = interfaceC0804A;
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zzd(zzg zzgVar) {
        C.z(zzgVar.getStatus(), null, this.zza);
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zze() {
        this.zzb.zze();
    }
}
