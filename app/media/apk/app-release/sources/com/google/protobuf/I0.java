package com.google.protobuf;

import java.io.IOException;
/* loaded from: classes.dex */
public final class I0 {
    public static H0 a(Object obj) {
        G g3 = (G) obj;
        H0 h02 = g3.unknownFields;
        if (h02 == H0.f4422f) {
            H0 c3 = H0.c();
            g3.unknownFields = c3;
            return c3;
        }
        return h02;
    }

    public static void b(Object obj) {
        H0 h02 = ((G) obj).unknownFields;
        if (h02.f4426e) {
            h02.f4426e = false;
        }
    }

    public static boolean c(int i3, C0490q c0490q, Object obj) {
        int i4 = c0490q.f4556b;
        int i5 = i4 >>> 3;
        int i6 = i4 & 7;
        F2.a aVar = c0490q.f4555a;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 == 4) {
                            return false;
                        }
                        if (i6 == 5) {
                            c0490q.w(5);
                            ((H0) obj).d(5 | (i5 << 3), Integer.valueOf(aVar.p()));
                            return true;
                        }
                        throw Q.d();
                    }
                    H0 c3 = H0.c();
                    int i7 = i5 << 3;
                    int i8 = i7 | 4;
                    int i9 = i3 + 1;
                    if (i9 < 100) {
                        while (c0490q.a() != Integer.MAX_VALUE && c(i9, c0490q, c3)) {
                        }
                        if (i8 == c0490q.f4556b) {
                            if (c3.f4426e) {
                                c3.f4426e = false;
                            }
                            ((H0) obj).d(i7 | 3, c3);
                            return true;
                        }
                        throw Q.a();
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((H0) obj).d((i5 << 3) | 2, c0490q.e());
                return true;
            }
            c0490q.w(1);
            ((H0) obj).d((i5 << 3) | 1, Long.valueOf(aVar.q()));
            return true;
        }
        c0490q.w(0);
        ((H0) obj).d(i5 << 3, Long.valueOf(aVar.t()));
        return true;
    }
}
