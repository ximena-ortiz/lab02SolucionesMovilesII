package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.o;
import v0.C0811g;
/* loaded from: classes.dex */
final class zzbr extends zzbu {
    final /* synthetic */ C0811g zza;
    final /* synthetic */ PendingIntent zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbr(zzbv zzbvVar, o oVar, C0811g c0811g, PendingIntent pendingIntent) {
        super(oVar);
        this.zza = c0811g;
        this.zzb = pendingIntent;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0418e
    public final /* bridge */ /* synthetic */ void doExecute(b bVar) {
        ((zzda) bVar).zzq(this.zza, this.zzb, zzbv.zza(this));
    }
}
