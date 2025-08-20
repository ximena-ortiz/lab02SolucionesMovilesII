package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
/* renamed from: com.google.protobuf.p  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0488p extends F2.a {
    public final InputStream d;

    /* renamed from: g  reason: collision with root package name */
    public final byte[] f4548g;

    /* renamed from: h  reason: collision with root package name */
    public int f4549h;

    /* renamed from: i  reason: collision with root package name */
    public int f4550i;

    /* renamed from: j  reason: collision with root package name */
    public int f4551j;

    /* renamed from: k  reason: collision with root package name */
    public int f4552k;

    /* renamed from: l  reason: collision with root package name */
    public int f4553l;

    /* renamed from: m  reason: collision with root package name */
    public int f4554m = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;

    public C0488p(InputStream inputStream) {
        Charset charset = O.f4433a;
        this.d = inputStream;
        this.f4548g = new byte[4096];
        this.f4549h = 0;
        this.f4551j = 0;
        this.f4553l = 0;
    }

    @Override // F2.a
    public final int A() {
        if (g()) {
            this.f4552k = 0;
            return 0;
        }
        int K3 = K();
        this.f4552k = K3;
        if ((K3 >>> 3) != 0) {
            return K3;
        }
        throw Q.b();
    }

    @Override // F2.a
    public final int B() {
        return K();
    }

    @Override // F2.a
    public final long C() {
        return L();
    }

    @Override // F2.a
    public final boolean D(int i3) {
        int i4 = i3 & 7;
        int i5 = 0;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 == 4) {
                            return false;
                        }
                        if (i4 == 5) {
                            P(4);
                            return true;
                        }
                        throw Q.d();
                    }
                    E();
                    b(((i3 >>> 3) << 3) | 4);
                    return true;
                }
                P(K());
                return true;
            }
            P(8);
            return true;
        }
        int i6 = this.f4549h - this.f4551j;
        byte[] bArr = this.f4548g;
        if (i6 >= 10) {
            while (i5 < 10) {
                int i7 = this.f4551j;
                this.f4551j = i7 + 1;
                if (bArr[i7] < 0) {
                    i5++;
                }
            }
            throw Q.e();
        }
        while (i5 < 10) {
            if (this.f4551j == this.f4549h) {
                O(1);
            }
            int i8 = this.f4551j;
            this.f4551j = i8 + 1;
            if (bArr[i8] < 0) {
                i5++;
            }
        }
        throw Q.e();
        return true;
    }

    public final byte[] F(int i3) {
        byte[] G3 = G(i3);
        if (G3 != null) {
            return G3;
        }
        int i4 = this.f4551j;
        int i5 = this.f4549h;
        int i6 = i5 - i4;
        this.f4553l += i5;
        this.f4551j = 0;
        this.f4549h = 0;
        ArrayList H2 = H(i3 - i6);
        byte[] bArr = new byte[i3];
        System.arraycopy(this.f4548g, i4, bArr, 0, i6);
        Iterator it = H2.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i6, bArr2.length);
            i6 += bArr2.length;
        }
        return bArr;
    }

    public final byte[] G(int i3) {
        if (i3 == 0) {
            return O.f4434b;
        }
        if (i3 >= 0) {
            int i4 = this.f4553l;
            int i5 = this.f4551j;
            int i6 = i4 + i5 + i3;
            if (i6 - com.google.android.gms.common.api.f.API_PRIORITY_OTHER <= 0) {
                int i7 = this.f4554m;
                if (i6 <= i7) {
                    int i8 = this.f4549h - i5;
                    int i9 = i3 - i8;
                    InputStream inputStream = this.d;
                    if (i9 >= 4096) {
                        try {
                            if (i9 > inputStream.available()) {
                                return null;
                            }
                        } catch (Q e3) {
                            e3.f4437a = true;
                            throw e3;
                        }
                    }
                    byte[] bArr = new byte[i3];
                    System.arraycopy(this.f4548g, this.f4551j, bArr, 0, i8);
                    this.f4553l += this.f4549h;
                    this.f4551j = 0;
                    this.f4549h = 0;
                    while (i8 < i3) {
                        try {
                            int read = inputStream.read(bArr, i8, i3 - i8);
                            if (read != -1) {
                                this.f4553l += read;
                                i8 += read;
                            } else {
                                throw Q.h();
                            }
                        } catch (Q e4) {
                            e4.f4437a = true;
                            throw e4;
                        }
                    }
                    return bArr;
                }
                P((i7 - i4) - i5);
                throw Q.h();
            }
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        throw Q.f();
    }

    public final ArrayList H(int i3) {
        ArrayList arrayList = new ArrayList();
        while (i3 > 0) {
            int min = Math.min(i3, 4096);
            byte[] bArr = new byte[min];
            int i4 = 0;
            while (i4 < min) {
                int read = this.d.read(bArr, i4, min - i4);
                if (read != -1) {
                    this.f4553l += read;
                    i4 += read;
                } else {
                    throw Q.h();
                }
            }
            i3 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int I() {
        int i3 = this.f4551j;
        if (this.f4549h - i3 < 4) {
            O(4);
            i3 = this.f4551j;
        }
        this.f4551j = i3 + 4;
        byte[] bArr = this.f4548g;
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    public final long J() {
        int i3 = this.f4551j;
        if (this.f4549h - i3 < 8) {
            O(8);
            i3 = this.f4551j;
        }
        this.f4551j = i3 + 8;
        byte[] bArr = this.f4548g;
        return ((bArr[i3 + 7] & 255) << 56) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16) | ((bArr[i3 + 3] & 255) << 24) | ((bArr[i3 + 4] & 255) << 32) | ((bArr[i3 + 5] & 255) << 40) | ((bArr[i3 + 6] & 255) << 48);
    }

    public final int K() {
        int i3;
        int i4 = this.f4551j;
        int i5 = this.f4549h;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.f4548g;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.f4551j = i6;
                return b3;
            } else if (i5 - i6 >= 9) {
                int i7 = i4 + 2;
                int i8 = (bArr[i6] << 7) ^ b3;
                if (i8 < 0) {
                    i3 = i8 ^ (-128);
                } else {
                    int i9 = i4 + 3;
                    int i10 = (bArr[i7] << 14) ^ i8;
                    if (i10 >= 0) {
                        i3 = i10 ^ 16256;
                    } else {
                        int i11 = i4 + 4;
                        int i12 = i10 ^ (bArr[i9] << 21);
                        if (i12 < 0) {
                            i3 = (-2080896) ^ i12;
                        } else {
                            i9 = i4 + 5;
                            byte b4 = bArr[i11];
                            int i13 = (i12 ^ (b4 << 28)) ^ 266354560;
                            if (b4 < 0) {
                                i11 = i4 + 6;
                                if (bArr[i9] < 0) {
                                    i9 = i4 + 7;
                                    if (bArr[i11] < 0) {
                                        i11 = i4 + 8;
                                        if (bArr[i9] < 0) {
                                            i9 = i4 + 9;
                                            if (bArr[i11] < 0) {
                                                int i14 = i4 + 10;
                                                if (bArr[i9] >= 0) {
                                                    i7 = i14;
                                                    i3 = i13;
                                                }
                                            }
                                        }
                                    }
                                }
                                i3 = i13;
                            }
                            i3 = i13;
                        }
                        i7 = i11;
                    }
                    i7 = i9;
                }
                this.f4551j = i7;
                return i3;
            }
        }
        return (int) M();
    }

    public final long L() {
        long j3;
        long j4;
        long j5;
        long j6;
        int i3 = this.f4551j;
        int i4 = this.f4549h;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.f4548g;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f4551j = i5;
                return b3;
            } else if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                int i7 = (bArr[i5] << 7) ^ b3;
                if (i7 < 0) {
                    j3 = i7 ^ (-128);
                } else {
                    int i8 = i3 + 3;
                    int i9 = (bArr[i6] << 14) ^ i7;
                    if (i9 >= 0) {
                        j3 = i9 ^ 16256;
                        i6 = i8;
                    } else {
                        int i10 = i3 + 4;
                        int i11 = i9 ^ (bArr[i8] << 21);
                        if (i11 < 0) {
                            j6 = (-2080896) ^ i11;
                        } else {
                            long j7 = i11;
                            i6 = i3 + 5;
                            long j8 = j7 ^ (bArr[i10] << 28);
                            if (j8 >= 0) {
                                j5 = 266354560;
                            } else {
                                i10 = i3 + 6;
                                long j9 = j8 ^ (bArr[i6] << 35);
                                if (j9 < 0) {
                                    j4 = -34093383808L;
                                } else {
                                    i6 = i3 + 7;
                                    j8 = j9 ^ (bArr[i10] << 42);
                                    if (j8 >= 0) {
                                        j5 = 4363953127296L;
                                    } else {
                                        i10 = i3 + 8;
                                        j9 = j8 ^ (bArr[i6] << 49);
                                        if (j9 < 0) {
                                            j4 = -558586000294016L;
                                        } else {
                                            i6 = i3 + 9;
                                            long j10 = (j9 ^ (bArr[i10] << 56)) ^ 71499008037633920L;
                                            if (j10 < 0) {
                                                int i12 = i3 + 10;
                                                if (bArr[i6] >= 0) {
                                                    i6 = i12;
                                                }
                                            }
                                            j3 = j10;
                                        }
                                    }
                                }
                                j6 = j4 ^ j9;
                            }
                            j3 = j5 ^ j8;
                        }
                        i6 = i10;
                        j3 = j6;
                    }
                }
                this.f4551j = i6;
                return j3;
            }
        }
        return M();
    }

    public final long M() {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            if (this.f4551j == this.f4549h) {
                O(1);
            }
            int i4 = this.f4551j;
            this.f4551j = i4 + 1;
            byte b3 = this.f4548g[i4];
            j3 |= (b3 & Byte.MAX_VALUE) << i3;
            if ((b3 & 128) == 0) {
                return j3;
            }
        }
        throw Q.e();
    }

    public final void N() {
        int i3 = this.f4549h + this.f4550i;
        this.f4549h = i3;
        int i4 = this.f4553l + i3;
        int i5 = this.f4554m;
        if (i4 > i5) {
            int i6 = i4 - i5;
            this.f4550i = i6;
            this.f4549h = i3 - i6;
            return;
        }
        this.f4550i = 0;
    }

    public final void O(int i3) {
        if (!Q(i3)) {
            if (i3 > (com.google.android.gms.common.api.f.API_PRIORITY_OTHER - this.f4553l) - this.f4551j) {
                throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            throw Q.h();
        }
    }

    public final void P(int i3) {
        int i4 = this.f4549h;
        int i5 = this.f4551j;
        if (i3 <= i4 - i5 && i3 >= 0) {
            this.f4551j = i5 + i3;
            return;
        }
        InputStream inputStream = this.d;
        if (i3 >= 0) {
            int i6 = this.f4553l;
            int i7 = i6 + i5;
            int i8 = i7 + i3;
            int i9 = this.f4554m;
            if (i8 <= i9) {
                this.f4553l = i7;
                int i10 = i4 - i5;
                this.f4549h = 0;
                this.f4551j = 0;
                while (i10 < i3) {
                    long j3 = i3 - i10;
                    try {
                        try {
                            long skip = inputStream.skip(j3);
                            int i11 = (skip > 0L ? 1 : (skip == 0L ? 0 : -1));
                            if (i11 >= 0 && skip <= j3) {
                                if (i11 == 0) {
                                    break;
                                }
                                i10 += (int) skip;
                            } else {
                                throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                            }
                        } catch (Q e3) {
                            e3.f4437a = true;
                            throw e3;
                        }
                    } catch (Throwable th) {
                        this.f4553l += i10;
                        N();
                        throw th;
                    }
                }
                this.f4553l += i10;
                N();
                if (i10 < i3) {
                    int i12 = this.f4549h;
                    int i13 = i12 - this.f4551j;
                    this.f4551j = i12;
                    O(1);
                    while (true) {
                        int i14 = i3 - i13;
                        int i15 = this.f4549h;
                        if (i14 > i15) {
                            i13 += i15;
                            this.f4551j = i15;
                            O(1);
                        } else {
                            this.f4551j = i14;
                            return;
                        }
                    }
                }
            } else {
                P((i9 - i6) - i5);
                throw Q.h();
            }
        } else {
            throw Q.f();
        }
    }

    public final boolean Q(int i3) {
        InputStream inputStream;
        int i4 = this.f4551j;
        int i5 = i4 + i3;
        int i6 = this.f4549h;
        if (i5 > i6) {
            int i7 = this.f4553l;
            if (i3 > (com.google.android.gms.common.api.f.API_PRIORITY_OTHER - i7) - i4 || i7 + i4 + i3 > this.f4554m) {
                return false;
            }
            byte[] bArr = this.f4548g;
            if (i4 > 0) {
                if (i6 > i4) {
                    System.arraycopy(bArr, i4, bArr, 0, i6 - i4);
                }
                this.f4553l += i4;
                this.f4549h -= i4;
                this.f4551j = 0;
            }
            int i8 = this.f4549h;
            int min = Math.min(bArr.length - i8, (com.google.android.gms.common.api.f.API_PRIORITY_OTHER - this.f4553l) - i8);
            try {
                int read = this.d.read(bArr, i8, min);
                if (read != 0 && read >= -1 && read <= bArr.length) {
                    if (read <= 0) {
                        return false;
                    }
                    this.f4549h += read;
                    N();
                    if (this.f4549h >= i3) {
                        return true;
                    }
                    return Q(i3);
                }
                throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
            } catch (Q e3) {
                e3.f4437a = true;
                throw e3;
            }
        }
        throw new IllegalStateException(W0.z.e("refillBuffer() called when ", i3, " bytes were already available in buffer"));
    }

    @Override // F2.a
    public final void b(int i3) {
        if (this.f4552k == i3) {
            return;
        }
        throw Q.a();
    }

    @Override // F2.a
    public final int f() {
        return this.f4553l + this.f4551j;
    }

    @Override // F2.a
    public final boolean g() {
        if (this.f4551j == this.f4549h && !Q(1)) {
            return true;
        }
        return false;
    }

    @Override // F2.a
    public final void i(int i3) {
        this.f4554m = i3;
        N();
    }

    @Override // F2.a
    public final int k(int i3) {
        if (i3 >= 0) {
            int i4 = this.f4553l + this.f4551j + i3;
            int i5 = this.f4554m;
            if (i4 <= i5) {
                this.f4554m = i4;
                N();
                return i5;
            }
            throw Q.h();
        }
        throw Q.f();
    }

    @Override // F2.a
    public final boolean l() {
        if (L() != 0) {
            return true;
        }
        return false;
    }

    @Override // F2.a
    public final C0480l m() {
        int K3 = K();
        int i3 = this.f4549h;
        int i4 = this.f4551j;
        int i5 = i3 - i4;
        byte[] bArr = this.f4548g;
        if (K3 <= i5 && K3 > 0) {
            C0480l k3 = AbstractC0482m.k(bArr, i4, K3);
            this.f4551j += K3;
            return k3;
        } else if (K3 == 0) {
            return AbstractC0482m.f4525b;
        } else {
            if (K3 >= 0) {
                byte[] G3 = G(K3);
                if (G3 != null) {
                    return AbstractC0482m.k(G3, 0, G3.length);
                }
                int i6 = this.f4551j;
                int i7 = this.f4549h;
                int i8 = i7 - i6;
                this.f4553l += i7;
                this.f4551j = 0;
                this.f4549h = 0;
                ArrayList H2 = H(K3 - i8);
                byte[] bArr2 = new byte[K3];
                System.arraycopy(bArr, i6, bArr2, 0, i8);
                Iterator it = H2.iterator();
                while (it.hasNext()) {
                    byte[] bArr3 = (byte[]) it.next();
                    System.arraycopy(bArr3, 0, bArr2, i8, bArr3.length);
                    i8 += bArr3.length;
                }
                C0480l c0480l = AbstractC0482m.f4525b;
                return new C0480l(bArr2);
            }
            throw Q.f();
        }
    }

    @Override // F2.a
    public final double n() {
        return Double.longBitsToDouble(J());
    }

    @Override // F2.a
    public final int o() {
        return K();
    }

    @Override // F2.a
    public final int p() {
        return I();
    }

    @Override // F2.a
    public final long q() {
        return J();
    }

    @Override // F2.a
    public final float r() {
        return Float.intBitsToFloat(I());
    }

    @Override // F2.a
    public final int s() {
        return K();
    }

    @Override // F2.a
    public final long t() {
        return L();
    }

    @Override // F2.a
    public final int u() {
        return I();
    }

    @Override // F2.a
    public final long v() {
        return J();
    }

    @Override // F2.a
    public final int w() {
        return F2.a.c(K());
    }

    @Override // F2.a
    public final long x() {
        return F2.a.d(L());
    }

    @Override // F2.a
    public final String y() {
        int K3 = K();
        byte[] bArr = this.f4548g;
        if (K3 > 0) {
            int i3 = this.f4549h;
            int i4 = this.f4551j;
            if (K3 <= i3 - i4) {
                String str = new String(bArr, i4, K3, O.f4433a);
                this.f4551j += K3;
                return str;
            }
        }
        if (K3 == 0) {
            return "";
        }
        if (K3 >= 0) {
            if (K3 <= this.f4549h) {
                O(K3);
                String str2 = new String(bArr, this.f4551j, K3, O.f4433a);
                this.f4551j += K3;
                return str2;
            }
            return new String(F(K3), O.f4433a);
        }
        throw Q.f();
    }

    @Override // F2.a
    public final String z() {
        int K3 = K();
        int i3 = this.f4551j;
        int i4 = this.f4549h;
        int i5 = i4 - i3;
        byte[] bArr = this.f4548g;
        if (K3 <= i5 && K3 > 0) {
            this.f4551j = i3 + K3;
        } else if (K3 == 0) {
            return "";
        } else {
            if (K3 >= 0) {
                i3 = 0;
                if (K3 <= i4) {
                    O(K3);
                    this.f4551j = K3;
                } else {
                    bArr = F(K3);
                }
            } else {
                throw Q.f();
            }
        }
        return T0.f4464a.H(bArr, i3, K3);
    }
}
