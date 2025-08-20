package com.google.android.gms.internal.location;

import com.google.android.gms.tasks.TaskCompletionSource;
import n1.C;
import v0.n;
/* loaded from: classes.dex */
final class zzcq extends zzr {
    final /* synthetic */ TaskCompletionSource zza;

    public zzcq(TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.location.zzs
    public final void zzb(n nVar) {
        C.z(nVar.f5879a, new Object(), this.zza);
    }
}
