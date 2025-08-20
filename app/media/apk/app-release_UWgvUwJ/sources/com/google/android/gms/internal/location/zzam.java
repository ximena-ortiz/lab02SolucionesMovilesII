package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.o;
import com.google.android.gms.location.LocationRequest;
/* loaded from: classes.dex */
final class zzam extends zzat {
    final /* synthetic */ PendingIntent zza;
    final /* synthetic */ LocationRequest zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzam(zzau zzauVar, o oVar, PendingIntent pendingIntent, LocationRequest locationRequest) {
        super(oVar);
        this.zza = pendingIntent;
        this.zzb = locationRequest;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0418e
    public final /* bridge */ /* synthetic */ void doExecute(b bVar) {
        ((zzda) bVar).zzw(this.zza, this.zzb, zzau.zza(this));
    }
}
