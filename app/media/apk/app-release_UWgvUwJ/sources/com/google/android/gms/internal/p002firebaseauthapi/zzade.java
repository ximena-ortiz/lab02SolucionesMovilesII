package com.google.android.gms.internal.p002firebaseauthapi;

import N0.C0073e;
import N0.F;
import N0.O;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzade  reason: invalid package */
/* loaded from: classes.dex */
public final class zzade extends zzaeg<O, F> {
    private String zzu;

    public zzade(String str) {
        super(2);
        com.google.android.gms.common.internal.F.f(str, "provider cannot be null or empty");
        this.zzu = str;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "unlinkFederatedCredential";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zzb() {
        C0073e zza = zzabq.zza(this.zzc, this.zzk);
        ((F) this.zze).a(this.zzj, zza);
        zzb(new O(zza));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final void zza(TaskCompletionSource taskCompletionSource, zzado zzadoVar) {
        this.zzg = new zzaeq(this, taskCompletionSource);
        zzadoVar.zzf(this.zzu, ((C0073e) this.zzd).f1142a.zzf(), this.zzb);
    }
}
