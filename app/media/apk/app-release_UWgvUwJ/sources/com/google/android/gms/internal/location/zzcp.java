package com.google.android.gms.internal.location;

import com.google.android.gms.tasks.TaskCompletionSource;
import n1.C;
import v0.x;
/* loaded from: classes.dex */
final class zzcp extends zzj {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ x zzb;

    public zzcp(TaskCompletionSource taskCompletionSource, x xVar) {
        this.zza = taskCompletionSource;
        this.zzb = xVar;
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zzd(zzg zzgVar) {
        C.z(zzgVar.getStatus(), null, this.zza);
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zze() {
        this.zzb.zzf();
    }
}
