package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzakg;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzais  reason: invalid package */
/* loaded from: classes.dex */
public final class zzais {
    private static volatile int zza = 100;

    public static double zza(byte[] bArr, int i3) {
        return Double.longBitsToDouble(zzd(bArr, i3));
    }

    public static float zzb(byte[] bArr, int i3) {
        return Float.intBitsToFloat(zzc(bArr, i3));
    }

    public static int zzc(byte[] bArr, int i3) {
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    public static int zzd(byte[] bArr, int i3, zzaiv zzaivVar) {
        byte b3;
        int i4 = i3 + 1;
        long j3 = bArr[i3];
        if (j3 >= 0) {
            zzaivVar.zzb = j3;
            return i4;
        }
        int i5 = i3 + 2;
        byte b4 = bArr[i4];
        long j4 = (j3 & 127) | ((b4 & Byte.MAX_VALUE) << 7);
        int i6 = 7;
        while (b4 < 0) {
            int i7 = i5 + 1;
            i6 += 7;
            j4 |= (b3 & Byte.MAX_VALUE) << i6;
            b4 = bArr[i5];
            i5 = i7;
        }
        zzaivVar.zzb = j4;
        return i5;
    }

    public static int zza(byte[] bArr, int i3, zzaiv zzaivVar) {
        int zzc = zzc(bArr, i3, zzaivVar);
        int i4 = zzaivVar.zza;
        if (i4 >= 0) {
            if (i4 <= bArr.length - zzc) {
                if (i4 == 0) {
                    zzaivVar.zzc = zzaiw.zza;
                    return zzc;
                }
                zzaivVar.zzc = zzaiw.zza(bArr, zzc, i4);
                return zzc + i4;
            }
            throw zzakm.zzj();
        }
        throw zzakm.zzf();
    }

    public static int zzb(zzamc<?> zzamcVar, int i3, byte[] bArr, int i4, int i5, zzakn<?> zzaknVar, zzaiv zzaivVar) {
        int zza2 = zza(zzamcVar, bArr, i4, i5, zzaivVar);
        zzaknVar.add(zzaivVar.zzc);
        while (zza2 < i5) {
            int zzc = zzc(bArr, zza2, zzaivVar);
            if (i3 != zzaivVar.zza) {
                break;
            }
            zza2 = zza(zzamcVar, bArr, zzc, i5, zzaivVar);
            zzaknVar.add(zzaivVar.zzc);
        }
        return zza2;
    }

    public static int zzc(byte[] bArr, int i3, zzaiv zzaivVar) {
        int i4 = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 >= 0) {
            zzaivVar.zza = b3;
            return i4;
        }
        return zza(b3, bArr, i4, zzaivVar);
    }

