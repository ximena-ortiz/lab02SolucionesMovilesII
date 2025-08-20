package com.lambdaworks.crypto;

import androidx.core.view.ViewCompat;
import com.lambdaworks.jni.LibraryLoaders;
import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
/* loaded from: classes5.dex */
public class SCrypt {
    private static final boolean native_library_loaded = LibraryLoaders.loader().load("scrypt", true);

    public static int R(int i, int i2) {
        return (i >>> (32 - i2)) | (i << i2);
    }

    public static native byte[] scryptN(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4);

    public static byte[] scrypt(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4) throws GeneralSecurityException {
        return native_library_loaded ? scryptN(bArr, bArr2, i, i2, i3, i4) : scryptJ(bArr, bArr2, i, i2, i3, i4);
    }

    public static byte[] scryptJ(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4) throws GeneralSecurityException {
        if (i < 2 || ((i - 1) & i) != 0) {
            throw new IllegalArgumentException("N must be a power of 2 greater than 1");
        }
        if (i > ViewCompat.MEASURED_SIZE_MASK / i2) {
            throw new IllegalArgumentException("Parameter N is too large");
        }
        if (i2 > ViewCompat.MEASURED_SIZE_MASK / i3) {
            throw new IllegalArgumentException("Parameter r is too large");
        }
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
        byte[] bArr3 = new byte[i4];
        int i5 = i2 * 128;
        byte[] bArr4 = new byte[i5 * i3];
        byte[] bArr5 = new byte[i2 * 256];
        byte[] bArr6 = new byte[i5 * i];
        PBKDF.pbkdf2(mac, bArr2, 1, bArr4, i3 * 128 * i2);
        for (int i6 = 0; i6 < i3; i6++) {
            smix(bArr4, i6 * 128 * i2, i2, i, bArr6, bArr5);
        }
        PBKDF.pbkdf2(mac, bArr4, 1, bArr3, i4);
        return bArr3;
    }

    public static void smix(byte[] bArr, int i, int i2, int i3, byte[] bArr2, byte[] bArr3) {
        int i4 = i2 * 128;
        System.arraycopy(bArr, i, bArr3, 0, i4);
        for (int i5 = 0; i5 < i3; i5++) {
            System.arraycopy(bArr3, 0, bArr2, i5 * i4, i4);
            blockmix_salsa8(bArr3, 0, i4, i2);
        }
        for (int i6 = 0; i6 < i3; i6++) {
            blockxor(bArr2, (integerify(bArr3, 0, i2) & (i3 - 1)) * i4, bArr3, 0, i4);
            blockmix_salsa8(bArr3, 0, i4, i2);
        }
        System.arraycopy(bArr3, 0, bArr, i, i4);
    }

