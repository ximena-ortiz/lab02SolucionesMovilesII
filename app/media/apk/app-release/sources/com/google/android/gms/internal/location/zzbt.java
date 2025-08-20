package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.o;
import java.util.List;
/* loaded from: classes.dex */
final class zzbt extends zzbu {
    final /* synthetic */ List zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbt(zzbv zzbvVar, o oVar, List list) {
        super(oVar);
        this.zza = list;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0418e
    public final /* bridge */ /* synthetic */ void doExecute(b bVar) {
        ((zzda) bVar).zzy(this.zza, zzbv.zza(this));
    }
}
