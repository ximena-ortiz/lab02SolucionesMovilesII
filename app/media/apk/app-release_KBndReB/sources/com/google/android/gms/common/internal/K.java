package com.google.android.gms.common.internal;

import e0.C0537a;
/* loaded from: classes.dex */
public final class K extends C {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ AbstractC0444f f4084g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(AbstractC0444f abstractC0444f, int i3) {
        super(abstractC0444f, i3, null);
        this.f4084g = abstractC0444f;
    }

    @Override // com.google.android.gms.common.internal.C
    public final void a(C0537a c0537a) {
        AbstractC0444f abstractC0444f = this.f4084g;
        if (abstractC0444f.enableLocalFallback() && AbstractC0444f.zzo(abstractC0444f)) {
            AbstractC0444f.zzk(abstractC0444f, 16);
            return;
        }
        abstractC0444f.zzc.a(c0537a);
        abstractC0444f.onConnectionFailed(c0537a);
    }

    @Override // com.google.android.gms.common.internal.C
    public final boolean b() {
        this.f4084g.zzc.a(C0537a.f4739e);
        return true;
    }
}
