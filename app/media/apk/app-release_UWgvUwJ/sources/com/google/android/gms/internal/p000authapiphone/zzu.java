package com.google.android.gms.internal.p000authapiphone;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractBinderC0423j;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.tasks.TaskCompletionSource;
import n1.C;
/* renamed from: com.google.android.gms.internal.auth-api-phone.zzu  reason: invalid package */
/* loaded from: classes.dex */
final class zzu extends AbstractBinderC0423j {
    final /* synthetic */ TaskCompletionSource zza;

    public zzu(zzv zzvVar, TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0424k
    public final void onResult(Status status) {
        if (status.f3932a == 6) {
            this.zza.trySetException(F.l(status));
        } else {
            C.z(status, null, this.zza);
        }
    }
}
