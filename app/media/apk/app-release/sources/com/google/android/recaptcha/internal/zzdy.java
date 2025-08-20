package com.google.android.recaptcha.internal;

import B2.E;
import j2.i;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.l;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
final class zzdy extends h implements l {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzec zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdy(long j3, zzec zzecVar, InterfaceC0625d interfaceC0625d) {
        super(1, interfaceC0625d);
        this.zzb = j3;
        this.zzc = zzecVar;
    }

    @Override // n2.a
    public final InterfaceC0625d create(InterfaceC0625d interfaceC0625d) {
        return new zzdy(this.zzb, this.zzc, interfaceC0625d);
    }

    @Override // u2.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzdy) create((InterfaceC0625d) obj)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        int i3 = this.zza;
        AbstractC0832d.B(obj);
        if (i3 == 0) {
            long j3 = this.zzb;
            zzdx zzdxVar = new zzdx(this.zzc, null);
            this.zza = 1;
            if (E.x(j3, zzdxVar, this) == enumC0635a) {
                return enumC0635a;
            }
        }
        return i.f5311a;
    }
}
