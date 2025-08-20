package com.google.android.gms.internal.p002firebaseauthapi;

import N0.C0073e;
import N0.F;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzack  reason: invalid package */
/* loaded from: classes.dex */
final class zzack extends zzaeg<Void, F> {
    private final String zzu;
    private final String zzv;
    private final String zzw;
    private final String zzx;

    public zzack(String str, String str2, String str3, String str4) {
        super(2);
        com.google.android.gms.common.internal.F.f(str, "email cannot be null or empty");
        com.google.android.gms.common.internal.F.f(str2, "password cannot be null or empty");
        this.zzu = str;
        this.zzv = str2;
        this.zzw = str3;
        this.zzx = str4;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "reauthenticateWithEmailPassword";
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
        zzadoVar.zzb(this.zzu, this.zzv, this.zzw, this.zzx, this.zzb);
    }
}
