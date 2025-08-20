package com.google.android.gms.internal.p002firebaseauthapi;

import M0.AbstractC0065o;
import M0.Q;
import N0.C0073e;
import N0.InterfaceC0081m;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzabx  reason: invalid package */
/* loaded from: classes.dex */
public final class zzabx extends zzaeg<Void, InterfaceC0081m> {
    public zzabx() {
        super(5);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final String zza() {
        return "delete";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zzb() {
        Q q3 = (Q) ((InterfaceC0081m) this.zze);
        FirebaseAuth firebaseAuth = q3.f985b;
        AbstractC0065o abstractC0065o = firebaseAuth.f4357f;
        if (abstractC0065o != null && ((C0073e) abstractC0065o).f1143b.f1134a.equalsIgnoreCase(((C0073e) q3.f984a).f1143b.f1134a)) {
            firebaseAuth.q();
        }
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaer
    public final void zza(TaskCompletionSource taskCompletionSource, zzado zzadoVar) {
        this.zzg = new zzaeq(this, taskCompletionSource);
        zzadoVar.zza(((C0073e) this.zzd).f1142a.zzf(), this.zzb);
    }
}
