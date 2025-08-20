package com.google.protobuf;

import java.util.Arrays;
/* renamed from: com.google.protobuf.n  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0484n extends F2.a {
    public final byte[] d;

    /* renamed from: g  reason: collision with root package name */
    public int f4530g;

    /* renamed from: h  reason: collision with root package name */
    public int f4531h;

    /* renamed from: i  reason: collision with root package name */
    public int f4532i;

    /* renamed from: j  reason: collision with root package name */
    public final int f4533j;

    /* renamed from: k  reason: collision with root package name */
    public int f4534k;

    /* renamed from: l  reason: collision with root package name */
    public int f4535l = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;

    public C0484n(byte[] bArr, int i3, int i4, boolean z3) {
        this.d = bArr;
        this.f4530g = i4 + i3;
        this.f4532i = i3;
        this.f4533j = i3;
    }

    @Override // F2.a
    public final int A() {
        if (g()) {
            this.f4534k = 0;
            return 0;
        }
        int H2 = H();
        this.f4534k = H2;
        if ((H2 >>> 3) != 0) {
            return H2;
        }
        throw Q.b();
    }

    @Override // F2.a
    public final int B() {
        return H();
    }

    @Override // F2.a
    public final long C() {
        return I();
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
                            L(4);
                            return true;
                        }
                        throw Q.d();
                    }
                    E();
                    b(((i3 >>> 3) << 3) | 4);
                    return true;
                }
                L(H());
                return true;
            }
            L(8);
            return true;
        }
        int i6 = this.f4530g - this.f4532i;
        byte[] bArr = this.d;
        if (i6 >= 10) {
            while (i5 < 10) {
                int i7 = this.f4532i;
                this.f4532i = i7 + 1;
                if (bArr[i7] < 0) {
                    i5++;
                }
            }
            throw Q.e();
        }
        while (i5 < 10) {
            int i8 = this.f4532i;
            if (i8 != this.f4530g) {
                this.f4532i = i8 + 1;
                if (bArr[i8] < 0) {
                    i5++;
                }
            } else {
                throw Q.h();
            }
        }
        throw Q.e();
        return true;
    }

    public final int F() {
        int i3 = this.f4532i;
        if (this.f4530g - i3 >= 4) {
            this.f4532i = i3 + 4;
            byte[] bArr = this.d;
            return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
        }
        throw Q.h();
    }

    public final long G() {
        int i3 = this.f4532i;
        if (this.f4530g - i3 >= 8) {
            this.f4532i = i3 + 8;
            byte[] bArr = this.d;
            return ((bArr[i3 + 7] & 255) << 56) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16) | ((bArr[i3 + 3] & 255) << 24) | ((bArr[i3 + 4] & 255) << 32) | ((bArr[i3 + 5] & 255) << 40) | ((bArr[i3 + 6] & 255) << 48);
        }
        throw Q.h();
    }

    public final int H() {
        int i3;
        int i4 = this.f4532i;
        int i5 = this.f4530g;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.d;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.f4532i = i6;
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
                this.f4532i = i7;
                return i3;
            }
        }
        return (int) J();
    }

    public final long I() {
        long j3;
        long j4;
        long j5;
        long j6;
        int i3 = this.f4532i;
        int i4 = this.f4530g;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.d;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f4532i = i5;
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
                this.f4532i = i6;
                return j3;
            }
        }
        return J();
    }

    public final long J() {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            int i4 = this.f4532i;
            if (i4 != this.f4530g) {
                this.f4532i = i4 + 1;
                byte b3 = this.d[i4];
                j3 |= (b3 & Byte.MAX_VALUE) << i3;
                if ((b3 & 128) == 0) {
                    return j3;
                }
            } else {
                throw Q.h();
            }
        }
        throw Q.e();
    }

    public final void K() {
        int i3 = this.f4530g + this.f4531h;
        this.f4530g = i3;
        int i4 = i3 - this.f4533j;
        int i5 = this.f4535l;
        if (i4 > i5) {
            int i6 = i4 - i5;
            this.f4531h = i6;
            this.f4530g = i3 - i6;
            return;
        }
        this.f4531h = 0;
    }

    public final void L(int i3) {
        if (i3 >= 0) {
            int i4 = this.f4530g;
            int i5 = this.f4532i;
            if (i3 <= i4 - i5) {
                this.f4532i = i5 + i3;
                return;
            }
        }
        if (i3 < 0) {
            throw Q.f();
        }
        throw Q.h();
    }

    @Override // F2.a
    public final void b(int i3) {
        if (this.f4534k == i3) {
            return;
        }
        throw Q.a();
    }

    @Override // F2.a
    public final int f() {
        return this.f4532i - this.f4533j;
    }

    @Override // F2.a
    public final boolean g() {
        if (this.f4532i == this.f4530g) {
            return true;
        }
        return false;
    }

    @Override // F2.a
    public final void i(int i3) {
        this.f4535l = i3;
        K();
    }

    @Override // F2.a
    public final int k(int i3) {
        if (i3 >= 0) {
            int f3 = f() + i3;
            if (f3 >= 0) {
                int i4 = this.f4535l;
                if (f3 <= i4) {
                    this.f4535l = f3;
                    K();
                    return i4;
                }
                throw Q.h();
            }
            throw Q.g();
        }
        throw Q.f();
    }

    @Override // F2.a
    public final boolean l() {
        if (I() != 0) {
            return true;
        }
        return false;
    }

    @Override // F2.a
    public final C0480l m() {
        byte[] bArr;
        int H2 = H();
        byte[] bArr2 = this.d;
        if (H2 > 0) {
            int i3 = this.f4530g;
            int i4 = this.f4532i;
            if (H2 <= i3 - i4) {
                C0480l k3 = AbstractC0482m.k(bArr2, i4, H2);
                this.f4532i += H2;
                return k3;
            }
        }
        if (H2 == 0) {
            return AbstractC0482m.f4525b;
        }
        if (H2 > 0) {
            int i5 = this.f4530g;
            int i6 = this.f4532i;
            if (H2 <= i5 - i6) {
                int i7 = H2 + i6;
                this.f4532i = i7;
                bArr = Arrays.copyOfRange(bArr2, i6, i7);
                C0480l c0480l = AbstractC0482m.f4525b;
                return new C0480l(bArr);
            }
        }
        if (H2 <= 0) {
            if (H2 == 0) {
                bArr = O.f4434b;
                C0480l c0480l2 = AbstractC0482m.f4525b;
                return new C0480l(bArr);
            }
            throw Q.f();
        }
        throw Q.h();
    }

    @Override // F2.a
    public final double n() {
        return Double.longBitsToDouble(G());
    }

    @Override // F2.a
    public final int o() {
        return H();
    }

    @Override // F2.a
    public final int p() {
        return F();
    }

    @Override // F2.a
    public final long q() {
        return G();
    }

    @Override // F2.a
    public final float r() {
        return Float.intBitsToFloat(F());
    }

    @Override // F2.a
    public final int s() {
        return H();
    }

    @Override // F2.a
    public final long t() {
        return I();
    }

    @Override // F2.a
    public final int u() {
        return F();
    }

    @Override // F2.a
    public final long v() {
        return G();
    }

    @Override // F2.a
    public final int w() {
        return F2.a.c(H());
    }

    @Override // F2.a
    public final long x() {
        return F2.a.d(I());
    }

    @Override // F2.a
    public final String y() {
        int H2 = H();
        if (H2 > 0) {
            int i3 = this.f4530g;
            int i4 = this.f4532i;
            if (H2 <= i3 - i4) {
                String str = new String(this.d, i4, H2, O.f4433a);
                this.f4532i += H2;
                return str;
            }
        }
        if (H2 == 0) {
            return "";
        }
        if (H2 < 0) {
            throw Q.f();
        }
        throw Q.h();
    }

    @Override // F2.a
    public final String z() {
        int H2 = H();
        if (H2 > 0) {
            int i3 = this.f4530g;
            int i4 = this.f4532i;
            if (H2 <= i3 - i4) {
                String H3 = T0.f4464a.H(this.d, i4, H2);
                this.f4532i += H2;
                return H3;
            }
        }
        if (H2 == 0) {
            return "";
        }
        if (H2 <= 0) {
            throw Q.f();
        }
        throw Q.h();
    }
}
