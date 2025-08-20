package com.google.android.recaptcha.internal;

import l2.InterfaceC0625d;
import n2.c;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzix extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzja zzb;
    int zzc;
    zzja zzd;
    String zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzix(zzja zzjaVar, InterfaceC0625d interfaceC0625d) {
        super(interfaceC0625d);
        this.zzb = zzjaVar;
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        Object zzG;
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        zzG = this.zzb.zzG(null, this);
        return zzG;
    }
}
