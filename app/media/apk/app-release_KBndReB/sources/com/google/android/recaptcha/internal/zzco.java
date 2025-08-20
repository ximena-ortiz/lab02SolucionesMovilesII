package com.google.android.recaptcha.internal;

import B2.C;
import android.app.Application;
import j2.i;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzco extends h implements p {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzco(Application application, String str, long j3, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.zzb = application;
        this.zzc = str;
        this.zzd = j3;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        return new zzco(this.zzb, this.zzc, this.zzd, interfaceC0625d);
    }

    @Override // u2.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzco) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        int i3 = this.zza;
        AbstractC0832d.B(obj);
        if (i3 == 0) {
            Application application = this.zzb;
            String str = this.zzc;
            long j3 = this.zzd;
            this.zza = 1;
            obj = zzcq.zzb(application, str, j3, this);
            if (obj == enumC0635a) {
                return enumC0635a;
            }
        }
        return obj;
    }
}
