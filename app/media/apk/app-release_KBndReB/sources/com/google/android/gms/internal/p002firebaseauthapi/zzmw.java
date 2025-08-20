package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Arrays;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzmw  reason: invalid package */
/* loaded from: classes.dex */
public final class zzmw {
    private static final int[] zza = {0, 3, 6, 9, 12, 16, 19, 22, 25, 28};
    private static final int[] zzb = {0, 2, 3, 5, 6, 0, 1, 3, 4, 6};
    private static final int[] zzc = {67108863, 33554431};
    private static final int[] zzd = {26, 25};

    public static void zza(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[10];
        long[] jArr4 = new long[10];
        long[] jArr5 = new long[10];
        long[] jArr6 = new long[10];
        long[] jArr7 = new long[10];
        long[] jArr8 = new long[10];
        long[] jArr9 = new long[10];
        long[] jArr10 = new long[10];
        long[] jArr11 = new long[10];
        long[] jArr12 = new long[10];
        zzb(jArr3, jArr2);
        zzb(jArr12, jArr3);
        zzb(jArr11, jArr12);
        zza(jArr4, jArr11, jArr2);
        zza(jArr5, jArr4, jArr3);
        zzb(jArr11, jArr5);
        zza(jArr6, jArr11, jArr4);
        zzb(jArr11, jArr6);
        zzb(jArr12, jArr11);
        zzb(jArr11, jArr12);
        zzb(jArr12, jArr11);
        zzb(jArr11, jArr12);
        zza(jArr7, jArr11, jArr6);
        zzb(jArr11, jArr7);
        zzb(jArr12, jArr11);
        for (int i3 = 2; i3 < 10; i3 += 2) {
            zzb(jArr11, jArr12);
            zzb(jArr12, jArr11);
        }
        zza(jArr8, jArr12, jArr7);
        zzb(jArr11, jArr8);
        zzb(jArr12, jArr11);
        for (int i4 = 2; i4 < 20; i4 += 2) {
            zzb(jArr11, jArr12);
            zzb(jArr12, jArr11);
        }
        zza(jArr11, jArr12, jArr8);
        zzb(jArr12, jArr11);
        zzb(jArr11, jArr12);
        for (int i5 = 2; i5 < 10; i5 += 2) {
            zzb(jArr12, jArr11);
            zzb(jArr11, jArr12);
        }
        zza(jArr9, jArr11, jArr7);
        zzb(jArr11, jArr9);
        zzb(jArr12, jArr11);
        for (int i6 = 2; i6 < 50; i6 += 2) {
            zzb(jArr11, jArr12);
            zzb(jArr12, jArr11);
        }
        zza(jArr10, jArr12, jArr9);
        zzb(jArr12, jArr10);
        zzb(jArr11, jArr12);
        for (int i7 = 2; i7 < 100; i7 += 2) {
            zzb(jArr12, jArr11);
            zzb(jArr11, jArr12);
        }
        zza(jArr12, jArr11, jArr10);
        zzb(jArr11, jArr12);
        zzb(jArr12, jArr11);
        for (int i8 = 2; i8 < 50; i8 += 2) {
            zzb(jArr11, jArr12);
            zzb(jArr12, jArr11);
        }
        zza(jArr11, jArr12, jArr9);
        zzb(jArr12, jArr11);
        zzb(jArr11, jArr12);
        zzb(jArr12, jArr11);
        zzb(jArr11, jArr12);
        zzb(jArr12, jArr11);
        zza(jArr, jArr12, jArr5);
    }

