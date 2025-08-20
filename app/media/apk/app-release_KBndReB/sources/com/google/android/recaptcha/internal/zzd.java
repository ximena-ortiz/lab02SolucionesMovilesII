package com.google.android.recaptcha.internal;

import B2.C;
import j2.f;
import j2.i;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzd extends h implements p {
    int zza;
    final /* synthetic */ zze zzb;
    final /* synthetic */ zzsc zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(zze zzeVar, zzsc zzscVar, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.zzb = zzeVar;
        this.zzc = zzscVar;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        return new zzd(this.zzb, this.zzc, interfaceC0625d);
    }

    @Override // u2.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzd) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        int i3 = this.zza;
        AbstractC0832d.B(obj);
        if (i3 != 0) {
            zzh = ((f) obj).f5306a;
        } else {
            zze zzeVar = this.zzb;
            zzsc zzscVar = this.zzc;
            this.zza = 1;
            zzh = zzeVar.zzh(zzscVar, this);
            if (zzh == enumC0635a) {
                return enumC0635a;
            }
        }
        return new f(zzh);
    }
}
