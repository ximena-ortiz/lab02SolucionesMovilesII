package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Arrays;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzhu  reason: invalid package */
/* loaded from: classes.dex */
public final class zzhu {
    private static long zza(byte[] bArr, int i3, int i4) {
        return (zza(bArr, i3) >> i4) & 67108863;
    }

    private static long zza(byte[] bArr, int i3) {
        return (((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16)) & 4294967295L;
    }

    private static void zza(byte[] bArr, long j3, int i3) {
        int i4 = 0;
        while (i4 < 4) {
            bArr[i3 + i4] = (byte) (255 & j3);
            i4++;
            j3 >>= 8;
        }
    }

    public static byte[] zza(byte[] bArr, byte[] bArr2) {
        if (bArr.length == 32) {
            long zza = zza(bArr, 0, 0) & 67108863;
            long zza2 = zza(bArr, 3, 2) & 67108611;
            long zza3 = zza(bArr, 6, 4) & 67092735;
            long zza4 = zza(bArr, 9, 6) & 66076671;
            long zza5 = zza(bArr, 12, 8) & 1048575;
            long j3 = zza2 * 5;
            long j4 = zza3 * 5;
            long j5 = zza4 * 5;
            long j6 = zza5 * 5;
            int i3 = 17;
            byte[] bArr3 = new byte[17];
            long j7 = 0;
            int i4 = 0;
            long j8 = 0;
            long j9 = 0;
            long j10 = 0;
            long j11 = 0;
            while (i4 < bArr2.length) {
                int min = Math.min(16, bArr2.length - i4);
                System.arraycopy(bArr2, i4, bArr3, 0, min);
                bArr3[min] = 1;
                if (min != 16) {
                    Arrays.fill(bArr3, min + 1, i3, (byte) 0);
                }
                long zza6 = j11 + zza(bArr3, 0, 0);
                long zza7 = j7 + zza(bArr3, 3, 2);
                long zza8 = j8 + zza(bArr3, 6, 4);
                long zza9 = j9 + zza(bArr3, 9, 6);
                long zza10 = j10 + (zza(bArr3, 12, 8) | (bArr3[16] << 24));
                long j12 = (zza10 * j3) + (zza9 * j4) + (zza8 * j5) + (zza7 * j6) + (zza6 * zza);
                long j13 = (zza10 * j4) + (zza9 * j5) + (zza8 * j6) + (zza7 * zza) + (zza6 * zza2);
                long j14 = (zza10 * j5) + (zza9 * j6) + (zza8 * zza) + (zza7 * zza2) + (zza6 * zza3);
                long j15 = (zza9 * zza) + (zza8 * zza2) + (zza7 * zza3) + (zza6 * zza4);
                long j16 = zza9 * zza2;
                long j17 = zza10 * zza;
                long j18 = j13 + (j12 >> 26);
                long j19 = j14 + (j18 >> 26);
                long j20 = (zza10 * j6) + j15 + (j19 >> 26);
                long j21 = j17 + j16 + (zza8 * zza3) + (zza7 * zza4) + (zza6 * zza5) + (j20 >> 26);
                long j22 = j21 >> 26;
                j10 = j21 & 67108863;
                long j23 = (j22 * 5) + (j12 & 67108863);
                i4 += 16;
                j8 = j19 & 67108863;
                j9 = j20 & 67108863;
                i3 = 17;
                j11 = j23 & 67108863;
                j7 = (j18 & 67108863) + (j23 >> 26);
            }
            long j24 = j8 + (j7 >> 26);
            long j25 = j24 & 67108863;
            long j26 = j9 + (j24 >> 26);
            long j27 = j26 & 67108863;
            long j28 = j10 + (j26 >> 26);
            long j29 = j28 & 67108863;
            long j30 = ((j28 >> 26) * 5) + j11;
            long j31 = j30 >> 26;
            long j32 = j30 & 67108863;
            long j33 = (j7 & 67108863) + j31;
            long j34 = j32 + 5;
            long j35 = j34 & 67108863;
            long j36 = (j34 >> 26) + j33;
            long j37 = j25 + (j36 >> 26);
            long j38 = j27 + (j37 >> 26);
            long j39 = (j29 + (j38 >> 26)) - 67108864;
            long j40 = j39 >> 63;
            long j41 = j32 & j40;
            long j42 = j33 & j40;
            long j43 = j25 & j40;
            long j44 = j27 & j40;
            long j45 = j29 & j40;
            long j46 = ~j40;
            long j47 = j42 | (j36 & 67108863 & j46);
            long j48 = j43 | (j37 & 67108863 & j46);
            long j49 = j44 | (j38 & 67108863 & j46);
            long j50 = j45 | (j39 & j46);
            long zza11 = ((j41 | (j35 & j46) | (j47 << 26)) & 4294967295L) + zza(bArr, 16);
            long j51 = zza11 & 4294967295L;
            long zza12 = (((j47 >> 6) | (j48 << 20)) & 4294967295L) + zza(bArr, 20) + (zza11 >> 32);
            long j52 = zza12 & 4294967295L;
            long zza13 = (((j48 >> 12) | (j49 << 14)) & 4294967295L) + zza(bArr, 24) + (zza12 >> 32);
            long j53 = zza13 & 4294967295L;
            byte[] bArr4 = new byte[16];
            zza(bArr4, j51, 0);
            zza(bArr4, j52, 4);
            zza(bArr4, j53, 8);
            zza(bArr4, ((((j49 >> 18) | (j50 << 8)) & 4294967295L) + zza(bArr, 28) + (zza13 >> 32)) & 4294967295L, 12);
            return bArr4;
        }
        throw new IllegalArgumentException("The key length in bytes must be 32.");
    }
}
