package com.google.android.gms.internal.fido;

import java.math.RoundingMode;
import java.util.Arrays;
import y.V;
/* loaded from: classes.dex */
final class zzcd {
    final int zza;
    final int zzb;
    final int zzc;
    final int zzd;
    private final String zze;
    private final char[] zzf;
    private final byte[] zzg;
    private final boolean zzh;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zzcd(java.lang.String r10, char[] r11) {
        /*
            r9 = this;
            r0 = 128(0x80, float:1.794E-43)
            byte[] r1 = new byte[r0]
            r2 = -1
            java.util.Arrays.fill(r1, r2)
            r3 = 0
            r4 = r3
        La:
            int r5 = r11.length
            if (r4 >= r5) goto L2b
            char r5 = r11[r4]
            r6 = 1
            if (r5 >= r0) goto L14
            r7 = r6
            goto L15
        L14:
            r7 = r3
        L15:
            java.lang.String r8 = "Non-ASCII character: %s"
            com.google.android.gms.internal.fido.zzap.zzd(r7, r8, r5)
            r7 = r1[r5]
            if (r7 != r2) goto L1f
            goto L20
        L1f:
            r6 = r3
        L20:
            java.lang.String r7 = "Duplicate character: %s"
            com.google.android.gms.internal.fido.zzap.zzd(r6, r7, r5)
            byte r6 = (byte) r4
            r1[r5] = r6
            int r4 = r4 + 1
            goto La
        L2b:
            r9.<init>(r10, r11, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.fido.zzcd.<init>(java.lang.String, char[]):void");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzcd) {
            zzcd zzcdVar = (zzcd) obj;
            if (this.zzh == zzcdVar.zzh && Arrays.equals(this.zzf, zzcdVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3;
        int hashCode = Arrays.hashCode(this.zzf);
        if (true != this.zzh) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        return hashCode + i3;
    }

    public final String toString() {
        return this.zze;
    }

    public final char zza(int i3) {
        return this.zzf[i3];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v15 */
    public final zzcd zzb() {
        int i3;
        boolean z3;
        for (char c3 : this.zzf) {
            if (zzad.zza(c3)) {
                char[] cArr = this.zzf;
                int length = cArr.length;
                int i4 = 0;
                while (true) {
                    if (i4 < length) {
                        char c4 = cArr[i4];
                        if (c4 >= 'A' && c4 <= 'Z') {
                            z3 = true;
                            break;
                        }
                        i4++;
                    } else {
                        z3 = false;
                        break;
                    }
                }
                if (!z3) {
                    char[] cArr2 = new char[this.zzf.length];
                    int i5 = 0;
                    while (true) {
                        char[] cArr3 = this.zzf;
                        if (i5 >= cArr3.length) {
                            break;
                        }
                        char c5 = cArr3[i5];
                        if (zzad.zza(c5)) {
                            c5 ^= 32;
                        }
                        cArr2[i5] = (char) c5;
                        i5++;
                    }
                    zzcd zzcdVar = new zzcd(this.zze.concat(".upperCase()"), cArr2);
                    if (this.zzh && !zzcdVar.zzh) {
                        byte[] bArr = zzcdVar.zzg;
                        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                        for (i3 = 65; i3 <= 90; i3++) {
                            int i6 = i3 | 32;
                            byte[] bArr2 = zzcdVar.zzg;
                            byte b3 = bArr2[i3];
                            byte b4 = bArr2[i6];
                            if (b3 == -1) {
                                copyOf[i3] = b4;
                            } else {
                                char c6 = (char) i3;
                                char c7 = (char) i6;
                                if (b4 == -1) {
                                    copyOf[i6] = b3;
                                } else {
                                    throw new IllegalStateException(zzaq.zza("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c6), Character.valueOf(c7)));
                                }
                            }
                        }
                        return new zzcd(zzcdVar.zze.concat(".ignoreCase()"), zzcdVar.zzf, copyOf, true);
                    }
                    return zzcdVar;
                }
                throw new IllegalStateException("Cannot call upperCase() on a mixed-case alphabet");
            }
        }
        return this;
    }

    public final boolean zzc(char c3) {
        byte[] bArr = this.zzg;
        if (bArr.length > 61 && bArr[61] != -1) {
            return true;
        }
        return false;
    }

    private zzcd(String str, char[] cArr, byte[] bArr, boolean z3) {
        this.zze = str;
        cArr.getClass();
        this.zzf = cArr;
        try {
            int length = cArr.length;
            int zzb = zzcj.zzb(length, RoundingMode.UNNECESSARY);
            this.zzb = zzb;
            int numberOfTrailingZeros = Integer.numberOfTrailingZeros(zzb);
            int i3 = 1 << (3 - numberOfTrailingZeros);
            this.zzc = i3;
            this.zzd = zzb >> numberOfTrailingZeros;
            this.zza = length - 1;
            this.zzg = bArr;
            boolean[] zArr = new boolean[i3];
            for (int i4 = 0; i4 < this.zzd; i4++) {
                zArr[zzcj.zza(i4 * 8, this.zzb, RoundingMode.CEILING)] = true;
            }
            this.zzh = z3;
        } catch (ArithmeticException e3) {
            throw new IllegalArgumentException(V.d(cArr.length, "Illegal alphabet length "), e3);
        }
    }
}
