package com.google.android.gms.internal.auth;

import V.d;
import V.f;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.AbstractC0418e;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.s;
/* loaded from: classes.dex */
final class zzac extends AbstractC0418e {
    final /* synthetic */ boolean zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzac(zzal zzalVar, i iVar, o oVar, boolean z3) {
        super(iVar, oVar);
        this.zza = z3;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final s createFailedResult(Status status) {
        return new zzaj(status);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0418e
    public final void doExecute(b bVar) {
        boolean z3 = this.zza;
        d dVar = (d) ((f) ((zzam) bVar).getService());
        Parcel zza = dVar.zza();
        zzc.zzc(zza, z3);
        dVar.zzc(1, zza);
        setResult((zzac) new zzaj(Status.f3927e));
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.internal.InterfaceC0419f
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        setResult((zzac) ((s) obj));
    }
}
