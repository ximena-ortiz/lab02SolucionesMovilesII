package com.google.android.recaptcha.internal;

import B2.C;
import j2.i;
import java.util.List;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
final class zzr extends h implements p {
    int zza;
    final /* synthetic */ zzy zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ List zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzy zzyVar, String str, List list, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.zzb = zzyVar;
        this.zzc = str;
        this.zzd = list;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        return new zzr(this.zzb, this.zzc, this.zzd, interfaceC0625d);
    }

    @Override // u2.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        int i3 = this.zza;
        AbstractC0832d.B(obj);
        if (i3 == 0) {
            zzy zzyVar = this.zzb;
            String str = this.zzc;
            this.zza = 1;
            obj = zzyVar.zzc(str, this);
            if (obj == enumC0635a) {
                return enumC0635a;
            }
        }
        this.zzd.add((zzaa) obj);
        return i.f5311a;
    }
}
