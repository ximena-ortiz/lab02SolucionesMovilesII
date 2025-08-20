package com.google.android.recaptcha.internal;

import B2.C0027s;
import B2.r;
import j2.i;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.l;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
final class zzea extends h implements l {
    Object zza;
    int zzb;
    final /* synthetic */ zzec zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ r zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzea(zzec zzecVar, long j3, r rVar, InterfaceC0625d interfaceC0625d) {
        super(1, interfaceC0625d);
        this.zzc = zzecVar;
        this.zzd = j3;
        this.zze = rVar;
    }

    @Override // n2.a
    public final InterfaceC0625d create(InterfaceC0625d interfaceC0625d) {
        return new zzea(this.zzc, this.zzd, this.zze, interfaceC0625d);
    }

    @Override // u2.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzea) create((InterfaceC0625d) obj)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        zzek zzekVar;
        zzen zzenVar;
        zzbd e3;
        zzdt zzdtVar;
        zzen zzenVar2;
        zzdt zzdtVar2;
        zzcj zzcjVar;
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        int i3 = this.zzb;
        if (i3 != 0) {
            if (i3 != 1) {
                zzenVar = (zzen) this.zza;
                try {
                    AbstractC0832d.B(obj);
                    zzenVar.zza();
                    zzec zzecVar = this.zzc;
                    zzcjVar = zzcm.zzb;
                    zzecVar.zzf = zzcjVar;
                    return Boolean.valueOf(((C0027s) this.zze).B(i.f5311a));
                } catch (zzbd e4) {
                    e3 = e4;
                    this.zzc.zzd = e3;
                    zzenVar.zzb(e3);
                    throw e3;
                }
            }
            zzenVar2 = (zzen) this.zza;
            try {
                AbstractC0832d.B(obj);
            } catch (zzbd e5) {
                e3 = e5;
                zzenVar = zzenVar2;
                this.zzc.zzd = e3;
                zzenVar.zzb(e3);
                throw e3;
            }
        } else {
            AbstractC0832d.B(obj);
            zzekVar = this.zzc.zzb;
            zzen zzf = zzekVar.zzf(41);
            try {
                zzdtVar = this.zzc.zza;
                long j3 = this.zzd;
                this.zza = zzf;
                this.zzb = 1;
                Object zzo = zzdtVar.zzo(j3, this);
                if (zzo != enumC0635a) {
                    zzenVar2 = zzf;
                    obj = zzo;
                }
                return enumC0635a;
            } catch (zzbd e6) {
                zzenVar = zzf;
                e3 = e6;
                this.zzc.zzd = e3;
                zzenVar.zzb(e3);
                throw e3;
            }
        }
        zzsc zzscVar = (zzsc) obj;
        this.zzc.zze = zzscVar;
        zzdtVar2 = this.zzc.zza;
        long j4 = this.zzd;
        this.zza = zzenVar2;
        this.zzb = 2;
        if (zzdtVar2.zzn(zzscVar, j4, this) != enumC0635a) {
            zzenVar = zzenVar2;
            zzenVar.zza();
            zzec zzecVar2 = this.zzc;
            zzcjVar = zzcm.zzb;
            zzecVar2.zzf = zzcjVar;
            return Boolean.valueOf(((C0027s) this.zze).B(i.f5311a));
        }
        return enumC0635a;
    }
}
