package com.google.android.gms.internal.p002firebaseauthapi;

import M0.C0055e;
import N0.C0073e;
import N0.F;
import N0.O;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzacl  reason: invalid package */
/* loaded from: classes.dex */
public final class zzacl extends zzaeg<O, F> {
    private final zzafy zzu;

    public zzacl(C0055e c0055e, String str) {
        super(2);
        com.google.android.gms.common.internal.F.i(c0055e, "credential cannot be null or empty");
        this.zzu = new zzafy(c0055e, null, str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "reauthenticateWithEmailLinkWithData";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zzb() {
        C0073e zza = zzabq.zza(this.zzc, this.zzk);
        if (((C0073e) this.zzd).f1143b.f1134a.equalsIgnoreCase(zza.f1143b.f1134a)) {
            ((F) this.zze).a(this.zzj, zza);
            zzb(new O(zza));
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
