package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.f;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzajl  reason: invalid package */
/* loaded from: classes.dex */
public final class zzajl extends zzaji {
    private final byte[] zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    private final int zzaa() {
        int i3;
        int i4 = this.zzg;
        int i5 = this.zze;
        if (i5 != i4) {
            byte[] bArr = this.zzd;
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.zzg = i6;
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
                this.zzg = i7;
                return i3;
            }
        }
        return (int) zzm();
    }

    private final long zzab() {
        int i3 = this.zzg;
        if (this.zze - i3 >= 8) {
            byte[] bArr = this.zzd;
            this.zzg = i3 + 8;
            return ((bArr[i3 + 7] & 255) << 56) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16) | ((bArr[i3 + 3] & 255) << 24) | ((bArr[i3 + 4] & 255) << 32) | ((bArr[i3 + 5] & 255) << 40) | ((bArr[i3 + 6] & 255) << 48);
        }
        throw zzakm.zzj();
    }

    private final long zzac() {
        long j3;
        long j4;
        long j5;
        int i3 = this.zzg;
        int i4 = this.zze;
        if (i4 != i3) {
            byte[] bArr = this.zzd;
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.zzg = i5;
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
                this.zzg = i6;
                return j3;
            }
        }
        return zzm();
    }

    private final void zzad() {
        int i3 = this.zze + this.zzf;
        this.zze = i3;
        int i4 = i3 - this.zzh;
        int i5 = this.zzj;
        if (i4 > i5) {
            int i6 = i4 - i5;
            this.zzf = i6;
            this.zze = i3 - i6;
            return;
        }
        this.zzf = 0;
    }

    private final byte zzy() {
        int i3 = this.zzg;
        if (i3 != this.zze) {
            byte[] bArr = this.zzd;
            this.zzg = i3 + 1;
            return bArr[i3];
        }
        throw zzakm.zzj();
    }

    private final int zzz() {
        int i3 = this.zzg;
        if (this.zze - i3 >= 4) {
            byte[] bArr = this.zzd;
            this.zzg = i3 + 4;
            return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
        }
        throw zzakm.zzj();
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
        return this.zzg - this.zzh;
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
        byte[] bArr;
        int zzaa = zzaa();
        if (zzaa > 0) {
            int i3 = this.zze;
            int i4 = this.zzg;
            if (zzaa <= i3 - i4) {
                zzaiw zza = zzaiw.zza(this.zzd, i4, zzaa);
                this.zzg += zzaa;
                return zza;
            }
        }
        if (zzaa == 0) {
            return zzaiw.zza;
        }
        if (zzaa > 0) {
            int i5 = this.zze;
            int i6 = this.zzg;
            if (zzaa <= i5 - i6) {
                int i7 = zzaa + i6;
                this.zzg = i7;
                bArr = Arrays.copyOfRange(this.zzd, i6, i7);
                return zzaiw.zzb(bArr);
            }
        }
        if (zzaa <= 0) {
            if (zzaa == 0) {
                bArr = zzaki.zzb;
                return zzaiw.zzb(bArr);
            }
            throw zzakm.zzf();
        }
        throw zzakm.zzj();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final String zzr() {
        int zzaa = zzaa();
        if (zzaa > 0) {
            int i3 = this.zze;
            int i4 = this.zzg;
            if (zzaa <= i3 - i4) {
                String str = new String(this.zzd, i4, zzaa, zzaki.zza);
                this.zzg += zzaa;
                return str;
            }
        }
        if (zzaa == 0) {
            return "";
        }
        if (zzaa < 0) {
            throw zzakm.zzf();
        }
        throw zzakm.zzj();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final String zzs() {
        int zzaa = zzaa();
        if (zzaa > 0) {
            int i3 = this.zze;
            int i4 = this.zzg;
            if (zzaa <= i3 - i4) {
                String zzb = zzanb.zzb(this.zzd, i4, zzaa);
                this.zzg += zzaa;
                return zzb;
            }
        }
        if (zzaa == 0) {
            return "";
        }
        if (zzaa <= 0) {
            throw zzakm.zzf();
        }
        throw zzakm.zzj();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final boolean zzw() {
        if (this.zzg == this.zze) {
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

    private zzajl(byte[] bArr, int i3, int i4, boolean z3) {
        super();
        this.zzj = f.API_PRIORITY_OTHER;
        this.zzd = bArr;
        this.zze = i4 + i3;
        this.zzg = i3;
        this.zzh = i3;
    }

    private final void zzf(int i3) {
        if (i3 >= 0) {
            int i4 = this.zze;
            int i5 = this.zzg;
            if (i3 <= i4 - i5) {
                this.zzg = i5 + i3;
                return;
            }
        }
        if (i3 < 0) {
            throw zzakm.zzf();
        }
        throw zzakm.zzj();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final int zzb(int i3) {
        if (i3 >= 0) {
            int zzc = i3 + zzc();
            if (zzc >= 0) {
                int i4 = this.zzj;
                if (zzc <= i4) {
                    this.zzj = zzc;
                    zzad();
                    return i4;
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
        this.zzj = i3;
        zzad();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final boolean zze(int i3) {
        int i4 = i3 & 7;
        int i5 = 0;
        if (i4 == 0) {
            if (this.zze - this.zzg >= 10) {
                while (i5 < 10) {
                    byte[] bArr = this.zzd;
                    int i6 = this.zzg;
                    this.zzg = i6 + 1;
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
            zzf(8);
            return true;
        } else if (i4 == 2) {
            zzf(zzaa());
            return true;
        } else if (i4 == 3) {
            zzv();
            zzc(((i3 >>> 3) << 3) | 4);
            return true;
        } else if (i4 == 4) {
            zzu();
            return false;
        } else if (i4 == 5) {
            zzf(4);
            return true;
        } else {
            throw zzakm.zza();
        }
    }
}
