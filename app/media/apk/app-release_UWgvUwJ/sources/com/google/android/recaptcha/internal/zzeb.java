package com.google.android.recaptcha.internal;

import B2.C;
import B2.C0027s;
import B2.r;
import j2.i;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzeb extends h implements p {
    int zza;
    final /* synthetic */ zzec zzb;
    final /* synthetic */ r zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeb(zzec zzecVar, r rVar, long j3, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.zzb = zzecVar;
        this.zzc = rVar;
        this.zzd = j3;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        return new zzeb(this.zzb, this.zzc, this.zzd, interfaceC0625d);
    }

    @Override // u2.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeb) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        zzci zzciVar;
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        try {
            if (this.zza != 0) {
                AbstractC0832d.B(obj);
            } else {
                AbstractC0832d.B(obj);
                zzbq zzbqVar = zzbq.zza;
                zzdz zzdzVar = new zzdz(this.zzb);
                zzea zzeaVar = new zzea(this.zzb, this.zzd, this.zzc, null);
                this.zza = 1;
                obj = zzbqVar.zza(zzdzVar, 100L, 1000L, 2.0d, zzeaVar, this);
                if (obj == enumC0635a) {
                    return enumC0635a;
                }
            }
            ((Boolean) obj).getClass();
        } catch (zzbd e3) {
            zzec zzecVar = this.zzb;
            zzciVar = zzcm.zzd;
            zzecVar.zzf = zzciVar;
            ((C0027s) this.zzc).N(e3);
        }
        return i.f5311a;
    }
}
