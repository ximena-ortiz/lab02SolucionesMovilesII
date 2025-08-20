package com.google.android.gms.internal.p001authapi;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.s;
/* renamed from: com.google.android.gms.internal.auth-api.zbj  reason: invalid package */
/* loaded from: classes.dex */
final class zbj extends zbm {
    public zbj(zbl zblVar, o oVar) {
        super(oVar);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ s createFailedResult(Status status) {
        return status;
    }

    @Override // com.google.android.gms.internal.p001authapi.zbm
    public final void zba(Context context, zbt zbtVar) {
        zbtVar.zbf(new zbk(this));
    }
}
