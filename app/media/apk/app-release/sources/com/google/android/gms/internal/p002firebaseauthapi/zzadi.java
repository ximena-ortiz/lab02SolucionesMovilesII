package com.google.android.gms.internal.p002firebaseauthapi;

import N0.C0073e;
import N0.F;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzadi  reason: invalid package */
/* loaded from: classes.dex */
public final class zzadi extends zzaeg<Void, F> {
    private final M0.F zzu;

    public zzadi(M0.F f3) {
        super(2);
        com.google.android.gms.common.internal.F.i(f3, "request cannot be null");
        this.zzu = f3;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "updateProfile";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zzb() {
        ((F) this.zze).a(this.zzj, zzabq.zza(this.zzc, this.zzk));
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final void zza(TaskCompletionSource taskCompletionSource, zzado zzadoVar) {
        this.zzg = new zzaeq(this, taskCompletionSource);
        zzadoVar.zza(((C0073e) this.zzd).f1142a.zzf(), this.zzu, this.zzb);
    }
}
