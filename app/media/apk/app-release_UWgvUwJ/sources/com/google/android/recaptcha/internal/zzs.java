package com.google.android.recaptcha.internal;

import B2.C;
import B2.E;
import B2.InterfaceC0011e0;
import j2.f;
import j2.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzs extends h implements p {
    int zza;
    final /* synthetic */ zzv zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzv zzvVar, String str, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.zzb = zzvVar;
        this.zzc = str;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        zzs zzsVar = new zzs(this.zzb, this.zzc, interfaceC0625d);
        zzsVar.zzd = obj;
        return zzsVar;
    }

    @Override // u2.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzs) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        zzsi zzq;
        List list;
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        int i3 = this.zza;
        AbstractC0832d.B(obj);
        if (i3 == 0) {
            C c3 = (C) this.zzd;
            ArrayList arrayList = new ArrayList();
            zzv zzvVar = this.zzb;
            zzvVar.zzo().put(this.zzc, arrayList);
            ArrayList arrayList2 = new ArrayList();
            list = this.zzb.zzb;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (((zzy) obj2).zzf()) {
                    arrayList3.add(obj2);
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList2.add(E.p(c3, new zzr((zzy) it.next(), this.zzc, arrayList, null)));
            }
            InterfaceC0011e0[] interfaceC0011e0Arr = (InterfaceC0011e0[]) arrayList2.toArray(new InterfaceC0011e0[0]);
            this.zza = 1;
            if (E.o((InterfaceC0011e0[]) Arrays.copyOf(interfaceC0011e0Arr, interfaceC0011e0Arr.length), this) == enumC0635a) {
                return enumC0635a;
            }
        }
        zzq = this.zzb.zzq(this.zzc);
        return new f(zzq);
    }
}
