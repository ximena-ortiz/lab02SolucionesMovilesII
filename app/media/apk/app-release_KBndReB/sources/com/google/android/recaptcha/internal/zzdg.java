package com.google.android.recaptcha.internal;

import B2.C;
import B2.C0;
import B2.E;
import j2.i;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzdg extends h implements p {
    Object zza;
    int zzb;
    final /* synthetic */ zzdt zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzsp zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdg(zzdt zzdtVar, String str, long j3, zzsp zzspVar, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.zzc = zzdtVar;
        this.zzd = str;
        this.zze = j3;
        this.zzf = zzspVar;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        return new zzdg(this.zzc, this.zzd, this.zze, this.zzf, interfaceC0625d);
    }

    @Override // u2.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdg) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        zzek zzu;
        zzen zzenVar;
        Exception e3;
        zzbd e4;
        C0 e5;
        zzbd zzs;
        zzbd zzs2;
        zzbd zzs3;
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        if (this.zzb != 0) {
            zzenVar = (zzen) this.zza;
            try {
                AbstractC0832d.B(obj);
            } catch (C0 e6) {
                e5 = e6;
                zzs3 = this.zzc.zzs(e5, new zzbd(zzbb.zzc, zzba.zzb, e5.getMessage()));
                zzenVar.zzb(zzs3);
                throw zzs3;
            } catch (zzbd e7) {
                e4 = e7;
                zzs2 = this.zzc.zzs(e4, e4);
                zzenVar.zzb(zzs2);
                throw zzs2;
            } catch (Exception e8) {
                e3 = e8;
                zzs = this.zzc.zzs(e3, new zzbd(zzbb.zzc, zzba.zzZ, e3.getMessage()));
                zzenVar.zzb(zzs);
                throw zzs;
            }
        } else {
            AbstractC0832d.B(obj);
            zzu = this.zzc.zzu(this.zzd);
            zzen zzf = zzu.zzf(28);
            try {
                long j3 = this.zze;
                zzdf zzdfVar = new zzdf(this.zzc, this.zzf, zzf, null);
                this.zza = zzf;
                this.zzb = 1;
                Object x3 = E.x(j3, zzdfVar, this);
                if (x3 != enumC0635a) {
                    zzenVar = zzf;
                    obj = x3;
                } else {
                    return enumC0635a;
                }
            } catch (C0 e9) {
                zzenVar = zzf;
                e5 = e9;
                zzs3 = this.zzc.zzs(e5, new zzbd(zzbb.zzc, zzba.zzb, e5.getMessage()));
                zzenVar.zzb(zzs3);
                throw zzs3;
            } catch (zzbd e10) {
                zzenVar = zzf;
                e4 = e10;
                zzs2 = this.zzc.zzs(e4, e4);
                zzenVar.zzb(zzs2);
                throw zzs2;
            } catch (Exception e11) {
                zzenVar = zzf;
                e3 = e11;
                zzs = this.zzc.zzs(e3, new zzbd(zzbb.zzc, zzba.zzZ, e3.getMessage()));
                zzenVar.zzb(zzs);
                throw zzs;
            }
        }
        return (zzsr) obj;
    }
}
