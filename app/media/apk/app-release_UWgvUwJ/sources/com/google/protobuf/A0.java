package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public abstract class A0 {

    /* renamed from: a  reason: collision with root package name */
    public static final C0506y0 f4404a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C0508z0 f4405b = new Object();

    public static int A(int i3, byte[] bArr, int i4, int i5, N n3, C0468f c0468f) {
        K k3 = (K) n3;
        int L3 = L(bArr, i4, c0468f);
        k3.h(F2.a.c(c0468f.f4496a));
        while (L3 < i5) {
            int L4 = L(bArr, L3, c0468f);
            if (i3 != c0468f.f4496a) {
                break;
            }
            L3 = L(bArr, L4, c0468f);
            k3.h(F2.a.c(c0468f.f4496a));
        }
        return L3;
    }

    public static int B(int i3, byte[] bArr, int i4, int i5, N n3, C0468f c0468f) {
        Z z3 = (Z) n3;
        int N2 = N(bArr, i4, c0468f);
        z3.h(F2.a.d(c0468f.f4497b));
        while (N2 < i5) {
            int L3 = L(bArr, N2, c0468f);
            if (i3 != c0468f.f4496a) {
                break;
            }
            N2 = N(bArr, L3, c0468f);
            z3.h(F2.a.d(c0468f.f4497b));
        }
        return N2;
    }

    public static int C(byte[] bArr, int i3, C0468f c0468f) {
        int L3 = L(bArr, i3, c0468f);
        int i4 = c0468f.f4496a;
        if (i4 >= 0) {
            if (i4 == 0) {
                c0468f.f4498c = "";
                return L3;
            }
            c0468f.f4498c = new String(bArr, L3, i4, O.f4433a);
            return L3 + i4;
        }
        throw Q.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x001a -> B:9:0x001b). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int D(int r4, byte[] r5, int r6, int r7, com.google.protobuf.N r8, com.google.protobuf.C0468f r9) {
        /*
            int r6 = L(r5, r6, r9)
            int r0 = r9.f4496a
            if (r0 < 0) goto L45
            java.lang.String r1 = ""
            if (r0 != 0) goto L10
            r8.add(r1)
            goto L1b
        L10:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = com.google.protobuf.O.f4433a
            r2.<init>(r5, r6, r0, r3)
            r8.add(r2)
        L1a:
            int r6 = r6 + r0
        L1b:
            if (r6 >= r7) goto L44
            int r0 = L(r5, r6, r9)
            int r2 = r9.f4496a
            if (r4 == r2) goto L26
            goto L44
        L26:
            int r6 = L(r5, r0, r9)
            int r0 = r9.f4496a
            if (r0 < 0) goto L3f
            if (r0 != 0) goto L34
            r8.add(r1)
            goto L1b
        L34:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = com.google.protobuf.O.f4433a
            r2.<init>(r5, r6, r0, r3)
            r8.add(r2)
            goto L1a
        L3f:
            com.google.protobuf.Q r4 = com.google.protobuf.Q.f()
            throw r4
        L44:
            return r6
        L45:
            com.google.protobuf.Q r4 = com.google.protobuf.Q.f()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.A0.D(int, byte[], int, int, com.google.protobuf.N, com.google.protobuf.f):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0026). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int E(int r6, byte[] r7, int r8, int r9, com.google.protobuf.N r10, com.google.protobuf.C0468f r11) {
        /*
            int r8 = L(r7, r8, r11)
            int r0 = r11.f4496a
            if (r0 < 0) goto L64
            r1 = 0
            java.lang.String r2 = ""
            if (r0 != 0) goto L11
            r10.add(r2)
            goto L26
        L11:
            int r3 = r8 + r0
            com.google.protobuf.A0 r4 = com.google.protobuf.T0.f4464a
            int r4 = r4.U(r1, r7, r8, r3)
            if (r4 != 0) goto L5f
            java.lang.String r4 = new java.lang.String
            java.nio.charset.Charset r5 = com.google.protobuf.O.f4433a
            r4.<init>(r7, r8, r0, r5)
            r10.add(r4)
        L25:
            r8 = r3
        L26:
            if (r8 >= r9) goto L5e
            int r0 = L(r7, r8, r11)
            int r3 = r11.f4496a
            if (r6 == r3) goto L31
            goto L5e
        L31:
            int r8 = L(r7, r0, r11)
            int r0 = r11.f4496a
            if (r0 < 0) goto L59
            if (r0 != 0) goto L3f
            r10.add(r2)
            goto L26
        L3f:
            int r3 = r8 + r0
            com.google.protobuf.A0 r4 = com.google.protobuf.T0.f4464a
            int r4 = r4.U(r1, r7, r8, r3)
            if (r4 != 0) goto L54
            java.lang.String r4 = new java.lang.String
            java.nio.charset.Charset r5 = com.google.protobuf.O.f4433a
            r4.<init>(r7, r8, r0, r5)
            r10.add(r4)
            goto L25
        L54:
            com.google.protobuf.Q r6 = com.google.protobuf.Q.c()
            throw r6
        L59:
            com.google.protobuf.Q r6 = com.google.protobuf.Q.f()
            throw r6
        L5e:
            return r8
        L5f:
            com.google.protobuf.Q r6 = com.google.protobuf.Q.c()
            throw r6
        L64:
            com.google.protobuf.Q r6 = com.google.protobuf.Q.f()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.A0.E(int, byte[], int, int, com.google.protobuf.N, com.google.protobuf.f):int");
    }

    public static int F(byte[] bArr, int i3, C0468f c0468f) {
        int L3 = L(bArr, i3, c0468f);
        int i4 = c0468f.f4496a;
        if (i4 >= 0) {
            if (i4 == 0) {
                c0468f.f4498c = "";
                return L3;
            }
            c0468f.f4498c = T0.f4464a.H(bArr, L3, i4);
            return L3 + i4;
        }
        throw Q.f();
    }

    public static int G(int i3, byte[] bArr, int i4, int i5, H0 h02, C0468f c0468f) {
        if ((i3 >>> 3) != 0) {
            int i6 = i3 & 7;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 5) {
                                h02.d(i3, Integer.valueOf(j(bArr, i4)));
                                return i4 + 4;
                            }
                            throw Q.b();
                        }
                        H0 c3 = H0.c();
                        int i7 = (i3 & (-8)) | 4;
                        int i8 = c0468f.d + 1;
                        c0468f.d = i8;
                        if (i8 < 100) {
                            int i9 = 0;
                            while (true) {
                                if (i4 >= i5) {
                                    break;
                                }
                                int L3 = L(bArr, i4, c0468f);
                                int i10 = c0468f.f4496a;
                                if (i10 == i7) {
                                    i9 = i10;
                                    i4 = L3;
                                    break;
                                }
                                i9 = i10;
                                i4 = G(i10, bArr, L3, i5, c3, c0468f);
                            }
                            c0468f.d--;
                            if (i4 <= i5 && i9 == i7) {
                                h02.d(i3, c3);
                                return i4;
                            }
                            throw Q.g();
                        }
                        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                    }
                    int L4 = L(bArr, i4, c0468f);
                    int i11 = c0468f.f4496a;
                    if (i11 >= 0) {
                        if (i11 <= bArr.length - L4) {
                            if (i11 == 0) {
                                h02.d(i3, AbstractC0482m.f4525b);
                            } else {
                                h02.d(i3, AbstractC0482m.k(bArr, L4, i11));
                            }
                            return L4 + i11;
                        }
                        throw Q.h();
                    }
                    throw Q.f();
                }
                h02.d(i3, Long.valueOf(l(bArr, i4)));
                return i4 + 8;
            }
            int N2 = N(bArr, i4, c0468f);
            h02.d(i3, Long.valueOf(c0468f.f4497b));
            return N2;
        }
        throw Q.b();
    }

    public static String I(int i3, ByteBuffer byteBuffer, int i4) {
        if ((i3 | i4 | ((byteBuffer.limit() - i3) - i4)) >= 0) {
            int i5 = i3 + i4;
            char[] cArr = new char[i4];
            int i6 = 0;
            while (i3 < i5) {
                byte b3 = byteBuffer.get(i3);
                if (!b(b3)) {
                    break;
                }
                i3++;
                cArr[i6] = (char) b3;
                i6++;
            }
            int i7 = i6;
            while (i3 < i5) {
                int i8 = i3 + 1;
                byte b4 = byteBuffer.get(i3);
                if (b(b4)) {
                    int i9 = i7 + 1;
                    cArr[i7] = (char) b4;
                    while (i8 < i5) {
                        byte b5 = byteBuffer.get(i8);
                        if (!b(b5)) {
                            break;
                        }
                        i8++;
                        cArr[i9] = (char) b5;
                        i9++;
                    }
                    i7 = i9;
                    i3 = i8;
                } else if (b4 < -32) {
                    if (i8 < i5) {
                        i3 += 2;
                        c(b4, byteBuffer.get(i8), cArr, i7);
                        i7++;
                    } else {
                        throw Q.c();
                    }
                } else if (b4 < -16) {
                    if (i8 < i5 - 1) {
                        int i10 = i3 + 2;
                        i3 += 3;
                        d(b4, byteBuffer.get(i8), byteBuffer.get(i10), cArr, i7);
                        i7++;
                    } else {
                        throw Q.c();
                    }
                } else if (i8 < i5 - 2) {
                    byte b6 = byteBuffer.get(i8);
                    int i11 = i3 + 3;
                    i3 += 4;
                    a(b4, b6, byteBuffer.get(i3 + 2), byteBuffer.get(i11), cArr, i7);
                    i7 += 2;
                } else {
                    throw Q.c();
                }
            }
            return new String(cArr, 0, i7);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i3), Integer.valueOf(i4)));
    }

    public static int K(int i3, byte[] bArr, int i4, C0468f c0468f) {
        int i5 = i3 & 127;
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            c0468f.f4496a = i5 | (b3 << 7);
            return i6;
        }
        int i7 = i5 | ((b3 & Byte.MAX_VALUE) << 7);
        int i8 = i4 + 2;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            c0468f.f4496a = i7 | (b4 << 14);
            return i8;
        }
        int i9 = i7 | ((b4 & Byte.MAX_VALUE) << 14);
        int i10 = i4 + 3;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            c0468f.f4496a = i9 | (b5 << 21);
            return i10;
        }
        int i11 = i9 | ((b5 & Byte.MAX_VALUE) << 21);
        int i12 = i4 + 4;
        byte b6 = bArr[i10];
        if (b6 >= 0) {
            c0468f.f4496a = i11 | (b6 << 28);
            return i12;
        }
        int i13 = i11 | ((b6 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i14 = i12 + 1;
            if (bArr[i12] < 0) {
                i12 = i14;
            } else {
                c0468f.f4496a = i13;
                return i14;
            }
        }
    }

    public static int L(byte[] bArr, int i3, C0468f c0468f) {
        int i4 = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 >= 0) {
            c0468f.f4496a = b3;
            return i4;
        }
        return K(b3, bArr, i4, c0468f);
    }

    public static int M(int i3, byte[] bArr, int i4, int i5, N n3, C0468f c0468f) {
        K k3 = (K) n3;
        int L3 = L(bArr, i4, c0468f);
        k3.h(c0468f.f4496a);
        while (L3 < i5) {
            int L4 = L(bArr, L3, c0468f);
            if (i3 != c0468f.f4496a) {
                break;
            }
            L3 = L(bArr, L4, c0468f);
            k3.h(c0468f.f4496a);
        }
        return L3;
    }

    public static int N(byte[] bArr, int i3, C0468f c0468f) {
        byte b3;
        int i4 = i3 + 1;
        long j3 = bArr[i3];
        if (j3 >= 0) {
            c0468f.f4497b = j3;
            return i4;
        }
        int i5 = i3 + 2;
        byte b4 = bArr[i4];
        long j4 = (j3 & 127) | ((b4 & Byte.MAX_VALUE) << 7);
        int i6 = 7;
        while (b4 < 0) {
            int i7 = i5 + 1;
            i6 += 7;
            j4 |= (b3 & Byte.MAX_VALUE) << i6;
            b4 = bArr[i5];
            i5 = i7;
        }
        c0468f.f4497b = j4;
        return i5;
    }

    public static int O(int i3, byte[] bArr, int i4, int i5, N n3, C0468f c0468f) {
        Z z3 = (Z) n3;
        int N2 = N(bArr, i4, c0468f);
        z3.h(c0468f.f4497b);
        while (N2 < i5) {
            int L3 = L(bArr, N2, c0468f);
            if (i3 != c0468f.f4496a) {
                break;
            }
            N2 = N(bArr, L3, c0468f);
            z3.h(c0468f.f4497b);
        }
        return N2;
    }

    public static String Q(AbstractC0482m abstractC0482m) {
        StringBuilder sb = new StringBuilder(abstractC0482m.size());
        for (int i3 = 0; i3 < abstractC0482m.size(); i3++) {
            byte h3 = abstractC0482m.h(i3);
            if (h3 != 34) {
                if (h3 != 39) {
                    if (h3 != 92) {
                        switch (h3) {
                            case 7:
                                sb.append("\\a");
                                continue;
                            case 8:
                                sb.append("\\b");
                                continue;
                            case n1.H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                                sb.append("\\t");
                                continue;
                            case n1.H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                                sb.append("\\n");
                                continue;
                            case 11:
                                sb.append("\\v");
                                continue;
                            case n1.A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                                sb.append("\\f");
                                continue;
                            case 13:
                                sb.append("\\r");
                                continue;
                            default:
                                if (h3 >= 32 && h3 <= 126) {
                                    sb.append((char) h3);
                                    continue;
                                } else {
                                    sb.append('\\');
                                    sb.append((char) (((h3 >>> 6) & 3) + 48));
                                    sb.append((char) (((h3 >>> 3) & 7) + 48));
                                    sb.append((char) ((h3 & 7) + 48));
                                    break;
                                }
                                break;
                        }
                    } else {
                        sb.append("\\\\");
                    }
                } else {
                    sb.append("\\'");
                }
            } else {
                sb.append("\\\"");
            }
        }
        return sb.toString();
    }

    public static boolean R(byte b3) {
        if (b3 > -65) {
            return true;
        }
        return false;
    }

    public static int S(Object obj, InterfaceC0500v0 interfaceC0500v0, byte[] bArr, int i3, int i4, int i5, C0468f c0468f) {
        C0477j0 c0477j0 = (C0477j0) interfaceC0500v0;
        int i6 = c0468f.d + 1;
        c0468f.d = i6;
        if (i6 < 100) {
            int H2 = c0477j0.H(obj, bArr, i3, i4, i5, c0468f);
            c0468f.d--;
            c0468f.f4498c = obj;
            return H2;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static int T(Object obj, InterfaceC0500v0 interfaceC0500v0, byte[] bArr, int i3, int i4, C0468f c0468f) {
        int i5 = i3 + 1;
        int i6 = bArr[i3];
        if (i6 < 0) {
            i5 = K(i6, bArr, i5, c0468f);
            i6 = c0468f.f4496a;
        }
        int i7 = i5;
        if (i6 >= 0 && i6 <= i4 - i7) {
            int i8 = c0468f.d + 1;
            c0468f.d = i8;
            if (i8 < 100) {
                int i9 = i6 + i7;
                interfaceC0500v0.f(obj, bArr, i7, i9, c0468f);
                c0468f.d--;
                c0468f.f4498c = obj;
                return i9;
            }
            throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        throw Q.h();
    }

    public static int V(int i3, byte[] bArr, int i4, int i5, C0468f c0468f) {
        if ((i3 >>> 3) != 0) {
            int i6 = i3 & 7;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 5) {
                                return i4 + 4;
                            }
                            throw Q.b();
                        }
                        int i7 = (i3 & (-8)) | 4;
                        int i8 = 0;
                        while (i4 < i5) {
                            i4 = L(bArr, i4, c0468f);
                            i8 = c0468f.f4496a;
                            if (i8 == i7) {
                                break;
                            }
                            i4 = V(i8, bArr, i4, i5, c0468f);
                        }
                        if (i4 <= i5 && i8 == i7) {
                            return i4;
                        }
                        throw Q.g();
                    }
                    return L(bArr, i4, c0468f) + c0468f.f4496a;
                }
                return i4 + 8;
            }
            return N(bArr, i4, c0468f);
        }
        throw Q.b();
    }

    public static void a(byte b3, byte b4, byte b5, byte b6, char[] cArr, int i3) {
        if (!R(b4)) {
            if ((((b4 + 112) + (b3 << 28)) >> 30) == 0 && !R(b5) && !R(b6)) {
                int i4 = ((b3 & 7) << 18) | ((b4 & 63) << 12) | ((b5 & 63) << 6) | (b6 & 63);
                cArr[i3] = (char) ((i4 >>> 10) + 55232);
                cArr[i3 + 1] = (char) ((i4 & 1023) + 56320);
                return;
            }
        }
        throw Q.c();
    }

    public static boolean b(byte b3) {
        if (b3 >= 0) {
            return true;
        }
        return false;
    }

    public static void c(byte b3, byte b4, char[] cArr, int i3) {
        if (b3 >= -62 && !R(b4)) {
            cArr[i3] = (char) (((b3 & 31) << 6) | (b4 & 63));
            return;
        }
        throw Q.c();
    }

    public static void d(byte b3, byte b4, byte b5, char[] cArr, int i3) {
        if (!R(b4) && ((b3 != -32 || b4 >= -96) && ((b3 != -19 || b4 < -96) && !R(b5)))) {
            cArr[i3] = (char) (((b3 & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
            return;
        }
        throw Q.c();
    }

    public static int e(int i3, byte[] bArr, int i4, int i5, N n3, C0468f c0468f) {
        boolean z3;
        boolean z4;
        AbstractC0470g abstractC0470g = (AbstractC0470g) n3;
        int N2 = N(bArr, i4, c0468f);
        if (c0468f.f4497b != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        abstractC0470g.h(z3);
        while (N2 < i5) {
            int L3 = L(bArr, N2, c0468f);
            if (i3 != c0468f.f4496a) {
                break;
            }
            N2 = N(bArr, L3, c0468f);
            if (c0468f.f4497b != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            abstractC0470g.h(z4);
        }
        return N2;
    }

    public static int f(byte[] bArr, int i3, C0468f c0468f) {
        int L3 = L(bArr, i3, c0468f);
        int i4 = c0468f.f4496a;
        if (i4 >= 0) {
            if (i4 <= bArr.length - L3) {
                if (i4 == 0) {
                    c0468f.f4498c = AbstractC0482m.f4525b;
                    return L3;
                }
                c0468f.f4498c = AbstractC0482m.k(bArr, L3, i4);
                return L3 + i4;
            }
            throw Q.h();
        }
        throw Q.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x001b -> B:10:0x001c). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int g(int r2, byte[] r3, int r4, int r5, com.google.protobuf.N r6, com.google.protobuf.C0468f r7) {
        /*
            int r4 = L(r3, r4, r7)
            int r0 = r7.f4496a
            if (r0 < 0) goto L53
            int r1 = r3.length
            int r1 = r1 - r4
            if (r0 > r1) goto L4e
            if (r0 != 0) goto L14
            com.google.protobuf.l r0 = com.google.protobuf.AbstractC0482m.f4525b
            r6.add(r0)
            goto L1c
        L14:
            com.google.protobuf.l r1 = com.google.protobuf.AbstractC0482m.k(r3, r4, r0)
            r6.add(r1)
        L1b:
            int r4 = r4 + r0
        L1c:
            if (r4 >= r5) goto L4d
            int r0 = L(r3, r4, r7)
            int r1 = r7.f4496a
            if (r2 == r1) goto L27
            goto L4d
        L27:
            int r4 = L(r3, r0, r7)
            int r0 = r7.f4496a
            if (r0 < 0) goto L48
            int r1 = r3.length
            int r1 = r1 - r4
            if (r0 > r1) goto L43
            if (r0 != 0) goto L3b
            com.google.protobuf.l r0 = com.google.protobuf.AbstractC0482m.f4525b
            r6.add(r0)
            goto L1c
        L3b:
            com.google.protobuf.l r1 = com.google.protobuf.AbstractC0482m.k(r3, r4, r0)
            r6.add(r1)
            goto L1b
        L43:
            com.google.protobuf.Q r2 = com.google.protobuf.Q.h()
            throw r2
        L48:
            com.google.protobuf.Q r2 = com.google.protobuf.Q.f()
            throw r2
        L4d:
            return r4
        L4e:
            com.google.protobuf.Q r2 = com.google.protobuf.Q.h()
            throw r2
        L53:
            com.google.protobuf.Q r2 = com.google.protobuf.Q.f()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.A0.g(int, byte[], int, int, com.google.protobuf.N, com.google.protobuf.f):int");
    }

    public static double h(byte[] bArr, int i3) {
        return Double.longBitsToDouble(l(bArr, i3));
    }

    public static int i(int i3, byte[] bArr, int i4, int i5, N n3, C0468f c0468f) {
        AbstractC0499v abstractC0499v = (AbstractC0499v) n3;
        abstractC0499v.h(h(bArr, i4));
        int i6 = i4 + 8;
        while (i6 < i5) {
            int L3 = L(bArr, i6, c0468f);
            if (i3 != c0468f.f4496a) {
                break;
            }
            abstractC0499v.h(Double.longBitsToDouble(l(bArr, L3)));
            i6 = L3 + 8;
        }
        return i6;
    }

    public static int j(byte[] bArr, int i3) {
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    public static int k(int i3, byte[] bArr, int i4, int i5, N n3, C0468f c0468f) {
        K k3 = (K) n3;
        k3.h(j(bArr, i4));
        int i6 = i4 + 4;
        while (i6 < i5) {
            int L3 = L(bArr, i6, c0468f);
            if (i3 != c0468f.f4496a) {
                break;
            }
            k3.h(j(bArr, L3));
            i6 = L3 + 4;
        }
        return i6;
    }

    public static long l(byte[] bArr, int i3) {
        return ((bArr[i3 + 7] & 255) << 56) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16) | ((bArr[i3 + 3] & 255) << 24) | ((bArr[i3 + 4] & 255) << 32) | ((bArr[i3 + 5] & 255) << 40) | ((bArr[i3 + 6] & 255) << 48);
    }

    public static int m(int i3, byte[] bArr, int i4, int i5, N n3, C0468f c0468f) {
        Z z3 = (Z) n3;
        z3.h(l(bArr, i4));
        int i6 = i4 + 8;
        while (i6 < i5) {
            int L3 = L(bArr, i6, c0468f);
            if (i3 != c0468f.f4496a) {
                break;
            }
            z3.h(l(bArr, L3));
            i6 = L3 + 8;
        }
        return i6;
    }

    public static float n(byte[] bArr, int i3) {
        return Float.intBitsToFloat(j(bArr, i3));
    }

    public static int o(int i3, byte[] bArr, int i4, int i5, N n3, C0468f c0468f) {
        C c3 = (C) n3;
        c3.h(n(bArr, i4));
        int i6 = i4 + 4;
        while (i6 < i5) {
            int L3 = L(bArr, i6, c0468f);
            if (i3 != c0468f.f4496a) {
                break;
            }
            c3.h(Float.intBitsToFloat(j(bArr, L3)));
            i6 = L3 + 4;
        }
        return i6;
    }

    public static int p(InterfaceC0500v0 interfaceC0500v0, int i3, byte[] bArr, int i4, int i5, N n3, C0468f c0468f) {
        int i6 = (i3 & (-8)) | 4;
        G h3 = interfaceC0500v0.h();
        int S = S(h3, interfaceC0500v0, bArr, i4, i5, i6, c0468f);
        interfaceC0500v0.j(h3);
        c0468f.f4498c = h3;
        n3.add(h3);
        while (S < i5) {
            int L3 = L(bArr, S, c0468f);
            if (i3 != c0468f.f4496a) {
                break;
            }
            G h4 = interfaceC0500v0.h();
            int S2 = S(h4, interfaceC0500v0, bArr, L3, i5, i6, c0468f);
            interfaceC0500v0.j(h4);
            c0468f.f4498c = h4;
            n3.add(h4);
            S = S2;
        }
        return S;
    }

    public static int q(InterfaceC0500v0 interfaceC0500v0, int i3, byte[] bArr, int i4, int i5, N n3, C0468f c0468f) {
        G h3 = interfaceC0500v0.h();
        int T2 = T(h3, interfaceC0500v0, bArr, i4, i5, c0468f);
        interfaceC0500v0.j(h3);
        c0468f.f4498c = h3;
        n3.add(h3);
        while (T2 < i5) {
            int L3 = L(bArr, T2, c0468f);
            if (i3 != c0468f.f4496a) {
                break;
            }
            G h4 = interfaceC0500v0.h();
            int T3 = T(h4, interfaceC0500v0, bArr, L3, i5, c0468f);
            interfaceC0500v0.j(h4);
            c0468f.f4498c = h4;
            n3.add(h4);
            T2 = T3;
        }
        return T2;
    }

    public static int r(byte[] bArr, int i3, N n3, C0468f c0468f) {
        boolean z3;
        AbstractC0470g abstractC0470g = (AbstractC0470g) n3;
        int L3 = L(bArr, i3, c0468f);
        int i4 = c0468f.f4496a + L3;
        while (L3 < i4) {
            L3 = N(bArr, L3, c0468f);
            if (c0468f.f4497b != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            abstractC0470g.h(z3);
        }
        if (L3 == i4) {
            return L3;
        }
        throw Q.h();
    }

    public static int s(byte[] bArr, int i3, N n3, C0468f c0468f) {
        AbstractC0499v abstractC0499v = (AbstractC0499v) n3;
        int L3 = L(bArr, i3, c0468f);
        int i4 = c0468f.f4496a + L3;
        while (L3 < i4) {
            abstractC0499v.h(Double.longBitsToDouble(l(bArr, L3)));
            L3 += 8;
        }
        if (L3 == i4) {
            return L3;
        }
        throw Q.h();
    }

    public static int t(byte[] bArr, int i3, N n3, C0468f c0468f) {
        K k3 = (K) n3;
        int L3 = L(bArr, i3, c0468f);
        int i4 = c0468f.f4496a + L3;
        while (L3 < i4) {
            k3.h(j(bArr, L3));
            L3 += 4;
        }
        if (L3 == i4) {
            return L3;
        }
        throw Q.h();
    }

    public static int u(byte[] bArr, int i3, N n3, C0468f c0468f) {
        Z z3 = (Z) n3;
        int L3 = L(bArr, i3, c0468f);
        int i4 = c0468f.f4496a + L3;
        while (L3 < i4) {
            z3.h(l(bArr, L3));
            L3 += 8;
        }
        if (L3 == i4) {
            return L3;
        }
        throw Q.h();
    }

    public static int v(byte[] bArr, int i3, N n3, C0468f c0468f) {
        C c3 = (C) n3;
        int L3 = L(bArr, i3, c0468f);
        int i4 = c0468f.f4496a + L3;
        while (L3 < i4) {
            c3.h(Float.intBitsToFloat(j(bArr, L3)));
            L3 += 4;
        }
        if (L3 == i4) {
            return L3;
        }
        throw Q.h();
    }

    public static int w(byte[] bArr, int i3, N n3, C0468f c0468f) {
        K k3 = (K) n3;
        int L3 = L(bArr, i3, c0468f);
        int i4 = c0468f.f4496a + L3;
        while (L3 < i4) {
            L3 = L(bArr, L3, c0468f);
            k3.h(F2.a.c(c0468f.f4496a));
        }
        if (L3 == i4) {
            return L3;
        }
        throw Q.h();
    }

    public static int x(byte[] bArr, int i3, N n3, C0468f c0468f) {
        Z z3 = (Z) n3;
        int L3 = L(bArr, i3, c0468f);
        int i4 = c0468f.f4496a + L3;
        while (L3 < i4) {
            L3 = N(bArr, L3, c0468f);
            z3.h(F2.a.d(c0468f.f4497b));
        }
        if (L3 == i4) {
            return L3;
        }
        throw Q.h();
    }

    public static int y(byte[] bArr, int i3, N n3, C0468f c0468f) {
        K k3 = (K) n3;
        int L3 = L(bArr, i3, c0468f);
        int i4 = c0468f.f4496a + L3;
        while (L3 < i4) {
            L3 = L(bArr, L3, c0468f);
            k3.h(c0468f.f4496a);
        }
        if (L3 == i4) {
            return L3;
        }
        throw Q.h();
    }

    public static int z(byte[] bArr, int i3, N n3, C0468f c0468f) {
        Z z3 = (Z) n3;
        int L3 = L(bArr, i3, c0468f);
        int i4 = c0468f.f4496a + L3;
        while (L3 < i4) {
            L3 = N(bArr, L3, c0468f);
            z3.h(c0468f.f4497b);
        }
        if (L3 == i4) {
            return L3;
        }
        throw Q.h();
    }

    public abstract String H(byte[] bArr, int i3, int i4);

    public abstract String J(int i3, ByteBuffer byteBuffer, int i4);

    public abstract int P(String str, byte[] bArr, int i3, int i4);

    public abstract int U(int i3, byte[] bArr, int i4, int i5);

    public abstract void W(byte[] bArr, int i3, int i4);
}
