package com.google.android.gms.internal.p001authapi;

import Y.a;
import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.s;
/* renamed from: com.google.android.gms.internal.auth-api.zbg  reason: invalid package */
/* loaded from: classes.dex */
final class zbg extends zbm {
    final /* synthetic */ a zba;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zbg(zbl zblVar, o oVar, a aVar) {
        super(oVar);
        this.zba = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ s createFailedResult(Status status) {
        return new zbe(status, null);
    }

    @Override // com.google.android.gms.internal.p001authapi.zbm
    public final void zba(Context context, zbt zbtVar) {
        zbtVar.zbd(new zbf(this), this.zba);
    }
}
