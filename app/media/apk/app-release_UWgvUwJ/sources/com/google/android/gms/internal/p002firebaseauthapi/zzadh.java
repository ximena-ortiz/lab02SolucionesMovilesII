package com.google.android.gms.internal.p002firebaseauthapi;

import N0.C0073e;
import N0.F;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzadh  reason: invalid package */
/* loaded from: classes.dex */
public final class zzadh extends zzaeg<Void, F> {
    private final String zzu;

    public zzadh(String str) {
        super(2);
        com.google.android.gms.common.internal.F.f(str, "email cannot be null or empty");
        this.zzu = str;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "updateEmail";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zzb() {
        ((F) this.zze).a(this.zzj, zzabq.zza(this.zzc, this.zzk));
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final void zza(TaskCompletionSource taskCompletionSource, zzado zzadoVar) {
        this.zzg = new zzaeq(this, taskCompletionSource);
        zzadoVar.zzb(((C0073e) this.zzd).f1142a.zzf(), this.zzu, this.zzb);
    }
}
