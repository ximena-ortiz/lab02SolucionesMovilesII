package com.google.android.gms.internal.p001authapi;

import Z.a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.tasks.TaskCompletionSource;
/* renamed from: com.google.android.gms.internal.auth-api.zbap  reason: invalid package */
/* loaded from: classes.dex */
final class zbap extends zby {
    final /* synthetic */ TaskCompletionSource zba;

    public zbap(zbaq zbaqVar, TaskCompletionSource taskCompletionSource) {
        this.zba = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.p001authapi.zbz
    public final void zbb(Status status, a aVar) {
        if (status.h()) {
            this.zba.setResult(aVar);
        } else {
            this.zba.setException(F.l(status));
        }
    }
}
