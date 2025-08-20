package com.google.android.recaptcha.internal;

import W0.z;
import com.google.android.gms.common.api.f;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzlg extends zzli {
    private final InputStream zze;
    private final byte[] zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;

    public /* synthetic */ zzlg(InputStream inputStream, int i3, zzlh zzlhVar) {
        super(null);
        this.zzl = f.API_PRIORITY_OTHER;
        byte[] bArr = zznl.zzb;
        this.zze = inputStream;
        this.zzf = new byte[4096];
        this.zzg = 0;
        this.zzi = 0;
        this.zzk = 0;
    }

    private final List zzJ(int i3) {
        ArrayList arrayList = new ArrayList();
        while (i3 > 0) {
            int min = Math.min(i3, 4096);
            byte[] bArr = new byte[min];
            int i4 = 0;
            while (i4 < min) {
                int read = this.zze.read(bArr, i4, min - i4);
                if (read != -1) {
                    this.zzk += read;
                    i4 += read;
                } else {
                    throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
            }
            i3 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    private final void zzK() {
        int i3 = this.zzg + this.zzh;
        this.zzg = i3;
        int i4 = this.zzk + i3;
        int i5 = this.zzl;
        if (i4 <= i5) {
            this.zzh = 0;
            return;
        }
        int i6 = i4 - i5;
        this.zzh = i6;
        this.zzg = i3 - i6;
    }

    private final void zzL(int i3) {
        if (!zzM(i3)) {
            if (i3 > (f.API_PRIORITY_OTHER - this.zzk) - this.zzi) {
                throw new zznn("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private final boolean zzM(int i3) {
        int i4 = this.zzi;
        int i5 = i4 + i3;
        int i6 = this.zzg;
        if (i5 > i6) {
            int i7 = this.zzk;
            if (i3 > (f.API_PRIORITY_OTHER - i7) - i4 || i7 + i4 + i3 > this.zzl) {
                return false;
            }
            if (i4 > 0) {
                if (i6 > i4) {
                    byte[] bArr = this.zzf;
                    System.arraycopy(bArr, i4, bArr, 0, i6 - i4);
                }
                i7 = this.zzk + i4;
                this.zzk = i7;
                i6 = this.zzg - i4;
                this.zzg = i6;
                this.zzi = 0;
            }
            try {
                int read = this.zze.read(this.zzf, i6, Math.min(4096 - i6, (f.API_PRIORITY_OTHER - i7) - i6));
                if (read != 0 && read >= -1 && read <= 4096) {
                    if (read <= 0) {
                        return false;
                    }
                    this.zzg += read;
                    zzK();
                    if (this.zzg >= i3) {
                        return true;
                    }
                    return zzM(i3);
                }
                throw new IllegalStateException(String.valueOf(this.zze.getClass()) + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
            } catch (zznn e3) {
                e3.zza();
                throw e3;
            }
        }
        throw new IllegalStateException(z.e("refillBuffer() called when ", i3, " bytes were already available in buffer"));
    }

    private final byte[] zzN(int i3, boolean z3) {
        byte[] zzO = zzO(i3);
        if (zzO != null) {
            return zzO;
        }
        int i4 = this.zzi;
        int i5 = this.zzg;
        int i6 = i5 - i4;
        this.zzk += i5;
        this.zzi = 0;
        this.zzg = 0;
        List<byte[]> zzJ = zzJ(i3 - i6);
        byte[] bArr = new byte[i3];
        System.arraycopy(this.zzf, i4, bArr, 0, i6);
        for (byte[] bArr2 : zzJ) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i6, length);
            i6 += length;
        }
        return bArr;
    }

    private final byte[] zzO(int i3) {
        if (i3 == 0) {
            return zznl.zzb;
        }
        int i4 = this.zzk;
        int i5 = this.zzi;
        int i6 = i4 + i5 + i3;
        if ((-2147483647) + i6 <= 0) {
            int i7 = this.zzl;
            if (i6 <= i7) {
                int i8 = this.zzg - i5;
                int i9 = i3 - i8;
                if (i9 >= 4096) {
                    try {
                        if (i9 > this.zze.available()) {
                            return null;
                        }
                    } catch (zznn e3) {
                        e3.zza();
                        throw e3;
                    }
                }
                byte[] bArr = new byte[i3];
                System.arraycopy(this.zzf, this.zzi, bArr, 0, i8);
                this.zzk += this.zzg;
                this.zzi = 0;
                this.zzg = 0;
                while (i8 < i3) {
                    try {
                        int read = this.zze.read(bArr, i8, i3 - i8);
                        if (read != -1) {
                            this.zzk += read;
                            i8 += read;
                        } else {
                            throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                        }
                    } catch (zznn e4) {
                        e4.zza();
                        throw e4;
                    }
                }
                return bArr;
            }
            zzB((i7 - i4) - i5);
            throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zznn("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final void zzA(int i3) {
        this.zzl = i3;
        zzK();
    }

    public final void zzB(int i3) {
        int i4 = this.zzg;
        int i5 = this.zzi;
        int i6 = i4 - i5;
        if (i3 <= i6 && i3 >= 0) {
            this.zzi = i5 + i3;
        } else if (i3 >= 0) {
            int i7 = this.zzk;
            int i8 = i7 + i5;
            int i9 = this.zzl;
            if (i8 + i3 <= i9) {
                this.zzk = i8;
                this.zzg = 0;
                this.zzi = 0;
                while (i6 < i3) {
                    try {
                        long j3 = i3 - i6;
                        try {
                            long skip = this.zze.skip(j3);
                            int i10 = (skip > 0L ? 1 : (skip == 0L ? 0 : -1));
                            if (i10 >= 0 && skip <= j3) {
                                if (i10 == 0) {
                                    break;
                                }
                                i6 += (int) skip;
                            } else {
                                throw new IllegalStateException(String.valueOf(this.zze.getClass()) + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                            }
                        } catch (zznn e3) {
                            e3.zza();
                            throw e3;
                        }
                    } catch (Throwable th) {
                        this.zzk += i6;
                        zzK();
                        throw th;
                    }
                }
                this.zzk += i6;
                zzK();
                if (i6 < i3) {
                    int i11 = this.zzg;
                    int i12 = i11 - this.zzi;
                    this.zzi = i11;
                    zzL(1);
                    while (true) {
                        int i13 = i3 - i12;
                        int i14 = this.zzg;
                        if (i13 > i14) {
                            i12 += i14;
                            this.zzi = i14;
                            zzL(1);
                        } else {
                            this.zzi = i13;
                            return;
                        }
                    }
                }
            } else {
                zzB((i9 - i7) - i5);
                throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        } else {
            throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final boolean zzC() {
        if (this.zzi == this.zzg && !zzM(1)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final boolean zzD() {
        if (zzr() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final boolean zzE(int i3) {
        int i4 = i3 & 7;
        int i5 = 0;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 == 4) {
                            return false;
                        }
                        if (i4 == 5) {
                            zzB(4);
                            return true;
                        }
                        throw new zznm("Protocol message tag had invalid wire type.");
                    }
                    zzI();
                    zzz(((i3 >>> 3) << 3) | 4);
                    return true;
                }
                zzB(zzj());
                return true;
            }
            zzB(8);
            return true;
        }
        if (this.zzg - this.zzi >= 10) {
            while (i5 < 10) {
                byte[] bArr = this.zzf;
                int i6 = this.zzi;
                this.zzi = i6 + 1;
                if (bArr[i6] < 0) {
                    i5++;
                }
            }
            throw new zznn("CodedInputStream encountered a malformed varint.");
        }
        while (i5 < 10) {
            if (zza() < 0) {
                i5++;
            }
        }
        throw new zznn("CodedInputStream encountered a malformed varint.");
        return true;
    }

    public final byte zza() {
        if (this.zzi == this.zzg) {
            zzL(1);
        }
        byte[] bArr = this.zzf;
        int i3 = this.zzi;
        this.zzi = i3 + 1;
        return bArr[i3];
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final double zzb() {
        return Double.longBitsToDouble(zzq());
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final float zzc() {
        return Float.intBitsToFloat(zzi());
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzd() {
        return this.zzk + this.zzi;
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zze(int i3) {
        if (i3 >= 0) {
            int i4 = this.zzk + this.zzi + i3;
            if (i4 >= 0) {
                int i5 = this.zzl;
                if (i4 <= i5) {
                    this.zzl = i4;
                    zzK();
                    return i5;
                }
                throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            throw new zznn("Failed to parse the message.");
        }
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzf() {
        return zzj();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzg() {
        return zzi();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzh() {
        return zzj();
    }

    public final int zzi() {
        int i3 = this.zzi;
        if (this.zzg - i3 < 4) {
            zzL(4);
            i3 = this.zzi;
        }
        byte[] bArr = this.zzf;
        this.zzi = i3 + 4;
        int i4 = (bArr[i3 + 1] & 255) << 8;
        return ((bArr[i3 + 3] & 255) << 24) | i4 | (bArr[i3] & 255) | ((bArr[i3 + 2] & 255) << 16);
    }

    public final int zzj() {
        int i3;
        int i4 = this.zzi;
        int i5 = this.zzg;
        if (i5 != i4) {
            byte[] bArr = this.zzf;
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.zzi = i6;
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
                this.zzi = i7;
                return i3;
            }
        }
        return (int) zzs();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzk() {
        return zzi();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzl() {
        return zzli.zzF(zzj());
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzm() {
        if (zzC()) {
            this.zzj = 0;
            return 0;
        }
        int zzj = zzj();
        this.zzj = zzj;
        if ((zzj >>> 3) != 0) {
            return zzj;
        }
        throw new zznn("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final int zzn() {
        return zzj();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final long zzo() {
        return zzq();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final long zzp() {
        return zzr();
    }

    public final long zzq() {
        int i3 = this.zzi;
        if (this.zzg - i3 < 8) {
            zzL(8);
            i3 = this.zzi;
        }
        byte[] bArr = this.zzf;
        this.zzi = i3 + 8;
        long j3 = bArr[i3 + 2];
        long j4 = bArr[i3 + 3];
        return ((bArr[i3 + 7] & 255) << 56) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((bArr[i3 + 4] & 255) << 32) | ((bArr[i3 + 5] & 255) << 40) | ((bArr[i3 + 6] & 255) << 48);
    }

    public final long zzr() {
        long j3;
        long j4;
        int i3 = this.zzi;
        int i4 = this.zzg;
        if (i4 != i3) {
            byte[] bArr = this.zzf;
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.zzi = i5;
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
                    } else {
                        int i10 = i3 + 4;
                        int i11 = i9 ^ (bArr[i8] << 21);
                        if (i11 < 0) {
                            i6 = i10;
                            j3 = (-2080896) ^ i11;
                        } else {
                            i8 = i3 + 5;
                            long j5 = (bArr[i10] << 28) ^ i11;
                            if (j5 >= 0) {
                                j3 = j5 ^ 266354560;
                            } else {
                                i6 = i3 + 6;
                                long j6 = (bArr[i8] << 35) ^ j5;
                                if (j6 < 0) {
                                    j4 = -34093383808L;
                                } else {
                                    int i12 = i3 + 7;
                                    long j7 = j6 ^ (bArr[i6] << 42);
                                    if (j7 >= 0) {
                                        j3 = j7 ^ 4363953127296L;
                                    } else {
                                        i6 = i3 + 8;
                                        j6 = j7 ^ (bArr[i12] << 49);
                                        if (j6 < 0) {
                                            j4 = -558586000294016L;
                                        } else {
                                            i12 = i3 + 9;
                                            long j8 = (j6 ^ (bArr[i6] << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                i6 = i3 + 10;
                                                if (bArr[i12] >= 0) {
                                                    j3 = j8;
                                                }
                                            } else {
                                                j3 = j8;
                                            }
                                        }
                                    }
                                    i6 = i12;
                                }
                                j3 = j6 ^ j4;
                            }
                        }
                    }
                    i6 = i8;
                }
                this.zzi = i6;
                return j3;
            }
        }
        return zzs();
    }

    public final long zzs() {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            byte zza = zza();
            j3 |= (zza & Byte.MAX_VALUE) << i3;
            if ((zza & 128) == 0) {
                return j3;
            }
        }
        throw new zznn("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final long zzt() {
        return zzq();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final long zzu() {
        return zzli.zzG(zzr());
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final long zzv() {
        return zzr();
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final zzle zzw() {
        int zzj = zzj();
        int i3 = this.zzg;
        int i4 = this.zzi;
        if (zzj <= i3 - i4 && zzj > 0) {
            zzle zzk = zzle.zzk(this.zzf, i4, zzj);
            this.zzi += zzj;
            return zzk;
        } else if (zzj == 0) {
            return zzle.zzb;
        } else {
            if (zzj >= 0) {
                byte[] zzO = zzO(zzj);
                if (zzO != null) {
                    return zzle.zzk(zzO, 0, zzO.length);
                }
                int i5 = this.zzi;
                int i6 = this.zzg;
                int i7 = i6 - i5;
                this.zzk += i6;
                this.zzi = 0;
                this.zzg = 0;
                List<byte[]> zzJ = zzJ(zzj - i7);
                byte[] bArr = new byte[zzj];
                System.arraycopy(this.zzf, i5, bArr, 0, i7);
                for (byte[] bArr2 : zzJ) {
                    int length = bArr2.length;
                    System.arraycopy(bArr2, 0, bArr, i7, length);
                    i7 += length;
                }
                return new zzlc(bArr);
            }
            throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final String zzx() {
        int zzj = zzj();
        if (zzj > 0) {
            int i3 = this.zzg;
            int i4 = this.zzi;
            if (zzj <= i3 - i4) {
                String str = new String(this.zzf, i4, zzj, zznl.zza);
                this.zzi += zzj;
                return str;
            }
        }
        if (zzj == 0) {
            return "";
        }
        if (zzj >= 0) {
            if (zzj <= this.zzg) {
                zzL(zzj);
                String str2 = new String(this.zzf, this.zzi, zzj, zznl.zza);
                this.zzi += zzj;
                return str2;
            }
            return new String(zzN(zzj, false), zznl.zza);
        }
        throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final String zzy() {
        byte[] zzN;
        int zzj = zzj();
        int i3 = this.zzi;
        int i4 = this.zzg;
        if (zzj <= i4 - i3 && zzj > 0) {
            zzN = this.zzf;
            this.zzi = i3 + zzj;
        } else if (zzj == 0) {
            return "";
        } else {
            if (zzj >= 0) {
                i3 = 0;
                if (zzj <= i4) {
                    zzL(zzj);
                    zzN = this.zzf;
                    this.zzi = zzj;
                } else {
                    zzN = zzN(zzj, false);
                }
            } else {
                throw new zznn("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
        }
        return zzpv.zzd(zzN, i3, zzj);
    }

    @Override // com.google.android.recaptcha.internal.zzli
    public final void zzz(int i3) {
        if (this.zzj == i3) {
            return;
        }
        throw new zznn("Protocol message end-group tag did not match expected tag.");
    }
}
