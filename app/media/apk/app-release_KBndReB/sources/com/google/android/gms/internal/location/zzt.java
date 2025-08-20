package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.internal.F;
/* loaded from: classes.dex */
final class zzt extends zzv {
    final /* synthetic */ long zza;
    final /* synthetic */ PendingIntent zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzt(zzw zzwVar, o oVar, long j3, PendingIntent pendingIntent) {
        super(oVar);
        this.zza = j3;
        this.zzb = pendingIntent;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0418e
    public final /* bridge */ /* synthetic */ void doExecute(b bVar) {
        boolean z3;
        zzf zzfVar = (zzf) bVar;
        long j3 = this.zza;
        PendingIntent pendingIntent = this.zzb;
        F.h(pendingIntent);
        if (j3 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.a("detectionIntervalMillis must be >= 0", z3);
        ((zzo) zzfVar.getService()).zzr(j3, true, pendingIntent);
        setResult((zzt) Status.f3927e);
    }
}
