package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzame  reason: invalid package */
/* loaded from: classes.dex */
public final class zzame {
    private static final zzamv<?, ?> zza = new zzamx();

    public static int zza(int i3, List<?> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzajo.zza(i3, true) * size;
    }

    public static int zzb(int i3, List<Integer> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzajo.zzg(i3) * size) + zzb(list);
    }

    public static int zzc(int i3, List<?> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzajo.zzb(i3, 0) * size;
    }

    public static int zzd(int i3, List<?> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzajo.zza(i3, 0L) * size;
    }

    public static int zze(int i3, List<Integer> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzajo.zzg(i3) * size) + zze(list);
    }

    public static int zzf(int i3, List<Long> list, boolean z3) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzajo.zzg(i3) * list.size()) + zzf(list);
    }

    public static int zzg(int i3, List<Integer> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzajo.zzg(i3) * size) + zzg(list);
    }

    public static int zzh(int i3, List<Long> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzajo.zzg(i3) * size) + zzh(list);
    }

    public static int zzi(int i3, List<Integer> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzajo.zzg(i3) * size) + zzi(list);
    }

    public static int zzj(int i3, List<Long> list, boolean z3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzajo.zzg(i3) * size) + zzj(list);
    }

    public static void zzk(int i3, List<Integer> list, zzanm zzanmVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzanmVar.zzk(i3, list, z3);
        }
    }

    public static void zzl(int i3, List<Long> list, zzanm zzanmVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzanmVar.zzl(i3, list, z3);
        }
    }

    public static void zzm(int i3, List<Integer> list, zzanm zzanmVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzanmVar.zzm(i3, list, z3);
        }
    }

    public static void zzn(int i3, List<Long> list, zzanm zzanmVar, boolean z3) {
        if (list != null && !list.isEmpty()) {
            zzanmVar.zzn(i3, list, z3);
        }
    }

    public static int zza(List<?> list) {
        return list.size();
    }

    public static int zzc(List<?> list) {
        return list.size() << 2;
    }

    public static int zzd(List<?> list) {
        return list.size() << 3;
    }

    public static int zza(int i3, List<zzaiw> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzg = zzajo.zzg(i3) * size;
        for (int i4 = 0; i4 < list.size(); i4++) {
            zzg += zzajo.zza(list.get(i4));
        }
        return zzg;
    }

    public static int zzb(List<Integer> list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzakj) {
            zzakj zzakjVar = (zzakj) list;
            i3 = 0;
            while (i4 < size) {
                i3 += zzajo.zza(zzakjVar.zzb(i4));
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                i3 += zzajo.zza(list.get(i4).intValue());
                i4++;
            }
        }
        return i3;
    }

    public static void zzc(int i3, List<Integer> list, zzanm zzanmVar, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanmVar.zzc(i3, list, z3);
    }

    public static void zzd(int i3, List<Integer> list, zzanm zzanmVar, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanmVar.zzd(i3, list, z3);
    }

    public static int zze(List<Integer> list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzakj) {
            zzakj zzakjVar = (zzakj) list;
            i3 = 0;
            while (i4 < size) {
                i3 += zzajo.zzc(zzakjVar.zzb(i4));
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                i3 += zzajo.zzc(list.get(i4).intValue());
                i4++;
            }
        }
        return i3;
    }

    public static int zzf(List<Long> list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzaky) {
            zzaky zzakyVar = (zzaky) list;
            i3 = 0;
            while (i4 < size) {
                i3 += zzajo.zzb(zzakyVar.zzb(i4));
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                i3 += zzajo.zzb(list.get(i4).longValue());
                i4++;
            }
        }
        return i3;
    }

    public static int zzg(List<Integer> list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzakj) {
            zzakj zzakjVar = (zzakj) list;
            i3 = 0;
            while (i4 < size) {
                i3 += zzajo.zzf(zzakjVar.zzb(i4));
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                i3 += zzajo.zzf(list.get(i4).intValue());
                i4++;
            }
        }
        return i3;
    }

    public static int zzh(List<Long> list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzaky) {
            zzaky zzakyVar = (zzaky) list;
            i3 = 0;
            while (i4 < size) {
                i3 += zzajo.zzd(zzakyVar.zzb(i4));
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                i3 += zzajo.zzd(list.get(i4).longValue());
                i4++;
            }
        }
        return i3;
    }

    public static int zzi(List<Integer> list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzakj) {
            zzakj zzakjVar = (zzakj) list;
            i3 = 0;
            while (i4 < size) {
                i3 += zzajo.zzh(zzakjVar.zzb(i4));
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                i3 += zzajo.zzh(list.get(i4).intValue());
                i4++;
            }
        }
        return i3;
    }

    public static int zzj(List<Long> list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzaky) {
            zzaky zzakyVar = (zzaky) list;
            i3 = 0;
            while (i4 < size) {
                i3 += zzajo.zze(zzakyVar.zzb(i4));
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                i3 += zzajo.zze(list.get(i4).longValue());
                i4++;
            }
        }
        return i3;
    }

    public static int zza(int i3, List<zzaln> list, zzamc<?> zzamcVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            i4 += zzajo.zza(i3, list.get(i5), zzamcVar);
        }
        return i4;
    }

    public static int zzb(int i3, List<?> list, zzamc<?> zzamcVar) {
        int zza2;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzg = zzajo.zzg(i3) * size;
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = list.get(i4);
            if (obj instanceof zzakv) {
                zza2 = zzajo.zza((zzakv) obj);
            } else {
                zza2 = zzajo.zza((zzaln) obj, zzamcVar);
            }
            zzg = zza2 + zzg;
        }
        return zzg;
    }

    public static void zze(int i3, List<Long> list, zzanm zzanmVar, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanmVar.zze(i3, list, z3);
    }

    public static void zzf(int i3, List<Float> list, zzanm zzanmVar, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanmVar.zzf(i3, list, z3);
    }

    public static void zzg(int i3, List<Integer> list, zzanm zzanmVar, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanmVar.zzg(i3, list, z3);
    }

    public static void zzh(int i3, List<Long> list, zzanm zzanmVar, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanmVar.zzh(i3, list, z3);
    }

    public static void zzi(int i3, List<Integer> list, zzanm zzanmVar, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanmVar.zzi(i3, list, z3);
    }

    public static void zzj(int i3, List<Long> list, zzanm zzanmVar, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanmVar.zzj(i3, list, z3);
    }

    public static int zza(int i3, Object obj, zzamc<?> zzamcVar) {
        if (obj instanceof zzakv) {
            return zzajo.zzb(i3, (zzakv) obj);
        }
        return zzajo.zzb(i3, (zzaln) obj, zzamcVar);
    }

    public static zzamv<?, ?> zza() {
        return zza;
    }

    public static <UT, UB> UB zza(Object obj, int i3, List<Integer> list, zzakk zzakkVar, UB ub, zzamv<UT, UB> zzamvVar) {
        if (zzakkVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                Integer num = list.get(i5);
                int intValue = num.intValue();
                if (zzakkVar.zza(intValue)) {
                    if (i5 != i4) {
                        list.set(i4, num);
                    }
                    i4++;
                } else {
                    ub = (UB) zza(obj, i3, intValue, ub, zzamvVar);
                }
            }
            if (i4 != size) {
                list.subList(i4, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = it.next().intValue();
                if (!zzakkVar.zza(intValue2)) {
                    ub = (UB) zza(obj, i3, intValue2, ub, zzamvVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    public static int zzb(int i3, List<?> list) {
        int zza2;
        int zza3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        int zzg = zzajo.zzg(i3) * size;
        if (list instanceof zzaku) {
            zzaku zzakuVar = (zzaku) list;
            while (i4 < size) {
                Object zza4 = zzakuVar.zza(i4);
                if (zza4 instanceof zzaiw) {
                    zza3 = zzajo.zza((zzaiw) zza4);
                } else {
                    zza3 = zzajo.zza((String) zza4);
                }
                zzg = zza3 + zzg;
                i4++;
            }
        } else {
            while (i4 < size) {
                Object obj = list.get(i4);
                if (obj instanceof zzaiw) {
                    zza2 = zzajo.zza((zzaiw) obj);
                } else {
                    zza2 = zzajo.zza((String) obj);
                }
                zzg = zza2 + zzg;
                i4++;
            }
        }
        return zzg;
    }

    public static <UT, UB> UB zza(Object obj, int i3, int i4, UB ub, zzamv<UT, UB> zzamvVar) {
        if (ub == null) {
            ub = zzamvVar.zzc(obj);
        }
        zzamvVar.zzb(ub, i3, i4);
        return ub;
    }

    public static void zzb(int i3, List<Double> list, zzanm zzanmVar, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanmVar.zzb(i3, list, z3);
    }

    public static <T, FT extends zzaka<FT>> void zza(zzajx<FT> zzajxVar, T t2, T t3) {
        zzajy<FT> zza2 = zzajxVar.zza(t3);
        if (zza2.zza.isEmpty()) {
            return;
        }
        zzajxVar.zzb(t2).zza(zza2);
    }

    public static void zzb(int i3, List<?> list, zzanm zzanmVar, zzamc<?> zzamcVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanmVar.zzb(i3, list, (zzamc) zzamcVar);
    }

    public static void zzb(int i3, List<String> list, zzanm zzanmVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanmVar.zzb(i3, list);
    }

    public static <T> void zza(zzalg zzalgVar, T t2, T t3, long j3) {
        zzana.zza(t2, j3, zzalgVar.zza(zzana.zze(t2, j3), zzana.zze(t3, j3)));
    }

    public static <T, UT, UB> void zza(zzamv<UT, UB> zzamvVar, T t2, T t3) {
        zzamvVar.zzc(t2, zzamvVar.zza(zzamvVar.zzd(t2), zzamvVar.zzd(t3)));
    }

    public static void zza(Class<?> cls) {
        zzakg.class.isAssignableFrom(cls);
    }

    public static void zza(int i3, List<Boolean> list, zzanm zzanmVar, boolean z3) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanmVar.zza(i3, list, z3);
    }

    public static void zza(int i3, List<zzaiw> list, zzanm zzanmVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanmVar.zza(i3, list);
    }

    public static void zza(int i3, List<?> list, zzanm zzanmVar, zzamc<?> zzamcVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanmVar.zza(i3, list, (zzamc) zzamcVar);
    }

    public static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
