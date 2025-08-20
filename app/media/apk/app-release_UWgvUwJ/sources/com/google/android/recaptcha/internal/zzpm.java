package com.google.android.recaptcha.internal;

import W0.z;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class zzpm {
    private static final zzpm zza = new zzpm(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzpm(int i3, int[] iArr, Object[] objArr, boolean z3) {
        this.zze = -1;
        this.zzb = i3;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z3;
    }

    public static zzpm zzc() {
        return zza;
    }

    public static zzpm zze(zzpm zzpmVar, zzpm zzpmVar2) {
        int i3 = zzpmVar.zzb + zzpmVar2.zzb;
        int[] copyOf = Arrays.copyOf(zzpmVar.zzc, i3);
        System.arraycopy(zzpmVar2.zzc, 0, copyOf, zzpmVar.zzb, zzpmVar2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzpmVar.zzd, i3);
        System.arraycopy(zzpmVar2.zzd, 0, copyOf2, zzpmVar.zzb, zzpmVar2.zzb);
        return new zzpm(i3, copyOf, copyOf2, true);
    }

    public static zzpm zzf() {
        return new zzpm(0, new int[8], new Object[8], true);
    }

    private final void zzm(int i3) {
        int[] iArr = this.zzc;
        if (i3 > iArr.length) {
            int i4 = this.zzb;
            int i5 = (i4 / 2) + i4;
            if (i5 >= i3) {
                i3 = i5;
            }
            if (i3 < 8) {
                i3 = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i3);
            this.zzd = Arrays.copyOf(this.zzd, i3);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzpm)) {
            return false;
        }
        zzpm zzpmVar = (zzpm) obj;
        int i3 = this.zzb;
        if (i3 == zzpmVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzpmVar.zzc;
            int i4 = 0;
            while (true) {
                if (i4 < i3) {
                    if (iArr[i4] != iArr2[i4]) {
                        break;
                    }
                    i4++;
                } else {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzpmVar.zzd;
                    int i5 = this.zzb;
                    for (int i6 = 0; i6 < i5; i6++) {
                        if (objArr[i6].equals(objArr2[i6])) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = this.zzb;
        int i4 = i3 + 527;
        int[] iArr = this.zzc;
        int i5 = 17;
        int i6 = 17;
        for (int i7 = 0; i7 < i3; i7++) {
            i6 = (i6 * 31) + iArr[i7];
        }
        int i8 = ((i4 * 31) + i6) * 31;
        Object[] objArr = this.zzd;
        int i9 = this.zzb;
        for (int i10 = 0; i10 < i9; i10++) {
            i5 = (i5 * 31) + objArr[i10].hashCode();
        }
        return i8 + i5;
    }

    public final int zza() {
        int zzA;
        int zzB;
        int zzA2;
        int i3 = this.zze;
        if (i3 == -1) {
            int i4 = 0;
            for (int i5 = 0; i5 < this.zzb; i5++) {
                int i6 = this.zzc[i5];
                int i7 = i6 >>> 3;
                int i8 = i6 & 7;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            if (i8 != 3) {
                                if (i8 == 5) {
                                    ((Integer) this.zzd[i5]).getClass();
                                    zzA2 = zzln.zzA(i7 << 3) + 4;
                                } else {
                                    throw new IllegalStateException(new zznm("Protocol message tag had invalid wire type."));
                                }
                            } else {
                                int zzA3 = zzln.zzA(i7 << 3);
                                zzA = zzA3 + zzA3;
                                zzB = ((zzpm) this.zzd[i5]).zza();
                            }
                        } else {
                            int zzA4 = zzln.zzA(i7 << 3);
                            int zzd = ((zzle) this.zzd[i5]).zzd();
                            i4 = zzln.zzA(zzd) + zzd + zzA4 + i4;
                        }
                    } else {
                        ((Long) this.zzd[i5]).getClass();
                        zzA2 = zzln.zzA(i7 << 3) + 8;
                    }
                    i4 = zzA2 + i4;
                } else {
                    int i9 = i7 << 3;
                    long longValue = ((Long) this.zzd[i5]).longValue();
                    zzA = zzln.zzA(i9);
                    zzB = zzln.zzB(longValue);
                }
                i4 = zzB + zzA + i4;
            }
            this.zze = i4;
            return i4;
        }
        return i3;
    }

    public final int zzb() {
        int i3 = this.zze;
        if (i3 == -1) {
            int i4 = 0;
            for (int i5 = 0; i5 < this.zzb; i5++) {
                int zzA = zzln.zzA(8);
                int zzA2 = zzln.zzA(this.zzc[i5] >>> 3) + zzln.zzA(16);
                int zzA3 = zzln.zzA(24);
                int zzd = ((zzle) this.zzd[i5]).zzd();
                i4 += zzA + zzA + zzA2 + z.c(zzd, zzd, zzA3);
            }
            this.zze = i4;
            return i4;
        }
        return i3;
    }

    public final zzpm zzd(zzpm zzpmVar) {
        if (zzpmVar.equals(zza)) {
            return this;
        }
        zzg();
        int i3 = this.zzb + zzpmVar.zzb;
        zzm(i3);
        System.arraycopy(zzpmVar.zzc, 0, this.zzc, this.zzb, zzpmVar.zzb);
        System.arraycopy(zzpmVar.zzd, 0, this.zzd, this.zzb, zzpmVar.zzb);
        this.zzb = i3;
        return this;
    }

    public final void zzg() {
        if (this.zzf) {
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    public final void zzi(StringBuilder sb, int i3) {
        for (int i4 = 0; i4 < this.zzb; i4++) {
            zzok.zzb(sb, i3, String.valueOf(this.zzc[i4] >>> 3), this.zzd[i4]);
        }
    }

    public final void zzj(int i3, Object obj) {
        zzg();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i4 = this.zzb;
        iArr[i4] = i3;
        this.zzd[i4] = obj;
        this.zzb = i4 + 1;
    }

    public final void zzk(zzpy zzpyVar) {
        for (int i3 = 0; i3 < this.zzb; i3++) {
            zzpyVar.zzw(this.zzc[i3] >>> 3, this.zzd[i3]);
        }
    }

    public final void zzl(zzpy zzpyVar) {
        if (this.zzb != 0) {
            for (int i3 = 0; i3 < this.zzb; i3++) {
                int i4 = this.zzc[i3];
                Object obj = this.zzd[i3];
                int i5 = i4 & 7;
                int i6 = i4 >>> 3;
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                if (i5 == 5) {
                                    zzpyVar.zzk(i6, ((Integer) obj).intValue());
                                } else {
                                    throw new RuntimeException(new zznm("Protocol message tag had invalid wire type."));
                                }
                            } else {
                                zzpyVar.zzF(i6);
                                ((zzpm) obj).zzl(zzpyVar);
                                zzpyVar.zzh(i6);
                            }
                        } else {
                            zzpyVar.zzd(i6, (zzle) obj);
                        }
                    } else {
                        zzpyVar.zzm(i6, ((Long) obj).longValue());
                    }
                } else {
                    zzpyVar.zzt(i6, ((Long) obj).longValue());
                }
            }
        }
    }

    private zzpm() {
        this(0, new int[8], new Object[8], true);
    }
}
