package com.google.android.gms.internal.p002firebaseauthapi;

import N0.C0079k;
import N0.F;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzabw  reason: invalid package */
/* loaded from: classes.dex */
public final class zzabw extends zzaeg<C0079k, F> {
    private final String zzu;
    private final String zzv;

    public zzabw(String str, String str2) {
        super(3);
        com.google.android.gms.common.internal.F.f(str, "email cannot be null or empty");
        this.zzu = str;
        this.zzv = str2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "fetchSignInMethodsForEmail";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zzb() {
        List<String> list;
        if (this.zzl.zza() == null) {
            list = zzaj.zzh();
        } else {
            List<String> zza = this.zzl.zza();
            com.google.android.gms.common.internal.F.h(zza);
            list = zza;
        }
        zzb(new C0079k(list));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final void zza(TaskCompletionSource taskCompletionSource, zzado zzadoVar) {
        this.zzg = new zzaeq(this, taskCompletionSource);
        zzadoVar.zze(this.zzu, this.zzv, this.zzb);
    }
}
