package com.google.protobuf;

import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public abstract class T0 {

    /* renamed from: a  reason: collision with root package name */
    public static final A0 f4464a;

    static {
        R0 r02;
        if (Q0.f4441e && Q0.d && !AbstractC0462c.a()) {
            r02 = new R0(1);
        } else {
            r02 = new R0(0);
        }
        f4464a = r02;
    }

    public static int a(byte[] bArr, int i3, int i4) {
        byte b3 = bArr[i3 - 1];
        int i5 = i4 - i3;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 == 2) {
                    return e(b3, bArr[i3], bArr[i3 + 1]);
                }
                throw new AssertionError();
            }
            return d(b3, bArr[i3]);
        }
        if (b3 > -12) {
            b3 = -1;
        }
        return b3;
    }

    public static String b(int i3, ByteBuffer byteBuffer, int i4) {
        A0 a02 = f4464a;
        a02.getClass();
        if (byteBuffer.hasArray()) {
            return a02.H(byteBuffer.array(), byteBuffer.arrayOffset() + i3, i4);
        } else if (byteBuffer.isDirect()) {
            return a02.J(i3, byteBuffer, i4);
        } else {
            return A0.I(i3, byteBuffer, i4);
        }
    }

    public static int c(String str) {
        int length = str.length();
        int i3 = 0;
        int i4 = 0;
        while (i4 < length && str.charAt(i4) < 128) {
            i4++;
        }
        int i5 = length;
        while (true) {
            if (i4 >= length) {
                break;
            }
            char charAt = str.charAt(i4);
            if (charAt < 2048) {
                i5 += (127 - charAt) >>> 31;
                i4++;
            } else {
                int length2 = str.length();
                while (i4 < length2) {
                    char charAt2 = str.charAt(i4);
                    if (charAt2 < 2048) {
                        i3 += (127 - charAt2) >>> 31;
                    } else {
                        i3 += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i4) >= 65536) {
                                i4++;
                            } else {
                                throw new S0(i4, length2);
                            }
                        }
                    }
                    i4++;
                }
                i5 += i3;
            }
        }
        if (i5 >= length) {
            return i5;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i5 + 4294967296L));
    }

    public static int d(int i3, int i4) {
        if (i3 > -12 || i4 > -65) {
            return -1;
        }
        return i3 ^ (i4 << 8);
    }

    public static int e(int i3, int i4, int i5) {
        if (i3 > -12 || i4 > -65 || i5 > -65) {
            return -1;
        }
        return (i3 ^ (i4 << 8)) ^ (i5 << 16);
    }

    public static boolean f(byte[] bArr, int i3, int i4) {
        if (f4464a.U(0, bArr, i3, i4) != 0) {
            return false;
        }
        return true;
    }
}
