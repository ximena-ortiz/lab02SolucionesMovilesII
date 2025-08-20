package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
/* loaded from: classes.dex */
class bi extends C0.p {

    /* renamed from: a  reason: collision with root package name */
    final TaskCompletionSource f4299a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ bn f4300b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.f4300b = bnVar;
        this.f4299a = taskCompletionSource;
    }

    @Override // C0.q
    public final void b(Bundle bundle) {
        this.f4300b.f4306a.d(this.f4299a);
    }

    @Override // C0.q
    public void c(Bundle bundle) {
        this.f4300b.f4306a.d(this.f4299a);
    }

    @Override // C0.q
    public final void d(Bundle bundle) {
        this.f4300b.f4306a.d(this.f4299a);
    }

    @Override // C0.q
    public void e(Bundle bundle) {
        this.f4300b.f4306a.d(this.f4299a);
    }
}
