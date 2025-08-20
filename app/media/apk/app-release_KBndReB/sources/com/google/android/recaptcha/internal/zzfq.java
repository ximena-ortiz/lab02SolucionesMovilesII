package com.google.android.recaptcha.internal;

import B2.B;
import B2.C;
import B2.InterfaceC0011e0;
import j2.i;
import java.util.List;
import k2.AbstractC0604g;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzfq extends h implements p {
    int zza;
    final /* synthetic */ zzgd zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzft zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfq(zzgd zzgdVar, List list, zzft zzftVar, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.zzb = zzgdVar;
        this.zzc = list;
        this.zzd = zzftVar;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        zzfq zzfqVar = new zzfq(this.zzb, this.zzc, this.zzd, interfaceC0625d);
        zzfqVar.zze = obj;
        return zzfqVar;
    }

    @Override // u2.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfq) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        boolean z3;
        Object zzh;
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        int i3 = this.zza;
        i iVar = i.f5311a;
        AbstractC0832d.B(obj);
        if (i3 == 0) {
            C c3 = (C) this.zze;
            while (true) {
                zzgd zzgdVar = this.zzb;
                if (zzgdVar.zza() < 0) {
                    break;
                }
                if (zzgdVar.zza() < this.zzc.size()) {
                    InterfaceC0011e0 interfaceC0011e0 = (InterfaceC0011e0) c3.d().get(B.f77b);
                    if (interfaceC0011e0 != null) {
                        z3 = interfaceC0011e0.isActive();
                    } else {
                        z3 = true;
                    }
                    if (!z3) {
                        break;
                    }
                    zzuf zzufVar = (zzuf) this.zzc.get(this.zzb.zza());
                    try {
                        zzft.zzf(this.zzd, zzufVar, this.zzb);
                    } catch (Exception e3) {
                        zzufVar.zzk();
                        new Integer(zzufVar.zzg());
                        AbstractC0604g.U(zzufVar.zzj(), null, null, null, new zzfp(this.zzd), 31);
                        zzft zzftVar = this.zzd;
                        zzgd zzgdVar2 = this.zzb;
                        this.zza = 1;
                        zzh = zzftVar.zzh(e3, zzgdVar2, this);
                        if (zzh == enumC0635a) {
                            return enumC0635a;
                        }
                    }
                } else {
                    break;
                }
            }
        }
        return iVar;
    }
}
