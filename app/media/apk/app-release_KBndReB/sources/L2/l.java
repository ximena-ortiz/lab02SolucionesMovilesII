package L2;

import k2.AbstractC0603f;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class l extends f {

    /* renamed from: e  reason: collision with root package name */
    public final transient byte[][] f930e;

    /* renamed from: f  reason: collision with root package name */
    public final transient int[] f931f;

    public l(byte[][] bArr, int[] iArr) {
        super(f.d.f911a);
        this.f930e = bArr;
        this.f931f = iArr;
    }

    @Override // L2.f
    public final String a() {
        throw null;
    }

    @Override // L2.f
    public final int b() {
        return this.f931f[this.f930e.length - 1];
    }

    @Override // L2.f
    public final String c() {
        return new f(j()).c();
    }

    @Override // L2.f
    public final byte[] d() {
        return j();
    }

    @Override // L2.f
    public final byte e(int i3) {
        int i4;
        byte[][] bArr = this.f930e;
        int[] iArr = this.f931f;
        AbstractC0708h.e(iArr[bArr.length - 1], i3, 1L);
        int a3 = M2.b.a(this, i3);
        if (a3 == 0) {
            i4 = 0;
        } else {
            i4 = iArr[a3 - 1];
        }
        return bArr[a3][(i3 - i4) + iArr[bArr.length + a3]];
    }

    @Override // L2.f
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.b() == b() && h(fVar, b())) {
                return true;
            }
        }
        return false;
    }

    @Override // L2.f
    public final boolean g(int i3, byte[] other, int i4, int i5) {
        int i6;
        kotlin.jvm.internal.i.e(other, "other");
        if (i3 < 0 || i3 > b() - i5 || i4 < 0 || i4 > other.length - i5) {
            return false;
        }
        int i7 = i5 + i3;
        int a3 = M2.b.a(this, i3);
        while (i3 < i7) {
            int[] iArr = this.f931f;
            if (a3 == 0) {
                i6 = 0;
            } else {
                i6 = iArr[a3 - 1];
            }
            byte[][] bArr = this.f930e;
            int i8 = iArr[bArr.length + a3];
            int min = Math.min(i7, (iArr[a3] - i6) + i6) - i3;
            if (!AbstractC0708h.b(bArr[a3], (i3 - i6) + i8, other, i4, min)) {
                return false;
            }
            i4 += min;
            i3 += min;
            a3++;
        }
        return true;
    }

    @Override // L2.f
    public final boolean h(f other, int i3) {
        int i4;
        kotlin.jvm.internal.i.e(other, "other");
        if (b() - i3 < 0) {
            return false;
        }
        int a3 = M2.b.a(this, 0);
        int i5 = 0;
        int i6 = 0;
        while (i5 < i3) {
            int[] iArr = this.f931f;
            if (a3 == 0) {
                i4 = 0;
            } else {
                i4 = iArr[a3 - 1];
            }
            byte[][] bArr = this.f930e;
            int i7 = iArr[bArr.length + a3];
            int min = Math.min(i3, (iArr[a3] - i4) + i4) - i5;
            if (!other.g(i6, bArr[a3], (i5 - i4) + i7, min)) {
                return false;
            }
            i6 += min;
            i5 += min;
            a3++;
        }
        return true;
    }

    @Override // L2.f
    public final int hashCode() {
        int i3 = this.f912b;
        if (i3 == 0) {
            byte[][] bArr = this.f930e;
            int length = bArr.length;
            int i4 = 0;
            int i5 = 1;
            int i6 = 0;
            while (i4 < length) {
                int[] iArr = this.f931f;
                int i7 = iArr[length + i4];
                int i8 = iArr[i4];
                byte[] bArr2 = bArr[i4];
                int i9 = (i8 - i6) + i7;
                while (i7 < i9) {
                    i5 = (i5 * 31) + bArr2[i7];
                    i7++;
                }
                i4++;
                i6 = i8;
            }
            this.f912b = i5;
            return i5;
        }
        return i3;
    }

    @Override // L2.f
    public final f i() {
        return new f(j()).i();
    }

    @Override // L2.f
    public final byte[] j() {
        byte[] bArr = new byte[b()];
        byte[][] bArr2 = this.f930e;
        int length = bArr2.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < length) {
            int[] iArr = this.f931f;
            int i6 = iArr[length + i3];
            int i7 = iArr[i3];
            int i8 = i7 - i4;
            AbstractC0603f.N(bArr2[i3], i5, bArr, i6, i6 + i8);
            i5 += i8;
            i3++;
            i4 = i7;
        }
        return bArr;
    }

    @Override // L2.f
    public final void l(d buffer, int i3) {
        int i4;
        kotlin.jvm.internal.i.e(buffer, "buffer");
        int a3 = M2.b.a(this, 0);
        int i5 = 0;
        while (i5 < i3) {
            int[] iArr = this.f931f;
            if (a3 == 0) {
                i4 = 0;
            } else {
                i4 = iArr[a3 - 1];
            }
            byte[][] bArr = this.f930e;
            int i6 = iArr[bArr.length + a3];
            int min = Math.min(i3, (iArr[a3] - i4) + i4) - i5;
            int i7 = (i5 - i4) + i6;
            j jVar = new j(bArr[a3], i7, i7 + min, true);
            j jVar2 = buffer.f909a;
            if (jVar2 == null) {
                jVar.f926g = jVar;
                jVar.f925f = jVar;
                buffer.f909a = jVar;
            } else {
                j jVar3 = jVar2.f926g;
                kotlin.jvm.internal.i.b(jVar3);
                jVar3.b(jVar);
            }
            i5 += min;
            a3++;
        }
        buffer.f910b += i3;
    }

    @Override // L2.f
    public final String toString() {
        return new f(j()).toString();
    }
}
