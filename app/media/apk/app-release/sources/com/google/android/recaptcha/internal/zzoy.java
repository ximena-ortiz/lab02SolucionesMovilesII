package com.google.android.recaptcha.internal;

import W0.z;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzoy {
    public static final /* synthetic */ int zza = 0;
    private static final zzpl zzb;

    static {
        int i3 = zzos.zza;
        zzb = new zzpn();
    }

    public static void zzA(int i3, List list, zzpy zzpyVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzpyVar.zzA(i3, list, z3);
        }
    }

    public static void zzB(int i3, List list, zzpy zzpyVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzpyVar.zzC(i3, list, z3);
        }
    }

    public static void zzC(int i3, List list, zzpy zzpyVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzpyVar.zzE(i3, list, z3);
        }
    }

    public static void zzD(int i3, List list, zzpy zzpyVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzpyVar.zzJ(i3, list, z3);
        }
    }

    public static void zzE(int i3, List list, zzpy zzpyVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzpyVar.zzL(i3, list, z3);
        }
    }

    public static boolean zzF(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }

    public static int zza(List list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzne) {
            zzne zzneVar = (zzne) list;
            i3 = 0;
            while (i4 < size) {
                i3 += zzln.zzB(zzneVar.zze(i4));
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                i3 += zzln.zzB(((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
        return i3;
    }

    public static int zzb(int i3, List list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzln.zzA(i3 << 3) + 4) * size;
    }

    public static int zzc(List list) {
        return list.size() * 4;
    }

    public static int zzd(int i3, List list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzln.zzA(i3 << 3) + 8) * size;
    }

    public static int zze(List list) {
        return list.size() * 8;
    }

    public static int zzf(List list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzne) {
            zzne zzneVar = (zzne) list;
            i3 = 0;
            while (i4 < size) {
                i3 += zzln.zzB(zzneVar.zze(i4));
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                i3 += zzln.zzB(((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
        return i3;
    }

    public static int zzg(List list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zznx) {
            zznx zznxVar = (zznx) list;
            i3 = 0;
            while (i4 < size) {
                i3 += zzln.zzB(zznxVar.zze(i4));
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                i3 += zzln.zzB(((Long) list.get(i4)).longValue());
                i4++;
            }
        }
        return i3;
    }

    public static int zzh(int i3, Object obj, zzow zzowVar) {
        int i4 = i3 << 3;
        if (obj instanceof zznt) {
            int zzA = zzln.zzA(i4);
            int zza2 = ((zznt) obj).zza();
            return z.c(zza2, zza2, zzA);
        }
        return zzln.zzy((zzoi) obj, zzowVar) + zzln.zzA(i4);
    }

    public static int zzi(List list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzne) {
            zzne zzneVar = (zzne) list;
            i3 = 0;
            while (i4 < size) {
                int zze = zzneVar.zze(i4);
                i3 += zzln.zzA((zze >> 31) ^ (zze + zze));
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                int intValue = ((Integer) list.get(i4)).intValue();
                i3 += zzln.zzA((intValue >> 31) ^ (intValue + intValue));
                i4++;
            }
        }
        return i3;
    }

    public static int zzj(List list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zznx) {
            zznx zznxVar = (zznx) list;
            i3 = 0;
            while (i4 < size) {
                long zze = zznxVar.zze(i4);
                i3 += zzln.zzB((zze >> 63) ^ (zze + zze));
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                long longValue = ((Long) list.get(i4)).longValue();
                i3 += zzln.zzB((longValue >> 63) ^ (longValue + longValue));
                i4++;
            }
        }
        return i3;
    }

    public static int zzk(List list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzne) {
            zzne zzneVar = (zzne) list;
            i3 = 0;
            while (i4 < size) {
                i3 += zzln.zzA(zzneVar.zze(i4));
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                i3 += zzln.zzA(((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
        return i3;
    }

    public static int zzl(List list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zznx) {
            zznx zznxVar = (zznx) list;
            i3 = 0;
            while (i4 < size) {
                i3 += zzln.zzB(zznxVar.zze(i4));
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                i3 += zzln.zzB(((Long) list.get(i4)).longValue());
                i4++;
            }
        }
        return i3;
    }

    public static zzpl zzm() {
        return zzb;
    }

    public static Object zzn(Object obj, int i3, List list, zznh zznhVar, Object obj2, zzpl zzplVar) {
        if (zznhVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                Integer num = (Integer) list.get(i5);
                int intValue = num.intValue();
                if (zznhVar.zza(intValue)) {
                    if (i5 != i4) {
                        list.set(i4, num);
                    }
                    i4++;
                } else {
                    obj2 = zzo(obj, i3, intValue, obj2, zzplVar);
                }
            }
            if (i4 != size) {
                list.subList(i4, size).clear();
                return obj2;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = ((Integer) it.next()).intValue();
                if (!zznhVar.zza(intValue2)) {
                    obj2 = zzo(obj, i3, intValue2, obj2, zzplVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    public static Object zzo(Object obj, int i3, int i4, Object obj2, zzpl zzplVar) {
        if (obj2 == null) {
            obj2 = zzplVar.zza(obj);
        }
        zzplVar.zzh(obj2, i3, i4);
        return obj2;
    }

    public static void zzp(zzmp zzmpVar, Object obj, Object obj2) {
        zzmt zzmtVar = ((zzna) obj2).zzb;
        if (!zzmtVar.zza.isEmpty()) {
            ((zzna) obj).zzi().zzh(zzmtVar);
        }
    }

    public static void zzq(zzpl zzplVar, Object obj, Object obj2) {
        zznd zzndVar = (zznd) obj;
        zzpm zzpmVar = zzndVar.zzc;
        zzpm zzpmVar2 = ((zznd) obj2).zzc;
        if (!zzpm.zzc().equals(zzpmVar2)) {
            if (zzpm.zzc().equals(zzpmVar)) {
                zzpmVar = zzpm.zze(zzpmVar, zzpmVar2);
            } else {
                zzpmVar.zzd(zzpmVar2);
            }
        }
        zzndVar.zzc = zzpmVar;
    }

    public static void zzr(int i3, List list, zzpy zzpyVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzpyVar.zzc(i3, list, z3);
        }
    }

    public static void zzs(int i3, List list, zzpy zzpyVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzpyVar.zzg(i3, list, z3);
        }
    }

    public static void zzt(int i3, List list, zzpy zzpyVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzpyVar.zzj(i3, list, z3);
        }
    }

    public static void zzu(int i3, List list, zzpy zzpyVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzpyVar.zzl(i3, list, z3);
        }
    }

    public static void zzv(int i3, List list, zzpy zzpyVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzpyVar.zzn(i3, list, z3);
        }
    }

    public static void zzw(int i3, List list, zzpy zzpyVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzpyVar.zzp(i3, list, z3);
        }
    }

    public static void zzx(int i3, List list, zzpy zzpyVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzpyVar.zzs(i3, list, z3);
        }
    }

    public static void zzy(int i3, List list, zzpy zzpyVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzpyVar.zzu(i3, list, z3);
        }
    }

    public static void zzz(int i3, List list, zzpy zzpyVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzpyVar.zzy(i3, list, z3);
        }
    }
}
