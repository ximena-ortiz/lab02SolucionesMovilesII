package com.google.android.recaptcha.internal;

import B2.C;
import B2.E;
import B2.H;
import j2.e;
import j2.f;
import j2.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzk extends h implements p {
    int zza;
    final /* synthetic */ zzl zzb;
    final /* synthetic */ zzek zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzsc zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzl zzlVar, zzek zzekVar, long j3, zzsc zzscVar, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.zzb = zzlVar;
        this.zzc = zzekVar;
        this.zzd = j3;
        this.zze = zzscVar;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, interfaceC0625d);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // u2.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        zzen zzenVar;
        Object obj2;
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        if (this.zza != 0) {
            zzenVar = (zzen) this.zzf;
            AbstractC0832d.B(obj);
        } else {
            AbstractC0832d.B(obj);
            C c3 = (C) this.zzf;
            this.zzb.zzb = this.zzc;
            zzek zzekVar = this.zzc;
            zzekVar.zzc(zzekVar.zzd());
            zzen zzf = zzekVar.zzf(30);
            ArrayList arrayList = new ArrayList();
            for (zze zzeVar : this.zzb.zzd()) {
                arrayList.add(E.c(c3, new zzj(zzeVar, this.zzd, this.zze, null)));
            }
            H[] hArr = (H[]) arrayList.toArray(new H[0]);
            this.zzf = zzf;
            this.zza = 1;
            obj = E.d((H[]) Arrays.copyOf(hArr, hArr.length), this);
            if (obj != enumC0635a) {
                zzenVar = zzf;
            } else {
                return enumC0635a;
            }
        }
        List<f> list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (f fVar : list) {
                if (!(fVar.f5306a instanceof e)) {
                    zzenVar.zza();
                    obj2 = i.f5311a;
                    break;
                }
            }
        }
        zzbd zzbdVar = new zzbd(zzbb.zzb, zzba.zzY, null);
        zzenVar.zzb(zzbdVar);
        obj2 = AbstractC0832d.n(zzbdVar);
        return new f(obj2);
    }
}
