package com.google.android.gms.internal.p001authapi;

import Z.k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.tasks.TaskCompletionSource;
/* renamed from: com.google.android.gms.internal.auth-api.zbau  reason: invalid package */
/* loaded from: classes.dex */
final class zbau extends zbai {
    final /* synthetic */ TaskCompletionSource zba;

    public zbau(zbaw zbawVar, TaskCompletionSource taskCompletionSource) {
        this.zba = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.p001authapi.zbaj
    public final void zbb(Status status, k kVar) {
        if (status.h()) {
            this.zba.setResult(kVar);
        } else {
            this.zba.setException(F.l(status));
        }
    }
}
