package d1;

import T0.G;
import T0.H;
import Y1.m0;
import Y1.n0;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0480l;
import com.google.protobuf.O;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.Iterator;
import n1.C;
/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a  reason: collision with root package name */
    public static final X1.b f4677a;

    /* JADX WARN: Type inference failed for: r0v1, types: [X1.b, java.lang.Object] */
    static {
        new SecureRandom();
        f4677a = new Object();
    }

    public static Object a(Iterator it) {
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static int b(byte[] bArr, byte[] bArr2) {
        int min = Math.min(bArr.length, bArr2.length);
        for (int i3 = 0; i3 < min; i3++) {
            int i4 = bArr[i3] & 255;
            int i5 = bArr2[i3] & 255;
            if (i4 < i5) {
                return -1;
            }
            if (i4 > i5) {
                return 1;
            }
        }
        return d(bArr.length, bArr2.length);
    }

    public static int c(AbstractC0482m abstractC0482m, AbstractC0482m abstractC0482m2) {
        int min = Math.min(abstractC0482m.size(), abstractC0482m2.size());
        for (int i3 = 0; i3 < min; i3++) {
            int h3 = abstractC0482m.h(i3) & 255;
            int h4 = abstractC0482m2.h(i3) & 255;
            if (h3 < h4) {
                return -1;
            }
            if (h3 > h4) {
                return 1;
            }
        }
        return d(abstractC0482m.size(), abstractC0482m2.size());
    }

    public static int d(int i3, int i4) {
        if (i3 < i4) {
            return -1;
        }
        if (i3 > i4) {
            return 1;
        }
        return 0;
    }

    public static int e(double d, long j3) {
        if (Double.isNaN(d) || d < -9.223372036854776E18d) {
            return -1;
        }
        if (d >= 9.223372036854776E18d) {
            return 1;
        }
        int compare = Long.compare((long) d, j3);
        if (compare == 0) {
            return C.q(d, j3);
        }
        return compare;
    }

    public static int f(String str, String str2) {
        int i3 = 0;
        while (i3 < str.length() && i3 < str2.length()) {
            int codePointAt = str.codePointAt(i3);
            int codePointAt2 = str2.codePointAt(i3);
            if (codePointAt != codePointAt2) {
                if (codePointAt < 128 && codePointAt2 < 128) {
                    return Integer.compare(codePointAt, codePointAt2);
                }
                String substring = str.substring(i3, Character.charCount(str.codePointAt(i3)) + i3);
                C0480l c0480l = AbstractC0482m.f4525b;
                Charset charset = O.f4433a;
                int c3 = c(new C0480l(substring.getBytes(charset)), new C0480l(str2.substring(i3, Character.charCount(str2.codePointAt(i3)) + i3).getBytes(charset)));
                if (c3 != 0) {
                    return c3;
                }
                return Integer.compare(codePointAt, codePointAt2);
            }
            i3 += Character.charCount(codePointAt);
        }
        return Integer.compare(str.length(), str2.length());
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0020, code lost:
        if (r0 != null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void g(java.util.Iterator r6, java.util.Iterator r7, java.util.Comparator r8, d1.InterfaceC0517i r9, d1.InterfaceC0517i r10) {
        /*
            java.lang.Object r0 = a(r6)
            java.lang.Object r1 = a(r7)
        L8:
            if (r0 != 0) goto Le
            if (r1 == 0) goto Ld
            goto Le
        Ld:
            return
        Le:
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L20
            if (r1 == 0) goto L20
            int r4 = r8.compare(r0, r1)
            if (r4 >= 0) goto L1b
            goto L26
        L1b:
            if (r4 <= 0) goto L1e
            goto L23
        L1e:
            r3 = r2
            goto L26
        L20:
            if (r0 == 0) goto L23
            goto L26
        L23:
            r5 = r3
            r3 = r2
            r2 = r5
        L26:
            if (r2 == 0) goto L30
            r9.accept(r1)
            java.lang.Object r1 = a(r7)
            goto L8
        L30:
            if (r3 == 0) goto L3a
            r10.accept(r0)
            java.lang.Object r0 = a(r6)
            goto L8
        L3a:
            java.lang.Object r0 = a(r6)
            java.lang.Object r1 = a(r7)
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.r.g(java.util.Iterator, java.util.Iterator, java.util.Comparator, d1.i, d1.i):void");
    }

    public static H h(m0 m0Var) {
        m0Var.getClass();
        n0 n0Var = new n0(m0Var);
        return new H(n0Var.getMessage(), (G) G.f1597o.get(m0Var.f2535a.f2519a, G.UNKNOWN), n0Var);
    }

    public static StringBuilder i(CharSequence charSequence, int i3, String str) {
        StringBuilder sb = new StringBuilder();
        if (i3 != 0) {
            sb.append(charSequence);
            for (int i4 = 1; i4 < i3; i4++) {
                sb.append((CharSequence) str);
                sb.append(charSequence);
            }
        }
        return sb;
    }

    public static String j(AbstractC0482m abstractC0482m) {
        int size = abstractC0482m.size();
        StringBuilder sb = new StringBuilder(size * 2);
        for (int i3 = 0; i3 < size; i3++) {
            byte h3 = abstractC0482m.h(i3);
            sb.append(Character.forDigit((h3 & 255) >>> 4, 16));
            sb.append(Character.forDigit(h3 & 15, 16));
        }
        return sb.toString();
    }
}
