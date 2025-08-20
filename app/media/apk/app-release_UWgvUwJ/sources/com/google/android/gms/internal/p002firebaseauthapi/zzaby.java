package com.google.android.gms.internal.p002firebaseauthapi;

import M0.AbstractC0065o;
import M0.AbstractC0068s;
import N0.C0073e;
import N0.F;
import N0.O;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzaby  reason: invalid package */
/* loaded from: classes.dex */
public final class zzaby extends zzaeg<O, F> {
    private final AbstractC0068s zzu;
    private final String zzv;
    private final String zzw;

    public zzaby(AbstractC0068s abstractC0068s, String str, String str2) {
        super(2);
        com.google.android.gms.common.internal.F.h(abstractC0068s);
        this.zzu = abstractC0068s;
        com.google.android.gms.common.internal.F.e(str);
        this.zzv = str;
        this.zzw = str2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "finalizeMfaSignIn";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zzb() {
        C0073e zza = zzabq.zza(this.zzc, this.zzk);
        AbstractC0065o abstractC0065o = this.zzd;
        if (abstractC0065o != null && !((C0073e) abstractC0065o).f1143b.f1134a.equalsIgnoreCase(zza.f1143b.f1134a)) {
            zza(new Status(17024, null, null, null));
            return;
        }
        ((F) this.zze).a(this.zzj, zza);
        zzb(new O(zza));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final void zza(TaskCompletionSource taskCompletionSource, zzado zzadoVar) {
        this.zzg = new zzaeq(this, taskCompletionSource);
        zzadoVar.zza(this.zzv, this.zzu, this.zzw, this.zzb);
    }
}
