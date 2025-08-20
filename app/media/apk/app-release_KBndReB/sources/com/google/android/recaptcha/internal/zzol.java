package com.google.android.recaptcha.internal;

import W0.z;
import com.google.android.gms.common.api.f;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n1.A0;
import n1.H0;
import sun.misc.Unsafe;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzol<T> implements zzow<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzps.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzoi zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzpl zzm;
    private final zzmp zzn;

    private zzol(int[] iArr, Object[] objArr, int i3, int i4, zzoi zzoiVar, boolean z3, int[] iArr2, int i5, int i6, zzoo zzooVar, zznv zznvVar, zzpl zzplVar, zzmp zzmpVar, zzod zzodVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i3;
        this.zzf = i4;
        this.zzi = zzoiVar instanceof zznd;
        boolean z4 = false;
        if (zzmpVar != null && (zzoiVar instanceof zzna)) {
            z4 = true;
        }
        this.zzh = z4;
        this.zzj = iArr2;
        this.zzk = i5;
        this.zzl = i6;
        this.zzm = zzplVar;
        this.zzn = zzmpVar;
        this.zzg = zzoiVar;
    }

    private final Object zzA(Object obj, int i3) {
        zzow zzx = zzx(i3);
        int zzu = zzu(i3) & 1048575;
        if (!zzN(obj, i3)) {
            return zzx.zze();
        }
        Object object = zzb.getObject(obj, zzu);
        if (zzQ(object)) {
            return object;
        }
        Object zze = zzx.zze();
        if (object != null) {
            zzx.zzg(zze, object);
        }
        return zze;
    }

    private final Object zzB(Object obj, int i3, int i4) {
        zzow zzx = zzx(i4);
        if (!zzR(obj, i3, i4)) {
            return zzx.zze();
        }
        Object object = zzb.getObject(obj, zzu(i4) & 1048575);
        if (zzQ(object)) {
            return object;
        }
        Object zze = zzx.zze();
        if (object != null) {
            zzx.zzg(zze, object);
        }
        return zze;
    }

    private static Field zzC(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void zzD(Object obj) {
        if (zzQ(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    private final void zzE(Object obj, Object obj2, int i3) {
        if (!zzN(obj2, i3)) {
            return;
        }
        Unsafe unsafe = zzb;
        long zzu = zzu(i3) & 1048575;
        Object object = unsafe.getObject(obj2, zzu);
        if (object != null) {
            zzow zzx = zzx(i3);
            if (!zzN(obj, i3)) {
                if (!zzQ(object)) {
                    unsafe.putObject(obj, zzu, object);
                } else {
                    Object zze = zzx.zze();
                    zzx.zzg(zze, object);
                    unsafe.putObject(obj, zzu, zze);
                }
                zzH(obj, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, zzu);
            if (!zzQ(object2)) {
                Object zze2 = zzx.zze();
                zzx.zzg(zze2, object2);
                unsafe.putObject(obj, zzu, zze2);
                object2 = zze2;
            }
            zzx.zzg(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.zzc[i3] + " is present but null: " + obj2.toString());
    }

    private final void zzF(Object obj, Object obj2, int i3) {
        int i4 = this.zzc[i3];
        if (!zzR(obj2, i4, i3)) {
            return;
        }
        Unsafe unsafe = zzb;
        long zzu = zzu(i3) & 1048575;
        Object object = unsafe.getObject(obj2, zzu);
        if (object != null) {
            zzow zzx = zzx(i3);
            if (!zzR(obj, i4, i3)) {
                if (!zzQ(object)) {
                    unsafe.putObject(obj, zzu, object);
                } else {
                    Object zze = zzx.zze();
                    zzx.zzg(zze, object);
                    unsafe.putObject(obj, zzu, zze);
                }
                zzI(obj, i4, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, zzu);
            if (!zzQ(object2)) {
                Object zze2 = zzx.zze();
                zzx.zzg(zze2, object2);
                unsafe.putObject(obj, zzu, zze2);
                object2 = zze2;
            }
            zzx.zzg(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.zzc[i3] + " is present but null: " + obj2.toString());
    }

    private final void zzG(Object obj, int i3, zzov zzovVar) {
        long j3 = i3 & 1048575;
        if (zzM(i3)) {
            zzps.zzs(obj, j3, zzovVar.zzs());
        } else if (this.zzi) {
            zzps.zzs(obj, j3, zzovVar.zzr());
        } else {
            zzps.zzs(obj, j3, zzovVar.zzp());
        }
    }

    private final void zzH(Object obj, int i3) {
        int zzr = zzr(i3);
        long j3 = 1048575 & zzr;
        if (j3 == 1048575) {
            return;
        }
        zzps.zzq(obj, j3, (1 << (zzr >>> 20)) | zzps.zzc(obj, j3));
    }

    private final void zzI(Object obj, int i3, int i4) {
        zzps.zzq(obj, zzr(i4) & 1048575, i3);
    }

    private final void zzJ(Object obj, int i3, Object obj2) {
        zzb.putObject(obj, zzu(i3) & 1048575, obj2);
        zzH(obj, i3);
    }

    private final void zzK(Object obj, int i3, int i4, Object obj2) {
        zzb.putObject(obj, zzu(i4) & 1048575, obj2);
        zzI(obj, i3, i4);
    }

    private final boolean zzL(Object obj, Object obj2, int i3) {
        if (zzN(obj, i3) == zzN(obj2, i3)) {
            return true;
        }
        return false;
    }

    private static boolean zzM(int i3) {
        return (i3 & 536870912) != 0;
    }

    private final boolean zzN(Object obj, int i3) {
        int zzr = zzr(i3);
        long j3 = zzr & 1048575;
        if (j3 == 1048575) {
            int zzu = zzu(i3);
            long j4 = zzu & 1048575;
            switch (zzt(zzu)) {
                case 0:
                    if (Double.doubleToRawLongBits(zzps.zza(obj, j4)) == 0) {
                        return false;
                    }
                    return true;
                case 1:
                    if (Float.floatToRawIntBits(zzps.zzb(obj, j4)) == 0) {
                        return false;
                    }
                    return true;
                case 2:
                    if (zzps.zzd(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 3:
                    if (zzps.zzd(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 4:
                    if (zzps.zzc(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 5:
                    if (zzps.zzd(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 6:
                    if (zzps.zzc(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 7:
                    return zzps.zzw(obj, j4);
                case 8:
                    Object zzf = zzps.zzf(obj, j4);
                    if (zzf instanceof String) {
                        if (((String) zzf).isEmpty()) {
                            return false;
                        }
                        return true;
                    } else if (zzf instanceof zzle) {
                        if (zzle.zzb.equals(zzf)) {
                            return false;
                        }
                        return true;
                    } else {
                        throw new IllegalArgumentException();
                    }
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    if (zzps.zzf(obj, j4) == null) {
                        return false;
                    }
                    return true;
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    if (zzle.zzb.equals(zzps.zzf(obj, j4))) {
                        return false;
                    }
                    return true;
                case 11:
                    if (zzps.zzc(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    if (zzps.zzc(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 13:
                    if (zzps.zzc(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 14:
                    if (zzps.zzd(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 15:
                    if (zzps.zzc(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 16:
                    if (zzps.zzd(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    if (zzps.zzf(obj, j4) == null) {
                        return false;
                    }
                    return true;
                default:
                    throw new IllegalArgumentException();
            }
        }
        if ((zzps.zzc(obj, j3) & (1 << (zzr >>> 20))) == 0) {
            return false;
        }
        return true;
    }

    private final boolean zzO(Object obj, int i3, int i4, int i5, int i6) {
        if (i4 == 1048575) {
            return zzN(obj, i3);
        }
        if ((i5 & i6) != 0) {
            return true;
        }
        return false;
    }

    private static boolean zzP(Object obj, int i3, zzow zzowVar) {
        return zzowVar.zzl(zzps.zzf(obj, i3 & 1048575));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zznd) {
            return ((zznd) obj).zzL();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i3, int i4) {
        if (zzps.zzc(obj, zzr(i4) & 1048575) == i3) {
            return true;
        }
        return false;
    }

    private static boolean zzS(Object obj, long j3) {
        return ((Boolean) zzps.zzf(obj, j3)).booleanValue();
    }

    private static final void zzT(int i3, Object obj, zzpy zzpyVar) {
        if (obj instanceof String) {
            zzpyVar.zzG(i3, (String) obj);
        } else {
            zzpyVar.zzd(i3, (zzle) obj);
        }
    }

    public static zzpm zzd(Object obj) {
        zznd zzndVar = (zznd) obj;
        zzpm zzpmVar = zzndVar.zzc;
        if (zzpmVar == zzpm.zzc()) {
            zzpm zzf = zzpm.zzf();
            zzndVar.zzc = zzf;
            return zzf;
        }
        return zzpmVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x039d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.recaptcha.internal.zzol zzm(java.lang.Class r32, com.google.android.recaptcha.internal.zzof r33, com.google.android.recaptcha.internal.zzoo r34, com.google.android.recaptcha.internal.zznv r35, com.google.android.recaptcha.internal.zzpl r36, com.google.android.recaptcha.internal.zzmp r37, com.google.android.recaptcha.internal.zzod r38) {
        /*
            Method dump skipped, instructions count: 1038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzol.zzm(java.lang.Class, com.google.android.recaptcha.internal.zzof, com.google.android.recaptcha.internal.zzoo, com.google.android.recaptcha.internal.zznv, com.google.android.recaptcha.internal.zzpl, com.google.android.recaptcha.internal.zzmp, com.google.android.recaptcha.internal.zzod):com.google.android.recaptcha.internal.zzol");
    }

    private static double zzn(Object obj, long j3) {
        return ((Double) zzps.zzf(obj, j3)).doubleValue();
    }

    private static float zzo(Object obj, long j3) {
        return ((Float) zzps.zzf(obj, j3)).floatValue();
    }

    private static int zzp(Object obj, long j3) {
        return ((Integer) zzps.zzf(obj, j3)).intValue();
    }

    private final int zzq(int i3) {
        if (i3 >= this.zze && i3 <= this.zzf) {
            return zzs(i3, 0);
        }
        return -1;
    }

    private final int zzr(int i3) {
        return this.zzc[i3 + 2];
    }

    private final int zzs(int i3, int i4) {
        int length = (this.zzc.length / 3) - 1;
        while (i4 <= length) {
            int i5 = (length + i4) >>> 1;
            int i6 = i5 * 3;
            int i7 = this.zzc[i6];
            if (i3 == i7) {
                return i6;
            }
            if (i3 < i7) {
                length = i5 - 1;
            } else {
                i4 = i5 + 1;
            }
        }
        return -1;
    }

    private static int zzt(int i3) {
        return (i3 >>> 20) & 255;
    }

    private final int zzu(int i3) {
        return this.zzc[i3 + 1];
    }

    private static long zzv(Object obj, long j3) {
        return ((Long) zzps.zzf(obj, j3)).longValue();
    }

    private final zznh zzw(int i3) {
        int i4 = i3 / 3;
        return (zznh) this.zzd[i4 + i4 + 1];
    }

    private final zzow zzx(int i3) {
        Object[] objArr = this.zzd;
        int i4 = i3 / 3;
        int i5 = i4 + i4;
        zzow zzowVar = (zzow) objArr[i5];
        if (zzowVar != null) {
            return zzowVar;
        }
        zzow zzb2 = zzos.zza().zzb((Class) objArr[i5 + 1]);
        this.zzd[i5] = zzb2;
        return zzb2;
    }

    private final Object zzy(Object obj, int i3, Object obj2, zzpl zzplVar, Object obj3) {
        int i4 = this.zzc[i3];
        Object zzf = zzps.zzf(obj, zzu(i3) & 1048575);
        if (zzf == null || zzw(i3) == null) {
            return obj2;
        }
        zzoc zzocVar = (zzoc) zzf;
        zzob zzobVar = (zzob) zzz(i3);
        throw null;
    }

    private final Object zzz(int i3) {
        int i4 = i3 / 3;
        return this.zzd[i4 + i4];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v105, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v107, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v170, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v228, types: [int] */
    /* JADX WARN: Type inference failed for: r1v69 */
    /* JADX WARN: Type inference failed for: r1v80 */
    /* JADX WARN: Type inference failed for: r1v81, types: [int] */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32, types: [int] */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v48, types: [int] */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38, types: [int] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41, types: [int] */
    /* JADX WARN: Type inference failed for: r4v43, types: [int] */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.recaptcha.internal.zzow
    public final int zza(Object obj) {
        int i3;
        boolean z3;
        int i4;
        int zzA;
        int zzB;
        int zzA2;
        int zzd;
        int zzA3;
        int zzh;
        int zzw;
        int size;
        int zzl;
        int zzA4;
        int i5;
        int zzA5;
        int zzA6;
        int i6;
        Unsafe unsafe = zzb;
        boolean z4 = false;
        int i7 = 1048575;
        boolean z5 = false;
        int i8 = 0;
        int i9 = 0;
        int i10 = 1048575;
        while (i8 < this.zzc.length) {
            int zzu = zzu(i8);
            int zzt = zzt(zzu);
            int[] iArr = this.zzc;
            int i11 = iArr[i8];
            int i12 = iArr[i8 + 2];
            int i13 = i12 & i7;
            if (zzt <= 17) {
                if (i13 != i10) {
                    if (i13 == i7) {
                        z5 = z4;
                    } else {
                        z5 = unsafe.getInt(obj, i13);
                    }
                    i10 = i13;
                }
                i3 = i10;
                z3 = z5;
                i4 = 1 << (i12 >>> 20);
            } else {
                i3 = i10;
                z3 = z5;
                i4 = z4;
            }
            int i14 = zzu & i7;
            if (zzt >= zzmu.zzJ.zza()) {
                zzmu.zzW.zza();
            }
            long j3 = i14;
            switch (zzt) {
                case 0:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        i9 = z.c(i11 << 3, 8, i9);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        i9 = z.c(i11 << 3, 4, i9);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        long j4 = unsafe.getLong(obj, j3);
                        zzA = zzln.zzA(i11 << 3);
                        zzB = zzln.zzB(j4);
                        i9 += zzB + zzA;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        long j5 = unsafe.getLong(obj, j3);
                        zzA = zzln.zzA(i11 << 3);
                        zzB = zzln.zzB(j5);
                        i9 += zzB + zzA;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        zzA = zzln.zzA(i11 << 3);
                        zzB = zzln.zzB(unsafe.getInt(obj, j3));
                        i9 += zzB + zzA;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        i9 = z.c(i11 << 3, 8, i9);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        i9 = z.c(i11 << 3, 4, i9);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        i9 = z.c(i11 << 3, 1, i9);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        int i15 = i11 << 3;
                        Object object = unsafe.getObject(obj, j3);
                        if (object instanceof zzle) {
                            zzA2 = zzln.zzA(i15);
                            zzd = ((zzle) object).zzd();
                            zzA3 = zzln.zzA(zzd);
                            i9 += zzA3 + zzd + zzA2;
                            break;
                        } else {
                            zzA = zzln.zzA(i15);
                            zzB = zzln.zzz((String) object);
                            i9 += zzB + zzA;
                            break;
                        }
                    } else {
                        break;
                    }
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        zzh = zzoy.zzh(i11, unsafe.getObject(obj, j3), zzx(i8));
                        i9 += zzh;
                        break;
                    } else {
                        break;
                    }
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        zzA2 = zzln.zzA(i11 << 3);
                        zzd = ((zzle) unsafe.getObject(obj, j3)).zzd();
                        zzA3 = zzln.zzA(zzd);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        i9 = z.c(unsafe.getInt(obj, j3), zzln.zzA(i11 << 3), i9);
                        break;
                    } else {
                        break;
                    }
                case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        zzA = zzln.zzA(i11 << 3);
                        zzB = zzln.zzB(unsafe.getInt(obj, j3));
                        i9 += zzB + zzA;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        i9 = z.c(i11 << 3, 4, i9);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        i9 = z.c(i11 << 3, 8, i9);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        int i16 = unsafe.getInt(obj, j3);
                        i9 = z.c((i16 >> 31) ^ (i16 + i16), zzln.zzA(i11 << 3), i9);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        long j6 = unsafe.getLong(obj, j3);
                        zzA = zzln.zzA(i11 << 3);
                        zzB = zzln.zzB((j6 >> 63) ^ (j6 + j6));
                        i9 += zzB + zzA;
                        break;
                    } else {
                        break;
                    }
                case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    if (zzO(obj, i8, i3, z3 ? 1 : 0, i4)) {
                        zzw = zzln.zzw(i11, (zzoi) unsafe.getObject(obj, j3), zzx(i8));
                        i9 += zzw;
                        break;
                    } else {
                        break;
                    }
                case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    zzh = zzoy.zzd(i11, (List) unsafe.getObject(obj, j3), z4);
                    i9 += zzh;
                    break;
                case 19:
                    zzh = zzoy.zzb(i11, (List) unsafe.getObject(obj, j3), z4);
                    i9 += zzh;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j3);
                    int i17 = zzoy.zza;
                    if (list.size() != 0) {
                        i5 = (zzln.zzA(i11 << 3) * list.size()) + zzoy.zzg(list);
                        i9 += i5;
                        break;
                    }
                    i5 = z4;
                    i9 += i5;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j3);
                    int i18 = zzoy.zza;
                    size = list2.size();
                    if (size != 0) {
                        zzl = zzoy.zzl(list2);
                        zzA4 = zzln.zzA(i11 << 3);
                        zzA5 = (zzA4 * size) + zzl;
                        i9 += zzA5;
                        break;
                    }
                    zzA5 = z4;
                    i9 += zzA5;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j3);
                    int i19 = zzoy.zza;
                    size = list3.size();
                    if (size != 0) {
                        zzl = zzoy.zzf(list3);
                        zzA4 = zzln.zzA(i11 << 3);
                        zzA5 = (zzA4 * size) + zzl;
                        i9 += zzA5;
                        break;
                    }
                    zzA5 = z4;
                    i9 += zzA5;
                case 23:
                    zzh = zzoy.zzd(i11, (List) unsafe.getObject(obj, j3), z4);
                    i9 += zzh;
                    break;
                case 24:
                    zzh = zzoy.zzb(i11, (List) unsafe.getObject(obj, j3), z4);
                    i9 += zzh;
                    break;
                case 25:
                    int i20 = zzoy.zza;
                    int size2 = ((List) unsafe.getObject(obj, j3)).size();
                    if (size2 != 0) {
                        i5 = (zzln.zzA(i11 << 3) + 1) * size2;
                        i9 += i5;
                        break;
                    }
                    i5 = z4;
                    i9 += i5;
                case 26:
                    ?? r02 = (List) unsafe.getObject(obj, j3);
                    int i21 = zzoy.zza;
                    int size3 = r02.size();
                    if (size3 != 0) {
                        zzA5 = zzln.zzA(i11 << 3) * size3;
                        if (r02 instanceof zznu) {
                            zznu zznuVar = (zznu) r02;
                            for (int i22 = z4; i22 < size3; i22++) {
                                Object zzc = zznuVar.zzc();
                                if (zzc instanceof zzle) {
                                    int zzd2 = ((zzle) zzc).zzd();
                                    zzA5 = z.c(zzd2, zzd2, zzA5);
                                } else {
                                    zzA5 = zzln.zzz((String) zzc) + zzA5;
                                }
                            }
                        } else {
                            for (int i23 = z4; i23 < size3; i23++) {
                                Object obj2 = r02.get(i23);
                                if (obj2 instanceof zzle) {
                                    int zzd3 = ((zzle) obj2).zzd();
                                    zzA5 = z.c(zzd3, zzd3, zzA5);
                                } else {
                                    zzA5 = zzln.zzz((String) obj2) + zzA5;
                                }
                            }
                        }
                        i9 += zzA5;
                        break;
                    }
                    zzA5 = z4;
                    i9 += zzA5;
                case 27:
                    ?? r03 = (List) unsafe.getObject(obj, j3);
                    zzow zzx = zzx(i8);
                    int i24 = zzoy.zza;
                    int size4 = r03.size();
                    if (size4 == 0) {
                        zzA6 = z4;
                    } else {
                        zzA6 = zzln.zzA(i11 << 3) * size4;
                        for (int i25 = z4; i25 < size4; i25++) {
                            Object obj3 = r03.get(i25);
                            if (obj3 instanceof zznt) {
                                int zza2 = ((zznt) obj3).zza();
                                zzA6 = z.c(zza2, zza2, zzA6);
                            } else {
                                zzA6 = zzln.zzy((zzoi) obj3, zzx) + zzA6;
                            }
                        }
                    }
                    i9 += zzA6;
                    break;
                case 28:
                    ?? r04 = (List) unsafe.getObject(obj, j3);
                    int i26 = zzoy.zza;
                    int size5 = r04.size();
                    if (size5 != 0) {
                        zzA5 = zzln.zzA(i11 << 3) * size5;
                        for (int i27 = z4; i27 < r04.size(); i27++) {
                            int zzd4 = ((zzle) r04.get(i27)).zzd();
                            zzA5 = z.c(zzd4, zzd4, zzA5);
                        }
                        i9 += zzA5;
                        break;
                    }
                    zzA5 = z4;
                    i9 += zzA5;
                case 29:
                    List list4 = (List) unsafe.getObject(obj, j3);
                    int i28 = zzoy.zza;
                    size = list4.size();
                    if (size != 0) {
                        zzl = zzoy.zzk(list4);
                        zzA4 = zzln.zzA(i11 << 3);
                        zzA5 = (zzA4 * size) + zzl;
                        i9 += zzA5;
                        break;
                    }
                    zzA5 = z4;
                    i9 += zzA5;
                case 30:
                    List list5 = (List) unsafe.getObject(obj, j3);
                    int i29 = zzoy.zza;
                    size = list5.size();
                    if (size != 0) {
                        zzl = zzoy.zza(list5);
                        zzA4 = zzln.zzA(i11 << 3);
                        zzA5 = (zzA4 * size) + zzl;
                        i9 += zzA5;
                        break;
                    }
                    zzA5 = z4;
                    i9 += zzA5;
                case 31:
                    zzh = zzoy.zzb(i11, (List) unsafe.getObject(obj, j3), z4);
                    i9 += zzh;
                    break;
                case 32:
                    zzh = zzoy.zzd(i11, (List) unsafe.getObject(obj, j3), z4);
                    i9 += zzh;
                    break;
                case 33:
                    List list6 = (List) unsafe.getObject(obj, j3);
                    int i30 = zzoy.zza;
                    size = list6.size();
                    if (size != 0) {
                        zzl = zzoy.zzi(list6);
                        zzA4 = zzln.zzA(i11 << 3);
                        zzA5 = (zzA4 * size) + zzl;
                        i9 += zzA5;
                        break;
                    }
                    zzA5 = z4;
                    i9 += zzA5;
                case 34:
                    List list7 = (List) unsafe.getObject(obj, j3);
                    int i31 = zzoy.zza;
                    size = list7.size();
                    if (size != 0) {
                        zzl = zzoy.zzj(list7);
                        zzA4 = zzln.zzA(i11 << 3);
                        zzA5 = (zzA4 * size) + zzl;
                        i9 += zzA5;
                        break;
                    }
                    zzA5 = z4;
                    i9 += zzA5;
                case 35:
                    zzA2 = zzoy.zze((List) unsafe.getObject(obj, j3));
                    if (zzA2 > 0) {
                        zzd = zzln.zzA(i11 << 3);
                        zzA3 = zzln.zzA(zzA2);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzA2 = zzoy.zzc((List) unsafe.getObject(obj, j3));
                    if (zzA2 > 0) {
                        zzd = zzln.zzA(i11 << 3);
                        zzA3 = zzln.zzA(zzA2);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzA2 = zzoy.zzg((List) unsafe.getObject(obj, j3));
                    if (zzA2 > 0) {
                        zzd = zzln.zzA(i11 << 3);
                        zzA3 = zzln.zzA(zzA2);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzA2 = zzoy.zzl((List) unsafe.getObject(obj, j3));
                    if (zzA2 > 0) {
                        zzd = zzln.zzA(i11 << 3);
                        zzA3 = zzln.zzA(zzA2);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzA2 = zzoy.zzf((List) unsafe.getObject(obj, j3));
                    if (zzA2 > 0) {
                        zzd = zzln.zzA(i11 << 3);
                        zzA3 = zzln.zzA(zzA2);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    zzA2 = zzoy.zze((List) unsafe.getObject(obj, j3));
                    if (zzA2 > 0) {
                        zzd = zzln.zzA(i11 << 3);
                        zzA3 = zzln.zzA(zzA2);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    zzA2 = zzoy.zzc((List) unsafe.getObject(obj, j3));
                    if (zzA2 > 0) {
                        zzd = zzln.zzA(i11 << 3);
                        zzA3 = zzln.zzA(zzA2);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    int i32 = zzoy.zza;
                    zzA2 = ((List) unsafe.getObject(obj, j3)).size();
                    if (zzA2 > 0) {
                        zzd = zzln.zzA(i11 << 3);
                        zzA3 = zzln.zzA(zzA2);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzA2 = zzoy.zzk((List) unsafe.getObject(obj, j3));
                    if (zzA2 > 0) {
                        zzd = zzln.zzA(i11 << 3);
                        zzA3 = zzln.zzA(zzA2);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    zzA2 = zzoy.zza((List) unsafe.getObject(obj, j3));
                    if (zzA2 > 0) {
                        zzd = zzln.zzA(i11 << 3);
                        zzA3 = zzln.zzA(zzA2);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    zzA2 = zzoy.zzc((List) unsafe.getObject(obj, j3));
                    if (zzA2 > 0) {
                        zzd = zzln.zzA(i11 << 3);
                        zzA3 = zzln.zzA(zzA2);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    zzA2 = zzoy.zze((List) unsafe.getObject(obj, j3));
                    if (zzA2 > 0) {
                        zzd = zzln.zzA(i11 << 3);
                        zzA3 = zzln.zzA(zzA2);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    zzA2 = zzoy.zzi((List) unsafe.getObject(obj, j3));
                    if (zzA2 > 0) {
                        zzd = zzln.zzA(i11 << 3);
                        zzA3 = zzln.zzA(zzA2);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzA2 = zzoy.zzj((List) unsafe.getObject(obj, j3));
                    if (zzA2 > 0) {
                        zzd = zzln.zzA(i11 << 3);
                        zzA3 = zzln.zzA(zzA2);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    ?? r05 = (List) unsafe.getObject(obj, j3);
                    zzow zzx2 = zzx(i8);
                    int i33 = zzoy.zza;
                    int size6 = r05.size();
                    if (size6 == 0) {
                        i6 = z4;
                    } else {
                        boolean z6 = z4;
                        i6 = z6;
                        for (int i34 = z6; i34 < size6; i34++) {
                            i6 += zzln.zzw(i11, (zzoi) r05.get(i34), zzx2);
                        }
                    }
                    i9 += i6;
                    break;
                case 50:
                    zzoc zzocVar = (zzoc) unsafe.getObject(obj, j3);
                    zzob zzobVar = (zzob) zzz(i8);
                    if (zzocVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzocVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                        break;
                    }
                case 51:
                    if (zzR(obj, i11, i8)) {
                        i9 = z.c(i11 << 3, 8, i9);
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzR(obj, i11, i8)) {
                        i9 = z.c(i11 << 3, 4, i9);
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzR(obj, i11, i8)) {
                        long zzv = zzv(obj, j3);
                        zzA = zzln.zzA(i11 << 3);
                        zzB = zzln.zzB(zzv);
                        i9 += zzB + zzA;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzR(obj, i11, i8)) {
                        long zzv2 = zzv(obj, j3);
                        zzA = zzln.zzA(i11 << 3);
                        zzB = zzln.zzB(zzv2);
                        i9 += zzB + zzA;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzR(obj, i11, i8)) {
                        zzA = zzln.zzA(i11 << 3);
                        zzB = zzln.zzB(zzp(obj, j3));
                        i9 += zzB + zzA;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzR(obj, i11, i8)) {
                        i9 = z.c(i11 << 3, 8, i9);
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzR(obj, i11, i8)) {
                        i9 = z.c(i11 << 3, 4, i9);
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzR(obj, i11, i8)) {
                        i9 = z.c(i11 << 3, 1, i9);
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzR(obj, i11, i8)) {
                        int i35 = i11 << 3;
                        Object object2 = unsafe.getObject(obj, j3);
                        if (object2 instanceof zzle) {
                            zzA2 = zzln.zzA(i35);
                            zzd = ((zzle) object2).zzd();
                            zzA3 = zzln.zzA(zzd);
                            i9 += zzA3 + zzd + zzA2;
                            break;
                        } else {
                            zzA = zzln.zzA(i35);
                            zzB = zzln.zzz((String) object2);
                            i9 += zzB + zzA;
                            break;
                        }
                    } else {
                        break;
                    }
                case 60:
                    if (zzR(obj, i11, i8)) {
                        zzh = zzoy.zzh(i11, unsafe.getObject(obj, j3), zzx(i8));
                        i9 += zzh;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzR(obj, i11, i8)) {
                        zzA2 = zzln.zzA(i11 << 3);
                        zzd = ((zzle) unsafe.getObject(obj, j3)).zzd();
                        zzA3 = zzln.zzA(zzd);
                        i9 += zzA3 + zzd + zzA2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzR(obj, i11, i8)) {
                        i9 = z.c(zzp(obj, j3), zzln.zzA(i11 << 3), i9);
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzR(obj, i11, i8)) {
                        zzA = zzln.zzA(i11 << 3);
                        zzB = zzln.zzB(zzp(obj, j3));
                        i9 += zzB + zzA;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzR(obj, i11, i8)) {
                        i9 = z.c(i11 << 3, 4, i9);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzR(obj, i11, i8)) {
                        i9 = z.c(i11 << 3, 8, i9);
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzR(obj, i11, i8)) {
                        int zzp = zzp(obj, j3);
                        i9 = z.c((zzp >> 31) ^ (zzp + zzp), zzln.zzA(i11 << 3), i9);
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzR(obj, i11, i8)) {
                        long zzv3 = zzv(obj, j3);
                        zzA = zzln.zzA(i11 << 3);
                        zzB = zzln.zzB((zzv3 >> 63) ^ (zzv3 + zzv3));
                        i9 += zzB + zzA;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzR(obj, i11, i8)) {
                        zzw = zzln.zzw(i11, (zzoi) unsafe.getObject(obj, j3), zzx(i8));
                        i9 += zzw;
                        break;
                    } else {
                        break;
                    }
            }
            i8 += 3;
            i10 = i3;
            z5 = z3;
            z4 = false;
            i7 = 1048575;
        }
        int zza3 = ((zznd) obj).zzc.zza() + i9;
        if (this.zzh) {
            zzmt zzmtVar = ((zzna) obj).zzb;
            int zzc2 = zzmtVar.zza.zzc();
            int i36 = 0;
            for (int i37 = 0; i37 < zzc2; i37++) {
                Map.Entry zzg = zzmtVar.zza.zzg(i37);
                i36 += zzmt.zza((zzms) ((zzpa) zzg).zza(), zzg.getValue());
            }
            for (Map.Entry entry2 : zzmtVar.zza.zzd()) {
                i36 += zzmt.zza((zzms) entry2.getKey(), entry2.getValue());
            }
            return zza3 + i36;
        }
        return zza3;
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final int zzb(Object obj) {
        int i3;
        long doubleToLongBits;
        int i4;
        int floatToIntBits;
        int zzc;
        int i5;
        int i6 = 0;
        for (int i7 = 0; i7 < this.zzc.length; i7 += 3) {
            int zzu = zzu(i7);
            int[] iArr = this.zzc;
            int i8 = 1048575 & zzu;
            int zzt = zzt(zzu);
            int i9 = iArr[i7];
            long j3 = i8;
            int i10 = 37;
            switch (zzt) {
                case 0:
                    i3 = i6 * 53;
                    doubleToLongBits = Double.doubleToLongBits(zzps.zza(obj, j3));
                    byte[] bArr = zznl.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i6 = i3 + zzc;
                    break;
                case 1:
                    i4 = i6 * 53;
                    floatToIntBits = Float.floatToIntBits(zzps.zzb(obj, j3));
                    i6 = floatToIntBits + i4;
                    break;
                case 2:
                    i3 = i6 * 53;
                    doubleToLongBits = zzps.zzd(obj, j3);
                    byte[] bArr2 = zznl.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i6 = i3 + zzc;
                    break;
                case 3:
                    i3 = i6 * 53;
                    doubleToLongBits = zzps.zzd(obj, j3);
                    byte[] bArr3 = zznl.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i6 = i3 + zzc;
                    break;
                case 4:
                    i3 = i6 * 53;
                    zzc = zzps.zzc(obj, j3);
                    i6 = i3 + zzc;
                    break;
                case 5:
                    i3 = i6 * 53;
                    doubleToLongBits = zzps.zzd(obj, j3);
                    byte[] bArr4 = zznl.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i6 = i3 + zzc;
                    break;
                case 6:
                    i3 = i6 * 53;
                    zzc = zzps.zzc(obj, j3);
                    i6 = i3 + zzc;
                    break;
                case 7:
                    i4 = i6 * 53;
                    floatToIntBits = zznl.zza(zzps.zzw(obj, j3));
                    i6 = floatToIntBits + i4;
                    break;
                case 8:
                    i4 = i6 * 53;
                    floatToIntBits = ((String) zzps.zzf(obj, j3)).hashCode();
                    i6 = floatToIntBits + i4;
                    break;
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    i5 = i6 * 53;
                    Object zzf = zzps.zzf(obj, j3);
                    if (zzf != null) {
                        i10 = zzf.hashCode();
                    }
                    i6 = i5 + i10;
                    break;
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    i4 = i6 * 53;
                    floatToIntBits = zzps.zzf(obj, j3).hashCode();
                    i6 = floatToIntBits + i4;
                    break;
                case 11:
                    i3 = i6 * 53;
                    zzc = zzps.zzc(obj, j3);
                    i6 = i3 + zzc;
                    break;
                case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    i3 = i6 * 53;
                    zzc = zzps.zzc(obj, j3);
                    i6 = i3 + zzc;
                    break;
                case 13:
                    i3 = i6 * 53;
                    zzc = zzps.zzc(obj, j3);
                    i6 = i3 + zzc;
                    break;
                case 14:
                    i3 = i6 * 53;
                    doubleToLongBits = zzps.zzd(obj, j3);
                    byte[] bArr5 = zznl.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i6 = i3 + zzc;
                    break;
                case 15:
                    i3 = i6 * 53;
                    zzc = zzps.zzc(obj, j3);
                    i6 = i3 + zzc;
                    break;
                case 16:
                    i3 = i6 * 53;
                    doubleToLongBits = zzps.zzd(obj, j3);
                    byte[] bArr6 = zznl.zzb;
                    zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                    i6 = i3 + zzc;
                    break;
                case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    i5 = i6 * 53;
                    Object zzf2 = zzps.zzf(obj, j3);
                    if (zzf2 != null) {
                        i10 = zzf2.hashCode();
                    }
                    i6 = i5 + i10;
                    break;
                case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i4 = i6 * 53;
                    floatToIntBits = zzps.zzf(obj, j3).hashCode();
                    i6 = floatToIntBits + i4;
                    break;
                case 50:
                    i4 = i6 * 53;
                    floatToIntBits = zzps.zzf(obj, j3).hashCode();
                    i6 = floatToIntBits + i4;
                    break;
                case 51:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        doubleToLongBits = Double.doubleToLongBits(zzn(obj, j3));
                        byte[] bArr7 = zznl.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i6 = i3 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        floatToIntBits = Float.floatToIntBits(zzo(obj, j3));
                        i6 = floatToIntBits + i4;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        doubleToLongBits = zzv(obj, j3);
                        byte[] bArr8 = zznl.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i6 = i3 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        doubleToLongBits = zzv(obj, j3);
                        byte[] bArr9 = zznl.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i6 = i3 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        zzc = zzp(obj, j3);
                        i6 = i3 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        doubleToLongBits = zzv(obj, j3);
                        byte[] bArr10 = zznl.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i6 = i3 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        zzc = zzp(obj, j3);
                        i6 = i3 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        floatToIntBits = zznl.zza(zzS(obj, j3));
                        i6 = floatToIntBits + i4;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        floatToIntBits = ((String) zzps.zzf(obj, j3)).hashCode();
                        i6 = floatToIntBits + i4;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        floatToIntBits = zzps.zzf(obj, j3).hashCode();
                        i6 = floatToIntBits + i4;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        floatToIntBits = zzps.zzf(obj, j3).hashCode();
                        i6 = floatToIntBits + i4;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        zzc = zzp(obj, j3);
                        i6 = i3 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        zzc = zzp(obj, j3);
                        i6 = i3 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        zzc = zzp(obj, j3);
                        i6 = i3 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        doubleToLongBits = zzv(obj, j3);
                        byte[] bArr11 = zznl.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i6 = i3 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        zzc = zzp(obj, j3);
                        i6 = i3 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzR(obj, i9, i7)) {
                        i3 = i6 * 53;
                        doubleToLongBits = zzv(obj, j3);
                        byte[] bArr12 = zznl.zzb;
                        zzc = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i6 = i3 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzR(obj, i9, i7)) {
                        i4 = i6 * 53;
                        floatToIntBits = zzps.zzf(obj, j3).hashCode();
                        i6 = floatToIntBits + i4;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = ((zznd) obj).zzc.hashCode() + (i6 * 53);
        if (this.zzh) {
            return (hashCode * 53) + ((zzna) obj).zzb.zza.hashCode();
        }
        return hashCode;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x0e07, code lost:
        if (r11 == 1048575) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:533:0x0e09, code lost:
        r36.putInt(r7, r11, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:534:0x0e0f, code lost:
        r11 = r6.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:536:0x0e14, code lost:
        if (r11 >= r6.zzl) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:537:0x0e16, code lost:
        zzy(r34, r6.zzj[r11], null, r6.zzm, r34);
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:539:0x0e2b, code lost:
        if (r9 != 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:540:0x0e2d, code lost:
        if (r8 != r14) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:543:0x0e35, code lost:
        throw new com.google.android.recaptcha.internal.zznn("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:544:0x0e36, code lost:
        if (r8 > r14) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:545:0x0e38, code lost:
        if (r10 != r9) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:546:0x0e3a, code lost:
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:548:0x0e40, code lost:
        throw new com.google.android.recaptcha.internal.zznn("Failed to parse the message.");
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x069c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:191:0x05a0 -> B:192:0x05a1). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:224:0x0647 -> B:225:0x0648). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:244:0x0699 -> B:245:0x069a). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzc(java.lang.Object r34, byte[] r35, int r36, int r37, int r38, com.google.android.recaptcha.internal.zzkt r39) {
        /*
            Method dump skipped, instructions count: 3834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzol.zzc(java.lang.Object, byte[], int, int, int, com.google.android.recaptcha.internal.zzkt):int");
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final Object zze() {
        return ((zznd) this.zzg).zzv();
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzf(Object obj) {
        if (zzQ(obj)) {
            if (obj instanceof zznd) {
                zznd zzndVar = (zznd) obj;
                zzndVar.zzJ(f.API_PRIORITY_OTHER);
                zzndVar.zza = 0;
                zzndVar.zzH();
            }
            int[] iArr = this.zzc;
            for (int i3 = 0; i3 < iArr.length; i3 += 3) {
                int zzu = zzu(i3);
                int i4 = 1048575 & zzu;
                int zzt = zzt(zzu);
                long j3 = i4;
                if (zzt != 9) {
                    if (zzt != 60 && zzt != 68) {
                        switch (zzt) {
                            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((zznk) zzps.zzf(obj, j3)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j3);
                                if (object != null) {
                                    ((zzoc) object).zzc();
                                    unsafe.putObject(obj, j3, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzR(obj, this.zzc[i3], i3)) {
                        zzx(i3).zzf(zzb.getObject(obj, j3));
                    }
                }
                if (zzN(obj, i3)) {
                    zzx(i3).zzf(zzb.getObject(obj, j3));
                }
            }
            this.zzm.zzi(obj);
            if (this.zzh) {
                this.zzn.zza(obj);
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int zzu = zzu(i3);
            int i4 = 1048575 & zzu;
            int[] iArr = this.zzc;
            int zzt = zzt(zzu);
            int i5 = iArr[i3];
            long j3 = i4;
            switch (zzt) {
                case 0:
                    if (zzN(obj2, i3)) {
                        zzps.zzo(obj, j3, zzps.zza(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzN(obj2, i3)) {
                        zzps.zzp(obj, j3, zzps.zzb(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzN(obj2, i3)) {
                        zzps.zzr(obj, j3, zzps.zzd(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzN(obj2, i3)) {
                        zzps.zzr(obj, j3, zzps.zzd(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzN(obj2, i3)) {
                        zzps.zzq(obj, j3, zzps.zzc(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzN(obj2, i3)) {
                        zzps.zzr(obj, j3, zzps.zzd(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzN(obj2, i3)) {
                        zzps.zzq(obj, j3, zzps.zzc(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzN(obj2, i3)) {
                        zzps.zzm(obj, j3, zzps.zzw(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzN(obj2, i3)) {
                        zzps.zzs(obj, j3, zzps.zzf(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    zzE(obj, obj2, i3);
                    break;
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    if (zzN(obj2, i3)) {
                        zzps.zzs(obj, j3, zzps.zzf(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzN(obj2, i3)) {
                        zzps.zzq(obj, j3, zzps.zzc(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    if (zzN(obj2, i3)) {
                        zzps.zzq(obj, j3, zzps.zzc(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzN(obj2, i3)) {
                        zzps.zzq(obj, j3, zzps.zzc(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzN(obj2, i3)) {
                        zzps.zzr(obj, j3, zzps.zzd(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzN(obj2, i3)) {
                        zzps.zzq(obj, j3, zzps.zzc(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzN(obj2, i3)) {
                        zzps.zzr(obj, j3, zzps.zzd(obj2, j3));
                        zzH(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    zzE(obj, obj2, i3);
                    break;
                case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zznk zznkVar = (zznk) zzps.zzf(obj, j3);
                    zznk zznkVar2 = (zznk) zzps.zzf(obj2, j3);
                    int size = zznkVar.size();
                    int size2 = zznkVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!zznkVar.zzc()) {
                            zznkVar = zznkVar.zzd(size2 + size);
                        }
                        zznkVar.addAll(zznkVar2);
                    }
                    if (size > 0) {
                        zznkVar2 = zznkVar;
                    }
                    zzps.zzs(obj, j3, zznkVar2);
                    break;
                case 50:
                    int i6 = zzoy.zza;
                    zzps.zzs(obj, j3, zzod.zzb(zzps.zzf(obj, j3), zzps.zzf(obj2, j3)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzR(obj2, i5, i3)) {
                        zzps.zzs(obj, j3, zzps.zzf(obj2, j3));
                        zzI(obj, i5, i3);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzF(obj, obj2, i3);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzR(obj2, i5, i3)) {
                        zzps.zzs(obj, j3, zzps.zzf(obj2, j3));
                        zzI(obj, i5, i3);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzF(obj, obj2, i3);
                    break;
            }
        }
        zzoy.zzq(this.zzm, obj, obj2);
        if (this.zzh) {
            zzoy.zzp(this.zzn, obj, obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0156  */
    @Override // com.google.android.recaptcha.internal.zzow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzh(java.lang.Object r13, com.google.android.recaptcha.internal.zzov r14, com.google.android.recaptcha.internal.zzmo r15) {
        /*
            Method dump skipped, instructions count: 1822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzol.zzh(java.lang.Object, com.google.android.recaptcha.internal.zzov, com.google.android.recaptcha.internal.zzmo):void");
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzi(Object obj, byte[] bArr, int i3, int i4, zzkt zzktVar) {
        zzc(obj, bArr, i3, i4, 0, zzktVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0745  */
    @Override // com.google.android.recaptcha.internal.zzow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzj(java.lang.Object r25, com.google.android.recaptcha.internal.zzpy r26) {
        /*
            Method dump skipped, instructions count: 2034
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzol.zzj(java.lang.Object, com.google.android.recaptcha.internal.zzpy):void");
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final boolean zzk(Object obj, Object obj2) {
        boolean zzF;
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int zzu = zzu(i3);
            long j3 = zzu & 1048575;
            switch (zzt(zzu)) {
                case 0:
                    if (zzL(obj, obj2, i3) && Double.doubleToLongBits(zzps.zza(obj, j3)) == Double.doubleToLongBits(zzps.zza(obj2, j3))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (zzL(obj, obj2, i3) && Float.floatToIntBits(zzps.zzb(obj, j3)) == Float.floatToIntBits(zzps.zzb(obj2, j3))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (zzL(obj, obj2, i3) && zzps.zzd(obj, j3) == zzps.zzd(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (zzL(obj, obj2, i3) && zzps.zzd(obj, j3) == zzps.zzd(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (zzL(obj, obj2, i3) && zzps.zzc(obj, j3) == zzps.zzc(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (zzL(obj, obj2, i3) && zzps.zzd(obj, j3) == zzps.zzd(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (zzL(obj, obj2, i3) && zzps.zzc(obj, j3) == zzps.zzc(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (zzL(obj, obj2, i3) && zzps.zzw(obj, j3) == zzps.zzw(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (zzL(obj, obj2, i3) && zzoy.zzF(zzps.zzf(obj, j3), zzps.zzf(obj2, j3))) {
                        continue;
                    }
                    return false;
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    if (zzL(obj, obj2, i3) && zzoy.zzF(zzps.zzf(obj, j3), zzps.zzf(obj2, j3))) {
                        continue;
                    }
                    return false;
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    if (zzL(obj, obj2, i3) && zzoy.zzF(zzps.zzf(obj, j3), zzps.zzf(obj2, j3))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (zzL(obj, obj2, i3) && zzps.zzc(obj, j3) == zzps.zzc(obj2, j3)) {
                        continue;
                    }
                    return false;
                case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    if (zzL(obj, obj2, i3) && zzps.zzc(obj, j3) == zzps.zzc(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (zzL(obj, obj2, i3) && zzps.zzc(obj, j3) == zzps.zzc(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (zzL(obj, obj2, i3) && zzps.zzd(obj, j3) == zzps.zzd(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (zzL(obj, obj2, i3) && zzps.zzc(obj, j3) == zzps.zzc(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (zzL(obj, obj2, i3) && zzps.zzd(obj, j3) == zzps.zzd(obj2, j3)) {
                        continue;
                    }
                    return false;
                case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    if (zzL(obj, obj2, i3) && zzoy.zzF(zzps.zzf(obj, j3), zzps.zzf(obj2, j3))) {
                        continue;
                    }
                    return false;
                case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzF = zzoy.zzF(zzps.zzf(obj, j3), zzps.zzf(obj2, j3));
                    break;
                case 50:
                    zzF = zzoy.zzF(zzps.zzf(obj, j3), zzps.zzf(obj2, j3));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long zzr = zzr(i3) & 1048575;
                    if (zzps.zzc(obj, zzr) == zzps.zzc(obj2, zzr) && zzoy.zzF(zzps.zzf(obj, j3), zzps.zzf(obj2, j3))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!zzF) {
                return false;
            }
        }
        if (!((zznd) obj).zzc.equals(((zznd) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzna) obj).zzb.equals(((zzna) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final boolean zzl(Object obj) {
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i6 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i8 = iArr[i6];
            int i9 = iArr2[i8];
            int zzu = zzu(i8);
            int i10 = this.zzc[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i7) {
                if (i11 != 1048575) {
                    i5 = zzb.getInt(obj, i11);
                }
                i4 = i5;
                i3 = i11;
            } else {
                i3 = i7;
                i4 = i5;
            }
            if ((268435456 & zzu) != 0 && !zzO(obj, i8, i3, i4, i12)) {
                return false;
            }
            int zzt = zzt(zzu);
            if (zzt != 9 && zzt != 17) {
                if (zzt != 27) {
                    if (zzt != 60 && zzt != 68) {
                        if (zzt != 49) {
                            if (zzt == 50 && !((zzoc) zzps.zzf(obj, zzu & 1048575)).isEmpty()) {
                                zzob zzobVar = (zzob) zzz(i8);
                                throw null;
                            }
                        }
                    } else if (zzR(obj, i9, i8) && !zzP(obj, zzu, zzx(i8))) {
                        return false;
                    }
                }
                List list = (List) zzps.zzf(obj, zzu & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzow zzx = zzx(i8);
                    for (int i13 = 0; i13 < list.size(); i13++) {
                        if (!zzx.zzl(list.get(i13))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (zzO(obj, i8, i3, i4, i12) && !zzP(obj, zzu, zzx(i8))) {
                return false;
            }
            i6++;
            i7 = i3;
            i5 = i4;
        }
        if (this.zzh && !((zzna) obj).zzb.zzk()) {
            return false;
        }
        return true;
    }
}
