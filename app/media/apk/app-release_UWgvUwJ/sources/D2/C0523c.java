package d2;

import a2.C0305t0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
/* renamed from: d2.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0523c {

    /* renamed from: b  reason: collision with root package name */
    public final L2.i f4699b;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f4698a = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public C0522b[] f4701e = new C0522b[8];

    /* renamed from: f  reason: collision with root package name */
    public int f4702f = 7;

    /* renamed from: g  reason: collision with root package name */
    public int f4703g = 0;

    /* renamed from: h  reason: collision with root package name */
    public int f4704h = 0;

    /* renamed from: c  reason: collision with root package name */
    public int f4700c = 4096;
    public int d = 4096;

    public C0523c(C0526f c0526f) {
        this.f4699b = new L2.i(c0526f);
    }

    public final int a(int i3) {
        int i4;
        int i5 = 0;
        if (i3 > 0) {
            int length = this.f4701e.length;
            while (true) {
                length--;
                i4 = this.f4702f;
                if (length < i4 || i3 <= 0) {
                    break;
                }
                int i6 = this.f4701e[length].f4697c;
                i3 -= i6;
                this.f4704h -= i6;
                this.f4703g--;
                i5++;
            }
            C0522b[] c0522bArr = this.f4701e;
            System.arraycopy(c0522bArr, i4 + 1, c0522bArr, i4 + 1 + i5, this.f4703g);
            this.f4702f += i5;
        }
        return i5;
    }

    public final L2.f b(int i3) {
        if (i3 >= 0) {
            C0522b[] c0522bArr = AbstractC0525e.f4710b;
            if (i3 <= c0522bArr.length - 1) {
                return c0522bArr[i3].f4695a;
            }
        }
        int length = this.f4702f + 1 + (i3 - AbstractC0525e.f4710b.length);
        if (length >= 0) {
            C0522b[] c0522bArr2 = this.f4701e;
            if (length < c0522bArr2.length) {
                return c0522bArr2[length].f4695a;
            }
        }
        throw new IOException("Header index too large " + (i3 + 1));
    }

    public final void c(C0522b c0522b) {
        this.f4698a.add(c0522b);
        int i3 = this.d;
        int i4 = c0522b.f4697c;
        if (i4 > i3) {
            Arrays.fill(this.f4701e, (Object) null);
            this.f4702f = this.f4701e.length - 1;
            this.f4703g = 0;
            this.f4704h = 0;
            return;
        }
        a((this.f4704h + i4) - i3);
        int i5 = this.f4703g + 1;
        C0522b[] c0522bArr = this.f4701e;
        if (i5 > c0522bArr.length) {
            C0522b[] c0522bArr2 = new C0522b[c0522bArr.length * 2];
            System.arraycopy(c0522bArr, 0, c0522bArr2, c0522bArr.length, c0522bArr.length);
            this.f4702f = this.f4701e.length - 1;
            this.f4701e = c0522bArr2;
        }
        int i6 = this.f4702f;
        this.f4702f = i6 - 1;
        this.f4701e[i6] = c0522b;
        this.f4703g++;
        this.f4704h += i4;
    }

    public final L2.f d() {
        boolean z3;
        int i3;
        L2.i iVar = this.f4699b;
        byte a3 = iVar.a();
        int i4 = a3 & 255;
        if ((a3 & 128) == 128) {
            z3 = true;
        } else {
            z3 = false;
        }
        int e3 = e(i4, 127);
        if (z3) {
            C0531k c0531k = C0531k.d;
            long j3 = e3;
            iVar.f(j3);
            byte[] g3 = iVar.f919b.g(j3);
            c0531k.getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C0305t0 c0305t0 = c0531k.f4731a;
            C0305t0 c0305t02 = c0305t0;
            int i5 = 0;
            int i6 = 0;
            for (byte b3 : g3) {
                i5 = (i5 << 8) | (b3 & 255);
                i6 += 8;
                while (i6 >= 8) {
                    c0305t02 = ((C0305t0[]) c0305t02.f3273a)[(i5 >>> (i6 - 8)) & 255];
                    if (((C0305t0[]) c0305t02.f3273a) == null) {
                        byteArrayOutputStream.write(c0305t02.f3274b);
                        i6 -= c0305t02.f3275c;
                        c0305t02 = c0305t0;
                    } else {
                        i6 -= 8;
                    }
                }
            }
            while (i6 > 0) {
                C0305t0 c0305t03 = ((C0305t0[]) c0305t02.f3273a)[(i5 << (8 - i6)) & 255];
                if (((C0305t0[]) c0305t03.f3273a) != null || (i3 = c0305t03.f3275c) > i6) {
                    break;
                }
                byteArrayOutputStream.write(c0305t03.f3274b);
                i6 -= i3;
                c0305t02 = c0305t0;
            }
            return L2.f.f(byteArrayOutputStream.toByteArray());
        }
        return iVar.d(e3);
    }

    public final int e(int i3, int i4) {
        int i5 = i3 & i4;
        if (i5 < i4) {
            return i5;
        }
        int i6 = 0;
        while (true) {
            byte a3 = this.f4699b.a();
            int i7 = a3 & 255;
            if ((a3 & 128) != 0) {
                i4 += (a3 & Byte.MAX_VALUE) << i6;
                i6 += 7;
            } else {
                return i4 + (i7 << i6);
            }
        }
    }
}
