package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.internal.F;
import v0.l;
/* loaded from: classes.dex */
final class zzca extends zzcb {
    final /* synthetic */ l zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzca(zzcc zzccVar, o oVar, l lVar, String str) {
        super(oVar);
        this.zza = lVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0418e
    public final /* synthetic */ void doExecute(b bVar) {
        boolean z3;
        zzda zzdaVar = (zzda) bVar;
        l lVar = this.zza;
        if (lVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.a("locationSettingsRequest can't be null", z3);
        ((zzo) zzdaVar.getService()).zzh(lVar, new zzcr(this), null);
    }
}
