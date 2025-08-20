package com.lambdaworks.codec;

import java.util.Arrays;
/* loaded from: classes5.dex */
public class Base64 {
    private static final int[] decode;
    private static final char[] encode = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
    private static final char pad = '=';

    static {
        int[] iArr = new int[128];
        decode = iArr;
        Arrays.fill(iArr, -1);
        int i = 0;
        while (true) {
            char[] cArr = encode;
            if (i < cArr.length) {
                decode[cArr[i]] = i;
                i++;
            } else {
                decode[61] = 0;
                return;
            }
        }
    }

    public static byte[] decode(char[] cArr) {
        return decode(cArr, decode, '=');
    }

    public static char[] encode(byte[] bArr) {
        return encode(bArr, encode, '=');
    }

    public static char[] encode(byte[] bArr, boolean z) {
        return encode(bArr, encode, z ? '=' : (char) 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0090 A[LOOP:1: B:29:0x008e->B:30:0x0090, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] decode(char[] r12, int[] r13, char r14) {
        /*
            int r0 = r12.length
            r1 = 0
            if (r0 != 0) goto L7
            byte[] r12 = new byte[r1]
            return r12
        L7:
            int r2 = r0 + (-1)
            char r2 = r12[r2]
            r3 = 2
            r4 = 1
            if (r2 != r14) goto L19
            int r2 = r0 + (-2)
            char r2 = r12[r2]
            if (r2 != r14) goto L17
            r14 = r3
            goto L1a
        L17:
            r14 = r4
            goto L1a
        L19:
            r14 = r1
        L1a:
            int r2 = r0 * 6
            r5 = 3
            int r2 = r2 >> r5
            int r2 = r2 - r14
            int r14 = r2 / 3
            int r14 = r14 * r5
            byte[] r6 = new byte[r2]
            r7 = r1
            r8 = r7
        L26:
            if (r7 >= r14) goto L5f
            int r9 = r8 + 1
            char r8 = r12[r8]
            r8 = r13[r8]
            int r8 = r8 << 18
            int r10 = r9 + 1
            char r9 = r12[r9]
            r9 = r13[r9]
            int r9 = r9 << 12
            r8 = r8 | r9
            int r9 = r10 + 1
            char r10 = r12[r10]
            r10 = r13[r10]
            int r10 = r10 << 6
            r8 = r8 | r10
            int r10 = r9 + 1
            char r9 = r12[r9]
            r9 = r13[r9]
            r8 = r8 | r9
            int r9 = r7 + 1
            int r11 = r8 >> 16
            byte r11 = (byte) r11
            r6[r7] = r11
            int r7 = r9 + 1
            int r11 = r8 >> 8
            byte r11 = (byte) r11
            r6[r9] = r11
            int r9 = r7 + 1
            byte r8 = (byte) r8
            r6[r7] = r8
            r7 = r9
            r8 = r10
            goto L26
        L5f:
            if (r7 >= r2) goto L9b
            int r0 = r0 - r8
            if (r0 == r4) goto L85
            if (r0 == r3) goto L7c
            if (r0 == r5) goto L73
            r14 = 4
            if (r0 == r14) goto L6c
            goto L8c
        L6c:
            int r14 = r8 + 3
            char r14 = r12[r14]
            r14 = r13[r14]
            r1 = r1 | r14
        L73:
            int r14 = r8 + 2
            char r14 = r12[r14]
            r14 = r13[r14]
            int r14 = r14 << 6
            r1 = r1 | r14
        L7c:
            int r14 = r8 + 1
            char r14 = r12[r14]
            r14 = r13[r14]
            int r14 = r14 << 12
            r1 = r1 | r14
        L85:
            char r12 = r12[r8]
            r12 = r13[r12]
            int r12 = r12 << 18
            r1 = r1 | r12
        L8c:
            r12 = 16
        L8e:
            if (r7 >= r2) goto L9b
            int r13 = r7 + 1
            int r14 = r1 >> r12
            byte r14 = (byte) r14
            r6[r7] = r14
            int r12 = r12 + (-8)
            r7 = r13
            goto L8e
        L9b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lambdaworks.codec.Base64.decode(char[], int[], char):byte[]");
    }

    public static char[] encode(byte[] bArr, char[] cArr, char c) {
        int length = bArr.length;
        int i = 0;
        if (length == 0) {
            return new char[0];
        }
        int i2 = (length / 3) * 3;
        int i3 = (((length - 1) / 3) + 1) << 2;
        int i4 = length - i2;
        if (c == 0 && i4 > 0) {
            i3 -= 3 - i4;
        }
        char[] cArr2 = new char[i3];
        int i5 = 0;
        while (i < i2) {
            int i6 = i + 1;
            int i7 = i6 + 1;
            int i8 = ((bArr[i] & 255) << 16) | ((bArr[i6] & 255) << 8);
            int i9 = i7 + 1;
            int i10 = i8 | (bArr[i7] & 255);
            int i11 = i5 + 1;
            cArr2[i5] = cArr[(i10 >>> 18) & 63];
            int i12 = i11 + 1;
            cArr2[i11] = cArr[(i10 >>> 12) & 63];
            int i13 = i12 + 1;
            cArr2[i12] = cArr[(i10 >>> 6) & 63];
            i5 = i13 + 1;
            cArr2[i13] = cArr[i10 & 63];
            i = i9;
        }
        if (i4 > 0) {
            int i14 = (bArr[i] & 255) << 10;
            if (i4 == 2) {
                i14 |= (bArr[i + 1] & 255) << 2;
            }
            int i15 = i5 + 1;
            cArr2[i5] = cArr[(i14 >>> 12) & 63];
            int i16 = i15 + 1;
            cArr2[i15] = cArr[(i14 >>> 6) & 63];
            if (i4 == 2) {
                cArr2[i16] = cArr[i14 & 63];
                i16++;
            }
            if (c != 0) {
                if (i4 == 1) {
                    cArr2[i16] = c;
                    i16++;
                }
                cArr2[i16] = c;
            }
        }
        return cArr2;
    }
}
