package com.google.android.play.core.integrity;

import android.content.Context;
/* loaded from: classes.dex */
final class w implements aw {

    /* renamed from: a  reason: collision with root package name */
    private final w f4340a = this;

    /* renamed from: b  reason: collision with root package name */
    private final C0.i f4341b;

    /* renamed from: c  reason: collision with root package name */
    private final C0.i f4342c;
    private final C0.i d;

    /* renamed from: e  reason: collision with root package name */
    private final C0.i f4343e;

    /* renamed from: f  reason: collision with root package name */
    private final C0.i f4344f;

    /* renamed from: g  reason: collision with root package name */
    private final C0.i f4345g;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context != null) {
            D1.i iVar = new D1.i(context, 1);
            this.f4341b = iVar;
            bcVar = bb.f4284a;
            C0.g b3 = C0.g.b(bcVar);
            this.f4342c = b3;
            oVar = n.f4332a;
            au auVar = new au(iVar, oVar);
            this.d = auVar;
            oVar2 = n.f4332a;
            C0.g b4 = C0.g.b(new bp(iVar, b3, auVar, oVar2));
            this.f4343e = b4;
            C0.g b5 = C0.g.b(new bu(b4));
            this.f4344f = b5;
            this.f4345g = C0.g.b(new ba(b4, b5));
            return;
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f4345g.a();
    }
}
