package com.google.android.gms.internal.p002firebaseauthapi;

import W0.z;
import com.google.android.gms.common.api.f;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzajk  reason: invalid package */
/* loaded from: classes.dex */
public final class zzajk extends zzaji {
    private final InputStream zzd;
    private final byte[] zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;

    private final int zzaa() {
        int i3;
        int i4 = this.zzh;
        int i5 = this.zzf;
        if (i5 != i4) {
            byte[] bArr = this.zze;
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.zzh = i6;
                return b3;
            } else if (i5 - i6 >= 9) {
                int i7 = i4 + 2;
                int i8 = (bArr[i6] << 7) ^ b3;
                if (i8 < 0) {
                    i3 = i8 ^ (-128);
                } else {
                    int i9 = i4 + 3;
                    int i10 = (bArr[i7] << 14) ^ i8;
                    if (i10 >= 0) {
                        i3 = i10 ^ 16256;
                    } else {
                        int i11 = i4 + 4;
                        int i12 = i10 ^ (bArr[i9] << 21);
                        if (i12 < 0) {
                            i3 = (-2080896) ^ i12;
                        } else {
                            i9 = i4 + 5;
                            byte b4 = bArr[i11];
                            int i13 = (i12 ^ (b4 << 28)) ^ 266354560;
                            if (b4 < 0) {
                                i11 = i4 + 6;
                                if (bArr[i9] < 0) {
                                    i9 = i4 + 7;
                                    if (bArr[i11] < 0) {
                                        i11 = i4 + 8;
                                        if (bArr[i9] < 0) {
                                            i9 = i4 + 9;
                                            if (bArr[i11] < 0) {
                                                int i14 = i4 + 10;
                                                if (bArr[i9] >= 0) {
                                                    i7 = i14;
                                                    i3 = i13;
                                                }
                                            }
                                        }
                                    }
                                }
                                i3 = i13;
                            }
                            i3 = i13;
                        }
                        i7 = i11;
                    }
                    i7 = i9;
                }
                this.zzh = i7;
                return i3;
            }
        }
        return (int) zzm();
    }

    private final long zzab() {
        int i3 = this.zzh;
        if (this.zzf - i3 < 8) {
            zzg(8);
            i3 = this.zzh;
        }
        byte[] bArr = this.zze;
        this.zzh = i3 + 8;
        return ((bArr[i3 + 7] & 255) << 56) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16) | ((bArr[i3 + 3] & 255) << 24) | ((bArr[i3 + 4] & 255) << 32) | ((bArr[i3 + 5] & 255) << 40) | ((bArr[i3 + 6] & 255) << 48);
    }

    private final long zzac() {
        long j3;
        long j4;
        long j5;
        int i3 = this.zzh;
        int i4 = this.zzf;
        if (i4 != i3) {
            byte[] bArr = this.zze;
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.zzh = i5;
                return b3;
            } else if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                int i7 = (bArr[i5] << 7) ^ b3;
                if (i7 < 0) {
                    j3 = i7 ^ (-128);
                } else {
                    int i8 = i3 + 3;
                    int i9 = (bArr[i6] << 14) ^ i7;
                    if (i9 >= 0) {
                        j3 = i9 ^ 16256;
                        i6 = i8;
                    } else {
                        int i10 = i3 + 4;
                        int i11 = i9 ^ (bArr[i8] << 21);
                        if (i11 < 0) {
                            i6 = i10;
                            j3 = (-2080896) ^ i11;
                        } else {
                            long j6 = i11;
                            i6 = i3 + 5;
                            long j7 = j6 ^ (bArr[i10] << 28);
                            if (j7 >= 0) {
                                j5 = 266354560;
                            } else {
                                int i12 = i3 + 6;
                                long j8 = j7 ^ (bArr[i6] << 35);
                                if (j8 < 0) {
                                    j4 = -34093383808L;
                                } else {
                                    i6 = i3 + 7;
                                    j7 = j8 ^ (bArr[i12] << 42);
                                    if (j7 >= 0) {
                                        j5 = 4363953127296L;
                                    } else {
                                        i12 = i3 + 8;
                                        j8 = j7 ^ (bArr[i6] << 49);
                                        if (j8 < 0) {
                                            j4 = -558586000294016L;
                                        } else {
                                            i6 = i3 + 9;
                                            long j9 = (j8 ^ (bArr[i12] << 56)) ^ 71499008037633920L;
                                            if (j9 < 0) {
                                                int i13 = i3 + 10;
                                                if (bArr[i6] >= 0) {
                                                    i6 = i13;
                                                }
                                            }
                                            j3 = j9;
                                        }
                                    }
                                }
                                j3 = j8 ^ j4;
                                i6 = i12;
                            }
                            j3 = j7 ^ j5;
                        }
                    }
                }
                this.zzh = i6;
                return j3;
            }
        }
        return zzm();
    }

    private final void zzad() {
        int i3 = this.zzf + this.zzg;
        this.zzf = i3;
        int i4 = this.zzj + i3;
        int i5 = this.zzk;
        if (i4 > i5) {
            int i6 = i4 - i5;
            this.zzg = i6;
            this.zzf = i3 - i6;
            return;
        }
        this.zzg = 0;
    }

    private final byte zzy() {
        if (this.zzh == this.zzf) {
            zzg(1);
        }
        byte[] bArr = this.zze;
        int i3 = this.zzh;
        this.zzh = i3 + 1;
        return bArr[i3];
    }

    private final int zzz() {
        int i3 = this.zzh;
        if (this.zzf - i3 < 4) {
            zzg(4);
            i3 = this.zzh;
        }
        byte[] bArr = this.zze;
        this.zzh = i3 + 4;
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final double zza() {
        return Double.longBitsToDouble(zzab());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final float zzb() {
        return Float.intBitsToFloat(zzz());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final int zzc() {
        return this.zzj + this.zzh;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final int zzd() {
        return zzaa();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final int zze() {
        return zzz();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final int zzf() {
        return zzaa();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final int zzg() {
        return zzz();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final int zzh() {
        return zzaji.zza(zzaa());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final int zzi() {
        if (zzw()) {
            this.zzi = 0;
            return 0;
        }
        int zzaa = zzaa();
        this.zzi = zzaa;
        if ((zzaa >>> 3) != 0) {
            return zzaa;
        }
        throw zzakm.zzc();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final int zzj() {
        return zzaa();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final long zzk() {
        return zzab();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final long zzl() {
        return zzac();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final long zzm() {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            byte zzy = zzy();
            j3 |= (zzy & Byte.MAX_VALUE) << i3;
            if ((zzy & 128) == 0) {
                return j3;
            }
        }
        throw zzakm.zze();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final long zzn() {
        return zzab();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final long zzo() {
        return zzaji.zza(zzac());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final long zzp() {
        return zzac();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final zzaiw zzq() {
        int zzaa = zzaa();
        int i3 = this.zzf;
        int i4 = this.zzh;
        if (zzaa <= i3 - i4 && zzaa > 0) {
            zzaiw zza = zzaiw.zza(this.zze, i4, zzaa);
            this.zzh += zzaa;
            return zza;
        } else if (zzaa == 0) {
            return zzaiw.zza;
        } else {
            if (zzaa >= 0) {
                byte[] zzj = zzj(zzaa);
                if (zzj != null) {
                    return zzaiw.zza(zzj);
                }
                int i5 = this.zzh;
                int i6 = this.zzf;
                int i7 = i6 - i5;
                this.zzj += i6;
                this.zzh = 0;
                this.zzf = 0;
                List<byte[]> zzf = zzf(zzaa - i7);
                byte[] bArr = new byte[zzaa];
                System.arraycopy(this.zze, i5, bArr, 0, i7);
                for (byte[] bArr2 : zzf) {
                    System.arraycopy(bArr2, 0, bArr, i7, bArr2.length);
                    i7 += bArr2.length;
                }
                return zzaiw.zzb(bArr);
            }
            throw zzakm.zzf();
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final String zzr() {
        int zzaa = zzaa();
        if (zzaa > 0) {
            int i3 = this.zzf;
            int i4 = this.zzh;
            if (zzaa <= i3 - i4) {
                String str = new String(this.zze, i4, zzaa, zzaki.zza);
                this.zzh += zzaa;
                return str;
            }
        }
        if (zzaa == 0) {
            return "";
        }
        if (zzaa >= 0) {
            if (zzaa <= this.zzf) {
                zzg(zzaa);
                String str2 = new String(this.zze, this.zzh, zzaa, zzaki.zza);
                this.zzh += zzaa;
                return str2;
            }
            return new String(zza(zzaa, false), zzaki.zza);
        }
        throw zzakm.zzf();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final String zzs() {
        byte[] zza;
        int zzaa = zzaa();
        int i3 = this.zzh;
        int i4 = this.zzf;
        if (zzaa <= i4 - i3 && zzaa > 0) {
            zza = this.zze;
            this.zzh = i3 + zzaa;
        } else if (zzaa == 0) {
            return "";
        } else {
            if (zzaa >= 0) {
                i3 = 0;
                if (zzaa <= i4) {
                    zzg(zzaa);
                    zza = this.zze;
                    this.zzh = zzaa;
                } else {
                    zza = zza(zzaa, false);
                }
            } else {
                throw zzakm.zzf();
            }
        }
        return zzanb.zzb(zza, i3, zzaa);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final boolean zzw() {
        if (this.zzh == this.zzf && !zzi(1)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final boolean zzx() {
        if (zzac() != 0) {
            return true;
        }
        return false;
    }

    private zzajk(InputStream inputStream, int i3) {
        super();
        this.zzk = f.API_PRIORITY_OTHER;
        zzaki.zza(inputStream, "input");
        this.zzd = inputStream;
        this.zze = new byte[4096];
        this.zzf = 0;
        this.zzh = 0;
        this.zzj = 0;
    }

    private static int zza(InputStream inputStream) {
        try {
            return inputStream.available();
        } catch (zzakm e3) {
            e3.zzk();
            throw e3;
        }
    }

    private final List<byte[]> zzf(int i3) {
        ArrayList arrayList = new ArrayList();
        while (i3 > 0) {
            int min = Math.min(i3, 4096);
            byte[] bArr = new byte[min];
            int i4 = 0;
            while (i4 < min) {
                int read = this.zzd.read(bArr, i4, min - i4);
                if (read != -1) {
                    this.zzj += read;
                    i4 += read;
                } else {
                    throw zzakm.zzj();
                }
            }
            i3 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    private final void zzg(int i3) {
        if (zzi(i3)) {
            return;
        }
        if (i3 > (this.zzb - this.zzj) - this.zzh) {
            throw zzakm.zzi();
        }
        throw zzakm.zzj();
    }

    private final void zzh(int i3) {
        int i4 = this.zzf;
        int i5 = this.zzh;
        if (i3 <= i4 - i5 && i3 >= 0) {
            this.zzh = i5 + i3;
        } else if (i3 >= 0) {
            int i6 = this.zzj;
            int i7 = i6 + i5 + i3;
            int i8 = this.zzk;
            if (i7 <= i8) {
                this.zzj = i6 + i5;
                int i9 = i4 - i5;
                this.zzf = 0;
                this.zzh = 0;
                while (i9 < i3) {
                    try {
                        long j3 = i3 - i9;
                        long zza = zza(this.zzd, j3);
                        int i10 = (zza > 0L ? 1 : (zza == 0L ? 0 : -1));
                        if (i10 >= 0 && zza <= j3) {
                            if (i10 == 0) {
                                break;
                            }
                            i9 += (int) zza;
                        } else {
                            throw new IllegalStateException(String.valueOf(this.zzd.getClass()) + "#skip returned invalid result: " + zza + "\nThe InputStream implementation is buggy.");
                        }
                    } finally {
                        this.zzj += i9;
                        zzad();
                    }
                }
                if (i9 >= i3) {
                    return;
                }
                int i11 = this.zzf;
                int i12 = i11 - this.zzh;
                this.zzh = i11;
                zzg(1);
                while (true) {
                    int i13 = i3 - i12;
                    int i14 = this.zzf;
                    if (i13 > i14) {
                        i12 += i14;
                        this.zzh = i14;
                        zzg(1);
                    } else {
                        this.zzh = i13;
                        return;
                    }
                }
            } else {
                zzh((i8 - i6) - i5);
                throw zzakm.zzj();
            }
        } else {
            throw zzakm.zzf();
        }
    }

    private final byte[] zzj(int i3) {
        if (i3 == 0) {
            return zzaki.zzb;
        }
        if (i3 >= 0) {
            int i4 = this.zzj;
            int i5 = this.zzh;
            int i6 = i4 + i5 + i3;
            if (i6 - this.zzb <= 0) {
                int i7 = this.zzk;
                if (i6 <= i7) {
                    int i8 = this.zzf - i5;
                    int i9 = i3 - i8;
                    if (i9 < 4096 || i9 <= zza(this.zzd)) {
                        byte[] bArr = new byte[i3];
                        System.arraycopy(this.zze, this.zzh, bArr, 0, i8);
                        this.zzj += this.zzf;
                        this.zzh = 0;
                        this.zzf = 0;
                        while (i8 < i3) {
                            int zza = zza(this.zzd, bArr, i8, i3 - i8);
                            if (zza != -1) {
                                this.zzj += zza;
                                i8 += zza;
                            } else {
                                throw zzakm.zzj();
                            }
                        }
                        return bArr;
                    }
                    return null;
                }
                zzh((i7 - i4) - i5);
                throw zzakm.zzj();
            }
            throw zzakm.zzi();
        }
        throw zzakm.zzf();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final int zzb(int i3) {
        if (i3 >= 0) {
            int i4 = this.zzj + this.zzh + i3;
            if (i4 >= 0) {
                int i5 = this.zzk;
                if (i4 <= i5) {
                    this.zzk = i4;
                    zzad();
                    return i5;
                }
                throw zzakm.zzj();
            }
            throw zzakm.zzg();
        }
        throw zzakm.zzf();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzc(int i3) {
        if (this.zzi != i3) {
            throw zzakm.zzb();
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzd(int i3) {
        this.zzk = i3;
        zzad();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final boolean zze(int i3) {
        int i4 = i3 & 7;
        int i5 = 0;
        if (i4 == 0) {
            if (this.zzf - this.zzh >= 10) {
                while (i5 < 10) {
                    byte[] bArr = this.zze;
                    int i6 = this.zzh;
                    this.zzh = i6 + 1;
                    if (bArr[i6] < 0) {
                        i5++;
                    }
                }
                throw zzakm.zze();
            }
            while (i5 < 10) {
                if (zzy() < 0) {
                    i5++;
                }
            }
            throw zzakm.zze();
            return true;
        } else if (i4 == 1) {
            zzh(8);
            return true;
        } else if (i4 == 2) {
            zzh(zzaa());
            return true;
        } else if (i4 == 3) {
            zzv();
            zzc(((i3 >>> 3) << 3) | 4);
            return true;
        } else if (i4 == 4) {
            zzu();
            return false;
        } else if (i4 == 5) {
            zzh(4);
            return true;
        } else {
            throw zzakm.zza();
        }
    }

    private static int zza(InputStream inputStream, byte[] bArr, int i3, int i4) {
        try {
            return inputStream.read(bArr, i3, i4);
        } catch (zzakm e3) {
            e3.zzk();
            throw e3;
        }
    }

    private final boolean zzi(int i3) {
        do {
            int i4 = this.zzh;
            int i5 = i4 + i3;
            int i6 = this.zzf;
            if (i5 > i6) {
                int i7 = this.zzb;
                int i8 = this.zzj;
                if (i3 > (i7 - i8) - i4 || i8 + i4 + i3 > this.zzk) {
                    return false;
                }
                if (i4 > 0) {
                    if (i6 > i4) {
                        byte[] bArr = this.zze;
                        System.arraycopy(bArr, i4, bArr, 0, i6 - i4);
                    }
                    this.zzj += i4;
                    this.zzf -= i4;
                    this.zzh = 0;
                }
                InputStream inputStream = this.zzd;
                byte[] bArr2 = this.zze;
                int i9 = this.zzf;
                int zza = zza(inputStream, bArr2, i9, Math.min(bArr2.length - i9, (this.zzb - this.zzj) - i9));
                if (zza == 0 || zza < -1 || zza > this.zze.length) {
                    throw new IllegalStateException(String.valueOf(this.zzd.getClass()) + "#read(byte[]) returned invalid result: " + zza + "\nThe InputStream implementation is buggy.");
                } else if (zza <= 0) {
                    return false;
                } else {
                    this.zzf += zza;
                    zzad();
                }
            } else {
                throw new IllegalStateException(z.e("refillBuffer() called when ", i3, " bytes were already available in buffer"));
            }
        } while (this.zzf < i3);
        return true;
    }

    private static long zza(InputStream inputStream, long j3) {
        try {
            return inputStream.skip(j3);
        } catch (zzakm e3) {
            e3.zzk();
            throw e3;
        }
    }

    private final byte[] zza(int i3, boolean z3) {
        byte[] zzj = zzj(i3);
        if (zzj != null) {
            return zzj;
        }
        int i4 = this.zzh;
        int i5 = this.zzf;
        int i6 = i5 - i4;
        this.zzj += i5;
        this.zzh = 0;
        this.zzf = 0;
        List<byte[]> zzf = zzf(i3 - i6);
        byte[] bArr = new byte[i3];
        System.arraycopy(this.zze, i4, bArr, 0, i6);
        for (byte[] bArr2 : zzf) {
            System.arraycopy(bArr2, 0, bArr, i6, bArr2.length);
            i6 += bArr2.length;
        }
        return bArr;
    }
}
