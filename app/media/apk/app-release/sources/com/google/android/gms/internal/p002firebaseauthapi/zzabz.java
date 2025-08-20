package com.google.android.gms.internal.p002firebaseauthapi;

import M0.AbstractC0068s;
import N0.F;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzabz  reason: invalid package */
/* loaded from: classes.dex */
public final class zzabz extends zzaeg<Void, F> {
    private final AbstractC0068s zzu;
    private final String zzv;
    private final String zzw;
    private final String zzx;

    public zzabz(AbstractC0068s abstractC0068s, String str, String str2, String str3) {
        super(2);
        com.google.android.gms.common.internal.F.h(abstractC0068s);
        this.zzu = abstractC0068s;
        com.google.android.gms.common.internal.F.e(str);
        this.zzv = str;
        this.zzw = str2;
        this.zzx = str3;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "finalizeMfaEnrollment";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zzb() {
        ((F) this.zze).a(this.zzj, zzabq.zza(this.zzc, this.zzk));
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final void zza(TaskCompletionSource taskCompletionSource, zzado zzadoVar) {
        this.zzg = new zzaeq(this, taskCompletionSource);
        zzadoVar.zza(this.zzu, this.zzv, this.zzw, this.zzx, this.zzb);
    }
}
