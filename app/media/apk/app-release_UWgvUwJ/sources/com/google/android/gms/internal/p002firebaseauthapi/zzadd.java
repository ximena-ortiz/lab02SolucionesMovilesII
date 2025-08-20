package com.google.android.gms.internal.p002firebaseauthapi;

import M0.x;
import M0.z;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzadd  reason: invalid package */
/* loaded from: classes.dex */
public final class zzadd extends zzaeg<Void, x> {
    private final zzzq zzu;

    public zzadd(z zVar, String str, String str2, long j3, boolean z3, boolean z4, String str3, String str4, String str5, boolean z5) {
        super(8);
        F.h(zVar);
        F.e(str);
        this.zzu = new zzzq(zVar, str, str2, j3, z3, z4, str3, str4, str5, z5);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "startMfaSignInWithPhoneNumber";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final void zza(TaskCompletionSource taskCompletionSource, zzado zzadoVar) {
        this.zzg = new zzaeq(this, taskCompletionSource);
        zzadoVar.zza(this.zzu, this.zzb);
    }
}