    public static void blockmix_salsa8(byte[] bArr, int i, int i2, int i3) {
        byte[] bArr2 = new byte[64];
        int i4 = i3 * 2;
        System.arraycopy(bArr, ((i4 - 1) * 64) + i, bArr2, 0, 64);
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = i5 * 64;
            blockxor(bArr, i6, bArr2, 0, 64);
            salsa20_8(bArr2);
            System.arraycopy(bArr2, 0, bArr, i6 + i2, 64);
        }
        for (int i7 = 0; i7 < i3; i7++) {
            System.arraycopy(bArr, (i7 * 2 * 64) + i2, bArr, (i7 * 64) + i, 64);
        }
        for (int i8 = 0; i8 < i3; i8++) {
            System.arraycopy(bArr, (((i8 * 2) + 1) * 64) + i2, bArr, ((i8 + i3) * 64) + i, 64);
        }
    }

    public static void salsa20_8(byte[] bArr) {
        int i = 16;
        int[] iArr = new int[16];
        int[] iArr2 = new int[16];
        for (int i2 = 0; i2 < 16; i2++) {
            int i3 = i2 * 4;
            int i4 = (bArr[i3 + 0] & 255) << 0;
            iArr[i2] = i4;
            int i5 = ((bArr[i3 + 1] & 255) << 8) | i4;
            iArr[i2] = i5;
            int i6 = i5 | ((bArr[i3 + 2] & 255) << 16);
            iArr[i2] = i6;
            iArr[i2] = ((bArr[i3 + 3] & 255) << 24) | i6;
        }
        System.arraycopy(iArr, 0, iArr2, 0, 16);
        int i7 = 8;
        while (i7 > 0) {
            int R = iArr2[4] ^ R(iArr2[0] + iArr2[12], 7);
            iArr2[4] = R;
            int R2 = R(R + iArr2[0], 9) ^ iArr2[8];
            iArr2[8] = R2;
            int R3 = R(R2 + iArr2[4], 13) ^ iArr2[12];
            iArr2[12] = R3;
            iArr2[0] = R(R3 + iArr2[8], 18) ^ iArr2[0];
            int R4 = iArr2[9] ^ R(iArr2[5] + iArr2[1], 7);
            iArr2[9] = R4;
            int R5 = R(R4 + iArr2[5], 9) ^ iArr2[13];
            iArr2[13] = R5;
            int R6 = R(R5 + iArr2[9], 13) ^ iArr2[1];
            iArr2[1] = R6;
            iArr2[5] = R(R6 + iArr2[13], 18) ^ iArr2[5];
            int R7 = R(iArr2[10] + iArr2[6], 7) ^ iArr2[14];
            iArr2[14] = R7;
            int R8 = iArr2[2] ^ R(R7 + iArr2[10], 9);
            iArr2[2] = R8;
            int R9 = iArr2[6] ^ R(R8 + iArr2[14], 13);
            iArr2[6] = R9;
            iArr2[10] = iArr2[10] ^ R(R9 + iArr2[2], 18);
            int R10 = iArr2[3] ^ R(iArr2[15] + iArr2[11], 7);
            iArr2[3] = R10;
            int R11 = R(R10 + iArr2[15], 9) ^ iArr2[7];
            iArr2[7] = R11;
            int R12 = R(R11 + iArr2[3], 13) ^ iArr2[11];
            iArr2[11] = R12;
            iArr2[15] = R(R12 + iArr2[7], 18) ^ iArr2[15];
            int R13 = iArr2[1] ^ R(iArr2[0] + iArr2[3], 7);
            iArr2[1] = R13;
            int R14 = R(R13 + iArr2[0], 9) ^ iArr2[2];
            iArr2[2] = R14;
            int R15 = R(R14 + iArr2[1], 13) ^ iArr2[3];
            iArr2[3] = R15;
            iArr2[0] = R(R15 + iArr2[2], 18) ^ iArr2[0];
            int R16 = iArr2[6] ^ R(iArr2[5] + iArr2[4], 7);
            iArr2[6] = R16;
            int R17 = R(R16 + iArr2[5], 9) ^ iArr2[7];
            iArr2[7] = R17;
            int R18 = R(R17 + iArr2[6], 13) ^ iArr2[4];
            iArr2[4] = R18;
            iArr2[5] = R(R18 + iArr2[7], 18) ^ iArr2[5];
            int R19 = iArr2[11] ^ R(iArr2[10] + iArr2[9], 7);
            iArr2[11] = R19;
            int R20 = R(R19 + iArr2[10], 9) ^ iArr2[8];
            iArr2[8] = R20;
            int R21 = R(R20 + iArr2[11], 13) ^ iArr2[9];
            iArr2[9] = R21;
            iArr2[10] = R(R21 + iArr2[8], 18) ^ iArr2[10];
            int R22 = iArr2[12] ^ R(iArr2[15] + iArr2[14], 7);
            iArr2[12] = R22;
            int R23 = R(R22 + iArr2[15], 9) ^ iArr2[13];
            iArr2[13] = R23;
            int R24 = R(R23 + iArr2[12], 13) ^ iArr2[14];
            iArr2[14] = R24;
            iArr2[15] = R(R24 + iArr2[13], 18) ^ iArr2[15];
            i7 -= 2;
            i = 16;
        }
        int i8 = i;
        for (int i9 = 0; i9 < i8; i9++) {
            iArr[i9] = iArr2[i9] + iArr[i9];
        }
        for (int i10 = 0; i10 < i8; i10++) {
            int i11 = i10 * 4;
            int i12 = iArr[i10];
            bArr[i11 + 0] = (byte) ((i12 >> 0) & 255);
            bArr[i11 + 1] = (byte) ((i12 >> 8) & 255);
            bArr[i11 + 2] = (byte) ((i12 >> 16) & 255);
            bArr[i11 + 3] = (byte) ((i12 >> 24) & 255);
        }
    }

    public static void blockxor(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i2 + i4;
            bArr2[i5] = (byte) (bArr2[i5] ^ bArr[i + i4]);
        }
    }

    public static int integerify(byte[] bArr, int i, int i2) {
        int i3 = i + (((i2 * 2) - 1) * 64);
        return ((bArr[i3 + 3] & 255) << 24) | ((bArr[i3 + 0] & 255) << 0) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }
}
