package com.google.android.gms.internal.p002firebaseauthapi;

import M0.C0055e;
import N0.C0073e;
import N0.F;
import N0.O;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzacc  reason: invalid package */
/* loaded from: classes.dex */
public final class zzacc extends zzaeg<O, F> {
    private final C0055e zzu;
    private final String zzv;

    public zzacc(C0055e c0055e, String str) {
        super(2);
        com.google.android.gms.common.internal.F.i(c0055e, "credential cannot be null");
        this.zzu = c0055e;
        com.google.android.gms.common.internal.F.f(c0055e.f1008a, "email cannot be null");
        com.google.android.gms.common.internal.F.f(c0055e.f1009b, "password cannot be null");
        this.zzv = str;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "linkEmailAuthCredential";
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
        C0055e c0055e = this.zzu;
        String str = c0055e.f1008a;
        String str2 = c0055e.f1009b;
        com.google.android.gms.common.internal.F.e(str2);
        zzadoVar.zza(str, str2, ((C0073e) this.zzd).f1142a.zzf(), this.zzd.h(), this.zzv, this.zzb);
    }
}
