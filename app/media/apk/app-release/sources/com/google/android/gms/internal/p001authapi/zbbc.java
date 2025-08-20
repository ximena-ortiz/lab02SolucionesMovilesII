package com.google.android.gms.internal.p001authapi;

import Z.g;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import n1.C;
/* renamed from: com.google.android.gms.internal.auth-api.zbbc  reason: invalid package */
/* loaded from: classes.dex */
final class zbbc extends zbab {
    final /* synthetic */ TaskCompletionSource zba;

    public zbbc(zbbg zbbgVar, TaskCompletionSource taskCompletionSource) {
        this.zba = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.p001authapi.zbac
    public final void zbb(Status status, g gVar) {
        C.z(status, gVar, this.zba);
    }
}
