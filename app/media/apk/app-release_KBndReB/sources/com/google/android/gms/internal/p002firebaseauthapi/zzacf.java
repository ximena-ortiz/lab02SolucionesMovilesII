package com.google.android.gms.internal.p002firebaseauthapi;

import M0.AbstractC0054d;
import N0.C0073e;
import N0.F;
import N0.O;
import com.google.android.gms.tasks.TaskCompletionSource;
import n0.AbstractC0644a;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzacf  reason: invalid package */
/* loaded from: classes.dex */
public final class zzacf extends zzaeg<O, F> {
    private final zzaic zzu;

    public zzacf(AbstractC0054d abstractC0054d) {
        super(2);
        com.google.android.gms.common.internal.F.i(abstractC0054d, "credential cannot be null");
        this.zzu = AbstractC0644a.Q(abstractC0054d, null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "linkFederatedCredential";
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
        zzadoVar.zza(((C0073e) this.zzd).f1142a.zzf(), this.zzu, this.zzb);
    }
}