    public static void zzb(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr[0] = jArr2[0] * jArr3[0];
        long j3 = jArr2[0];
        long j4 = jArr2[1];
        long j5 = jArr3[0];
        jArr[1] = (j4 * j5) + (jArr3[1] * j3);
        long j6 = jArr2[1];
        long j7 = jArr3[1];
        jArr[2] = (jArr2[2] * j5) + (jArr3[2] * j3) + (j6 * 2 * j7);
        long j8 = jArr3[2];
        long j9 = jArr2[2];
        jArr[3] = (jArr2[3] * j5) + (jArr3[3] * j3) + (j9 * j7) + (j6 * j8);
        long j10 = jArr3[3];
        long j11 = jArr2[3];
        long j12 = jArr2[4] * j5;
        jArr[4] = j12 + (jArr3[4] * j3) + (((j11 * j7) + (j6 * j10)) * 2) + (j9 * j8);
        long j13 = jArr3[4];
        long j14 = (j6 * j13) + (j11 * j8) + (j9 * j10);
        long j15 = jArr2[4];
        jArr[5] = (jArr2[5] * j5) + (jArr3[5] * j3) + (j15 * j7) + j14;
        long j16 = jArr3[5];
        long j17 = (j6 * j16) + (j11 * j10);
        long j18 = jArr2[5];
        jArr[6] = (jArr2[6] * j5) + (jArr3[6] * j3) + (j15 * j8) + (j9 * j13) + (((j18 * j7) + j17) * 2);
        long j19 = (j18 * j8) + (j9 * j16) + (j15 * j10) + (j11 * j13);
        long j20 = jArr3[6];
        long j21 = (j6 * j20) + j19;
        long j22 = jArr2[6];
        jArr[7] = (jArr2[7] * j5) + (jArr3[7] * j3) + (j22 * j7) + j21;
        long j23 = jArr3[7];
        long j24 = (j6 * j23) + (j18 * j10) + (j11 * j16);
        long j25 = jArr2[7];
        long j26 = j22 * j8;
        jArr[8] = (jArr2[8] * j5) + (jArr3[8] * j3) + j26 + (j9 * j20) + (((j25 * j7) + j24) * 2) + (j15 * j13);
        long j27 = (j25 * j8) + (j9 * j23) + (j22 * j10) + (j11 * j20) + (j18 * j13) + (j15 * j16);
        long j28 = jArr3[8];
        long j29 = (j6 * j28) + j27;
        long j30 = jArr2[8];
        long j31 = (j30 * j7) + j29;
        jArr[9] = (jArr2[9] * j5) + (j3 * jArr3[9]) + j31;
        long j32 = (j25 * j10) + (j11 * j23) + (j18 * j16);
        long j33 = jArr3[9];
        long j34 = jArr2[9];
        long j35 = j15 * j20;
        long j36 = j22 * j13;
        jArr[10] = (j30 * j8) + (j9 * j28) + j36 + j35 + (((j7 * j34) + (j6 * j33) + j32) * 2);
        long j37 = j9 * j33;
        long j38 = j8 * j34;
        jArr[11] = j38 + j37 + (j30 * j10) + (j11 * j28) + (j25 * j13) + (j15 * j23) + (j22 * j16) + (j18 * j20);
        long j39 = j11 * j33;
        long j40 = j10 * j34;
        long j41 = j30 * j13;
        jArr[12] = j41 + (j15 * j28) + ((j40 + j39 + (j25 * j16) + (j18 * j23)) * 2) + (j22 * j20);
        long j42 = j15 * j33;
        long j43 = j13 * j34;
        jArr[13] = j43 + j42 + (j30 * j16) + (j18 * j28) + (j25 * j20) + (j22 * j23);
        long j44 = j16 * j34;
        long j45 = j22 * j28;
        long j46 = j30 * j20;
        jArr[14] = j46 + j45 + ((j44 + (j18 * j33) + (j25 * j23)) * 2);
        long j47 = j22 * j33;
        long j48 = j20 * j34;
        jArr[15] = j48 + j47 + (j30 * j23) + (j25 * j28);
        jArr[16] = (((j23 * j34) + (j25 * j33)) * 2) + (j30 * j28);
        jArr[17] = (j28 * j34) + (j30 * j33);
        jArr[18] = j34 * 2 * j33;
    }

    public static void zzc(long[] jArr, long[] jArr2) {
        zzc(jArr, jArr2, jArr);
    }

    public static void zzd(long[] jArr, long[] jArr2) {
        zzd(jArr, jArr, jArr2);
    }

    private static void zze(long[] jArr, long[] jArr2) {
        if (jArr.length != 19) {
            long[] jArr3 = new long[19];
            System.arraycopy(jArr, 0, jArr3, 0, jArr.length);
            jArr = jArr3;
        }
        zzb(jArr);
        zza(jArr);
        System.arraycopy(jArr, 0, jArr2, 0, 10);
    }

