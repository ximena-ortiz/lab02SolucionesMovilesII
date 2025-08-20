package com.google.android.gms.internal.p002firebaseauthapi;

import N0.C0073e;
import N0.F;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzadg  reason: invalid package */
/* loaded from: classes.dex */
public final class zzadg extends zzaeg<Void, F> {
    private final String zzu;

    public zzadg(String str) {
        super(2);
        com.google.android.gms.common.internal.F.f(str, "password cannot be null or empty");
        this.zzu = str;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "updatePassword";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zzb() {
        ((F) this.zze).a(this.zzj, zzabq.zza(this.zzc, this.zzk));
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final void zza(TaskCompletionSource taskCompletionSource, zzado zzadoVar) {
        this.zzg = new zzaeq(this, taskCompletionSource);
        zzadoVar.zzc(((C0073e) this.zzd).f1142a.zzf(), this.zzu, this.zzb);
    }
}
