package com.google.android.recaptcha.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzku {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] bArr, int i3, zzkt zzktVar) {
        int zzi = zzi(bArr, i3, zzktVar);
        int i4 = zzktVar.zza;
        if (i4 >= 0) {
            if (i4 <= bArr.length - zzi) {
                if (i4 == 0) {
                    zzktVar.zzc = zzle.zzb;
                    return zzi;
                }
                zzktVar.zzc = zzle.zzk(bArr, zzi, i4);
                return zzi + i4;
            }
            throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static int zzb(byte[] bArr, int i3) {
        int i4 = (bArr[i3 + 1] & 255) << 8;
        return ((bArr[i3 + 3] & 255) << 24) | i4 | (bArr[i3] & 255) | ((bArr[i3 + 2] & 255) << 16);
    }

    public static int zzc(zzow zzowVar, byte[] bArr, int i3, int i4, int i5, zzkt zzktVar) {
        Object zze = zzowVar.zze();
        int zzm = zzm(zze, zzowVar, bArr, i3, i4, i5, zzktVar);
        zzowVar.zzf(zze);
        zzktVar.zzc = zze;
        return zzm;
    }

    public static int zzd(zzow zzowVar, byte[] bArr, int i3, int i4, zzkt zzktVar) {
        Object zze = zzowVar.zze();
        int zzn = zzn(zze, zzowVar, bArr, i3, i4, zzktVar);
        zzowVar.zzf(zze);
        zzktVar.zzc = zze;
        return zzn;
    }

    public static int zze(zzow zzowVar, int i3, byte[] bArr, int i4, int i5, zznk zznkVar, zzkt zzktVar) {
        int zzd = zzd(zzowVar, bArr, i4, i5, zzktVar);
        zznkVar.add(zzktVar.zzc);
        while (zzd < i5) {
            int zzi = zzi(bArr, zzd, zzktVar);
            if (i3 != zzktVar.zza) {
                break;
            }
            zzd = zzd(zzowVar, bArr, zzi, i5, zzktVar);
            zznkVar.add(zzktVar.zzc);
        }
        return zzd;
    }

    public static int zzf(byte[] bArr, int i3, zznk zznkVar, zzkt zzktVar) {
        zzne zzneVar = (zzne) zznkVar;
        int zzi = zzi(bArr, i3, zzktVar);
        int i4 = zzktVar.zza + zzi;
        while (zzi < i4) {
            zzi = zzi(bArr, zzi, zzktVar);
            zzneVar.zzh(zzktVar.zza);
        }
        if (zzi == i4) {
            return zzi;
        }
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int zzg(byte[] bArr, int i3, zzkt zzktVar) {
        int zzi = zzi(bArr, i3, zzktVar);
        int i4 = zzktVar.zza;
        if (i4 >= 0) {
            if (i4 == 0) {
                zzktVar.zzc = "";
                return zzi;
            }
            zzktVar.zzc = new String(bArr, zzi, i4, zznl.zza);
            return zzi + i4;
        }
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static int zzh(int i3, byte[] bArr, int i4, int i5, zzpm zzpmVar, zzkt zzktVar) {
        if ((i3 >>> 3) != 0) {
            int i6 = i3 & 7;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 5) {
                                zzpmVar.zzj(i3, Integer.valueOf(zzb(bArr, i4)));
                                return i4 + 4;
                            }
                            throw new zznn("Protocol message contained an invalid tag (zero).");
                        }
                        int i7 = (i3 & (-8)) | 4;
                        zzpm zzf = zzpm.zzf();
                        int i8 = zzktVar.zze + 1;
                        zzktVar.zze = i8;
                        zzq(i8);
                        int i9 = 0;
                        while (true) {
                            if (i4 >= i5) {
                                break;
                            }
                            int zzi = zzi(bArr, i4, zzktVar);
                            i9 = zzktVar.zza;
                            if (i9 == i7) {
                                i4 = zzi;
                                break;
                            }
                            i4 = zzh(i9, bArr, zzi, i5, zzf, zzktVar);
                        }
                        zzktVar.zze--;
                        if (i4 <= i5 && i9 == i7) {
                            zzpmVar.zzj(i3, zzf);
                            return i4;
                        }
                        throw new zznn("Failed to parse the message.");
                    }
                    int zzi2 = zzi(bArr, i4, zzktVar);
                    int i10 = zzktVar.zza;
                    if (i10 >= 0) {
                        if (i10 <= bArr.length - zzi2) {
                            if (i10 == 0) {
                                zzpmVar.zzj(i3, zzle.zzb);
                            } else {
                                zzpmVar.zzj(i3, zzle.zzk(bArr, zzi2, i10));
                            }
                            return zzi2 + i10;
                        }
                        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                }
                zzpmVar.zzj(i3, Long.valueOf(zzp(bArr, i4)));
                return i4 + 8;
            }
            int zzl = zzl(bArr, i4, zzktVar);
            zzpmVar.zzj(i3, Long.valueOf(zzktVar.zzb));
            return zzl;
        }
        throw new zznn("Protocol message contained an invalid tag (zero).");
    }

    public static int zzi(byte[] bArr, int i3, zzkt zzktVar) {
        int i4 = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 >= 0) {
            zzktVar.zza = b3;
            return i4;
        }
        return zzj(b3, bArr, i4, zzktVar);
    }

    public static int zzj(int i3, byte[] bArr, int i4, zzkt zzktVar) {
        byte b3 = bArr[i4];
        int i5 = i4 + 1;
        int i6 = i3 & 127;
        if (b3 >= 0) {
            zzktVar.zza = i6 | (b3 << 7);
            return i5;
        }
        int i7 = i6 | ((b3 & Byte.MAX_VALUE) << 7);
        int i8 = i4 + 2;
        byte b4 = bArr[i5];
        if (b4 >= 0) {
            zzktVar.zza = i7 | (b4 << 14);
            return i8;
        }
        int i9 = i7 | ((b4 & Byte.MAX_VALUE) << 14);
        int i10 = i4 + 3;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            zzktVar.zza = i9 | (b5 << 21);
            return i10;
        }
        int i11 = i9 | ((b5 & Byte.MAX_VALUE) << 21);
        int i12 = i4 + 4;
        byte b6 = bArr[i10];
        if (b6 >= 0) {
            zzktVar.zza = i11 | (b6 << 28);
            return i12;
        }
        int i13 = i11 | ((b6 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i14 = i12 + 1;
            if (bArr[i12] < 0) {
                i12 = i14;
            } else {
                zzktVar.zza = i13;
                return i14;
            }
        }
    }

    public static int zzk(int i3, byte[] bArr, int i4, int i5, zznk zznkVar, zzkt zzktVar) {
        zzne zzneVar = (zzne) zznkVar;
        int zzi = zzi(bArr, i4, zzktVar);
        zzneVar.zzh(zzktVar.zza);
        while (zzi < i5) {
            int zzi2 = zzi(bArr, zzi, zzktVar);
            if (i3 != zzktVar.zza) {
                break;
            }
            zzi = zzi(bArr, zzi2, zzktVar);
            zzneVar.zzh(zzktVar.zza);
        }
        return zzi;
    }

    public static int zzl(byte[] bArr, int i3, zzkt zzktVar) {
        byte b3;
        long j3 = bArr[i3];
        int i4 = i3 + 1;
        if (j3 >= 0) {
            zzktVar.zzb = j3;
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
        zzktVar.zzb = j4;
        return i5;
    }

    public static int zzm(Object obj, zzow zzowVar, byte[] bArr, int i3, int i4, int i5, zzkt zzktVar) {
        zzol zzolVar = (zzol) zzowVar;
        int i6 = zzktVar.zze + 1;
        zzktVar.zze = i6;
        zzq(i6);
        int zzc = zzolVar.zzc(obj, bArr, i3, i4, i5, zzktVar);
        zzktVar.zze--;
        zzktVar.zzc = obj;
        return zzc;
    }

    public static int zzn(Object obj, zzow zzowVar, byte[] bArr, int i3, int i4, zzkt zzktVar) {
        int i5 = i3 + 1;
        int i6 = bArr[i3];
        if (i6 < 0) {
            i5 = zzj(i6, bArr, i5, zzktVar);
            i6 = zzktVar.zza;
        }
        int i7 = i5;
        if (i6 >= 0 && i6 <= i4 - i7) {
            int i8 = zzktVar.zze + 1;
            zzktVar.zze = i8;
            zzq(i8);
            int i9 = i6 + i7;
            zzowVar.zzi(obj, bArr, i7, i9, zzktVar);
            zzktVar.zze--;
            zzktVar.zzc = obj;
            return i9;
        }
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int zzo(int i3, byte[] bArr, int i4, int i5, zzkt zzktVar) {
        if ((i3 >>> 3) != 0) {
            int i6 = i3 & 7;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 5) {
                                return i4 + 4;
                            }
                            throw new zznn("Protocol message contained an invalid tag (zero).");
                        }
                        int i7 = (i3 & (-8)) | 4;
                        int i8 = 0;
                        while (i4 < i5) {
                            i4 = zzi(bArr, i4, zzktVar);
                            i8 = zzktVar.zza;
                            if (i8 == i7) {
                                break;
                            }
                            i4 = zzo(i8, bArr, i4, i5, zzktVar);
                        }
                        if (i4 <= i5 && i8 == i7) {
                            return i4;
                        }
                        throw new zznn("Failed to parse the message.");
                    }
                    return zzi(bArr, i4, zzktVar) + zzktVar.zza;
                }
                return i4 + 8;
            }
            return zzl(bArr, i4, zzktVar);
        }
        throw new zznn("Protocol message contained an invalid tag (zero).");
    }

    public static long zzp(byte[] bArr, int i3) {
        return (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16) | ((bArr[i3 + 3] & 255) << 24) | ((bArr[i3 + 4] & 255) << 32) | ((bArr[i3 + 5] & 255) << 40) | ((bArr[i3 + 6] & 255) << 48) | ((bArr[i3 + 7] & 255) << 56);
    }

    private static void zzq(int i3) {
        if (i3 < zzb) {
            return;
        }
        throw new zznn("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }
}
