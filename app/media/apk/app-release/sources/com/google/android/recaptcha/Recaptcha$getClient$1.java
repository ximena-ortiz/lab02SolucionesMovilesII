package com.google.android.recaptcha;

import j2.f;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.c;
/* loaded from: classes.dex */
public final class Recaptcha$getClient$1 extends c {
    /* synthetic */ Object zza;
    final /* synthetic */ Recaptcha zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recaptcha$getClient$1(Recaptcha recaptcha, InterfaceC0625d interfaceC0625d) {
        super(interfaceC0625d);
        this.zzb = recaptcha;
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object m2getClientBWLJW6A = this.zzb.m2getClientBWLJW6A(null, null, 0L, this);
        if (m2getClientBWLJW6A == EnumC0635a.f5431a) {
            return m2getClientBWLJW6A;
        }
        return new f(m2getClientBWLJW6A);
    }
}