    public static void zzc(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i3 = 0; i3 < 10; i3++) {
            jArr[i3] = jArr2[i3] - jArr3[i3];
        }
    }

    public static void zzd(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i3 = 0; i3 < 10; i3++) {
            jArr[i3] = jArr2[i3] + jArr3[i3];
        }
    }

    public static byte[] zzc(long[] jArr) {
        int i3;
        int i4;
        long j3;
        int i5;
        int i6;
        int i7;
        long j4;
        int i8;
        int i9;
        int i10;
        long[] copyOf = Arrays.copyOf(jArr, 10);
        int i11 = 0;
        while (true) {
            if (i11 >= 2) {
                break;
            }
            int i12 = 0;
            while (i12 < 9) {
                long j5 = copyOf[i12];
                copyOf[i12] = j5 + (i10 << i9);
                i12++;
                copyOf[i12] = copyOf[i12] - (-((int) (((j5 >> 31) & j5) >> zzd[i12 & 1])));
            }
            long j6 = copyOf[9];
            copyOf[9] = j6 + (i8 << 25);
            copyOf[0] = copyOf[0] - ((-((int) (((j6 >> 31) & j6) >> 25))) * 19);
            i11++;
        }
        long j7 = copyOf[0];
        copyOf[0] = j7 + (i4 << 26);
        copyOf[1] = copyOf[1] - (-((int) (((j7 >> 31) & j7) >> 26)));
        int i13 = 0;
        for (i3 = 2; i13 < i3; i3 = 2) {
            int i14 = 0;
            while (i14 < 9) {
                int i15 = i14 & 1;
                copyOf[i14] = copyOf[i14] & zzc[i15];
                i14++;
                copyOf[i14] = copyOf[i14] + ((int) (j4 >> zzd[i15]));
            }
            i13++;
        }
        copyOf[9] = copyOf[9] & 33554431;
        long j8 = (((int) (j3 >> 25)) * 19) + copyOf[0];
        copyOf[0] = j8;
        int i16 = ~((((int) j8) - 67108845) >> 31);
        for (int i17 = 1; i17 < 10; i17++) {
            int i18 = ~(((int) copyOf[i17]) ^ zzc[i17 & 1]);
            int i19 = i18 & (i18 << 16);
            int i20 = i19 & (i19 << 8);
            int i21 = i20 & (i20 << 4);
            int i22 = i21 & (i21 << 2);
            i16 &= (i22 & (i22 << 1)) >> 31;
        }
        copyOf[0] = copyOf[0] - (67108845 & i16);
        long j9 = 33554431 & i16;
        copyOf[1] = copyOf[1] - j9;
        for (int i23 = 2; i23 < 10; i23 += 2) {
            copyOf[i23] = copyOf[i23] - (67108863 & i16);
            int i24 = i23 + 1;
            copyOf[i24] = copyOf[i24] - j9;
        }
        for (int i25 = 0; i25 < 10; i25++) {
            copyOf[i25] = copyOf[i25] << zzb[i25];
        }
        byte[] bArr = new byte[32];
        for (int i26 = 0; i26 < 10; i26++) {
            int i27 = zza[i26];
            long j10 = copyOf[i26];
            bArr[i27] = (byte) (bArr[i27] | (j10 & 255));
            bArr[i27 + 1] = (byte) (bArr[i5] | ((j10 >> 8) & 255));
            bArr[i27 + 2] = (byte) (bArr[i6] | ((j10 >> 16) & 255));
            bArr[i27 + 3] = (byte) (bArr[i7] | ((j10 >> 24) & 255));
        }
        return bArr;
    }

    public static void zzb(long[] jArr) {
        long j3 = jArr[8];
        long j4 = jArr[18];
        long j5 = j3 + (j4 << 4);
        jArr[8] = j5;
        long j6 = j5 + (j4 << 1);
        jArr[8] = j6;
        jArr[8] = j6 + j4;
        long j7 = jArr[7];
        long j8 = jArr[17];
        long j9 = j7 + (j8 << 4);
        jArr[7] = j9;
        long j10 = j9 + (j8 << 1);
        jArr[7] = j10;
        jArr[7] = j10 + j8;
        long j11 = jArr[6];
        long j12 = jArr[16];
        long j13 = j11 + (j12 << 4);
        jArr[6] = j13;
        long j14 = j13 + (j12 << 1);
        jArr[6] = j14;
        jArr[6] = j14 + j12;
        long j15 = jArr[5];
        long j16 = jArr[15];
        long j17 = j15 + (j16 << 4);
        jArr[5] = j17;
        long j18 = j17 + (j16 << 1);
        jArr[5] = j18;
        jArr[5] = j18 + j16;
        long j19 = jArr[4];
        long j20 = jArr[14];
        long j21 = j19 + (j20 << 4);
        jArr[4] = j21;
        long j22 = j21 + (j20 << 1);
        jArr[4] = j22;
        jArr[4] = j22 + j20;
        long j23 = jArr[3];
        long j24 = jArr[13];
        long j25 = j23 + (j24 << 4);
        jArr[3] = j25;
        long j26 = j25 + (j24 << 1);
        jArr[3] = j26;
        jArr[3] = j26 + j24;
        long j27 = jArr[2];
        long j28 = jArr[12];
        long j29 = j27 + (j28 << 4);
        jArr[2] = j29;
        long j30 = j29 + (j28 << 1);
        jArr[2] = j30;
        jArr[2] = j30 + j28;
        long j31 = jArr[1];
        long j32 = jArr[11];
        long j33 = j31 + (j32 << 4);
        jArr[1] = j33;
        long j34 = j33 + (j32 << 1);
        jArr[1] = j34;
        jArr[1] = j34 + j32;
        long j35 = jArr[0];
        long j36 = jArr[10];
        long j37 = j35 + (j36 << 4);
        jArr[0] = j37;
        long j38 = j37 + (j36 << 1);
        jArr[0] = j38;
        jArr[0] = j38 + j36;
    }

    public static void zzb(long[] jArr, long[] jArr2) {
        long j3 = jArr2[0];
        long j4 = jArr2[1];
        long j5 = jArr2[2];
        long j6 = jArr2[3];
        long j7 = jArr2[4];
        long j8 = jArr2[5];
        long j9 = jArr2[6];
        long j10 = jArr2[7];
        long j11 = jArr2[8];
        long j12 = (((((j6 * j8) + (j4 * j10)) * 2) + (j3 * j11) + (j5 * j9)) * 2) + (j7 * j7);
        long j13 = jArr2[9];
        long j14 = (((((j6 * j13) + (j8 * j10)) * 2) + (j7 * j11)) * 2) + (j9 * j9);
        zze(new long[]{j3 * j3, j3 * 2 * j4, ((j3 * j5) + (j4 * j4)) * 2, ((j3 * j6) + (j4 * j5)) * 2, (j3 * 2 * j7) + (j4 * 4 * j6) + (j5 * j5), ((j3 * j8) + (j4 * j7) + (j5 * j6)) * 2, ((j4 * 2 * j8) + (j3 * j9) + (j5 * j7) + (j6 * j6)) * 2, ((j3 * j10) + (j4 * j9) + (j5 * j8) + (j6 * j7)) * 2, j12, ((j3 * j13) + (j4 * j11) + (j5 * j10) + (j6 * j9) + (j7 * j8)) * 2, ((((j4 * j13) + (j6 * j10)) * 2) + (j5 * j11) + (j7 * j9) + (j8 * j8)) * 2, ((j5 * j13) + (j6 * j11) + (j7 * j10) + (j8 * j9)) * 2, j14, ((j7 * j13) + (j8 * j11) + (j9 * j10)) * 2, ((j8 * 2 * j13) + (j9 * j11) + (j10 * j10)) * 2, ((j9 * j13) + (j10 * j11)) * 2, (j10 * 4 * j13) + (j11 * j11), j11 * 2 * j13, 2 * j13 * j13}, jArr);
    }

    public static void zza(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[19];
        zzb(jArr4, jArr2, jArr3);
        zze(jArr4, jArr);
    }

    public static void zza(long[] jArr) {
        jArr[10] = 0;
        int i3 = 0;
        while (i3 < 10) {
            long j3 = jArr[i3];
            long j4 = j3 / 67108864;
            jArr[i3] = j3 - (j4 << 26);
            int i4 = i3 + 1;
            long j5 = jArr[i4] + j4;
            jArr[i4] = j5;
            long j6 = j5 / 33554432;
            jArr[i4] = j5 - (j6 << 25);
            i3 += 2;
            jArr[i3] = jArr[i3] + j6;
        }
        long j7 = jArr[0];
        long j8 = jArr[10];
        long j9 = j7 + (j8 << 4);
        jArr[0] = j9;
        long j10 = j9 + (j8 << 1);
        jArr[0] = j10;
        long j11 = j10 + j8;
        jArr[0] = j11;
        jArr[10] = 0;
        long j12 = j11 / 67108864;
        jArr[0] = j11 - (j12 << 26);
        jArr[1] = jArr[1] + j12;
    }

    public static void zza(long[] jArr, long[] jArr2, long j3) {
        for (int i3 = 0; i3 < 10; i3++) {
            jArr[i3] = jArr2[i3] * j3;
        }
    }

    public static long[] zza(byte[] bArr) {
        long[] jArr = new long[10];
        for (int i3 = 0; i3 < 10; i3++) {
            int i4 = zza[i3];
            jArr[i3] = (((((bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8)) | ((bArr[i4 + 2] & 255) << 16)) | ((bArr[i4 + 3] & 255) << 24)) >> zzb[i3]) & zzc[i3 & 1];
        }
        return jArr;
    }
}
