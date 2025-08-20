package com.google.android.recaptcha.internal;

import j2.f;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.c;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzir extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzja zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzir(zzja zzjaVar, InterfaceC0625d interfaceC0625d) {
        super(interfaceC0625d);
        this.zzb = zzjaVar;
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object zzh = this.zzb.zzh(null, this);
        if (zzh == EnumC0635a.f5431a) {
            return zzh;
        }
        return new f(zzh);
    }
}
