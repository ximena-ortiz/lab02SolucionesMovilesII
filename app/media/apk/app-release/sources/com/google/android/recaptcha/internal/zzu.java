package com.google.android.recaptcha.internal;

import B2.C;
import j2.f;
import j2.i;
import java.util.Iterator;
import java.util.List;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzu extends h implements p {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzsc zzd;
    final /* synthetic */ zzv zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzu(zzsc zzscVar, zzv zzvVar, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.zzd = zzscVar;
        this.zze = zzvVar;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        return new zzu(this.zzd, this.zze, interfaceC0625d);
    }

    @Override // u2.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzu) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        zzse zzj;
        List list;
        Iterator it;
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        if (this.zzc != 0) {
            it = (Iterator) this.zzb;
            zzj = (zzse) this.zza;
            AbstractC0832d.B(obj);
        } else {
            AbstractC0832d.B(obj);
            if (!this.zzd.zzS()) {
                return new f(AbstractC0832d.n(new zzbd(zzbb.zzb, zzba.zzab, null)));
            }
            zzj = this.zzd.zzj();
            if (zzj.zzi().zzd() != 0) {
                this.zze.zzc = zzj.zzi();
                list = this.zze.zzb;
                it = list.iterator();
            } else {
                return new f(AbstractC0832d.n(new zzbd(zzbb.zzb, zzba.zzab, null)));
            }
        }
        while (it.hasNext()) {
            this.zza = zzj;
            this.zzb = it;
            this.zzc = 1;
            if (((zzy) it.next()).zzd(zzj, this) == enumC0635a) {
                return enumC0635a;
            }
        }
        return new f(i.f5311a);
    }
}
