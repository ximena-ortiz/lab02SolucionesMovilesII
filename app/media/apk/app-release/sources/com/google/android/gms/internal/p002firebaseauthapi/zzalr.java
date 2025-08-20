package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.f;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n1.A0;
import n1.H0;
import sun.misc.Unsafe;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzalr  reason: invalid package */
/* loaded from: classes.dex */
public final class zzalr<T> implements zzamc<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzana.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzaln zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzalv zzn;
    private final zzakx zzo;
    private final zzamv<?, ?> zzp;
    private final zzajx<?> zzq;
    private final zzalg zzr;

    private zzalr(int[] iArr, Object[] objArr, int i3, int i4, zzaln zzalnVar, boolean z3, int[] iArr2, int i5, int i6, zzalv zzalvVar, zzakx zzakxVar, zzamv<?, ?> zzamvVar, zzajx<?> zzajxVar, zzalg zzalgVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i3;
        this.zzf = i4;
        this.zzi = zzalnVar instanceof zzakg;
        this.zzh = zzajxVar != null && zzajxVar.zza(zzalnVar);
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i5;
        this.zzm = i6;
        this.zzn = zzalvVar;
        this.zzo = zzakxVar;
        this.zzp = zzamvVar;
        this.zzq = zzajxVar;
        this.zzg = zzalnVar;
        this.zzr = zzalgVar;
    }

    private static <T> double zza(T t2, long j3) {
        return ((Double) zzana.zze(t2, j3)).doubleValue();
    }

    private static <T> float zzb(T t2, long j3) {
        return ((Float) zzana.zze(t2, j3)).floatValue();
    }

    private static <T> int zzc(T t2, long j3) {
        return ((Integer) zzana.zze(t2, j3)).intValue();
    }

    private static <T> long zzd(T t2, long j3) {
        return ((Long) zzana.zze(t2, j3)).longValue();
    }

    private final zzamc zze(int i3) {
        int i4 = (i3 / 3) << 1;
        zzamc zzamcVar = (zzamc) this.zzd[i4];
        if (zzamcVar != null) {
            return zzamcVar;
        }
        zzamc<T> zza2 = zzaly.zza().zza((Class) ((Class) this.zzd[i4 + 1]));
        this.zzd[i4] = zza2;
        return zza2;
    }

    private final Object zzf(int i3) {
        return this.zzd[(i3 / 3) << 1];
    }

    private static boolean zzg(int i3) {
        return (i3 & 536870912) != 0;
    }

    private static int zza(byte[] bArr, int i3, int i4, zzanh zzanhVar, Class<?> cls, zzaiv zzaivVar) {
        switch (zzalq.zza[zzanhVar.ordinal()]) {
            case 1:
                int zzd = zzais.zzd(bArr, i3, zzaivVar);
                zzaivVar.zzc = Boolean.valueOf(zzaivVar.zzb != 0);
                return zzd;
            case 2:
                return zzais.zza(bArr, i3, zzaivVar);
            case 3:
                zzaivVar.zzc = Double.valueOf(zzais.zza(bArr, i3));
                return i3 + 8;
            case 4:
            case 5:
                zzaivVar.zzc = Integer.valueOf(zzais.zzc(bArr, i3));
                return i3 + 4;
            case 6:
            case 7:
                zzaivVar.zzc = Long.valueOf(zzais.zzd(bArr, i3));
                return i3 + 8;
            case 8:
                zzaivVar.zzc = Float.valueOf(zzais.zzb(bArr, i3));
                return i3 + 4;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
            case 11:
                int zzc = zzais.zzc(bArr, i3, zzaivVar);
                zzaivVar.zzc = Integer.valueOf(zzaivVar.zza);
                return zzc;
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
            case 13:
                int zzd2 = zzais.zzd(bArr, i3, zzaivVar);
                zzaivVar.zzc = Long.valueOf(zzaivVar.zzb);
                return zzd2;
            case 14:
                return zzais.zza(zzaly.zza().zza((Class) cls), bArr, i3, i4, zzaivVar);
            case 15:
                int zzc2 = zzais.zzc(bArr, i3, zzaivVar);
                zzaivVar.zzc = Integer.valueOf(zzaji.zza(zzaivVar.zza));
                return zzc2;
            case 16:
                int zzd3 = zzais.zzd(bArr, i3, zzaivVar);
                zzaivVar.zzc = Long.valueOf(zzaji.zza(zzaivVar.zzb));
                return zzd3;
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return zzais.zzb(bArr, i3, zzaivVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private final int zzc(int i3) {
        return this.zzc[i3 + 1];
    }

    private final zzakk zzd(int i3) {
        return (zzakk) this.zzd[((i3 / 3) << 1) + 1];
    }

    private static void zzf(Object obj) {
        if (!zzg(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzakg) {
            return ((zzakg) obj).zzw();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamc
    public final int zzb(T t2) {
        int i3;
        int zza2;
        int i4;
        int zzc;
        int length = this.zzc.length;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6 += 3) {
            int zzc2 = zzc(i6);
            int i7 = this.zzc[i6];
            long j3 = 1048575 & zzc2;
            int i8 = 37;
            switch ((zzc2 & 267386880) >>> 20) {
                case 0:
                    i3 = i5 * 53;
                    zza2 = zzaki.zza(Double.doubleToLongBits(zzana.zza(t2, j3)));
                    i5 = zza2 + i3;
                    break;
                case 1:
                    i3 = i5 * 53;
                    zza2 = Float.floatToIntBits(zzana.zzb(t2, j3));
                    i5 = zza2 + i3;
                    break;
                case 2:
                    i3 = i5 * 53;
                    zza2 = zzaki.zza(zzana.zzd(t2, j3));
                    i5 = zza2 + i3;
                    break;
                case 3:
                    i3 = i5 * 53;
                    zza2 = zzaki.zza(zzana.zzd(t2, j3));
                    i5 = zza2 + i3;
                    break;
                case 4:
                    i4 = i5 * 53;
                    zzc = zzana.zzc(t2, j3);
                    i5 = i4 + zzc;
                    break;
                case 5:
                    i3 = i5 * 53;
                    zza2 = zzaki.zza(zzana.zzd(t2, j3));
                    i5 = zza2 + i3;
                    break;
                case 6:
                    i4 = i5 * 53;
                    zzc = zzana.zzc(t2, j3);
                    i5 = i4 + zzc;
                    break;
                case 7:
                    i3 = i5 * 53;
                    zza2 = zzaki.zza(zzana.zzh(t2, j3));
                    i5 = zza2 + i3;
                    break;
                case 8:
                    i3 = i5 * 53;
                    zza2 = ((String) zzana.zze(t2, j3)).hashCode();
                    i5 = zza2 + i3;
                    break;
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    Object zze = zzana.zze(t2, j3);
                    if (zze != null) {
                        i8 = zze.hashCode();
                    }
                    i5 = (i5 * 53) + i8;
                    break;
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    i3 = i5 * 53;
                    zza2 = zzana.zze(t2, j3).hashCode();
                    i5 = zza2 + i3;
                    break;
                case 11:
                    i4 = i5 * 53;
                    zzc = zzana.zzc(t2, j3);
                    i5 = i4 + zzc;
                    break;
                case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    i4 = i5 * 53;
                    zzc = zzana.zzc(t2, j3);
                    i5 = i4 + zzc;
                    break;
                case 13:
                    i4 = i5 * 53;
                    zzc = zzana.zzc(t2, j3);
                    i5 = i4 + zzc;
                    break;
                case 14:
                    i3 = i5 * 53;
                    zza2 = zzaki.zza(zzana.zzd(t2, j3));
                    i5 = zza2 + i3;
                    break;
                case 15:
                    i4 = i5 * 53;
                    zzc = zzana.zzc(t2, j3);
                    i5 = i4 + zzc;
                    break;
                case 16:
                    i3 = i5 * 53;
                    zza2 = zzaki.zza(zzana.zzd(t2, j3));
                    i5 = zza2 + i3;
                    break;
                case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    Object zze2 = zzana.zze(t2, j3);
                    if (zze2 != null) {
                        i8 = zze2.hashCode();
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
                    zza2 = zzana.zze(t2, j3).hashCode();
                    i5 = zza2 + i3;
                    break;
                case 50:
                    i3 = i5 * 53;
                    zza2 = zzana.zze(t2, j3).hashCode();
                    i5 = zza2 + i3;
                    break;
                case 51:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i3 = i5 * 53;
                        zza2 = zzaki.zza(Double.doubleToLongBits(zza(t2, j3)));
                        i5 = zza2 + i3;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i3 = i5 * 53;
                        zza2 = Float.floatToIntBits(zzb(t2, j3));
                        i5 = zza2 + i3;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i3 = i5 * 53;
                        zza2 = zzaki.zza(zzd(t2, j3));
                        i5 = zza2 + i3;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i3 = i5 * 53;
                        zza2 = zzaki.zza(zzd(t2, j3));
                        i5 = zza2 + i3;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i4 = i5 * 53;
                        zzc = zzc(t2, j3);
                        i5 = i4 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i3 = i5 * 53;
                        zza2 = zzaki.zza(zzd(t2, j3));
                        i5 = zza2 + i3;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i4 = i5 * 53;
                        zzc = zzc(t2, j3);
                        i5 = i4 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i3 = i5 * 53;
                        zza2 = zzaki.zza(zze(t2, j3));
                        i5 = zza2 + i3;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i3 = i5 * 53;
                        zza2 = ((String) zzana.zze(t2, j3)).hashCode();
                        i5 = zza2 + i3;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i3 = i5 * 53;
                        zza2 = zzana.zze(t2, j3).hashCode();
                        i5 = zza2 + i3;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i3 = i5 * 53;
                        zza2 = zzana.zze(t2, j3).hashCode();
                        i5 = zza2 + i3;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i4 = i5 * 53;
                        zzc = zzc(t2, j3);
                        i5 = i4 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i4 = i5 * 53;
                        zzc = zzc(t2, j3);
                        i5 = i4 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i4 = i5 * 53;
                        zzc = zzc(t2, j3);
                        i5 = i4 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i3 = i5 * 53;
                        zza2 = zzaki.zza(zzd(t2, j3));
                        i5 = zza2 + i3;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i4 = i5 * 53;
                        zzc = zzc(t2, j3);
                        i5 = i4 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i3 = i5 * 53;
                        zza2 = zzaki.zza(zzd(t2, j3));
                        i5 = zza2 + i3;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzc((zzalr<T>) t2, i7, i6)) {
                        i3 = i5 * 53;
                        zza2 = zzana.zze(t2, j3).hashCode();
                        i5 = zza2 + i3;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = this.zzp.zzd(t2).hashCode() + (i5 * 53);
        return this.zzh ? (hashCode * 53) + this.zzq.zza(t2).hashCode() : hashCode;
    }

    public static zzamy zzc(Object obj) {
        zzakg zzakgVar = (zzakg) obj;
        zzamy zzamyVar = zzakgVar.zzb;
        if (zzamyVar == zzamy.zzc()) {
            zzamy zzd = zzamy.zzd();
            zzakgVar.zzb = zzd;
            return zzd;
        }
        return zzamyVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamc
    public final void zzd(T t2) {
        if (zzg(t2)) {
            if (t2 instanceof zzakg) {
                zzakg zzakgVar = (zzakg) t2;
                zzakgVar.zzb(f.API_PRIORITY_OTHER);
                zzakgVar.zza = 0;
                zzakgVar.zzu();
            }
            int length = this.zzc.length;
            for (int i3 = 0; i3 < length; i3 += 3) {
                int zzc = zzc(i3);
                long j3 = 1048575 & zzc;
                int i4 = (zzc & 267386880) >>> 20;
                if (i4 != 9) {
                    if (i4 != 60 && i4 != 68) {
                        switch (i4) {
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
                                this.zzo.zzb(t2, j3);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(t2, j3);
                                if (object != null) {
                                    unsafe.putObject(t2, j3, this.zzr.zzc(object));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzc((zzalr<T>) t2, this.zzc[i3], i3)) {
                        zze(i3).zzd(zzb.getObject(t2, j3));
                    }
                }
                if (zzc((zzalr<T>) t2, i3)) {
                    zze(i3).zzd(zzb.getObject(t2, j3));
                }
            }
            this.zzp.zzf(t2);
            if (this.zzh) {
                this.zzq.zzc(t2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.firebase-auth-api.zzamc] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.firebase-auth-api.zzamc] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamc
    public final boolean zze(T t2) {
        int i3;
        int i4;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < this.zzl) {
            int i8 = this.zzk[i7];
            int i9 = this.zzc[i8];
            int zzc = zzc(i8);
            int i10 = this.zzc[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i5) {
                if (i11 != 1048575) {
                    i6 = zzb.getInt(t2, i11);
                }
                i4 = i6;
                i3 = i11;
            } else {
                i3 = i5;
                i4 = i6;
            }
            if ((268435456 & zzc) != 0 && !zza((zzalr<T>) t2, i8, i3, i4, i12)) {
                return false;
            }
            int i13 = (267386880 & zzc) >>> 20;
            if (i13 != 9 && i13 != 17) {
                if (i13 != 27) {
                    if (i13 == 60 || i13 == 68) {
                        if (zzc((zzalr<T>) t2, i9, i8) && !zza((Object) t2, zzc, zze(i8))) {
                            return false;
                        }
                    } else if (i13 != 49) {
                        if (i13 != 50) {
                            continue;
                        } else {
                            Map<?, ?> zzd = this.zzr.zzd(zzana.zze(t2, zzc & 1048575));
                            if (zzd.isEmpty()) {
                                continue;
                            } else if (this.zzr.zza(zzf(i8)).zzc.zzb() == zzank.MESSAGE) {
                                zzamc<T> zzamcVar = 0;
                                for (Object obj : zzd.values()) {
                                    if (zzamcVar == null) {
                                        zzamcVar = zzaly.zza().zza((Class) obj.getClass());
                                    }
                                    boolean zze = zzamcVar.zze(obj);
                                    zzamcVar = zzamcVar;
                                    if (!zze) {
                                        return false;
                                    }
                                }
                                continue;
                            } else {
                                continue;
                            }
                        }
                    }
                }
                List list = (List) zzana.zze(t2, zzc & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    ?? zze2 = zze(i8);
                    for (int i14 = 0; i14 < list.size(); i14++) {
                        if (!zze2.zze(list.get(i14))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (zza((zzalr<T>) t2, i8, i3, i4, i12) && !zza((Object) t2, zzc, zze(i8))) {
                return false;
            }
            i7++;
            i5 = i3;
            i6 = i4;
        }
        return !this.zzh || this.zzq.zza(t2).zzg();
    }

    private final boolean zzc(T t2, T t3, int i3) {
        return zzc((zzalr<T>) t2, i3) == zzc((zzalr<T>) t3, i3);
    }

    private final boolean zzc(T t2, int i3) {
        int zzb2 = zzb(i3);
        long j3 = zzb2 & 1048575;
        if (j3 != 1048575) {
            return (zzana.zzc(t2, j3) & (1 << (zzb2 >>> 20))) != 0;
        }
        int zzc = zzc(i3);
        long j4 = zzc & 1048575;
        switch ((zzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzana.zza(t2, j4)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzana.zzb(t2, j4)) != 0;
            case 2:
                return zzana.zzd(t2, j4) != 0;
            case 3:
                return zzana.zzd(t2, j4) != 0;
            case 4:
                return zzana.zzc(t2, j4) != 0;
            case 5:
                return zzana.zzd(t2, j4) != 0;
            case 6:
                return zzana.zzc(t2, j4) != 0;
            case 7:
                return zzana.zzh(t2, j4);
            case 8:
                Object zze = zzana.zze(t2, j4);
                if (zze instanceof String) {
                    return !((String) zze).isEmpty();
                } else if (zze instanceof zzaiw) {
                    return !zzaiw.zza.equals(zze);
                } else {
                    throw new IllegalArgumentException();
                }
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return zzana.zze(t2, j4) != null;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return !zzaiw.zza.equals(zzana.zze(t2, j4));
            case 11:
                return zzana.zzc(t2, j4) != 0;
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                return zzana.zzc(t2, j4) != 0;
            case 13:
                return zzana.zzc(t2, j4) != 0;
            case 14:
                return zzana.zzd(t2, j4) != 0;
            case 15:
                return zzana.zzc(t2, j4) != 0;
            case 16:
                return zzana.zzd(t2, j4) != 0;
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return zzana.zze(t2, j4) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamc
    public final int zza(T t2) {
        int i3;
        int i4;
        int i5;
        int zza2;
        int zza3;
        int zza4;
        int zzd;
        boolean z3;
        int zzc;
        int zzd2;
        int zzg;
        int zzh;
        Unsafe unsafe = zzb;
        int i6 = 1048575;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i9 < this.zzc.length) {
            int zzc2 = zzc(i9);
            int i11 = (267386880 & zzc2) >>> 20;
            int[] iArr = this.zzc;
            int i12 = iArr[i9];
            int i13 = iArr[i9 + 2];
            int i14 = i13 & i6;
            if (i11 <= 17) {
                if (i14 != i7) {
                    i8 = i14 == i6 ? 0 : unsafe.getInt(t2, i14);
                    i7 = i14;
                }
                i3 = i7;
                i4 = i8;
                i5 = 1 << (i13 >>> 20);
            } else {
                i3 = i7;
                i4 = i8;
                i5 = 0;
            }
            long j3 = zzc2 & i6;
            if (i11 >= zzakd.zza.zza()) {
                zzakd.zzb.zza();
            }
            switch (i11) {
                case 0:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza2 = zzajo.zza(i12, 0.0d);
                        i10 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza2 = zzajo.zza(i12, 0.0f);
                        i10 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza2 = zzajo.zzb(i12, unsafe.getLong(t2, j3));
                        i10 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza2 = zzajo.zze(i12, unsafe.getLong(t2, j3));
                        i10 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza2 = zzajo.zzc(i12, unsafe.getInt(t2, j3));
                        i10 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza2 = zzajo.zza(i12, 0L);
                        i10 += zza2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza2 = zzajo.zzb(i12, 0);
                        i10 += zza2;
                        break;
                    }
                    break;
                case 7:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza3 = zzajo.zza(i12, true);
                        i10 += zza3;
                    }
                    break;
                case 8:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        Object object = unsafe.getObject(t2, j3);
                        if (object instanceof zzaiw) {
                            zza3 = zzajo.zza(i12, (zzaiw) object);
                        } else {
                            zza3 = zzajo.zza(i12, (String) object);
                        }
                        i10 += zza3;
                    }
                    break;
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza4 = zzame.zza(i12, unsafe.getObject(t2, j3), zze(i9));
                        i10 += zza4;
                    }
                    break;
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza3 = zzajo.zza(i12, (zzaiw) unsafe.getObject(t2, j3));
                        i10 += zza3;
                    }
                    break;
                case 11:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza3 = zzajo.zzf(i12, unsafe.getInt(t2, j3));
                        i10 += zza3;
                    }
                    break;
                case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza3 = zzajo.zza(i12, unsafe.getInt(t2, j3));
                        i10 += zza3;
                    }
                    break;
                case 13:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zzd = zzajo.zzd(i12, 0);
                        i10 += zzd;
                    }
                    break;
                case 14:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza3 = zzajo.zzc(i12, 0L);
                        i10 += zza3;
                    }
                    break;
                case 15:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza3 = zzajo.zze(i12, unsafe.getInt(t2, j3));
                        i10 += zza3;
                    }
                    break;
                case 16:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza3 = zzajo.zzd(i12, unsafe.getLong(t2, j3));
                        i10 += zza3;
                    }
                    break;
                case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    if (zza((zzalr<T>) t2, i9, i3, i4, i5)) {
                        zza3 = zzajo.zza(i12, (zzaln) unsafe.getObject(t2, j3), zze(i9));
                        i10 += zza3;
                    }
                    break;
                case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    zza4 = zzame.zzd(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += zza4;
                    break;
                case 19:
                    z3 = false;
                    zzc = zzame.zzc(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += zzc;
                    break;
                case 20:
                    z3 = false;
                    zzc = zzame.zzf(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += zzc;
                    break;
                case 21:
                    z3 = false;
                    zzc = zzame.zzj(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += zzc;
                    break;
                case 22:
                    z3 = false;
                    zzc = zzame.zze(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += zzc;
                    break;
                case 23:
                    z3 = false;
                    zzc = zzame.zzd(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += zzc;
                    break;
                case 24:
                    z3 = false;
                    zzc = zzame.zzc(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += zzc;
                    break;
                case 25:
                    z3 = false;
                    zzc = zzame.zza(i12, (List<?>) unsafe.getObject(t2, j3), false);
                    i10 += zzc;
                    break;
                case 26:
                    zza4 = zzame.zzb(i12, (List) unsafe.getObject(t2, j3));
                    i10 += zza4;
                    break;
                case 27:
                    zza4 = zzame.zzb(i12, (List) unsafe.getObject(t2, j3), zze(i9));
                    i10 += zza4;
                    break;
                case 28:
                    zza4 = zzame.zza(i12, (List) unsafe.getObject(t2, j3));
                    i10 += zza4;
                    break;
                case 29:
                    zza4 = zzame.zzi(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += zza4;
                    break;
                case 30:
                    z3 = false;
                    zzc = zzame.zzb(i12, (List<Integer>) unsafe.getObject(t2, j3), false);
                    i10 += zzc;
                    break;
                case 31:
                    z3 = false;
                    zzc = zzame.zzc(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += zzc;
                    break;
                case 32:
                    z3 = false;
                    zzc = zzame.zzd(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += zzc;
                    break;
                case 33:
                    z3 = false;
                    zzc = zzame.zzg(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += zzc;
                    break;
                case 34:
                    z3 = false;
                    zzc = zzame.zzh(i12, (List) unsafe.getObject(t2, j3), false);
                    i10 += zzc;
                    break;
                case 35:
                    zzd2 = zzame.zzd((List) unsafe.getObject(t2, j3));
                    if (zzd2 > 0) {
                        zzg = zzajo.zzg(i12);
                        zzh = zzajo.zzh(zzd2);
                        i10 += zzh + zzg + zzd2;
                    }
                    break;
                case 36:
                    zzd2 = zzame.zzc((List) unsafe.getObject(t2, j3));
                    if (zzd2 > 0) {
                        zzg = zzajo.zzg(i12);
                        zzh = zzajo.zzh(zzd2);
                        i10 += zzh + zzg + zzd2;
                    }
                    break;
                case 37:
                    zzd2 = zzame.zzf((List) unsafe.getObject(t2, j3));
                    if (zzd2 > 0) {
                        zzg = zzajo.zzg(i12);
                        zzh = zzajo.zzh(zzd2);
                        i10 += zzh + zzg + zzd2;
                    }
                    break;
                case 38:
                    zzd2 = zzame.zzj((List) unsafe.getObject(t2, j3));
                    if (zzd2 > 0) {
                        zzg = zzajo.zzg(i12);
                        zzh = zzajo.zzh(zzd2);
                        i10 += zzh + zzg + zzd2;
                    }
                    break;
                case 39:
                    zzd2 = zzame.zze((List) unsafe.getObject(t2, j3));
                    if (zzd2 > 0) {
                        zzg = zzajo.zzg(i12);
                        zzh = zzajo.zzh(zzd2);
                        i10 += zzh + zzg + zzd2;
                    }
                    break;
                case 40:
                    zzd2 = zzame.zzd((List) unsafe.getObject(t2, j3));
                    if (zzd2 > 0) {
                        zzg = zzajo.zzg(i12);
                        zzh = zzajo.zzh(zzd2);
                        i10 += zzh + zzg + zzd2;
                    }
                    break;
                case 41:
                    zzd2 = zzame.zzc((List) unsafe.getObject(t2, j3));
                    if (zzd2 > 0) {
                        zzg = zzajo.zzg(i12);
                        zzh = zzajo.zzh(zzd2);
                        i10 += zzh + zzg + zzd2;
                    }
                    break;
                case 42:
                    zzd2 = zzame.zza((List) unsafe.getObject(t2, j3));
                    if (zzd2 > 0) {
                        zzg = zzajo.zzg(i12);
                        zzh = zzajo.zzh(zzd2);
                        i10 += zzh + zzg + zzd2;
                    }
                    break;
                case 43:
                    zzd2 = zzame.zzi((List) unsafe.getObject(t2, j3));
                    if (zzd2 > 0) {
                        zzg = zzajo.zzg(i12);
                        zzh = zzajo.zzh(zzd2);
                        i10 += zzh + zzg + zzd2;
                    }
                    break;
                case 44:
                    zzd2 = zzame.zzb((List) unsafe.getObject(t2, j3));
                    if (zzd2 > 0) {
                        zzg = zzajo.zzg(i12);
                        zzh = zzajo.zzh(zzd2);
                        i10 += zzh + zzg + zzd2;
                    }
                    break;
                case 45:
                    zzd2 = zzame.zzc((List) unsafe.getObject(t2, j3));
                    if (zzd2 > 0) {
                        zzg = zzajo.zzg(i12);
                        zzh = zzajo.zzh(zzd2);
                        i10 += zzh + zzg + zzd2;
                    }
                    break;
                case 46:
                    zzd2 = zzame.zzd((List) unsafe.getObject(t2, j3));
                    if (zzd2 > 0) {
                        zzg = zzajo.zzg(i12);
                        zzh = zzajo.zzh(zzd2);
                        i10 += zzh + zzg + zzd2;
                    }
                    break;
                case 47:
                    zzd2 = zzame.zzg((List) unsafe.getObject(t2, j3));
                    if (zzd2 > 0) {
                        zzg = zzajo.zzg(i12);
                        zzh = zzajo.zzh(zzd2);
                        i10 += zzh + zzg + zzd2;
                    }
                    break;
                case 48:
                    zzd2 = zzame.zzh((List) unsafe.getObject(t2, j3));
                    if (zzd2 > 0) {
                        zzg = zzajo.zzg(i12);
                        zzh = zzajo.zzh(zzd2);
                        i10 += zzh + zzg + zzd2;
                    }
                    break;
                case 49:
                    zza4 = zzame.zza(i12, (List<zzaln>) unsafe.getObject(t2, j3), (zzamc<?>) zze(i9));
                    i10 += zza4;
                    break;
                case 50:
                    zza4 = this.zzr.zza(i12, unsafe.getObject(t2, j3), zzf(i9));
                    i10 += zza4;
                    break;
                case 51:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zza3 = zzajo.zza(i12, 0.0d);
                        i10 += zza3;
                    }
                    break;
                case 52:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zza3 = zzajo.zza(i12, 0.0f);
                        i10 += zza3;
                    }
                    break;
                case 53:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zza3 = zzajo.zzb(i12, zzd(t2, j3));
                        i10 += zza3;
                    }
                    break;
                case 54:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zza3 = zzajo.zze(i12, zzd(t2, j3));
                        i10 += zza3;
                    }
                    break;
                case 55:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zza3 = zzajo.zzc(i12, zzc(t2, j3));
                        i10 += zza3;
                    }
                    break;
                case 56:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zza3 = zzajo.zza(i12, 0L);
                        i10 += zza3;
                    }
                    break;
                case 57:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zzd = zzajo.zzb(i12, 0);
                        i10 += zzd;
                    }
                    break;
                case 58:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zza3 = zzajo.zza(i12, true);
                        i10 += zza3;
                    }
                    break;
                case 59:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        Object object2 = unsafe.getObject(t2, j3);
                        if (object2 instanceof zzaiw) {
                            zza3 = zzajo.zza(i12, (zzaiw) object2);
                        } else {
                            zza3 = zzajo.zza(i12, (String) object2);
                        }
                        i10 += zza3;
                    }
                    break;
                case 60:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zza4 = zzame.zza(i12, unsafe.getObject(t2, j3), zze(i9));
                        i10 += zza4;
                    }
                    break;
                case 61:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zza3 = zzajo.zza(i12, (zzaiw) unsafe.getObject(t2, j3));
                        i10 += zza3;
                    }
                    break;
                case 62:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zza3 = zzajo.zzf(i12, zzc(t2, j3));
                        i10 += zza3;
                    }
                    break;
                case 63:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zza3 = zzajo.zza(i12, zzc(t2, j3));
                        i10 += zza3;
                    }
                    break;
                case 64:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zzd = zzajo.zzd(i12, 0);
                        i10 += zzd;
                    }
                    break;
                case 65:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zza3 = zzajo.zzc(i12, 0L);
                        i10 += zza3;
                    }
                    break;
                case 66:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zza3 = zzajo.zze(i12, zzc(t2, j3));
                        i10 += zza3;
                    }
                    break;
                case 67:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zza3 = zzajo.zzd(i12, zzd(t2, j3));
                        i10 += zza3;
                    }
                    break;
                case 68:
                    if (zzc((zzalr<T>) t2, i12, i9)) {
                        zza3 = zzajo.zza(i12, (zzaln) unsafe.getObject(t2, j3), zze(i9));
                        i10 += zza3;
                    }
                    break;
            }
            i9 += 3;
            i7 = i3;
            i8 = i4;
            i6 = 1048575;
        }
        int i15 = 0;
        zzamv<?, ?> zzamvVar = this.zzp;
        int zza5 = i10 + zzamvVar.zza((zzamv<?, ?>) zzamvVar.zzd(t2));
        if (this.zzh) {
            zzajy<?> zza6 = this.zzq.zza(t2);
            int zzb2 = zza6.zza.zzb();
            for (int i16 = 0; i16 < zzb2; i16++) {
                Map.Entry<?, Object> zza7 = zza6.zza.zza(i16);
                i15 += zzajy.zza((zzaka) zza7.getKey(), zza7.getValue());
            }
            for (Map.Entry<?, Object> entry : zza6.zza.zzc()) {
                i15 += zzajy.zza((zzaka) entry.getKey(), entry.getValue());
            }
            return zza5 + i15;
        }
        return zza5;
    }

    private static <T> boolean zze(T t2, long j3) {
        return ((Boolean) zzana.zze(t2, j3)).booleanValue();
    }

    private final boolean zzc(T t2, int i3, int i4) {
        return zzana.zzc(t2, (long) (zzb(i4) & 1048575)) == i3;
    }

    private final int zzb(int i3) {
        return this.zzc[i3 + 2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T t2, T t3, int i3) {
        int i4 = this.zzc[i3];
        if (zzc((zzalr<T>) t3, i4, i3)) {
            long zzc = zzc(i3) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t3, zzc);
            if (object != null) {
                zzamc zze = zze(i3);
                if (!zzc((zzalr<T>) t2, i4, i3)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t2, zzc, object);
                    } else {
                        Object zza2 = zze.zza();
                        zze.zza(zza2, object);
                        unsafe.putObject(t2, zzc, zza2);
                    }
                    zzb((zzalr<T>) t2, i4, i3);
                    return;
                }
                Object object2 = unsafe.getObject(t2, zzc);
                if (!zzg(object2)) {
                    Object zza3 = zze.zza();
                    zze.zza(zza3, object2);
                    unsafe.putObject(t2, zzc, zza3);
                    object2 = zza3;
                }
                zze.zza(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.zzc[i3] + " is present but null: " + String.valueOf(t3));
        }
    }

    private final void zzb(T t2, int i3) {
        int zzb2 = zzb(i3);
        long j3 = 1048575 & zzb2;
        if (j3 == 1048575) {
            return;
        }
        zzana.zza((Object) t2, j3, (1 << (zzb2 >>> 20)) | zzana.zzc(t2, j3));
    }

    private final void zzb(T t2, int i3, int i4) {
        zzana.zza((Object) t2, zzb(i4) & 1048575, i3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c0, code lost:
        if (java.lang.Double.doubleToLongBits(com.google.android.gms.internal.p002firebaseauthapi.zzana.zza(r10, r6)) == java.lang.Double.doubleToLongBits(com.google.android.gms.internal.p002firebaseauthapi.zzana.zza(r11, r6))) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzame.zza(com.google.android.gms.internal.p002firebaseauthapi.zzana.zze(r10, r6), com.google.android.gms.internal.p002firebaseauthapi.zzana.zze(r11, r6)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006b, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzame.zza(com.google.android.gms.internal.p002firebaseauthapi.zzana.zze(r10, r6), com.google.android.gms.internal.p002firebaseauthapi.zzana.zze(r11, r6)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007e, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzana.zzd(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzana.zzd(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008f, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzana.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzana.zzc(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a2, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzana.zzd(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzana.zzd(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b3, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzana.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzana.zzc(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c4, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzana.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzana.zzc(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d6, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzana.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzana.zzc(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ec, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzame.zza(com.google.android.gms.internal.p002firebaseauthapi.zzana.zze(r10, r6), com.google.android.gms.internal.p002firebaseauthapi.zzana.zze(r11, r6)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0102, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzame.zza(com.google.android.gms.internal.p002firebaseauthapi.zzana.zze(r10, r6), com.google.android.gms.internal.p002firebaseauthapi.zzana.zze(r11, r6)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0118, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzame.zza(com.google.android.gms.internal.p002firebaseauthapi.zzana.zze(r10, r6), com.google.android.gms.internal.p002firebaseauthapi.zzana.zze(r11, r6)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012a, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzana.zzh(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzana.zzh(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x013c, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzana.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzana.zzc(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0150, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzana.zzd(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzana.zzd(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0162, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzana.zzc(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzana.zzc(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0176, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzana.zzd(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzana.zzd(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x018a, code lost:
        if (com.google.android.gms.internal.p002firebaseauthapi.zzana.zzd(r10, r6) == com.google.android.gms.internal.p002firebaseauthapi.zzana.zzd(r11, r6)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01a4, code lost:
        if (java.lang.Float.floatToIntBits(com.google.android.gms.internal.p002firebaseauthapi.zzana.zzb(r10, r6)) == java.lang.Float.floatToIntBits(com.google.android.gms.internal.p002firebaseauthapi.zzana.zzb(r11, r6))) goto L85;
     */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzb(T r10, T r11) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p002firebaseauthapi.zzalr.zzb(java.lang.Object, java.lang.Object):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:437:0x0a7c, code lost:
        throw com.google.android.gms.internal.p002firebaseauthapi.zzakm.zzj();
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x0d79, code lost:
        if (r13 == r8) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x0d7b, code lost:
        r28.putInt(r15, r13, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:533:0x0d81, code lost:
        r6 = r11.zzl;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x0d88, code lost:
        if (r6 >= r11.zzm) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:536:0x0d8a, code lost:
        r3 = (com.google.android.gms.internal.p002firebaseauthapi.zzamy) zza((java.lang.Object) r33, r11.zzk[r6], (int) r3, (com.google.android.gms.internal.p002firebaseauthapi.zzamv<UT, int>) r11.zzp, (java.lang.Object) r33);
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:537:0x0da0, code lost:
        if (r3 == null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:538:0x0da2, code lost:
        r11.zzp.zzb((java.lang.Object) r15, (T) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:539:0x0da7, code lost:
        if (r9 != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:541:0x0dab, code lost:
        if (r7 != r36) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:544:0x0db2, code lost:
        throw com.google.android.gms.internal.p002firebaseauthapi.zzakm.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:546:0x0db5, code lost:
        if (r7 > r36) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:547:0x0db7, code lost:
        if (r10 != r9) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:548:0x0db9, code lost:
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:550:0x0dbe, code lost:
        throw com.google.android.gms.internal.p002firebaseauthapi.zzakm.zzg();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:188:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0696  */
    /* JADX WARN: Type inference failed for: r1v60, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:186:0x059b -> B:187:0x059c). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:219:0x0640 -> B:220:0x0641). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:241:0x0693 -> B:242:0x0694). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zza(T r33, byte[] r34, int r35, int r36, int r37, com.google.android.gms.internal.p002firebaseauthapi.zzaiv r38) {
        /*
            Method dump skipped, instructions count: 3668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p002firebaseauthapi.zzalr.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.firebase-auth-api.zzaiv):int");
    }

    private final int zza(int i3) {
        if (i3 < this.zze || i3 > this.zzf) {
            return -1;
        }
        return zza(i3, 0);
    }

    private final int zza(int i3, int i4) {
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

    /* JADX WARN: Removed duplicated region for block: B:125:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0399  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> com.google.android.gms.internal.p002firebaseauthapi.zzalr<T> zza(java.lang.Class<T> r32, com.google.android.gms.internal.p002firebaseauthapi.zzall r33, com.google.android.gms.internal.p002firebaseauthapi.zzalv r34, com.google.android.gms.internal.p002firebaseauthapi.zzakx r35, com.google.android.gms.internal.p002firebaseauthapi.zzamv<?, ?> r36, com.google.android.gms.internal.p002firebaseauthapi.zzajx<?> r37, com.google.android.gms.internal.p002firebaseauthapi.zzalg r38) {
        /*
            Method dump skipped, instructions count: 1042
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p002firebaseauthapi.zzalr.zza(java.lang.Class, com.google.android.gms.internal.firebase-auth-api.zzall, com.google.android.gms.internal.firebase-auth-api.zzalv, com.google.android.gms.internal.firebase-auth-api.zzakx, com.google.android.gms.internal.firebase-auth-api.zzamv, com.google.android.gms.internal.firebase-auth-api.zzajx, com.google.android.gms.internal.firebase-auth-api.zzalg):com.google.android.gms.internal.firebase-auth-api.zzalr");
    }

    private final <UT, UB> UB zza(Object obj, int i3, UB ub, zzamv<UT, UB> zzamvVar, Object obj2) {
        zzakk zzd;
        int i4 = this.zzc[i3];
        Object zze = zzana.zze(obj, zzc(i3) & 1048575);
        return (zze == null || (zzd = zzd(i3)) == null) ? ub : (UB) zza(i3, i4, this.zzr.zze(zze), zzd, (zzakk) ub, (zzamv<UT, zzakk>) zzamvVar, obj2);
    }

    private final <K, V, UT, UB> UB zza(int i3, int i4, Map<K, V> map, zzakk zzakkVar, UB ub, zzamv<UT, UB> zzamvVar, Object obj) {
        zzale<?, ?> zza2 = this.zzr.zza(zzf(i3));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzakkVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzamvVar.zzc(obj);
                }
                zzajf zzc = zzaiw.zzc(zzalf.zza(zza2, next.getKey(), next.getValue()));
                try {
                    zzalf.zza(zzc.zzb(), zza2, next.getKey(), next.getValue());
                    zzamvVar.zza((zzamv<UT, UB>) ub, i4, zzc.zza());
                    it.remove();
                } catch (IOException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t2, int i3) {
        zzamc zze = zze(i3);
        long zzc = zzc(i3) & 1048575;
        if (!zzc((zzalr<T>) t2, i3)) {
            return zze.zza();
        }
        Object object = zzb.getObject(t2, zzc);
        if (zzg(object)) {
            return object;
        }
        Object zza2 = zze.zza();
        if (object != null) {
            zze.zza(zza2, object);
        }
        return zza2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t2, int i3, int i4) {
        zzamc zze = zze(i4);
        if (!zzc((zzalr<T>) t2, i3, i4)) {
            return zze.zza();
        }
        Object object = zzb.getObject(t2, zzc(i4) & 1048575);
        if (zzg(object)) {
            return object;
        }
        Object zza2 = zze.zza();
        if (object != null) {
            zze.zza(zza2, object);
        }
        return zza2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamc
    public final T zza() {
        return (T) this.zzn.zza(this.zzg);
    }

    private static Field zza(Class<?> cls, String str) {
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

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamc
    public final void zza(T t2, T t3) {
        zzf(t2);
        t3.getClass();
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int zzc = zzc(i3);
            long j3 = 1048575 & zzc;
            int i4 = this.zzc[i3];
            switch ((zzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zza(t2, j3, zzana.zza(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zza((Object) t2, j3, zzana.zzb(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zza((Object) t2, j3, zzana.zzd(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zza((Object) t2, j3, zzana.zzd(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zza((Object) t2, j3, zzana.zzc(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zza((Object) t2, j3, zzana.zzd(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zza((Object) t2, j3, zzana.zzc(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zzc(t2, j3, zzana.zzh(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zza(t2, j3, zzana.zze(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    zza(t2, t3, i3);
                    break;
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zza(t2, j3, zzana.zze(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zza((Object) t2, j3, zzana.zzc(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zza((Object) t2, j3, zzana.zzc(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zza((Object) t2, j3, zzana.zzc(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zza((Object) t2, j3, zzana.zzd(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zza((Object) t2, j3, zzana.zzc(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzc((zzalr<T>) t3, i3)) {
                        zzana.zza((Object) t2, j3, zzana.zzd(t3, j3));
                        zzb((zzalr<T>) t2, i3);
                        break;
                    } else {
                        break;
                    }
                case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    zza(t2, t3, i3);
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
                    this.zzo.zza(t2, t3, j3);
                    break;
                case 50:
                    zzame.zza(this.zzr, t2, t3, j3);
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
                    if (zzc((zzalr<T>) t3, i4, i3)) {
                        zzana.zza(t2, j3, zzana.zze(t3, j3));
                        zzb((zzalr<T>) t2, i4, i3);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzb(t2, t3, i3);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzc((zzalr<T>) t3, i4, i3)) {
                        zzana.zza(t2, j3, zzana.zze(t3, j3));
                        zzb((zzalr<T>) t2, i4, i3);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzb(t2, t3, i3);
                    break;
            }
        }
        zzame.zza(this.zzp, t2, t3);
        if (this.zzh) {
            zzame.zza(this.zzq, t2, t3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0630 A[Catch: all -> 0x00cb, TryCatch #7 {all -> 0x00cb, blocks: (B:49:0x00c5, B:54:0x00d3, B:166:0x062b, B:168:0x0630, B:169:0x0635, B:65:0x00ff, B:67:0x0114, B:68:0x0125, B:69:0x0136, B:70:0x0147, B:71:0x0158, B:73:0x0162, B:76:0x0169, B:77:0x016e, B:78:0x017b, B:79:0x018c, B:80:0x019a, B:81:0x01ac, B:82:0x01b4, B:83:0x01c6, B:84:0x01d8, B:85:0x01ea, B:86:0x01fc, B:87:0x020e, B:88:0x0220, B:89:0x0232, B:90:0x0244, B:92:0x0254, B:96:0x0275, B:93:0x025e, B:95:0x0266, B:97:0x0286, B:98:0x0298, B:99:0x02a6, B:100:0x02b4, B:101:0x02c2), top: B:188:0x00c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0665 A[LOOP:2: B:181:0x0661->B:183:0x0665, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x063b A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.google.android.gms.internal.firebase-auth-api.zzamd] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(T r18, com.google.android.gms.internal.p002firebaseauthapi.zzamd r19, com.google.android.gms.internal.p002firebaseauthapi.zzajv r20) {
        /*
            Method dump skipped, instructions count: 1804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p002firebaseauthapi.zzalr.zza(java.lang.Object, com.google.android.gms.internal.firebase-auth-api.zzamd, com.google.android.gms.internal.firebase-auth-api.zzajv):void");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamc
    public final void zza(T t2, byte[] bArr, int i3, int i4, zzaiv zzaivVar) {
        zza((zzalr<T>) t2, bArr, i3, i4, 0, zzaivVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t2, T t3, int i3) {
        if (zzc((zzalr<T>) t3, i3)) {
            long zzc = zzc(i3) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t3, zzc);
            if (object != null) {
                zzamc zze = zze(i3);
                if (!zzc((zzalr<T>) t2, i3)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t2, zzc, object);
                    } else {
                        Object zza2 = zze.zza();
                        zze.zza(zza2, object);
                        unsafe.putObject(t2, zzc, zza2);
                    }
                    zzb((zzalr<T>) t2, i3);
                    return;
                }
                Object object2 = unsafe.getObject(t2, zzc);
                if (!zzg(object2)) {
                    Object zza3 = zze.zza();
                    zze.zza(zza3, object2);
                    unsafe.putObject(t2, zzc, zza3);
                    object2 = zza3;
                }
                zze.zza(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.zzc[i3] + " is present but null: " + String.valueOf(t3));
        }
    }

    private final void zza(Object obj, int i3, zzamd zzamdVar) {
        if (zzg(i3)) {
            zzana.zza(obj, i3 & 1048575, zzamdVar.zzr());
        } else if (this.zzi) {
            zzana.zza(obj, i3 & 1048575, zzamdVar.zzq());
        } else {
            zzana.zza(obj, i3 & 1048575, zzamdVar.zzp());
        }
    }

    private final void zza(T t2, int i3, Object obj) {
        zzb.putObject(t2, zzc(i3) & 1048575, obj);
        zzb((zzalr<T>) t2, i3);
    }

    private final void zza(T t2, int i3, int i4, Object obj) {
        zzb.putObject(t2, zzc(i4) & 1048575, obj);
        zzb((zzalr<T>) t2, i3, i4);
    }

    private final <K, V> void zza(zzanm zzanmVar, int i3, Object obj, int i4) {
        if (obj != null) {
            zzanmVar.zza(i3, this.zzr.zza(zzf(i4)), this.zzr.zzd(obj));
        }
    }

    private static void zza(int i3, Object obj, zzanm zzanmVar) {
        if (obj instanceof String) {
            zzanmVar.zza(i3, (String) obj);
        } else {
            zzanmVar.zza(i3, (zzaiw) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0b90  */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(T r24, com.google.android.gms.internal.p002firebaseauthapi.zzanm r25) {
        /*
            Method dump skipped, instructions count: 3272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p002firebaseauthapi.zzalr.zza(java.lang.Object, com.google.android.gms.internal.firebase-auth-api.zzanm):void");
    }

    private static <UT, UB> void zza(zzamv<UT, UB> zzamvVar, T t2, zzanm zzanmVar) {
        zzamvVar.zzb((zzamv<UT, UB>) zzamvVar.zzd(t2), zzanmVar);
    }

    private final boolean zza(T t2, int i3, int i4, int i5, int i6) {
        if (i4 == 1048575) {
            return zzc((zzalr<T>) t2, i3);
        }
        return (i5 & i6) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i3, zzamc zzamcVar) {
        return zzamcVar.zze(zzana.zze(obj, i3 & 1048575));
    }
}
