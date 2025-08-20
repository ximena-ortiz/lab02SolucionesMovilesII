package com.google.android.gms.internal.auth;

import W.c;
import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.internal.AbstractC0418e;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.s;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class zzbj extends AbstractC0418e {
    public zzbj(o oVar) {
        super(c.f1763a, oVar);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ s createFailedResult(Status status) {
        return new zzbv(status);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0418e
    public final /* bridge */ /* synthetic */ void doExecute(b bVar) {
        zzbe zzbeVar = (zzbe) bVar;
        zza(zzbeVar.getContext(), (zzbh) zzbeVar.getService());
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.internal.InterfaceC0419f
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        setResult((zzbj) ((s) obj));
    }

    public abstract void zza(Context context, zzbh zzbhVar);
}
