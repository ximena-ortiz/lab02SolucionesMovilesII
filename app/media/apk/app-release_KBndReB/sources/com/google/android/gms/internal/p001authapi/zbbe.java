package com.google.android.gms.internal.p001authapi;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import n1.C;
/* renamed from: com.google.android.gms.internal.auth-api.zbbe  reason: invalid package */
/* loaded from: classes.dex */
final class zbbe extends zbag {
    final /* synthetic */ TaskCompletionSource zba;

    public zbbe(zbbg zbbgVar, TaskCompletionSource taskCompletionSource) {
        this.zba = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.p001authapi.zbah
    public final void zbb(Status status, PendingIntent pendingIntent) {
        C.z(status, pendingIntent, this.zba);
    }
}
