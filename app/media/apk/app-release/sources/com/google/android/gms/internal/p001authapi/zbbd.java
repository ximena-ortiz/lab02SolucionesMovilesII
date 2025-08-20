package com.google.android.gms.internal.p001authapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractBinderC0423j;
import com.google.android.gms.tasks.TaskCompletionSource;
import n1.C;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.auth-api.zbbd  reason: invalid package */
/* loaded from: classes.dex */
public final class zbbd extends AbstractBinderC0423j {
    final /* synthetic */ TaskCompletionSource zba;

    public zbbd(zbbg zbbgVar, TaskCompletionSource taskCompletionSource) {
        this.zba = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0424k
    public final void onResult(Status status) {
        C.z(status, null, this.zba);
    }
}
