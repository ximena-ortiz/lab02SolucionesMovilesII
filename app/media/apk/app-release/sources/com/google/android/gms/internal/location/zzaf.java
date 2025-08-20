package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.InterfaceC0419f;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.tasks.TaskCompletionSource;
import n1.C;
/* loaded from: classes.dex */
final class zzaf implements InterfaceC0419f {
    private final TaskCompletionSource zza;

    public zzaf(TaskCompletionSource taskCompletionSource) {
        F.h(taskCompletionSource);
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0419f
    public final void setFailedResult(Status status) {
        if (status == null) {
            return;
        }
        this.zza.setException(new j(status));
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0419f
    public final /* synthetic */ void setResult(Object obj) {
        C.z((Status) obj, null, this.zza);
    }
}
