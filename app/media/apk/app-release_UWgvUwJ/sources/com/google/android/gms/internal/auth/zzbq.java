package com.google.android.gms.internal.auth;

import android.content.Context;
import b0.C0342a;
import com.google.android.gms.common.api.o;
/* loaded from: classes.dex */
final class zzbq extends zzbi {
    final /* synthetic */ C0342a zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbq(zzbt zzbtVar, o oVar, C0342a c0342a) {
        super(oVar);
        this.zza = c0342a;
    }

    @Override // com.google.android.gms.internal.auth.zzbi
    public final void zza(Context context, zzbh zzbhVar) {
        zzbhVar.zze(new zzbp(this), this.zza);
    }
}
