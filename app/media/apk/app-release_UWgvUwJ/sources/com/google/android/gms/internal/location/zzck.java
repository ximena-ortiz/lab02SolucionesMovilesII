package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.C0429p;
import com.google.android.gms.tasks.TaskCompletionSource;
/* loaded from: classes.dex */
final class zzck implements zzcs {
    final /* synthetic */ C0429p zza;
    final /* synthetic */ TaskCompletionSource zzb;

    public zzck(zzda zzdaVar, C0429p c0429p, TaskCompletionSource taskCompletionSource) {
        this.zza = c0429p;
        this.zzb = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final C0429p zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final void zzb() {
        this.zzb.trySetResult(null);
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final void zzc(C0429p c0429p) {
        throw new IllegalStateException();
    }
}
