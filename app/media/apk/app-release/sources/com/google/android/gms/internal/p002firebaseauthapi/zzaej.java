package com.google.android.gms.internal.p002firebaseauthapi;

import M0.u;
import M0.x;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzaej  reason: invalid package */
/* loaded from: classes.dex */
final class zzaej implements zzaen {
    private final /* synthetic */ u zza;

    public zzaej(zzaei zzaeiVar, u uVar) {
        this.zza = uVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaen
    public final void zza(x xVar, Object... objArr) {
        xVar.onVerificationCompleted(this.zza);
    }
}
