package com.google.android.recaptcha.internal;

import android.app.Application;
import kotlin.jvm.internal.j;
import u2.a;
/* loaded from: classes.dex */
public final class zzdq extends j implements a {
    public static final zzdq zza = new zzdq();

    public zzdq() {
        super(0);
    }

    @Override // u2.a
    public final Object invoke() {
        int i3 = zzav.zza;
        Object zzb = zzau.zza().zzb(735120228);
        if (zzb != null) {
            return (Application) zzb;
        }
        throw new zzbd(zzbb.zzb, zzba.zzax, null);
    }
}
