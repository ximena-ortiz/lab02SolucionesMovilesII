package com.google.android.recaptcha.internal;

import B2.C;
import B2.E;
import j2.i;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
/* loaded from: classes.dex */
public final class zzft implements zzfo {
    private final C zza;
    private final zzgf zzb;
    private final zzhx zzc;
    private final Map zzd;

    public zzft(C c3, zzgf zzgfVar, zzhx zzhxVar, Map map) {
        this.zza = c3;
        this.zzb = zzgfVar;
        this.zzc = zzhxVar;
        this.zzd = map;
    }

    public static final /* synthetic */ void zzf(zzft zzftVar, zzuf zzufVar, zzgd zzgdVar) {
        zzjh zzb = zzjh.zzb();
        int zza = zzgdVar.zza();
        zzgx zzgxVar = (zzgx) zzftVar.zzd.get(Integer.valueOf(zzufVar.zzf()));
        if (zzgxVar != null) {
            int zzg = zzufVar.zzg();
            zzue[] zzueVarArr = (zzue[]) zzufVar.zzj().toArray(new zzue[0]);
            zzgxVar.zza(zzg, zzgdVar, (zzue[]) Arrays.copyOf(zzueVarArr, zzueVarArr.length));
            if (zza == zzgdVar.zza()) {
                zzgdVar.zzg(zzgdVar.zza() + 1);
            }
            zzb.zzf();
            long zza2 = zzb.zza(TimeUnit.MICROSECONDS);
            int i3 = zzbk.zza;
            int zzk = zzufVar.zzk();
            if (zzk != 1) {
                zzbk.zza(zzk - 2, zza2);
                return;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        throw new zzce(5, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzg(List list, zzgd zzgdVar, InterfaceC0625d interfaceC0625d) {
        Object e3 = E.e(new zzfq(zzgdVar, list, this, null), interfaceC0625d);
        if (e3 == EnumC0635a.f5431a) {
            return e3;
        }
        return i.f5311a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzh(Exception exc, zzgd zzgdVar, InterfaceC0625d interfaceC0625d) {
        Object e3 = E.e(new zzfr(exc, zzgdVar, this, null), interfaceC0625d);
        if (e3 == EnumC0635a.f5431a) {
            return e3;
        }
        return i.f5311a;
    }

    @Override // com.google.android.recaptcha.internal.zzfo
    public final void zza(String str) {
        E.p(this.zza, new zzfs(new zzgd(this.zzb), this, str, null));
    }
}
