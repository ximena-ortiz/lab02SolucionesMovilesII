package com.google.android.recaptcha.internal;

import B2.C;
import com.google.android.recaptcha.RecaptchaAction;
import j2.f;
import j2.i;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
final class zzda extends h implements p {
    int zza;
    final /* synthetic */ zzdc zzb;
    final /* synthetic */ RecaptchaAction zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzda(zzdc zzdcVar, RecaptchaAction recaptchaAction, long j3, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.zzb = zzdcVar;
        this.zzc = recaptchaAction;
        this.zzd = j3;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        return new zzda(this.zzb, this.zzc, this.zzd, interfaceC0625d);
    }

    @Override // u2.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzda) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        Object zzf;
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        int i3 = this.zza;
        AbstractC0832d.B(obj);
        if (i3 != 0) {
            zzf = ((f) obj).f5306a;
        } else {
            zzdc zzdcVar = this.zzb;
            RecaptchaAction recaptchaAction = this.zzc;
            long j3 = this.zzd;
            this.zza = 1;
            zzf = zzdcVar.zzf(recaptchaAction, j3, this);
            if (zzf == enumC0635a) {
                return enumC0635a;
            }
        }
        AbstractC0832d.B(zzf);
        return zzf;
    }
}
