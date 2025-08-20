package com.google.android.gms.internal.p002firebaseauthapi;

import M0.C0066p;
import N0.F;
import N0.s;
import android.text.TextUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzacb  reason: invalid package */
/* loaded from: classes.dex */
public final class zzacb extends zzaeg<C0066p, F> {
    private final String zzu;

    public zzacb(String str) {
        super(1);
        com.google.android.gms.common.internal.F.f(str, "refresh token cannot be null");
        this.zzu = str;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "getAccessToken";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zzb() {
        if (TextUtils.isEmpty(this.zzj.zzd())) {
            this.zzj.zzc(this.zzu);
        }
        ((F) this.zze).a(this.zzj, this.zzd);
        zzb(s.a(this.zzj.zzc()));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final void zza(TaskCompletionSource taskCompletionSource, zzado zzadoVar) {
        this.zzg = new zzaeq(this, taskCompletionSource);
        zzadoVar.zzb(this.zzu, this.zzb);
    }
}
