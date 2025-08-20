package com.google.android.gms.internal.p001authapi;

import Z.m;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import n1.C;
/* renamed from: com.google.android.gms.internal.auth-api.zbav  reason: invalid package */
/* loaded from: classes.dex */
final class zbav extends zbak {
    final /* synthetic */ TaskCompletionSource zba;

    public zbav(zbaw zbawVar, TaskCompletionSource taskCompletionSource) {
        this.zba = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.p001authapi.zbal
    public final void zbb(Status status, m mVar) {
        C.z(status, mVar, this.zba);
    }
}
