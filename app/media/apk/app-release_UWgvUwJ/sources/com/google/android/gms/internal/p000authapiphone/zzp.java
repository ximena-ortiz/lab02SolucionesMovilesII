package com.google.android.gms.internal.p000authapiphone;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import n1.C;
/* renamed from: com.google.android.gms.internal.auth-api-phone.zzp  reason: invalid package */
/* loaded from: classes.dex */
final class zzp extends zzd {
    final /* synthetic */ TaskCompletionSource zza;

    public zzp(zzr zzrVar, TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.p000authapiphone.zze
    public final void zzb(Status status, int i3) {
        C.z(status, Integer.valueOf(i3), this.zza);
    }
}
