package com.google.android.gms.internal.p002firebaseauthapi;

import M0.AbstractC0065o;
import M0.C0055e;
import N0.C0073e;
import N0.F;
import N0.O;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzach  reason: invalid package */
/* loaded from: classes.dex */
public final class zzach extends zzaeg<O, F> {
    private final C0055e zzu;

    public zzach(C0055e c0055e) {
        super(2);
        com.google.android.gms.common.internal.F.i(c0055e, "credential cannot be null");
        this.zzu = c0055e;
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
        AbstractC0065o abstractC0065o = this.zzd;
        c0055e.getClass();
        c0055e.d = ((C0073e) abstractC0065o).f1142a.zzf();
        c0055e.f1011e = true;
        zzadoVar.zza(new zzafy(c0055e, null, null), this.zzb);
    }
}
