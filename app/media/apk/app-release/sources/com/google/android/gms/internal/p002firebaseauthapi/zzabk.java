package com.google.android.gms.internal.p002firebaseauthapi;

import M0.F;
import w0.AbstractC0822g;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzabk  reason: invalid package */
/* loaded from: classes.dex */
public final class zzabk implements zzaew<zzagw> {
    private final /* synthetic */ F zza;
    private final /* synthetic */ zzadp zzb;
    private final /* synthetic */ zzzv zzc;

    public zzabk(zzzv zzzvVar, F f3, zzadp zzadpVar) {
        this.zza = f3;
        this.zzb = zzadpVar;
        this.zzc = zzzvVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaet
    public final void zza(String str) {
        this.zzb.zza(AbstractC0822g.I(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaew
    public final void zza(zzagw zzagwVar) {
        zzagw zzagwVar2 = zzagwVar;
        zzahm zzahmVar = new zzahm();
        zzahmVar.zzd(zzagwVar2.zzc());
        F f3 = this.zza;
        if (f3.f946c || f3.f944a != null) {
            zzahmVar.zzb(f3.f944a);
        }
        F f4 = this.zza;
        if (f4.d || f4.f947e != null) {
            zzahmVar.zzg(f4.f945b);
        }
        zzzv.zza(this.zzc, this.zzb, zzagwVar2, zzahmVar, this);
    }
}
