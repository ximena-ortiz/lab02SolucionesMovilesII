package com.google.android.recaptcha.internal;

import B2.C;
import B2.E;
import B2.H;
import j2.e;
import j2.f;
import j2.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzh extends h implements p {
    int zza;
    final /* synthetic */ zzl zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzh(zzl zzlVar, String str, long j3, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.zzb = zzlVar;
        this.zzc = str;
        this.zzd = j3;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        zzh zzhVar = new zzh(this.zzb, this.zzc, this.zzd, interfaceC0625d);
        zzhVar.zze = obj;
        return zzhVar;
    }

    @Override // u2.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzh) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        zzek zzekVar;
        zzen zzenVar;
        zzen zzenVar2;
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        if (this.zza != 0) {
            zzenVar2 = (zzen) this.zze;
            AbstractC0832d.B(obj);
        } else {
            AbstractC0832d.B(obj);
            C c3 = (C) this.zze;
            zzekVar = this.zzb.zzb;
            if (zzekVar != null) {
                zzekVar.zzc(this.zzc);
                zzenVar = zzekVar.zzf(31);
            } else {
                zzenVar = null;
            }
            ArrayList arrayList = new ArrayList();
            for (zze zzeVar : this.zzb.zzd()) {
                if (zzeVar.zzl()) {
                    arrayList.add(E.c(c3, new zzg(zzeVar, this.zzc, this.zzd, null)));
                }
            }
            H[] hArr = (H[]) arrayList.toArray(new H[0]);
            this.zze = zzenVar;
            this.zza = 1;
            obj = E.d((H[]) Arrays.copyOf(hArr, hArr.length), this);
            if (obj != enumC0635a) {
                zzenVar2 = zzenVar;
            } else {
                return enumC0635a;
            }
        }
        String str = this.zzc;
        zzsh zzf = zzsi.zzf();
        zzf.zze(str);
        for (f fVar : (List) obj) {
            Object obj2 = fVar.f5306a;
            if (!(obj2 instanceof e)) {
                zzf.zzh((zzsi) obj2);
            }
        }
        zzsi zzsiVar = (zzsi) zzf.zzk();
        if (zzenVar2 != null) {
            zzenVar2.zza();
        }
        return zzsiVar;
    }
}
