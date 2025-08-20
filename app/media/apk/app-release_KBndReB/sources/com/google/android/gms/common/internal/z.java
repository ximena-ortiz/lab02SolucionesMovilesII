package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import i2.C0583c;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class z implements com.google.android.gms.common.api.p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BasePendingResult f4168a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f4169b;

    public z(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, C0583c c0583c) {
        this.f4168a = basePendingResult;
        this.f4169b = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.p
    public final void a(Status status) {
        boolean h3 = status.h();
        TaskCompletionSource taskCompletionSource = this.f4169b;
        if (h3) {
            this.f4168a.await(0L, TimeUnit.MILLISECONDS);
            taskCompletionSource.setResult(null);
            return;
        }
        taskCompletionSource.setException(F.l(status));
    }
}
