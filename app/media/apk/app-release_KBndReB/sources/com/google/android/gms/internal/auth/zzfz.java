package com.google.android.gms.internal.auth;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import n1.A0;
import n1.H0;
import sun.misc.Unsafe;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzfz<T> implements zzgh<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhi.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfw zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzfk zzl;
    private final zzgy zzm;
    private final zzel zzn;
    private final zzgb zzo;
    private final zzfr zzp;

    private zzfz(int[] iArr, Object[] objArr, int i3, int i4, zzfw zzfwVar, boolean z3, boolean z4, int[] iArr2, int i5, int i6, zzgb zzgbVar, zzfk zzfkVar, zzgy zzgyVar, zzel zzelVar, zzfr zzfrVar, byte[] bArr) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i3;
        this.zzf = i4;
        this.zzh = z3;
        this.zzi = iArr2;
        this.zzj = i5;
        this.zzk = i6;
        this.zzo = zzgbVar;
        this.zzl = zzfkVar;
        this.zzm = zzgyVar;
        this.zzn = zzelVar;
        this.zzg = zzfwVar;
        this.zzp = zzfrVar;
    }

    private static Field zzA(Class cls, String str) {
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

    private final void zzB(Object obj, Object obj2, int i3) {
        long zzv = zzv(i3) & 1048575;
        if (!zzG(obj2, i3)) {
            return;
        }
        Object zzf = zzhi.zzf(obj, zzv);
        Object zzf2 = zzhi.zzf(obj2, zzv);
        if (zzf != null && zzf2 != null) {
            zzhi.zzp(obj, zzv, zzez.zzg(zzf, zzf2));
            zzD(obj, i3);
        } else if (zzf2 != null) {
            zzhi.zzp(obj, zzv, zzf2);
            zzD(obj, i3);
        }
    }

    private final void zzC(Object obj, Object obj2, int i3) {
        Object obj3;
        int zzv = zzv(i3);
        int i4 = this.zzc[i3];
        long j3 = zzv & 1048575;
        if (!zzJ(obj2, i4, i3)) {
            return;
        }
        if (zzJ(obj, i4, i3)) {
            obj3 = zzhi.zzf(obj, j3);
        } else {
            obj3 = null;
        }
        Object zzf = zzhi.zzf(obj2, j3);
        if (obj3 != null && zzf != null) {
            zzhi.zzp(obj, j3, zzez.zzg(obj3, zzf));
            zzE(obj, i4, i3);
        } else if (zzf != null) {
            zzhi.zzp(obj, j3, zzf);
            zzE(obj, i4, i3);
        }
    }

    private final void zzD(Object obj, int i3) {
        int zzs = zzs(i3);
        long j3 = 1048575 & zzs;
        if (j3 == 1048575) {
            return;
        }
        zzhi.zzn(obj, j3, (1 << (zzs >>> 20)) | zzhi.zzc(obj, j3));
    }

    private final void zzE(Object obj, int i3, int i4) {
        zzhi.zzn(obj, zzs(i4) & 1048575, i3);
    }

    private final boolean zzF(Object obj, Object obj2, int i3) {
        if (zzG(obj, i3) == zzG(obj2, i3)) {
            return true;
        }
        return false;
    }

    private final boolean zzG(Object obj, int i3) {
        int zzs = zzs(i3);
        long j3 = zzs & 1048575;
        if (j3 == 1048575) {
            int zzv = zzv(i3);
            long j4 = zzv & 1048575;
            switch (zzu(zzv)) {
                case 0:
                    if (Double.doubleToRawLongBits(zzhi.zza(obj, j4)) == 0) {
                        return false;
                    }
                    return true;
                case 1:
                    if (Float.floatToRawIntBits(zzhi.zzb(obj, j4)) == 0) {
                        return false;
                    }
                    return true;
                case 2:
                    if (zzhi.zzd(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 3:
                    if (zzhi.zzd(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 4:
                    if (zzhi.zzc(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 5:
                    if (zzhi.zzd(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 6:
                    if (zzhi.zzc(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 7:
                    return zzhi.zzt(obj, j4);
                case 8:
                    Object zzf = zzhi.zzf(obj, j4);
                    if (zzf instanceof String) {
                        if (((String) zzf).isEmpty()) {
                            return false;
                        }
                        return true;
                    } else if (zzf instanceof zzee) {
                        if (zzee.zzb.equals(zzf)) {
                            return false;
                        }
                        return true;
                    } else {
                        throw new IllegalArgumentException();
                    }
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    if (zzhi.zzf(obj, j4) == null) {
                        return false;
                    }
                    return true;
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    if (zzee.zzb.equals(zzhi.zzf(obj, j4))) {
                        return false;
                    }
                    return true;
                case 11:
                    if (zzhi.zzc(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    if (zzhi.zzc(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 13:
                    if (zzhi.zzc(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 14:
                    if (zzhi.zzd(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 15:
                    if (zzhi.zzc(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 16:
                    if (zzhi.zzd(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    if (zzhi.zzf(obj, j4) == null) {
                        return false;
                    }
                    return true;
                default:
                    throw new IllegalArgumentException();
            }
        } else if ((zzhi.zzc(obj, j3) & (1 << (zzs >>> 20))) == 0) {
            return false;
        } else {
            return true;
        }
    }

    private final boolean zzH(Object obj, int i3, int i4, int i5, int i6) {
        if (i4 == 1048575) {
            return zzG(obj, i3);
        }
        if ((i5 & i6) != 0) {
            return true;
        }
        return false;
    }

    private static boolean zzI(Object obj, int i3, zzgh zzghVar) {
        return zzghVar.zzi(zzhi.zzf(obj, i3 & 1048575));
    }

    private final boolean zzJ(Object obj, int i3, int i4) {
        if (zzhi.zzc(obj, zzs(i4) & 1048575) == i3) {
            return true;
        }
        return false;
    }

    public static zzgz zzc(Object obj) {
        zzeu zzeuVar = (zzeu) obj;
        zzgz zzgzVar = zzeuVar.zzc;
        if (zzgzVar == zzgz.zza()) {
            zzgz zzc = zzgz.zzc();
            zzeuVar.zzc = zzc;
            return zzc;
        }
        return zzgzVar;
    }

    public static zzfz zzj(Class cls, zzft zzftVar, zzgb zzgbVar, zzfk zzfkVar, zzgy zzgyVar, zzel zzelVar, zzfr zzfrVar) {
        if (zzftVar instanceof zzgg) {
            return zzk((zzgg) zzftVar, zzgbVar, zzfkVar, zzgyVar, zzelVar, zzfrVar);
        }
        zzgv zzgvVar = (zzgv) zzftVar;
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x038a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.auth.zzfz zzk(com.google.android.gms.internal.auth.zzgg r34, com.google.android.gms.internal.auth.zzgb r35, com.google.android.gms.internal.auth.zzfk r36, com.google.android.gms.internal.auth.zzgy r37, com.google.android.gms.internal.auth.zzel r38, com.google.android.gms.internal.auth.zzfr r39) {
        /*
            Method dump skipped, instructions count: 1019
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzfz.zzk(com.google.android.gms.internal.auth.zzgg, com.google.android.gms.internal.auth.zzgb, com.google.android.gms.internal.auth.zzfk, com.google.android.gms.internal.auth.zzgy, com.google.android.gms.internal.auth.zzel, com.google.android.gms.internal.auth.zzfr):com.google.android.gms.internal.auth.zzfz");
    }

    private static int zzl(Object obj, long j3) {
        return ((Integer) zzhi.zzf(obj, j3)).intValue();
    }

    private final int zzm(Object obj, byte[] bArr, int i3, int i4, int i5, long j3, zzds zzdsVar) {
        Unsafe unsafe = zzb;
        Object zzz = zzz(i5);
        Object object = unsafe.getObject(obj, j3);
        if (!((zzfq) object).zze()) {
            zzfq zzb2 = zzfq.zza().zzb();
            zzfr.zza(zzb2, object);
            unsafe.putObject(obj, j3, zzb2);
        }
        zzfp zzfpVar = (zzfp) zzz;
        throw null;
    }

    private final int zzn(Object obj, byte[] bArr, int i3, int i4, int i5, int i6, int i7, int i8, int i9, long j3, int i10, zzds zzdsVar) {
        Unsafe unsafe = zzb;
        long j4 = this.zzc[i10 + 2] & 1048575;
        switch (i9) {
            case 51:
                if (i7 == 1) {
                    unsafe.putObject(obj, j3, Double.valueOf(Double.longBitsToDouble(zzdt.zzn(bArr, i3))));
                    unsafe.putInt(obj, j4, i6);
                    return i3 + 8;
                }
                break;
            case 52:
                if (i7 == 5) {
                    unsafe.putObject(obj, j3, Float.valueOf(Float.intBitsToFloat(zzdt.zzb(bArr, i3))));
                    unsafe.putInt(obj, j4, i6);
                    return i3 + 4;
                }
                break;
            case 53:
            case 54:
                if (i7 == 0) {
                    int zzm = zzdt.zzm(bArr, i3, zzdsVar);
                    unsafe.putObject(obj, j3, Long.valueOf(zzdsVar.zzb));
                    unsafe.putInt(obj, j4, i6);
                    return zzm;
                }
                break;
            case 55:
            case 62:
                if (i7 == 0) {
                    int zzj = zzdt.zzj(bArr, i3, zzdsVar);
                    unsafe.putObject(obj, j3, Integer.valueOf(zzdsVar.zza));
                    unsafe.putInt(obj, j4, i6);
                    return zzj;
                }
                break;
            case 56:
            case 65:
                if (i7 == 1) {
                    unsafe.putObject(obj, j3, Long.valueOf(zzdt.zzn(bArr, i3)));
                    unsafe.putInt(obj, j4, i6);
                    return i3 + 8;
                }
                break;
            case 57:
            case 64:
                if (i7 == 5) {
                    unsafe.putObject(obj, j3, Integer.valueOf(zzdt.zzb(bArr, i3)));
                    unsafe.putInt(obj, j4, i6);
                    return i3 + 4;
                }
                break;
            case 58:
                if (i7 == 0) {
                    int zzm2 = zzdt.zzm(bArr, i3, zzdsVar);
                    unsafe.putObject(obj, j3, Boolean.valueOf(zzdsVar.zzb != 0));
                    unsafe.putInt(obj, j4, i6);
                    return zzm2;
                }
                break;
            case 59:
                if (i7 == 2) {
                    int zzj2 = zzdt.zzj(bArr, i3, zzdsVar);
                    int i11 = zzdsVar.zza;
                    if (i11 == 0) {
                        unsafe.putObject(obj, j3, "");
                    } else if ((i8 & 536870912) != 0 && !zzhm.zzd(bArr, zzj2, zzj2 + i11)) {
                        throw zzfa.zzb();
                    } else {
                        unsafe.putObject(obj, j3, new String(bArr, zzj2, i11, zzez.zzb));
                        zzj2 += i11;
                    }
                    unsafe.putInt(obj, j4, i6);
                    return zzj2;
                }
                break;
            case 60:
                if (i7 == 2) {
                    int zzd = zzdt.zzd(zzy(i10), bArr, i3, i4, zzdsVar);
                    Object object = unsafe.getInt(obj, j4) == i6 ? unsafe.getObject(obj, j3) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j3, zzdsVar.zzc);
                    } else {
                        unsafe.putObject(obj, j3, zzez.zzg(object, zzdsVar.zzc));
                    }
                    unsafe.putInt(obj, j4, i6);
                    return zzd;
                }
                break;
            case 61:
                if (i7 == 2) {
                    int zza2 = zzdt.zza(bArr, i3, zzdsVar);
                    unsafe.putObject(obj, j3, zzdsVar.zzc);
                    unsafe.putInt(obj, j4, i6);
                    return zza2;
                }
                break;
            case 63:
                if (i7 == 0) {
                    int zzj3 = zzdt.zzj(bArr, i3, zzdsVar);
                    int i12 = zzdsVar.zza;
                    zzex zzx = zzx(i10);
                    if (zzx != null && !zzx.zza()) {
                        zzc(obj).zzf(i5, Long.valueOf(i12));
                    } else {
                        unsafe.putObject(obj, j3, Integer.valueOf(i12));
                        unsafe.putInt(obj, j4, i6);
                    }
                    return zzj3;
                }
                break;
            case 66:
                if (i7 == 0) {
                    int zzj4 = zzdt.zzj(bArr, i3, zzdsVar);
                    unsafe.putObject(obj, j3, Integer.valueOf(zzei.zzb(zzdsVar.zza)));
                    unsafe.putInt(obj, j4, i6);
                    return zzj4;
                }
                break;
            case 67:
                if (i7 == 0) {
                    int zzm3 = zzdt.zzm(bArr, i3, zzdsVar);
                    unsafe.putObject(obj, j3, Long.valueOf(zzei.zzc(zzdsVar.zzb)));
                    unsafe.putInt(obj, j4, i6);
                    return zzm3;
                }
                break;
            case 68:
                if (i7 == 3) {
                    int zzc = zzdt.zzc(zzy(i10), bArr, i3, i4, (i5 & (-8)) | 4, zzdsVar);
                    Object object2 = unsafe.getInt(obj, j4) == i6 ? unsafe.getObject(obj, j3) : null;
                    if (object2 == null) {
                        unsafe.putObject(obj, j3, zzdsVar.zzc);
                    } else {
                        unsafe.putObject(obj, j3, zzez.zzg(object2, zzdsVar.zzc));
                    }
                    unsafe.putInt(obj, j4, i6);
                    return zzc;
                }
                break;
        }
        return i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v22, types: [int] */
    private final int zzo(Object obj, byte[] bArr, int i3, int i4, zzds zzdsVar) {
        byte b3;
        int i5;
        int zzq;
        int i6;
        int i7;
        int i8;
        Unsafe unsafe;
        int i9;
        int i10;
        int i11;
        int i12;
        int zzm;
        boolean z3;
        int zzd;
        int i13;
        int i14;
        int i15;
        int i16;
        zzfz<T> zzfzVar = this;
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i17 = i4;
        zzds zzdsVar2 = zzdsVar;
        Unsafe unsafe2 = zzb;
        int i18 = 1048575;
        int i19 = -1;
        int i20 = i3;
        int i21 = -1;
        int i22 = 1048575;
        int i23 = 0;
        int i24 = 0;
        while (i20 < i17) {
            int i25 = i20 + 1;
            byte b4 = bArr2[i20];
            if (b4 < 0) {
                i5 = zzdt.zzk(b4, bArr2, i25, zzdsVar2);
                b3 = zzdsVar2.zza;
            } else {
                b3 = b4;
                i5 = i25;
            }
            int i26 = b3 >>> 3;
            int i27 = b3 & 7;
            if (i26 > i21) {
                zzq = zzfzVar.zzr(i26, i23 / 3);
            } else {
                zzq = zzfzVar.zzq(i26);
            }
            int i28 = zzq;
            if (i28 == i19) {
                i6 = i5;
                i7 = i26;
                i8 = i19;
                unsafe = unsafe2;
                i9 = 0;
            } else {
                int[] iArr = zzfzVar.zzc;
                int i29 = iArr[i28 + 1];
                int zzu = zzu(i29);
                long j3 = i29 & i18;
                if (zzu <= 17) {
                    int i30 = iArr[i28 + 2];
                    int i31 = 1 << (i30 >>> 20);
                    int i32 = i30 & 1048575;
                    if (i32 != i22) {
                        if (i22 != 1048575) {
                            unsafe2.putInt(obj2, i22, i24);
                        }
                        if (i32 != 1048575) {
                            i24 = unsafe2.getInt(obj2, i32);
                        }
                        i22 = i32;
                    }
                    switch (zzu) {
                        case 0:
                            zzdsVar2 = zzdsVar;
                            i10 = i28;
                            i11 = i5;
                            i12 = 1048575;
                            i7 = i26;
                            if (i27 == 1) {
                                zzhi.zzl(obj2, j3, Double.longBitsToDouble(zzdt.zzn(bArr2, i11)));
                                i20 = i11 + 8;
                                i24 |= i31;
                                i23 = i10;
                                i21 = i7;
                                i18 = i12;
                                i19 = -1;
                                break;
                            } else {
                                i6 = i11;
                                unsafe = unsafe2;
                                i9 = i10;
                                i8 = -1;
                                break;
                            }
                        case 1:
                            zzdsVar2 = zzdsVar;
                            i10 = i28;
                            i11 = i5;
                            i12 = 1048575;
                            i7 = i26;
                            if (i27 == 5) {
                                zzhi.zzm(obj2, j3, Float.intBitsToFloat(zzdt.zzb(bArr2, i11)));
                                i20 = i11 + 4;
                                i24 |= i31;
                                i23 = i10;
                                i21 = i7;
                                i18 = i12;
                                i19 = -1;
                                break;
                            } else {
                                i6 = i11;
                                unsafe = unsafe2;
                                i9 = i10;
                                i8 = -1;
                                break;
                            }
                        case 2:
                        case 3:
                            zzdsVar2 = zzdsVar;
                            i10 = i28;
                            i11 = i5;
                            i12 = 1048575;
                            i7 = i26;
                            if (i27 == 0) {
                                zzm = zzdt.zzm(bArr2, i11, zzdsVar2);
                                unsafe2.putLong(obj, j3, zzdsVar2.zzb);
                                i24 |= i31;
                                i20 = zzm;
                                i23 = i10;
                                i21 = i7;
                                i18 = i12;
                                i19 = -1;
                                break;
                            } else {
                                i6 = i11;
                                unsafe = unsafe2;
                                i9 = i10;
                                i8 = -1;
                                break;
                            }
                        case 4:
                        case 11:
                            zzdsVar2 = zzdsVar;
                            i10 = i28;
                            i11 = i5;
                            i12 = 1048575;
                            i7 = i26;
                            if (i27 == 0) {
                                i20 = zzdt.zzj(bArr2, i11, zzdsVar2);
                                unsafe2.putInt(obj2, j3, zzdsVar2.zza);
                                i24 |= i31;
                                i23 = i10;
                                i21 = i7;
                                i18 = i12;
                                i19 = -1;
                                break;
                            } else {
                                i6 = i11;
                                unsafe = unsafe2;
                                i9 = i10;
                                i8 = -1;
                                break;
                            }
                        case 5:
                        case 14:
                            zzdsVar2 = zzdsVar;
                            i10 = i28;
                            i12 = 1048575;
                            i7 = i26;
                            if (i27 != 1) {
                                i11 = i5;
                                i6 = i11;
                                unsafe = unsafe2;
                                i9 = i10;
                                i8 = -1;
                                break;
                            } else {
                                i11 = i5;
                                unsafe2.putLong(obj, j3, zzdt.zzn(bArr2, i5));
                                i20 = i11 + 8;
                                i24 |= i31;
                                i23 = i10;
                                i21 = i7;
                                i18 = i12;
                                i19 = -1;
                                break;
                            }
                        case 6:
                        case 13:
                            zzdsVar2 = zzdsVar;
                            i10 = i28;
                            i12 = 1048575;
                            i7 = i26;
                            if (i27 != 5) {
                                i11 = i5;
                                i6 = i11;
                                unsafe = unsafe2;
                                i9 = i10;
                                i8 = -1;
                                break;
                            } else {
                                unsafe2.putInt(obj2, j3, zzdt.zzb(bArr2, i5));
                                i20 = i5 + 4;
                                i24 |= i31;
                                i23 = i10;
                                i21 = i7;
                                i18 = i12;
                                i19 = -1;
                                break;
                            }
                        case 7:
                            zzdsVar2 = zzdsVar;
                            i10 = i28;
                            i12 = 1048575;
                            i7 = i26;
                            if (i27 != 0) {
                                i11 = i5;
                                i6 = i11;
                                unsafe = unsafe2;
                                i9 = i10;
                                i8 = -1;
                                break;
                            } else {
                                i20 = zzdt.zzm(bArr2, i5, zzdsVar2);
                                if (zzdsVar2.zzb != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                zzhi.zzk(obj2, j3, z3);
                                i24 |= i31;
                                i23 = i10;
                                i21 = i7;
                                i18 = i12;
                                i19 = -1;
                                break;
                            }
                        case 8:
                            zzdsVar2 = zzdsVar;
                            i10 = i28;
                            i12 = 1048575;
                            i7 = i26;
                            if (i27 != 2) {
                                i11 = i5;
                                i6 = i11;
                                unsafe = unsafe2;
                                i9 = i10;
                                i8 = -1;
                                break;
                            } else {
                                if ((536870912 & i29) == 0) {
                                    i20 = zzdt.zzg(bArr2, i5, zzdsVar2);
                                } else {
                                    i20 = zzdt.zzh(bArr2, i5, zzdsVar2);
                                }
                                unsafe2.putObject(obj2, j3, zzdsVar2.zzc);
                                i24 |= i31;
                                i23 = i10;
                                i21 = i7;
                                i18 = i12;
                                i19 = -1;
                                break;
                            }
                        case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            zzdsVar2 = zzdsVar;
                            i10 = i28;
                            i12 = 1048575;
                            i7 = i26;
                            if (i27 != 2) {
                                i11 = i5;
                                i6 = i11;
                                unsafe = unsafe2;
                                i9 = i10;
                                i8 = -1;
                                break;
                            } else {
                                zzd = zzdt.zzd(zzfzVar.zzy(i10), bArr2, i5, i17, zzdsVar2);
                                Object object = unsafe2.getObject(obj2, j3);
                                if (object == null) {
                                    unsafe2.putObject(obj2, j3, zzdsVar2.zzc);
                                } else {
                                    unsafe2.putObject(obj2, j3, zzez.zzg(object, zzdsVar2.zzc));
                                }
                                i24 |= i31;
                                i20 = zzd;
                                i23 = i10;
                                i21 = i7;
                                i18 = i12;
                                i19 = -1;
                                break;
                            }
                        case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            zzdsVar2 = zzdsVar;
                            i10 = i28;
                            i12 = 1048575;
                            i7 = i26;
                            if (i27 != 2) {
                                i11 = i5;
                                i6 = i11;
                                unsafe = unsafe2;
                                i9 = i10;
                                i8 = -1;
                                break;
                            } else {
                                zzd = zzdt.zza(bArr2, i5, zzdsVar2);
                                unsafe2.putObject(obj2, j3, zzdsVar2.zzc);
                                i24 |= i31;
                                i20 = zzd;
                                i23 = i10;
                                i21 = i7;
                                i18 = i12;
                                i19 = -1;
                                break;
                            }
                        case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            zzdsVar2 = zzdsVar;
                            i10 = i28;
                            i12 = 1048575;
                            i7 = i26;
                            if (i27 != 0) {
                                i11 = i5;
                                i6 = i11;
                                unsafe = unsafe2;
                                i9 = i10;
                                i8 = -1;
                                break;
                            } else {
                                zzd = zzdt.zzj(bArr2, i5, zzdsVar2);
                                unsafe2.putInt(obj2, j3, zzdsVar2.zza);
                                i24 |= i31;
                                i20 = zzd;
                                i23 = i10;
                                i21 = i7;
                                i18 = i12;
                                i19 = -1;
                                break;
                            }
                        case 15:
                            zzdsVar2 = zzdsVar;
                            i10 = i28;
                            i12 = 1048575;
                            i7 = i26;
                            if (i27 != 0) {
                                i11 = i5;
                                i6 = i11;
                                unsafe = unsafe2;
                                i9 = i10;
                                i8 = -1;
                                break;
                            } else {
                                zzd = zzdt.zzj(bArr2, i5, zzdsVar2);
                                unsafe2.putInt(obj2, j3, zzei.zzb(zzdsVar2.zza));
                                i24 |= i31;
                                i20 = zzd;
                                i23 = i10;
                                i21 = i7;
                                i18 = i12;
                                i19 = -1;
                                break;
                            }
                        case 16:
                            if (i27 == 0) {
                                zzdsVar2 = zzdsVar;
                                zzm = zzdt.zzm(bArr2, i5, zzdsVar2);
                                i10 = i28;
                                i7 = i26;
                                i12 = 1048575;
                                unsafe2.putLong(obj, j3, zzei.zzc(zzdsVar2.zzb));
                                i24 |= i31;
                                i20 = zzm;
                                i23 = i10;
                                i21 = i7;
                                i18 = i12;
                                i19 = -1;
                                break;
                            } else {
                                i7 = i26;
                                i10 = i28;
                                i11 = i5;
                                i6 = i11;
                                unsafe = unsafe2;
                                i9 = i10;
                                i8 = -1;
                                break;
                            }
                        default:
                            i7 = i26;
                            i10 = i28;
                            i11 = i5;
                            i6 = i11;
                            unsafe = unsafe2;
                            i9 = i10;
                            i8 = -1;
                            break;
                    }
                } else {
                    zzdsVar2 = zzdsVar;
                    i10 = i28;
                    int i33 = i5;
                    i12 = 1048575;
                    i7 = i26;
                    if (zzu == 27) {
                        if (i27 == 2) {
                            zzey zzeyVar = (zzey) unsafe2.getObject(obj2, j3);
                            if (!zzeyVar.zzc()) {
                                int size = zzeyVar.size();
                                if (size == 0) {
                                    i16 = 10;
                                } else {
                                    i16 = size + size;
                                }
                                zzeyVar = zzeyVar.zzd(i16);
                                unsafe2.putObject(obj2, j3, zzeyVar);
                            }
                            i20 = zzdt.zze(zzfzVar.zzy(i10), b3, bArr, i33, i4, zzeyVar, zzdsVar);
                            i24 = i24;
                            i23 = i10;
                            i21 = i7;
                            i18 = i12;
                            i19 = -1;
                        } else {
                            i13 = i33;
                            i14 = i24;
                            i15 = i22;
                            unsafe = unsafe2;
                            i9 = i10;
                            i8 = -1;
                        }
                    } else if (zzu <= 49) {
                        i14 = i24;
                        i15 = i22;
                        i8 = -1;
                        unsafe = unsafe2;
                        i9 = i10;
                        i20 = zzp(obj, bArr, i33, i4, b3, i7, i27, i10, i29, zzu, j3, zzdsVar);
                        if (i20 != i33) {
                            obj2 = obj;
                            bArr2 = bArr;
                            i17 = i4;
                            zzdsVar2 = zzdsVar;
                            i22 = i15;
                            i19 = i8;
                            i21 = i7;
                            i24 = i14;
                            i23 = i9;
                            unsafe2 = unsafe;
                            i18 = 1048575;
                            zzfzVar = this;
                        } else {
                            i6 = i20;
                            i22 = i15;
                            i24 = i14;
                        }
                    } else {
                        i13 = i33;
                        i14 = i24;
                        i15 = i22;
                        unsafe = unsafe2;
                        i9 = i10;
                        i8 = -1;
                        if (zzu == 50) {
                            if (i27 == 2) {
                                i20 = zzm(obj, bArr, i13, i4, i9, j3, zzdsVar);
                                if (i20 != i13) {
                                    obj2 = obj;
                                    bArr2 = bArr;
                                    i17 = i4;
                                    zzdsVar2 = zzdsVar;
                                    i22 = i15;
                                    i19 = i8;
                                    i21 = i7;
                                    i24 = i14;
                                    i23 = i9;
                                    unsafe2 = unsafe;
                                    i18 = 1048575;
                                    zzfzVar = this;
                                } else {
                                    i6 = i20;
                                    i22 = i15;
                                    i24 = i14;
                                }
                            }
                        } else {
                            i20 = zzn(obj, bArr, i13, i4, b3, i7, i27, i29, zzu, j3, i9, zzdsVar);
                            if (i20 != i13) {
                                obj2 = obj;
                                bArr2 = bArr;
                                i17 = i4;
                                zzdsVar2 = zzdsVar;
                                i22 = i15;
                                i19 = i8;
                                i21 = i7;
                                i24 = i14;
                                i23 = i9;
                                unsafe2 = unsafe;
                                i18 = 1048575;
                                zzfzVar = this;
                            } else {
                                i6 = i20;
                                i22 = i15;
                                i24 = i14;
                            }
                        }
                    }
                    i6 = i13;
                    i22 = i15;
                    i24 = i14;
                }
            }
            i20 = zzdt.zzi(b3, bArr, i6, i4, zzc(obj), zzdsVar);
            zzfzVar = this;
            obj2 = obj;
            bArr2 = bArr;
            i17 = i4;
            zzdsVar2 = zzdsVar;
            i19 = i8;
            i21 = i7;
            i23 = i9;
            unsafe2 = unsafe;
            i18 = 1048575;
        }
        int i34 = i24;
        int i35 = i22;
        Unsafe unsafe3 = unsafe2;
        if (i35 != i18) {
            unsafe3.putInt(obj, i35, i34);
        }
        if (i20 == i4) {
            return i20;
        }
        throw zzfa.zzd();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0173  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x01ed -> B:106:0x01ee). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:125:0x023b -> B:126:0x023c). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0170 -> B:73:0x0171). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int zzp(java.lang.Object r16, byte[] r17, int r18, int r19, int r20, int r21, int r22, int r23, long r24, int r26, long r27, com.google.android.gms.internal.auth.zzds r29) {
        /*
            Method dump skipped, instructions count: 1170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzfz.zzp(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.auth.zzds):int");
    }

    private final int zzq(int i3) {
        if (i3 >= this.zze && i3 <= this.zzf) {
            return zzt(i3, 0);
        }
        return -1;
    }

    private final int zzr(int i3, int i4) {
        if (i3 >= this.zze && i3 <= this.zzf) {
            return zzt(i3, i4);
        }
        return -1;
    }

    private final int zzs(int i3) {
        return this.zzc[i3 + 2];
    }

    private final int zzt(int i3, int i4) {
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

    private static int zzu(int i3) {
        return (i3 >>> 20) & 255;
    }

    private final int zzv(int i3) {
        return this.zzc[i3 + 1];
    }

    private static long zzw(Object obj, long j3) {
        return ((Long) zzhi.zzf(obj, j3)).longValue();
    }

    private final zzex zzx(int i3) {
        int i4 = i3 / 3;
        return (zzex) this.zzd[i4 + i4 + 1];
    }

    private final zzgh zzy(int i3) {
        int i4 = i3 / 3;
        int i5 = i4 + i4;
        zzgh zzghVar = (zzgh) this.zzd[i5];
        if (zzghVar != null) {
            return zzghVar;
        }
        zzgh zzb2 = zzge.zza().zzb((Class) this.zzd[i5 + 1]);
        this.zzd[i5] = zzb2;
        return zzb2;
    }

    private final Object zzz(int i3) {
        int i4 = i3 / 3;
        return this.zzd[i4 + i4];
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final int zza(Object obj) {
        int i3;
        int zzc;
        int i4;
        int zzc2;
        int length = this.zzc.length;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6 += 3) {
            int zzv = zzv(i6);
            int i7 = this.zzc[i6];
            long j3 = 1048575 & zzv;
            int i8 = 37;
            switch (zzu(zzv)) {
                case 0:
                    i3 = i5 * 53;
                    zzc = zzez.zzc(Double.doubleToLongBits(zzhi.zza(obj, j3)));
                    i5 = zzc + i3;
                    break;
                case 1:
                    i3 = i5 * 53;
                    zzc = Float.floatToIntBits(zzhi.zzb(obj, j3));
                    i5 = zzc + i3;
                    break;
                case 2:
                    i3 = i5 * 53;
                    zzc = zzez.zzc(zzhi.zzd(obj, j3));
                    i5 = zzc + i3;
                    break;
                case 3:
                    i3 = i5 * 53;
                    zzc = zzez.zzc(zzhi.zzd(obj, j3));
                    i5 = zzc + i3;
                    break;
                case 4:
                    i4 = i5 * 53;
                    zzc2 = zzhi.zzc(obj, j3);
                    i5 = i4 + zzc2;
                    break;
                case 5:
                    i3 = i5 * 53;
                    zzc = zzez.zzc(zzhi.zzd(obj, j3));
                    i5 = zzc + i3;
                    break;
                case 6:
                    i4 = i5 * 53;
                    zzc2 = zzhi.zzc(obj, j3);
                    i5 = i4 + zzc2;
                    break;
                case 7:
                    i3 = i5 * 53;
                    zzc = zzez.zza(zzhi.zzt(obj, j3));
                    i5 = zzc + i3;
                    break;
                case 8:
                    i3 = i5 * 53;
                    zzc = ((String) zzhi.zzf(obj, j3)).hashCode();
                    i5 = zzc + i3;
                    break;
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    Object zzf = zzhi.zzf(obj, j3);
                    if (zzf != null) {
                        i8 = zzf.hashCode();
                    }
                    i5 = (i5 * 53) + i8;
                    break;
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    i3 = i5 * 53;
                    zzc = zzhi.zzf(obj, j3).hashCode();
                    i5 = zzc + i3;
                    break;
                case 11:
                    i4 = i5 * 53;
                    zzc2 = zzhi.zzc(obj, j3);
                    i5 = i4 + zzc2;
                    break;
                case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    i4 = i5 * 53;
                    zzc2 = zzhi.zzc(obj, j3);
                    i5 = i4 + zzc2;
                    break;
                case 13:
                    i4 = i5 * 53;
                    zzc2 = zzhi.zzc(obj, j3);
                    i5 = i4 + zzc2;
                    break;
                case 14:
                    i3 = i5 * 53;
                    zzc = zzez.zzc(zzhi.zzd(obj, j3));
                    i5 = zzc + i3;
                    break;
                case 15:
                    i4 = i5 * 53;
                    zzc2 = zzhi.zzc(obj, j3);
                    i5 = i4 + zzc2;
                    break;
                case 16:
                    i3 = i5 * 53;
                    zzc = zzez.zzc(zzhi.zzd(obj, j3));
                    i5 = zzc + i3;
                    break;
                case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    Object zzf2 = zzhi.zzf(obj, j3);
                    if (zzf2 != null) {
                        i8 = zzf2.hashCode();
                    }
                    i5 = (i5 * 53) + i8;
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
                    i3 = i5 * 53;
                    zzc = zzhi.zzf(obj, j3).hashCode();
                    i5 = zzc + i3;
                    break;
                case 50:
                    i3 = i5 * 53;
                    zzc = zzhi.zzf(obj, j3).hashCode();
                    i5 = zzc + i3;
                    break;
                case 51:
                    if (zzJ(obj, i7, i6)) {
                        i3 = i5 * 53;
                        zzc = zzez.zzc(Double.doubleToLongBits(((Double) zzhi.zzf(obj, j3)).doubleValue()));
                        i5 = zzc + i3;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzJ(obj, i7, i6)) {
                        i3 = i5 * 53;
                        zzc = Float.floatToIntBits(((Float) zzhi.zzf(obj, j3)).floatValue());
                        i5 = zzc + i3;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzJ(obj, i7, i6)) {
                        i3 = i5 * 53;
                        zzc = zzez.zzc(zzw(obj, j3));
                        i5 = zzc + i3;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzJ(obj, i7, i6)) {
                        i3 = i5 * 53;
                        zzc = zzez.zzc(zzw(obj, j3));
                        i5 = zzc + i3;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzJ(obj, i7, i6)) {
                        i4 = i5 * 53;
                        zzc2 = zzl(obj, j3);
                        i5 = i4 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzJ(obj, i7, i6)) {
                        i3 = i5 * 53;
                        zzc = zzez.zzc(zzw(obj, j3));
                        i5 = zzc + i3;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzJ(obj, i7, i6)) {
                        i4 = i5 * 53;
                        zzc2 = zzl(obj, j3);
                        i5 = i4 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzJ(obj, i7, i6)) {
                        i3 = i5 * 53;
                        zzc = zzez.zza(((Boolean) zzhi.zzf(obj, j3)).booleanValue());
                        i5 = zzc + i3;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzJ(obj, i7, i6)) {
                        i3 = i5 * 53;
                        zzc = ((String) zzhi.zzf(obj, j3)).hashCode();
                        i5 = zzc + i3;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzJ(obj, i7, i6)) {
                        i3 = i5 * 53;
                        zzc = zzhi.zzf(obj, j3).hashCode();
                        i5 = zzc + i3;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzJ(obj, i7, i6)) {
                        i3 = i5 * 53;
                        zzc = zzhi.zzf(obj, j3).hashCode();
                        i5 = zzc + i3;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzJ(obj, i7, i6)) {
                        i4 = i5 * 53;
                        zzc2 = zzl(obj, j3);
                        i5 = i4 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzJ(obj, i7, i6)) {
                        i4 = i5 * 53;
                        zzc2 = zzl(obj, j3);
                        i5 = i4 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzJ(obj, i7, i6)) {
                        i4 = i5 * 53;
                        zzc2 = zzl(obj, j3);
                        i5 = i4 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzJ(obj, i7, i6)) {
                        i3 = i5 * 53;
                        zzc = zzez.zzc(zzw(obj, j3));
                        i5 = zzc + i3;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzJ(obj, i7, i6)) {
                        i4 = i5 * 53;
                        zzc2 = zzl(obj, j3);
                        i5 = i4 + zzc2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzJ(obj, i7, i6)) {
                        i3 = i5 * 53;
                        zzc = zzez.zzc(zzw(obj, j3));
                        i5 = zzc + i3;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzJ(obj, i7, i6)) {
                        i3 = i5 * 53;
                        zzc = zzhi.zzf(obj, j3).hashCode();
                        i5 = zzc + i3;
                        break;
                    } else {
                        break;
                    }
            }
        }
        return this.zzm.zza(obj).hashCode() + (i5 * 53);
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x03b8, code lost:
        if (r0 != r19) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x03ba, code lost:
        r15 = r31;
        r14 = r32;
        r12 = r33;
        r13 = r35;
        r11 = r36;
        r9 = r37;
        r2 = r17;
        r3 = r18;
        r1 = r20;
        r5 = r22;
        r6 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x03d4, code lost:
        r7 = r36;
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x03fa, code lost:
        if (r0 != r15) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x041d, code lost:
        if (r0 != r15) goto L207;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzb(java.lang.Object r32, byte[] r33, int r34, int r35, int r36, com.google.android.gms.internal.auth.zzds r37) {
        /*
            Method dump skipped, instructions count: 1234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzfz.zzb(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.auth.zzds):int");
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final Object zzd() {
        return ((zzeu) this.zzg).zzi(4, null, null);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zze(Object obj) {
        int i3;
        int i4 = this.zzj;
        while (true) {
            i3 = this.zzk;
            if (i4 >= i3) {
                break;
            }
            long zzv = zzv(this.zzi[i4]) & 1048575;
            Object zzf = zzhi.zzf(obj, zzv);
            if (zzf != null) {
                ((zzfq) zzf).zzc();
                zzhi.zzp(obj, zzv, zzf);
            }
            i4++;
        }
        int length = this.zzi.length;
        while (i3 < length) {
            this.zzl.zza(obj, this.zzi[i3]);
            i3++;
        }
        this.zzm.zze(obj);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzf(Object obj, Object obj2) {
        obj2.getClass();
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int zzv = zzv(i3);
            long j3 = 1048575 & zzv;
            int i4 = this.zzc[i3];
            switch (zzu(zzv)) {
                case 0:
                    if (zzG(obj2, i3)) {
                        zzhi.zzl(obj, j3, zzhi.zza(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzG(obj2, i3)) {
                        zzhi.zzm(obj, j3, zzhi.zzb(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzG(obj2, i3)) {
                        zzhi.zzo(obj, j3, zzhi.zzd(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzG(obj2, i3)) {
                        zzhi.zzo(obj, j3, zzhi.zzd(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzG(obj2, i3)) {
                        zzhi.zzn(obj, j3, zzhi.zzc(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzG(obj2, i3)) {
                        zzhi.zzo(obj, j3, zzhi.zzd(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzG(obj2, i3)) {
                        zzhi.zzn(obj, j3, zzhi.zzc(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzG(obj2, i3)) {
                        zzhi.zzk(obj, j3, zzhi.zzt(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzG(obj2, i3)) {
                        zzhi.zzp(obj, j3, zzhi.zzf(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    zzB(obj, obj2, i3);
                    break;
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    if (zzG(obj2, i3)) {
                        zzhi.zzp(obj, j3, zzhi.zzf(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzG(obj2, i3)) {
                        zzhi.zzn(obj, j3, zzhi.zzc(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    if (zzG(obj2, i3)) {
                        zzhi.zzn(obj, j3, zzhi.zzc(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzG(obj2, i3)) {
                        zzhi.zzn(obj, j3, zzhi.zzc(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzG(obj2, i3)) {
                        zzhi.zzo(obj, j3, zzhi.zzd(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzG(obj2, i3)) {
                        zzhi.zzn(obj, j3, zzhi.zzc(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzG(obj2, i3)) {
                        zzhi.zzo(obj, j3, zzhi.zzd(obj2, j3));
                        zzD(obj, i3);
                        break;
                    } else {
                        break;
                    }
                case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    zzB(obj, obj2, i3);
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
                    this.zzl.zzb(obj, obj2, j3);
                    break;
                case 50:
                    zzgj.zzi(this.zzp, obj, obj2, j3);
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
                    if (zzJ(obj2, i4, i3)) {
                        zzhi.zzp(obj, j3, zzhi.zzf(obj2, j3));
                        zzE(obj, i4, i3);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzC(obj, obj2, i3);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzJ(obj2, i4, i3)) {
                        zzhi.zzp(obj, j3, zzhi.zzf(obj2, j3));
                        zzE(obj, i4, i3);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzC(obj, obj2, i3);
                    break;
            }
        }
        zzgj.zzf(this.zzm, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzg(Object obj, byte[] bArr, int i3, int i4, zzds zzdsVar) {
        if (this.zzh) {
            zzo(obj, bArr, i3, i4, zzdsVar);
        } else {
            zzb(obj, bArr, i3, i4, 0, zzdsVar);
        }
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final boolean zzh(Object obj, Object obj2) {
        boolean zzh;
        int length = this.zzc.length;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int zzv = zzv(i3);
            long j3 = zzv & 1048575;
            switch (zzu(zzv)) {
                case 0:
                    if (zzF(obj, obj2, i3) && Double.doubleToLongBits(zzhi.zza(obj, j3)) == Double.doubleToLongBits(zzhi.zza(obj2, j3))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (zzF(obj, obj2, i3) && Float.floatToIntBits(zzhi.zzb(obj, j3)) == Float.floatToIntBits(zzhi.zzb(obj2, j3))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (zzF(obj, obj2, i3) && zzhi.zzd(obj, j3) == zzhi.zzd(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (zzF(obj, obj2, i3) && zzhi.zzd(obj, j3) == zzhi.zzd(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (zzF(obj, obj2, i3) && zzhi.zzc(obj, j3) == zzhi.zzc(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (zzF(obj, obj2, i3) && zzhi.zzd(obj, j3) == zzhi.zzd(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (zzF(obj, obj2, i3) && zzhi.zzc(obj, j3) == zzhi.zzc(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (zzF(obj, obj2, i3) && zzhi.zzt(obj, j3) == zzhi.zzt(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (zzF(obj, obj2, i3) && zzgj.zzh(zzhi.zzf(obj, j3), zzhi.zzf(obj2, j3))) {
                        continue;
                    }
                    return false;
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    if (zzF(obj, obj2, i3) && zzgj.zzh(zzhi.zzf(obj, j3), zzhi.zzf(obj2, j3))) {
                        continue;
                    }
                    return false;
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    if (zzF(obj, obj2, i3) && zzgj.zzh(zzhi.zzf(obj, j3), zzhi.zzf(obj2, j3))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (zzF(obj, obj2, i3) && zzhi.zzc(obj, j3) == zzhi.zzc(obj2, j3)) {
                        continue;
                    }
                    return false;
                case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    if (zzF(obj, obj2, i3) && zzhi.zzc(obj, j3) == zzhi.zzc(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (zzF(obj, obj2, i3) && zzhi.zzc(obj, j3) == zzhi.zzc(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (zzF(obj, obj2, i3) && zzhi.zzd(obj, j3) == zzhi.zzd(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (zzF(obj, obj2, i3) && zzhi.zzc(obj, j3) == zzhi.zzc(obj2, j3)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (zzF(obj, obj2, i3) && zzhi.zzd(obj, j3) == zzhi.zzd(obj2, j3)) {
                        continue;
                    }
                    return false;
                case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    if (zzF(obj, obj2, i3) && zzgj.zzh(zzhi.zzf(obj, j3), zzhi.zzf(obj2, j3))) {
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
                    zzh = zzgj.zzh(zzhi.zzf(obj, j3), zzhi.zzf(obj2, j3));
                    break;
                case 50:
                    zzh = zzgj.zzh(zzhi.zzf(obj, j3), zzhi.zzf(obj2, j3));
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
                    long zzs = zzs(i3) & 1048575;
                    if (zzhi.zzc(obj, zzs) == zzhi.zzc(obj2, zzs) && zzgj.zzh(zzhi.zzf(obj, j3), zzhi.zzf(obj2, j3))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!zzh) {
                return false;
            }
        }
        if (!this.zzm.zza(obj).equals(this.zzm.zza(obj2))) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final boolean zzi(Object obj) {
        int i3;
        int i4;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < this.zzj) {
            int i8 = this.zzi[i7];
            int i9 = this.zzc[i8];
            int zzv = zzv(i8);
            int i10 = this.zzc[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i5) {
                if (i11 != 1048575) {
                    i6 = zzb.getInt(obj, i11);
                }
                i4 = i6;
                i3 = i11;
            } else {
                i3 = i5;
                i4 = i6;
            }
            if ((268435456 & zzv) != 0 && !zzH(obj, i8, i3, i4, i12)) {
                return false;
            }
            int zzu = zzu(zzv);
            if (zzu != 9 && zzu != 17) {
                if (zzu != 27) {
                    if (zzu != 60 && zzu != 68) {
                        if (zzu != 49) {
                            if (zzu == 50 && !((zzfq) zzhi.zzf(obj, zzv & 1048575)).isEmpty()) {
                                zzfp zzfpVar = (zzfp) zzz(i8);
                                throw null;
                            }
                        }
                    } else if (zzJ(obj, i9, i8) && !zzI(obj, zzv, zzy(i8))) {
                        return false;
                    }
                }
                List list = (List) zzhi.zzf(obj, zzv & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgh zzy = zzy(i8);
                    for (int i13 = 0; i13 < list.size(); i13++) {
                        if (!zzy.zzi(list.get(i13))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (zzH(obj, i8, i3, i4, i12) && !zzI(obj, zzv, zzy(i8))) {
                return false;
            }
            i7++;
            i5 = i3;
            i6 = i4;
        }
        return true;
    }
}
