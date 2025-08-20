package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.internal.C0429p;
import com.google.android.gms.common.api.o;
import com.google.android.gms.location.LocationRequest;
/* loaded from: classes.dex */
final class zzal extends zzat {
    final /* synthetic */ C0429p zza;
    final /* synthetic */ LocationRequest zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzal(zzau zzauVar, o oVar, C0429p c0429p, LocationRequest locationRequest) {
        super(oVar);
        this.zza = c0429p;
        this.zzb = locationRequest;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0418e
    public final /* bridge */ /* synthetic */ void doExecute(b bVar) {
        ((zzda) bVar).zzu(new zzas(this.zza), this.zzb, zzau.zza(this));
    }
}
