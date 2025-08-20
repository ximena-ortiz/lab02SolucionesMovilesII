package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.List;
import k2.AbstractC0603f;
import k2.AbstractC0606i;
/* loaded from: classes.dex */
public final class zzgn implements zzgx {
    public static final zzgn zza = new zzgn();

    private zzgn() {
    }

    private static final boolean zzb(List list) {
        List<zzue> list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC0606i.S(list2));
        for (zzue zzueVar : list2) {
            arrayList.add(Boolean.valueOf(zzueVar.zzR()));
        }
        if (!arrayList.contains(Boolean.FALSE)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int i3, zzgd zzgdVar, zzue... zzueVarArr) {
        if (zzb(AbstractC0603f.S(zzueVarArr))) {
            for (zzue zzueVar : zzueVarArr) {
                zzgdVar.zzc().zzb(zzueVar.zzi());
            }
            return;
        }
        throw new zzce(4, 5, null);
    }
}
