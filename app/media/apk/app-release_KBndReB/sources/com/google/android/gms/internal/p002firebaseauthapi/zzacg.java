package com.google.android.gms.internal.p002firebaseauthapi;

import M0.AbstractC0054d;
import N0.C0073e;
import N0.F;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import n0.AbstractC0644a;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzacg  reason: invalid package */
/* loaded from: classes.dex */
final class zzacg extends zzaeg<Void, F> {
    private final zzaic zzu;

    public zzacg(AbstractC0054d abstractC0054d, String str) {
        super(2);
        com.google.android.gms.common.internal.F.i(abstractC0054d, "credential cannot be null");
        this.zzu = AbstractC0644a.Q(abstractC0054d, str).zza(false);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "reauthenticateWithCredential";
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