    public static long zzd(byte[] bArr, int i3) {
        return ((bArr[i3 + 7] & 255) << 56) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16) | ((bArr[i3 + 3] & 255) << 24) | ((bArr[i3 + 4] & 255) << 32) | ((bArr[i3 + 5] & 255) << 40) | ((bArr[i3 + 6] & 255) << 48);
    }

    public static int zzb(byte[] bArr, int i3, zzaiv zzaivVar) {
        int zzc = zzc(bArr, i3, zzaivVar);
        int i4 = zzaivVar.zza;
        if (i4 >= 0) {
            if (i4 == 0) {
                zzaivVar.zzc = "";
                return zzc;
            }
            zzaivVar.zzc = zzanb.zzb(bArr, zzc, i4);
            return zzc + i4;
        }
        throw zzakm.zzf();
    }

    public static int zza(int i3, byte[] bArr, int i4, int i5, Object obj, zzaln zzalnVar, zzamv<zzamy, zzamy> zzamvVar, zzaiv zzaivVar) {
        if (zzaivVar.zzd.zza(zzalnVar, i3 >>> 3) == null) {
            return zza(i3, bArr, i4, i5, zzalr.zzc(obj), zzaivVar);
        }
        zzakg.zzd zzdVar = (zzakg.zzd) obj;
        zzdVar.zza();
        zzajy<zzakg.zzc> zzajyVar = zzdVar.zzc;
        throw new NoSuchMethodError();
    }

    private static <T> int zza(zzamc<T> zzamcVar, byte[] bArr, int i3, int i4, int i5, zzaiv zzaivVar) {
        T zza2 = zzamcVar.zza();
        int zza3 = zza(zza2, zzamcVar, bArr, i3, i4, i5, zzaivVar);
        zzamcVar.zzd(zza2);
        zzaivVar.zzc = zza2;
        return zza3;
    }

    public static int zza(zzamc<?> zzamcVar, int i3, byte[] bArr, int i4, int i5, zzakn<Object> zzaknVar, zzaiv zzaivVar) {
        int i6 = (i3 & (-8)) | 4;
        int zza2 = zza(zzamcVar, bArr, i4, i5, i6, zzaivVar);
        zzaknVar.add(zzaivVar.zzc);
        while (zza2 < i5) {
            int zzc = zzc(bArr, zza2, zzaivVar);
            if (i3 != zzaivVar.zza) {
                break;
            }
            zza2 = zza(zzamcVar, bArr, zzc, i5, i6, zzaivVar);
            zzaknVar.add(zzaivVar.zzc);
        }
        return zza2;
    }

    public static <T> int zza(zzamc<T> zzamcVar, byte[] bArr, int i3, int i4, zzaiv zzaivVar) {
        T zza2 = zzamcVar.zza();
        int zza3 = zza(zza2, zzamcVar, bArr, i3, i4, zzaivVar);
        zzamcVar.zzd(zza2);
        zzaivVar.zzc = zza2;
        return zza3;
    }

    public static int zza(byte[] bArr, int i3, zzakn<?> zzaknVar, zzaiv zzaivVar) {
        zzakj zzakjVar = (zzakj) zzaknVar;
        int zzc = zzc(bArr, i3, zzaivVar);
        int i4 = zzaivVar.zza + zzc;
        while (zzc < i4) {
            zzc = zzc(bArr, zzc, zzaivVar);
            zzakjVar.zzc(zzaivVar.zza);
        }
        if (zzc == i4) {
            return zzc;
        }
        throw zzakm.zzj();
    }

    public static int zza(int i3, byte[] bArr, int i4, int i5, zzamy zzamyVar, zzaiv zzaivVar) {
        if ((i3 >>> 3) != 0) {
            int i6 = i3 & 7;
            if (i6 == 0) {
                int zzd = zzd(bArr, i4, zzaivVar);
                zzamyVar.zza(i3, Long.valueOf(zzaivVar.zzb));
                return zzd;
            } else if (i6 == 1) {
                zzamyVar.zza(i3, Long.valueOf(zzd(bArr, i4)));
                return i4 + 8;
            } else if (i6 == 2) {
                int zzc = zzc(bArr, i4, zzaivVar);
                int i7 = zzaivVar.zza;
                if (i7 >= 0) {
                    if (i7 <= bArr.length - zzc) {
                        if (i7 == 0) {
                            zzamyVar.zza(i3, zzaiw.zza);
                        } else {
                            zzamyVar.zza(i3, zzaiw.zza(bArr, zzc, i7));
                        }
                        return zzc + i7;
                    }
                    throw zzakm.zzj();
                }
                throw zzakm.zzf();
            } else if (i6 != 3) {
                if (i6 == 5) {
                    zzamyVar.zza(i3, Integer.valueOf(zzc(bArr, i4)));
                    return i4 + 4;
                }
                throw zzakm.zzc();
            } else {
                zzamy zzd2 = zzamy.zzd();
                int i8 = (i3 & (-8)) | 4;
                int i9 = zzaivVar.zze + 1;
                zzaivVar.zze = i9;
                zza(i9);
                int i10 = 0;
                while (true) {
                    if (i4 >= i5) {
                        break;
                    }
                    int zzc2 = zzc(bArr, i4, zzaivVar);
                    int i11 = zzaivVar.zza;
                    i10 = i11;
                    if (i11 == i8) {
                        i4 = zzc2;
                        break;
                    }
                    int zza2 = zza(i10, bArr, zzc2, i5, zzd2, zzaivVar);
                    i10 = i11;
                    i4 = zza2;
                }
                zzaivVar.zze--;
                if (i4 <= i5 && i10 == i8) {
                    zzamyVar.zza(i3, zzd2);
                    return i4;
                }
                throw zzakm.zzg();
            }
        }
        throw zzakm.zzc();
    }

    public static int zza(int i3, byte[] bArr, int i4, zzaiv zzaivVar) {
        int i5 = i3 & 127;
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            zzaivVar.zza = i5 | (b3 << 7);
            return i6;
        }
        int i7 = i5 | ((b3 & Byte.MAX_VALUE) << 7);
        int i8 = i4 + 2;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            zzaivVar.zza = i7 | (b4 << 14);
            return i8;
        }
        int i9 = i7 | ((b4 & Byte.MAX_VALUE) << 14);
        int i10 = i4 + 3;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            zzaivVar.zza = i9 | (b5 << 21);
            return i10;
        }
        int i11 = i9 | ((b5 & Byte.MAX_VALUE) << 21);
        int i12 = i4 + 4;
        byte b6 = bArr[i10];
        if (b6 >= 0) {
            zzaivVar.zza = i11 | (b6 << 28);
            return i12;
        }
        int i13 = i11 | ((b6 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i14 = i12 + 1;
            if (bArr[i12] >= 0) {
                zzaivVar.zza = i13;
                return i14;
            }
            i12 = i14;
        }
    }

    public static int zza(int i3, byte[] bArr, int i4, int i5, zzakn<?> zzaknVar, zzaiv zzaivVar) {
        zzakj zzakjVar = (zzakj) zzaknVar;
        int zzc = zzc(bArr, i4, zzaivVar);
        zzakjVar.zzc(zzaivVar.zza);
        while (zzc < i5) {
            int zzc2 = zzc(bArr, zzc, zzaivVar);
            if (i3 != zzaivVar.zza) {
                break;
            }
            zzc = zzc(bArr, zzc2, zzaivVar);
            zzakjVar.zzc(zzaivVar.zza);
        }
        return zzc;
    }

    public static <T> int zza(Object obj, zzamc<T> zzamcVar, byte[] bArr, int i3, int i4, int i5, zzaiv zzaivVar) {
        zzalr zzalrVar = (zzalr) zzamcVar;
        int i6 = zzaivVar.zze + 1;
        zzaivVar.zze = i6;
        zza(i6);
        int zza2 = zzalrVar.zza((zzalr) obj, bArr, i3, i4, i5, zzaivVar);
        zzaivVar.zze--;
        zzaivVar.zzc = obj;
        return zza2;
    }

    public static <T> int zza(Object obj, zzamc<T> zzamcVar, byte[] bArr, int i3, int i4, zzaiv zzaivVar) {
        int i5 = i3 + 1;
        int i6 = bArr[i3];
        if (i6 < 0) {
            i5 = zza(i6, bArr, i5, zzaivVar);
            i6 = zzaivVar.zza;
        }
        int i7 = i5;
        if (i6 >= 0 && i6 <= i4 - i7) {
            int i8 = zzaivVar.zze + 1;
            zzaivVar.zze = i8;
            zza(i8);
            int i9 = i6 + i7;
            zzamcVar.zza(obj, bArr, i7, i9, zzaivVar);
            zzaivVar.zze--;
            zzaivVar.zzc = obj;
            return i9;
        }
        throw zzakm.zzj();
    }

    public static int zza(int i3, byte[] bArr, int i4, int i5, zzaiv zzaivVar) {
        if ((i3 >>> 3) != 0) {
            int i6 = i3 & 7;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 5) {
                                return i4 + 4;
                            }
                            throw zzakm.zzc();
                        }
                        int i7 = (i3 & (-8)) | 4;
                        int i8 = 0;
                        while (i4 < i5) {
                            i4 = zzc(bArr, i4, zzaivVar);
                            i8 = zzaivVar.zza;
                            if (i8 == i7) {
                                break;
                            }
                            i4 = zza(i8, bArr, i4, i5, zzaivVar);
                        }
                        if (i4 > i5 || i8 != i7) {
                            throw zzakm.zzg();
                        }
                        return i4;
                    }
                    return zzc(bArr, i4, zzaivVar) + zzaivVar.zza;
                }
                return i4 + 8;
            }
            return zzd(bArr, i4, zzaivVar);
        }
        throw zzakm.zzc();
    }

    private static void zza(int i3) {
        if (i3 >= zza) {
            throw zzakm.zzh();
        }
    }
}
