package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractBinderC0423j;
import com.google.android.gms.tasks.TaskCompletionSource;
import n1.C;
/* loaded from: classes.dex */
final class zzae extends AbstractBinderC0423j {
    final /* synthetic */ TaskCompletionSource zza;

    public zzae(zzag zzagVar, TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0424k
    public final void onResult(Status status) {
        C.z(status, null, this.zza);
    }
}
