package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
/* loaded from: classes.dex */
final class bk extends bi {

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ bn f4302c;
    private final C0.y d;

    /* renamed from: e  reason: collision with root package name */
    private final long f4303e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(bn bnVar, TaskCompletionSource taskCompletionSource, long j3) {
        super(bnVar, taskCompletionSource);
        this.f4302c = bnVar;
        this.d = new C0.y("OnRequestIntegrityTokenCallback");
        this.f4303e = j3;
    }

    @Override // com.google.android.play.core.integrity.bi, C0.q
    public final void c(Bundle bundle) {
        k kVar;
        String str;
        super.c(bundle);
        this.d.b("onRequestExpressIntegrityToken", new Object[0]);
        kVar = this.f4302c.f4310f;
        com.google.android.gms.common.api.j a3 = kVar.a(bundle);
        if (a3 != null) {
            this.f4299a.trySetException(a3);
            return;
        }
        long j3 = bundle.getLong("request.token.sid");
        str = this.f4302c.f4308c;
        bj bjVar = new bj(this, str, j3);
        TaskCompletionSource taskCompletionSource = this.f4299a;
        b bVar = new b();
        bVar.b(bundle.getString("token"));
        bVar.a(bjVar);
        taskCompletionSource.trySetResult(bVar.c());
    }
}
