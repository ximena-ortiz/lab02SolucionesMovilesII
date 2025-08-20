package com.google.android.gms.internal.p002firebaseauthapi;

import M0.u;
import N0.C0073e;
import N0.F;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzadj  reason: invalid package */
/* loaded from: classes.dex */
public final class zzadj extends zzaeg<Void, F> {
    private final u zzu;

    public zzadj(u uVar) {
        super(2);
        com.google.android.gms.common.internal.F.h(uVar);
        this.zzu = uVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "updatePhoneNumber";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zzb() {
        ((F) this.zze).a(this.zzj, zzabq.zza(this.zzc, this.zzk));
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final void zza(TaskCompletionSource taskCompletionSource, zzado zzadoVar) {
        this.zzg = new zzaeq(this, taskCompletionSource);
        zzadoVar.zza(new zzaha(((C0073e) this.zzd).f1142a.zzf(), zzaex.zza(this.zzu)), this.zzb);
    }
}
