package com.google.android.gms.internal.p001authapi;

import W.b;
import android.content.Context;
import com.google.android.gms.common.api.internal.AbstractC0418e;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.s;
/* renamed from: com.google.android.gms.internal.auth-api.zbm  reason: invalid package */
/* loaded from: classes.dex */
abstract class zbm extends AbstractC0418e {
    public zbm(o oVar) {
        super(b.f1761a, oVar);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0418e
    public final /* bridge */ /* synthetic */ void doExecute(com.google.android.gms.common.api.b bVar) {
        zbo zboVar = (zbo) bVar;
        zba(zboVar.getContext(), (zbt) zboVar.getService());
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.internal.InterfaceC0419f
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        setResult((zbm) ((s) obj));
    }

    public abstract void zba(Context context, zbt zbtVar);
}
