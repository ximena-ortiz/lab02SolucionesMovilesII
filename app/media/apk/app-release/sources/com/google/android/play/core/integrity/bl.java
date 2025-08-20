package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
/* loaded from: classes.dex */
final class bl extends bi {

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ bn f4304c;
    private final C0.y d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super(bnVar, taskCompletionSource);
        this.f4304c = bnVar;
        this.d = new C0.y("OnWarmUpIntegrityTokenCallback");
    }

    @Override // com.google.android.play.core.integrity.bi, C0.q
    public final void e(Bundle bundle) {
        k kVar;
        super.e(bundle);
        this.d.b("onWarmUpExpressIntegrityToken", new Object[0]);
        kVar = this.f4304c.f4310f;
        com.google.android.gms.common.api.j a3 = kVar.a(bundle);
        if (a3 != null) {
            this.f4299a.trySetException(a3);
        } else {
            this.f4299a.trySetResult(Long.valueOf(bundle.getLong("warm.up.sid")));
        }
    }
}
