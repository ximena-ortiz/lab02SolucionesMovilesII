package com.google.android.gms.internal.p002firebaseauthapi;

import M0.u;
import N0.C0073e;
import N0.F;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzacm  reason: invalid package */
/* loaded from: classes.dex */
final class zzacm extends zzaeg<Void, F> {
    private final zzzr zzu;

    public zzacm(u uVar, String str) {
        super(2);
        com.google.android.gms.common.internal.F.i(uVar, "credential cannot be null");
        uVar.d = false;
        this.zzu = new zzzr(uVar, str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "reauthenticateWithPhoneCredential";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zzb() {
        C0073e zza = zzabq.zza(this.zzc, this.zzk);
        if (((C0073e) this.zzd).f1143b.f1134a.equalsIgnoreCase(zza.f1143b.f1134a)) {
            ((F) this.zze).a(this.zzj, zza);
            zzb(null);
            return;
        }
        zza(new Status(17024, null, null, null));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final void zza(TaskCompletionSource taskCompletionSource, zzado zzadoVar) {
        this.zzg = new zzaeq(this, taskCompletionSource);
        zzadoVar.zza(this.zzu, this.zzb);
    }
}
