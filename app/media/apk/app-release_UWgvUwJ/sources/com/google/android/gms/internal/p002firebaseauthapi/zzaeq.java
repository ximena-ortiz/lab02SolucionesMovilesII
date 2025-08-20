package com.google.android.gms.internal.p002firebaseauthapi;

import M0.AbstractC0054d;
import M0.AbstractC0065o;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzaeq  reason: invalid package */
/* loaded from: classes.dex */
public final class zzaeq<ResultT, CallbackT> implements zzaeh<ResultT> {
    private final zzaeg<ResultT, CallbackT> zza;
    private final TaskCompletionSource<ResultT> zzb;

    public zzaeq(zzaeg<ResultT, CallbackT> zzaegVar, TaskCompletionSource<ResultT> taskCompletionSource) {
        this.zza = zzaegVar;
        this.zzb = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeh
    public final void zza(ResultT resultt, Status status) {
        AbstractC0065o abstractC0065o;
        F.i(this.zzb, "completion source cannot be null");
        if (status != null) {
            zzaeg<ResultT, CallbackT> zzaegVar = this.zza;
            if (zzaegVar.zzq != null) {
                TaskCompletionSource<ResultT> taskCompletionSource = this.zzb;
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(zzaegVar.zzc);
                zzaeg<ResultT, CallbackT> zzaegVar2 = this.zza;
                zzzs zzzsVar = zzaegVar2.zzq;
                if (!"reauthenticateWithCredential".equals(zzaegVar2.zza()) && !"reauthenticateWithCredentialWithData".equals(this.zza.zza())) {
                    abstractC0065o = null;
                } else {
                    abstractC0065o = this.zza.zzd;
                }
                taskCompletionSource.setException(zzadr.zza(firebaseAuth, zzzsVar, abstractC0065o));
                return;
            }
            AbstractC0054d abstractC0054d = zzaegVar.zzn;
            if (abstractC0054d != null) {
                this.zzb.setException(zzadr.zza(status, abstractC0054d, zzaegVar.zzo, zzaegVar.zzp));
                return;
            } else {
                this.zzb.setException(zzadr.zza(status));
                return;
            }
        }
        this.zzb.setResult(resultt);
    }
}
