package com.google.android.play.core.integrity;

import android.content.Context;
/* loaded from: classes.dex */
final class s {

    /* renamed from: a  reason: collision with root package name */
    private final s f4334a = this;

    /* renamed from: b  reason: collision with root package name */
    private final C0.i f4335b;

    /* renamed from: c  reason: collision with root package name */
    private final C0.i f4336c;
    private final C0.i d;

    /* renamed from: e  reason: collision with root package name */
    private final C0.i f4337e;

    /* renamed from: f  reason: collision with root package name */
    private final C0.i f4338f;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context != null) {
            D1.i iVar = new D1.i(context, 1);
            this.f4335b = iVar;
            adVar = ac.f4236a;
            C0.g b3 = C0.g.b(adVar);
            this.f4336c = b3;
            mVar = l.f4327a;
            au auVar = new au(iVar, mVar);
            this.d = auVar;
            mVar2 = l.f4327a;
            C0.g b4 = C0.g.b(new al(iVar, b3, auVar, mVar2));
            this.f4337e = b4;
            this.f4338f = C0.g.b(new ab(b4));
            return;
        }
        throw new NullPointerException("instance cannot be null");
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.f4338f.a();
    }
}
