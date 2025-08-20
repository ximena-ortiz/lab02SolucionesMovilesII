package com.google.android.recaptcha.internal;

import j2.f;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.c;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzcy extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdc zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcy(zzdc zzdcVar, InterfaceC0625d interfaceC0625d) {
        super(interfaceC0625d);
        this.zzb = zzdcVar;
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        Object zzf;
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        zzf = this.zzb.zzf(null, 0L, this);
        if (zzf == EnumC0635a.f5431a) {
            return zzf;
        }
        return new f(zzf);
    }
}
