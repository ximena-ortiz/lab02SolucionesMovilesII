package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k2.AbstractC0606i;
import n1.A0;
import n1.H0;
/* loaded from: classes.dex */
public final class zzge {
    private final Map zza = new LinkedHashMap();
    private final Set zzb = new LinkedHashSet();

    private final List zzh(List list) {
        List<zzue> list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC0606i.S(list2));
        for (zzue zzueVar : list2) {
            arrayList.add(zza(zzueVar));
        }
        return arrayList;
    }

    public final Object zza(zzue zzueVar) {
        int zzS = zzueVar.zzS();
        int i3 = zzS - 1;
        if (zzS != 0) {
            switch (i3) {
                case 0:
                    return this.zza.get(Integer.valueOf(zzueVar.zzi()));
                case 1:
                    return Boolean.valueOf(zzueVar.zzQ());
                case 2:
                    byte[] zzl = zzueVar.zzM().zzl();
                    if (zzl.length == 1) {
                        return Byte.valueOf(zzl[0]);
                    }
                    throw new zzce(4, 6, null);
                case 3:
                    String zzO = zzueVar.zzO();
                    if (zzO.length() == 1) {
                        return Character.valueOf(zzO.charAt(0));
                    }
                    throw new zzce(4, 6, null);
                case 4:
                    int zzj = zzueVar.zzj();
                    if (zzj >= -32768 && zzj <= 32767) {
                        return Short.valueOf((short) zzj);
                    }
                    throw new zzce(4, 6, null);
                case 5:
                    return Integer.valueOf(zzueVar.zzk());
                case 6:
                case 8:
                    throw new zzce(4, 6, null);
                case 7:
                    return Long.valueOf(zzueVar.zzl());
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    return Float.valueOf(zzueVar.zzg());
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    return Double.valueOf(zzueVar.zzf());
                case 11:
                    return zzueVar.zzP();
                case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    return null;
                default:
                    throw new zzce(4, 5, null);
            }
        }
        throw null;
    }

    public final Object zzb(int i3) {
        return this.zza.remove(Integer.valueOf(i3));
    }

    public final void zzc() {
        this.zza.clear();
    }

    public final void zzd(int i3, Object obj) {
        zze(173, obj);
        this.zzb.add(173);
    }

    public final void zze(int i3, Object obj) {
        this.zza.put(Integer.valueOf(i3), obj);
    }

    public final Class[] zzf(List list) {
        List<Object> zzh = zzh(list);
        ArrayList arrayList = new ArrayList(AbstractC0606i.S(zzh));
        for (Object obj : zzh) {
            arrayList.add(zzgc.zza(obj));
        }
        return (Class[]) arrayList.toArray(new Class[0]);
    }

    public final Object[] zzg(List list) {
        return zzh(list).toArray(new Object[0]);
    }
}
