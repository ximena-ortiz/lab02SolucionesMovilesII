package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Arrays;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzamy  reason: invalid package */
/* loaded from: classes.dex */
public final class zzamy {
    private static final zzamy zza = new zzamy(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzamy() {
        this(0, new int[8], new Object[8], true);
    }

    public static zzamy zzc() {
        return zza;
    }

    public static zzamy zzd() {
        return new zzamy();
    }

    private final void zzf() {
        if (this.zzf) {
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzamy)) {
            return false;
        }
        zzamy zzamyVar = (zzamy) obj;
        int i3 = this.zzb;
        if (i3 == zzamyVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzamyVar.zzc;
            int i4 = 0;
            while (true) {
                if (i4 < i3) {
                    if (iArr[i4] != iArr2[i4]) {
                        break;
                    }
                    i4++;
                } else {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzamyVar.zzd;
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
        int i4 = (i3 + 527) * 31;
        int[] iArr = this.zzc;
        int i5 = 17;
        int i6 = 17;
        for (int i7 = 0; i7 < i3; i7++) {
            i6 = (i6 * 31) + iArr[i7];
        }
        int i8 = (i4 + i6) * 31;
        Object[] objArr = this.zzd;
        int i9 = this.zzb;
        for (int i10 = 0; i10 < i9; i10++) {
            i5 = (i5 * 31) + objArr[i10].hashCode();
        }
        return i8 + i5;
    }

    public final int zza() {
        int zze;
        int i3 = this.zze;
        if (i3 != -1) {
            return i3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.zzb; i5++) {
            int i6 = this.zzc[i5];
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            if (i8 == 0) {
                zze = zzajo.zze(i7, ((Long) this.zzd[i5]).longValue());
            } else if (i8 == 1) {
                zze = zzajo.zza(i7, ((Long) this.zzd[i5]).longValue());
            } else if (i8 == 2) {
                zze = zzajo.zza(i7, (zzaiw) this.zzd[i5]);
            } else if (i8 == 3) {
                i4 = ((zzamy) this.zzd[i5]).zza() + (zzajo.zzg(i7) << 1) + i4;
            } else if (i8 == 5) {
                zze = zzajo.zzb(i7, ((Integer) this.zzd[i5]).intValue());
            } else {
                throw new IllegalStateException(zzakm.zza());
            }
            i4 = zze + i4;
        }
        this.zze = i4;
        return i4;
    }

    public final int zzb() {
        int i3 = this.zze;
        if (i3 != -1) {
            return i3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.zzb; i5++) {
            i4 += zzajo.zzb(this.zzc[i5] >>> 3, (zzaiw) this.zzd[i5]);
        }
        this.zze = i4;
        return i4;
    }

    public final void zze() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    private zzamy(int i3, int[] iArr, Object[] objArr, boolean z3) {
        this.zze = -1;
        this.zzb = i3;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z3;
    }

    public final void zzb(zzanm zzanmVar) {
        if (this.zzb == 0) {
            return;
        }
        if (zzanmVar.zza() == 1) {
            for (int i3 = 0; i3 < this.zzb; i3++) {
                zza(this.zzc[i3], this.zzd[i3], zzanmVar);
            }
            return;
        }
        for (int i4 = this.zzb - 1; i4 >= 0; i4--) {
            zza(this.zzc[i4], this.zzd[i4], zzanmVar);
        }
    }

    public final zzamy zza(zzamy zzamyVar) {
        if (zzamyVar.equals(zza)) {
            return this;
        }
        zzf();
        int i3 = this.zzb + zzamyVar.zzb;
        zza(i3);
        System.arraycopy(zzamyVar.zzc, 0, this.zzc, this.zzb, zzamyVar.zzb);
        System.arraycopy(zzamyVar.zzd, 0, this.zzd, this.zzb, zzamyVar.zzb);
        this.zzb = i3;
        return this;
    }

    public static zzamy zza(zzamy zzamyVar, zzamy zzamyVar2) {
        int i3 = zzamyVar.zzb + zzamyVar2.zzb;
        int[] copyOf = Arrays.copyOf(zzamyVar.zzc, i3);
        System.arraycopy(zzamyVar2.zzc, 0, copyOf, zzamyVar.zzb, zzamyVar2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzamyVar.zzd, i3);
        System.arraycopy(zzamyVar2.zzd, 0, copyOf2, zzamyVar.zzb, zzamyVar2.zzb);
        return new zzamy(i3, copyOf, copyOf2, true);
    }

    private final void zza(int i3) {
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

    public final void zza(StringBuilder sb, int i3) {
        for (int i4 = 0; i4 < this.zzb; i4++) {
            zzalo.zza(sb, i3, String.valueOf(this.zzc[i4] >>> 3), this.zzd[i4]);
        }
    }

    public final void zza(int i3, Object obj) {
        zzf();
        zza(this.zzb + 1);
        int[] iArr = this.zzc;
        int i4 = this.zzb;
        iArr[i4] = i3;
        this.zzd[i4] = obj;
        this.zzb = i4 + 1;
    }

    public final void zza(zzanm zzanmVar) {
        if (zzanmVar.zza() == 2) {
            for (int i3 = this.zzb - 1; i3 >= 0; i3--) {
                zzanmVar.zza(this.zzc[i3] >>> 3, this.zzd[i3]);
            }
            return;
        }
        for (int i4 = 0; i4 < this.zzb; i4++) {
            zzanmVar.zza(this.zzc[i4] >>> 3, this.zzd[i4]);
        }
    }

    private static void zza(int i3, Object obj, zzanm zzanmVar) {
        int i4 = i3 >>> 3;
        int i5 = i3 & 7;
        if (i5 == 0) {
            zzanmVar.zzb(i4, ((Long) obj).longValue());
        } else if (i5 == 1) {
            zzanmVar.zza(i4, ((Long) obj).longValue());
        } else if (i5 == 2) {
            zzanmVar.zza(i4, (zzaiw) obj);
        } else if (i5 != 3) {
            if (i5 == 5) {
                zzanmVar.zzb(i4, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(zzakm.zza());
        } else if (zzanmVar.zza() == 1) {
            zzanmVar.zzb(i4);
            ((zzamy) obj).zzb(zzanmVar);
            zzanmVar.zza(i4);
        } else {
            zzanmVar.zza(i4);
            ((zzamy) obj).zzb(zzanmVar);
            zzanmVar.zzb(i4);
        }
    }
}
