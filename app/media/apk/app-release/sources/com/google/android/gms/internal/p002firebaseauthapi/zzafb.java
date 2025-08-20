package com.google.android.gms.internal.p002firebaseauthapi;

import J0.j;
import M0.u;
import M0.w;
import M0.x;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzafb  reason: invalid package */
/* loaded from: classes.dex */
public final class zzafb extends x {
    private final /* synthetic */ x zza;
    private final /* synthetic */ String zzb;

    public zzafb(x xVar, String str) {
        this.zza = xVar;
        this.zzb = str;
    }

    @Override // M0.x
    public final void onCodeAutoRetrievalTimeOut(String str) {
        zzafc.zza.remove(this.zzb);
        this.zza.onCodeAutoRetrievalTimeOut(str);
    }

    @Override // M0.x
    public final void onCodeSent(String str, w wVar) {
        this.zza.onCodeSent(str, wVar);
    }

    @Override // M0.x
    public final void onVerificationCompleted(u uVar) {
        zzafc.zza.remove(this.zzb);
        this.zza.onVerificationCompleted(uVar);
    }

    @Override // M0.x
    public final void onVerificationFailed(j jVar) {
        zzafc.zza.remove(this.zzb);
        this.zza.onVerificationFailed(jVar);
    }
}
