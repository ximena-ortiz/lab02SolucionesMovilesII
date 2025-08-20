package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC0418e;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.s;
import v0.n;
/* loaded from: classes.dex */
abstract class zzcb extends AbstractC0418e {
    public zzcb(o oVar) {
        super(zzbp.zzb, oVar);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ s createFailedResult(Status status) {
        return new n(status, null);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.internal.InterfaceC0419f
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        setResult((zzcb) ((s) obj));
    }
}
