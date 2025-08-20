package com.google.android.gms.internal.auth;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzdt {
    public static int zza(byte[] bArr, int i3, zzds zzdsVar) {
        int zzj = zzj(bArr, i3, zzdsVar);
        int i4 = zzdsVar.zza;
        if (i4 >= 0) {
            if (i4 <= bArr.length - zzj) {
                if (i4 == 0) {
                    zzdsVar.zzc = zzee.zzb;
                    return zzj;
                }
                zzdsVar.zzc = zzee.zzk(bArr, zzj, i4);
                return zzj + i4;
            }
            throw zzfa.zzf();
        }
        throw zzfa.zzc();
    }

    public static int zzb(byte[] bArr, int i3) {
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    public static int zzc(zzgh zzghVar, byte[] bArr, int i3, int i4, int i5, zzds zzdsVar) {
        zzfz zzfzVar = (zzfz) zzghVar;
        Object zzd = zzfzVar.zzd();
        int zzb = zzfzVar.zzb(zzd, bArr, i3, i4, i5, zzdsVar);
        zzfzVar.zze(zzd);
        zzdsVar.zzc = zzd;
        return zzb;
    }

    public static int zzd(zzgh zzghVar, byte[] bArr, int i3, int i4, zzds zzdsVar) {
        int i5 = i3 + 1;
        int i6 = bArr[i3];
        if (i6 < 0) {
            i5 = zzk(i6, bArr, i5, zzdsVar);
            i6 = zzdsVar.zza;
        }
        int i7 = i5;
        if (i6 >= 0 && i6 <= i4 - i7) {
            Object zzd = zzghVar.zzd();
            int i8 = i6 + i7;
            zzghVar.zzg(zzd, bArr, i7, i8, zzdsVar);
            zzghVar.zze(zzd);
            zzdsVar.zzc = zzd;
            return i8;
        }
        throw zzfa.zzf();
    }

    public static int zze(zzgh zzghVar, int i3, byte[] bArr, int i4, int i5, zzey zzeyVar, zzds zzdsVar) {
        int zzd = zzd(zzghVar, bArr, i4, i5, zzdsVar);
        zzeyVar.add(zzdsVar.zzc);
        while (zzd < i5) {
            int zzj = zzj(bArr, zzd, zzdsVar);
            if (i3 != zzdsVar.zza) {
                break;
            }
            zzd = zzd(zzghVar, bArr, zzj, i5, zzdsVar);
            zzeyVar.add(zzdsVar.zzc);
        }
        return zzd;
    }

    public static int zzf(byte[] bArr, int i3, zzey zzeyVar, zzds zzdsVar) {
        zzev zzevVar = (zzev) zzeyVar;
        int zzj = zzj(bArr, i3, zzdsVar);
        int i4 = zzdsVar.zza + zzj;
        while (zzj < i4) {
            zzj = zzj(bArr, zzj, zzdsVar);
            zzevVar.zze(zzdsVar.zza);
        }
        if (zzj == i4) {
            return zzj;
        }
        throw zzfa.zzf();
    }

    public static int zzg(byte[] bArr, int i3, zzds zzdsVar) {
        int zzj = zzj(bArr, i3, zzdsVar);
        int i4 = zzdsVar.zza;
        if (i4 >= 0) {
            if (i4 == 0) {
                zzdsVar.zzc = "";
                return zzj;
            }
            zzdsVar.zzc = new String(bArr, zzj, i4, zzez.zzb);
            return zzj + i4;
        }
        throw zzfa.zzc();
    }

    public static int zzh(byte[] bArr, int i3, zzds zzdsVar) {
        int zzj = zzj(bArr, i3, zzdsVar);
        int i4 = zzdsVar.zza;
        if (i4 >= 0) {
            if (i4 == 0) {
                zzdsVar.zzc = "";
                return zzj;
            }
            zzdsVar.zzc = zzhm.zzb(bArr, zzj, i4);
            return zzj + i4;
        }
        throw zzfa.zzc();
    }

    public static int zzi(int i3, byte[] bArr, int i4, int i5, zzgz zzgzVar, zzds zzdsVar) {
        if ((i3 >>> 3) != 0) {
            int i6 = i3 & 7;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 5) {
                                zzgzVar.zzf(i3, Integer.valueOf(zzb(bArr, i4)));
                                return i4 + 4;
                            }
                            throw zzfa.zza();
                        }
                        int i7 = (i3 & (-8)) | 4;
                        zzgz zzc = zzgz.zzc();
                        int i8 = 0;
                        while (true) {
                            if (i4 >= i5) {
                                break;
                            }
                            int zzj = zzj(bArr, i4, zzdsVar);
                            int i9 = zzdsVar.zza;
                            if (i9 == i7) {
                                i8 = i9;
                                i4 = zzj;
                                break;
                            }
                            i8 = i9;
                            i4 = zzi(i9, bArr, zzj, i5, zzc, zzdsVar);
                        }
                        if (i4 <= i5 && i8 == i7) {
                            zzgzVar.zzf(i3, zzc);
                            return i4;
                        }
                        throw zzfa.zzd();
                    }
                    int zzj2 = zzj(bArr, i4, zzdsVar);
                    int i10 = zzdsVar.zza;
                    if (i10 >= 0) {
                        if (i10 <= bArr.length - zzj2) {
                            if (i10 == 0) {
                                zzgzVar.zzf(i3, zzee.zzb);
                            } else {
                                zzgzVar.zzf(i3, zzee.zzk(bArr, zzj2, i10));
                            }
                            return zzj2 + i10;
                        }
                        throw zzfa.zzf();
                    }
                    throw zzfa.zzc();
                }
                zzgzVar.zzf(i3, Long.valueOf(zzn(bArr, i4)));
                return i4 + 8;
            }
            int zzm = zzm(bArr, i4, zzdsVar);
            zzgzVar.zzf(i3, Long.valueOf(zzdsVar.zzb));
            return zzm;
        }
        throw zzfa.zza();
    }

    public static int zzj(byte[] bArr, int i3, zzds zzdsVar) {
        int i4 = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 >= 0) {
            zzdsVar.zza = b3;
            return i4;
        }
        return zzk(b3, bArr, i4, zzdsVar);
    }

    public static int zzk(int i3, byte[] bArr, int i4, zzds zzdsVar) {
        int i5 = i3 & 127;
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            zzdsVar.zza = i5 | (b3 << 7);
            return i6;
        }
        int i7 = i5 | ((b3 & Byte.MAX_VALUE) << 7);
        int i8 = i4 + 2;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            zzdsVar.zza = i7 | (b4 << 14);
            return i8;
        }
        int i9 = i7 | ((b4 & Byte.MAX_VALUE) << 14);
        int i10 = i4 + 3;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            zzdsVar.zza = i9 | (b5 << 21);
            return i10;
        }
        int i11 = i9 | ((b5 & Byte.MAX_VALUE) << 21);
        int i12 = i4 + 4;
        byte b6 = bArr[i10];
        if (b6 >= 0) {
            zzdsVar.zza = i11 | (b6 << 28);
            return i12;
        }
        int i13 = i11 | ((b6 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i14 = i12 + 1;
            if (bArr[i12] < 0) {
                i12 = i14;
            } else {
                zzdsVar.zza = i13;
                return i14;
            }
        }
    }

    public static int zzl(int i3, byte[] bArr, int i4, int i5, zzey zzeyVar, zzds zzdsVar) {
        zzev zzevVar = (zzev) zzeyVar;
        int zzj = zzj(bArr, i4, zzdsVar);
        zzevVar.zze(zzdsVar.zza);
        while (zzj < i5) {
            int zzj2 = zzj(bArr, zzj, zzdsVar);
            if (i3 != zzdsVar.zza) {
                break;
            }
            zzj = zzj(bArr, zzj2, zzdsVar);
            zzevVar.zze(zzdsVar.zza);
        }
        return zzj;
    }

    public static int zzm(byte[] bArr, int i3, zzds zzdsVar) {
        byte b3;
        int i4 = i3 + 1;
        long j3 = bArr[i3];
        if (j3 >= 0) {
            zzdsVar.zzb = j3;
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
        zzdsVar.zzb = j4;
        return i5;
    }

    public static long zzn(byte[] bArr, int i3) {
        return ((bArr[i3 + 7] & 255) << 56) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16) | ((bArr[i3 + 3] & 255) << 24) | ((bArr[i3 + 4] & 255) << 32) | ((bArr[i3 + 5] & 255) << 40) | ((bArr[i3 + 6] & 255) << 48);
    }
}
