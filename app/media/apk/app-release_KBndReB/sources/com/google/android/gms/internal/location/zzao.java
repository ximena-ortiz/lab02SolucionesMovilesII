package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.o;
/* loaded from: classes.dex */
final class zzao extends zzat {
    final /* synthetic */ PendingIntent zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzao(zzau zzauVar, o oVar, PendingIntent pendingIntent) {
        super(oVar);
        this.zza = pendingIntent;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0418e
    public final /* bridge */ /* synthetic */ void doExecute(b bVar) {
        ((zzda) bVar).zzD(this.zza, zzau.zza(this), null);
    }
}
