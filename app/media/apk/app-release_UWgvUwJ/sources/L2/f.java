package L2;

import java.io.Serializable;
import java.util.Arrays;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public class f implements Serializable, Comparable {
    public static final f d = new f(new byte[0]);

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f911a;

    /* renamed from: b  reason: collision with root package name */
    public transient int f912b;

    /* renamed from: c  reason: collision with root package name */
    public transient String f913c;

    public f(byte[] data) {
        kotlin.jvm.internal.i.e(data, "data");
        this.f911a = data;
    }

    public static final f f(byte... data) {
        kotlin.jvm.internal.i.e(data, "data");
        byte[] copyOf = Arrays.copyOf(data, data.length);
        kotlin.jvm.internal.i.d(copyOf, "copyOf(this, size)");
        return new f(copyOf);
    }

    public String a() {
        byte[] map = a.f902a;
        byte[] bArr = this.f911a;
        kotlin.jvm.internal.i.e(bArr, "<this>");
        kotlin.jvm.internal.i.e(map, "map");
        byte[] bArr2 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            byte b3 = bArr[i3];
            int i5 = i3 + 2;
            byte b4 = bArr[i3 + 1];
            i3 += 3;
            byte b5 = bArr[i5];
            bArr2[i4] = map[(b3 & 255) >> 2];
            bArr2[i4 + 1] = map[((b3 & 3) << 4) | ((b4 & 255) >> 4)];
            int i6 = i4 + 3;
            bArr2[i4 + 2] = map[((b4 & 15) << 2) | ((b5 & 255) >> 6)];
            i4 += 4;
            bArr2[i6] = map[b5 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 != 1) {
            if (length2 == 2) {
                int i7 = i3 + 1;
                byte b6 = bArr[i3];
                byte b7 = bArr[i7];
                bArr2[i4] = map[(b6 & 255) >> 2];
                bArr2[i4 + 1] = map[((b6 & 3) << 4) | ((b7 & 255) >> 4)];
                bArr2[i4 + 2] = map[(b7 & 15) << 2];
                bArr2[i4 + 3] = 61;
            }
        } else {
            byte b8 = bArr[i3];
            bArr2[i4] = map[(b8 & 255) >> 2];
            bArr2[i4 + 1] = map[(b8 & 3) << 4];
            bArr2[i4 + 2] = 61;
            bArr2[i4 + 3] = 61;
        }
        return new String(bArr2, A2.a.f47a);
    }

    public int b() {
        return this.f911a.length;
    }

    public String c() {
        byte[] bArr = this.f911a;
        char[] cArr = new char[bArr.length * 2];
        int i3 = 0;
        for (byte b3 : bArr) {
            int i4 = i3 + 1;
            char[] cArr2 = M2.b.f1064a;
            cArr[i3] = cArr2[(b3 >> 4) & 15];
            i3 += 2;
            cArr[i4] = cArr2[b3 & 15];
        }
        return new String(cArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
        if (r0 < r1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
        if (r7 < r8) goto L9;
     */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compareTo(java.lang.Object r10) {
        /*
            r9 = this;
            L2.f r10 = (L2.f) r10
            java.lang.String r0 = "other"
            kotlin.jvm.internal.i.e(r10, r0)
            int r0 = r9.b()
            int r1 = r10.b()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L15:
            r5 = 1
            r6 = -1
            if (r4 >= r2) goto L30
            byte r7 = r9.e(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.e(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L2a
            int r4 = r4 + 1
            goto L15
        L2a:
            if (r7 >= r8) goto L2e
        L2c:
            r3 = r6
            goto L36
        L2e:
            r3 = r5
            goto L36
        L30:
            if (r0 != r1) goto L33
            goto L36
        L33:
            if (r0 >= r1) goto L2e
            goto L2c
        L36:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: L2.f.compareTo(java.lang.Object):int");
    }

    public byte[] d() {
        return this.f911a;
    }

    public byte e(int i3) {
        return this.f911a[i3];
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            int b3 = fVar.b();
            byte[] bArr = this.f911a;
            if (b3 == bArr.length && fVar.g(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public boolean g(int i3, byte[] other, int i4, int i5) {
        kotlin.jvm.internal.i.e(other, "other");
        if (i3 >= 0) {
            byte[] bArr = this.f911a;
            if (i3 <= bArr.length - i5 && i4 >= 0 && i4 <= other.length - i5 && AbstractC0708h.b(bArr, i3, other, i4, i5)) {
                return true;
            }
        }
        return false;
    }

    public boolean h(f other, int i3) {
        kotlin.jvm.internal.i.e(other, "other");
        return other.g(0, this.f911a, 0, i3);
    }

    public int hashCode() {
        int i3 = this.f912b;
        if (i3 == 0) {
            int hashCode = Arrays.hashCode(this.f911a);
            this.f912b = hashCode;
            return hashCode;
        }
        return i3;
    }

    public f i() {
        int i3 = 0;
        while (true) {
            byte[] bArr = this.f911a;
            if (i3 < bArr.length) {
                byte b3 = bArr[i3];
                if (b3 >= 65 && b3 <= 90) {
                    byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                    kotlin.jvm.internal.i.d(copyOf, "copyOf(this, size)");
                    copyOf[i3] = (byte) (b3 + 32);
                    for (int i4 = i3 + 1; i4 < copyOf.length; i4++) {
                        byte b4 = copyOf[i4];
                        if (b4 >= 65 && b4 <= 90) {
                            copyOf[i4] = (byte) (b4 + 32);
                        }
                    }
                    return new f(copyOf);
                }
                i3++;
            } else {
                return this;
            }
        }
    }

    public byte[] j() {
        byte[] bArr = this.f911a;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.i.d(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    public final String k() {
        String str = this.f913c;
        if (str == null) {
            byte[] d3 = d();
            kotlin.jvm.internal.i.e(d3, "<this>");
            String str2 = new String(d3, A2.a.f47a);
            this.f913c = str2;
            return str2;
        }
        return str;
    }

    public void l(d buffer, int i3) {
        kotlin.jvm.internal.i.e(buffer, "buffer");
        buffer.n(this.f911a, 0, i3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0120, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0124, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0130, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x015c, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0163, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x016a, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x019b, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x019e, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x01a1, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x01a4, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x007a, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x008b, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00b6, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00c8, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00e8, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x00f0, code lost:
        if (r6 == 64) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L2.f.toString():java.lang.String");
    }
}
