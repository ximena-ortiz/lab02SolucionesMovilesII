package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class ai extends C0.u {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ aj f4247a;

    /* renamed from: b  reason: collision with root package name */
    private final C0.y f4248b;

    /* renamed from: c  reason: collision with root package name */
    private final TaskCompletionSource f4249c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai(aj ajVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
        this.f4247a = ajVar;
        this.f4248b = new C0.y("OnRequestIntegrityTokenCallback");
        this.f4249c = taskCompletionSource;
    }

    @Override // C0.v
    public final void b(Bundle bundle) {
        k kVar;
        String str;
        this.f4247a.f4250a.d(this.f4249c);
        this.f4248b.b("onRequestIntegrityToken", new Object[0]);
        kVar = this.f4247a.f4253e;
        com.google.android.gms.common.api.j a3 = kVar.a(bundle);
        if (a3 != null) {
            this.f4249c.trySetException(a3);
            return;
        }
        String string = bundle.getString("token");
        if (string == null) {
            this.f4249c.trySetException(new IntegrityServiceException(-100, null));
            return;
        }
        long j3 = bundle.getLong("request.token.sid");
        str = this.f4247a.f4252c;
        ah ahVar = new ah(this, str, j3);
        TaskCompletionSource taskCompletionSource = this.f4249c;
        a aVar = new a();
        aVar.b(string);
        aVar.a(ahVar);
        taskCompletionSource.trySetResult(aVar.c());
    }
}
