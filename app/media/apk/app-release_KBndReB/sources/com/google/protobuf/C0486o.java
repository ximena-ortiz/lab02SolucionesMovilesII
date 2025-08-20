package com.google.protobuf;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
/* renamed from: com.google.protobuf.o  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0486o extends F2.a {
    public final Iterator d;

    /* renamed from: g  reason: collision with root package name */
    public ByteBuffer f4539g;

    /* renamed from: h  reason: collision with root package name */
    public int f4540h;

    /* renamed from: i  reason: collision with root package name */
    public int f4541i;

    /* renamed from: k  reason: collision with root package name */
    public int f4543k;

    /* renamed from: m  reason: collision with root package name */
    public long f4545m;

    /* renamed from: n  reason: collision with root package name */
    public long f4546n;

    /* renamed from: o  reason: collision with root package name */
    public long f4547o;

    /* renamed from: j  reason: collision with root package name */
    public int f4542j = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;

    /* renamed from: l  reason: collision with root package name */
    public int f4544l = 0;

    public C0486o(int i3, ArrayList arrayList) {
        this.f4540h = i3;
        this.d = arrayList.iterator();
        if (i3 == 0) {
            this.f4539g = O.f4435c;
            this.f4545m = 0L;
            this.f4546n = 0L;
            this.f4547o = 0L;
            return;
        }
        P();
    }

    @Override // F2.a
    public final int A() {
        if (g()) {
            this.f4543k = 0;
            return 0;
        }
        int K3 = K();
        this.f4543k = K3;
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
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 == 4) {
                            return false;
                        }
                        if (i4 == 5) {
                            O(4);
                            return true;
                        }
                        throw Q.d();
                    }
                    E();
                    b(((i3 >>> 3) << 3) | 4);
                    return true;
                }
                O(K());
                return true;
            }
            O(8);
            return true;
        }
        for (int i5 = 0; i5 < 10; i5++) {
            if (G() >= 0) {
                return true;
            }
        }
        throw Q.e();
    }

    public final long F() {
        return this.f4547o - this.f4545m;
    }

    public final byte G() {
        if (F() == 0) {
            if (this.d.hasNext()) {
                P();
            } else {
                throw Q.h();
            }
        }
        long j3 = this.f4545m;
        this.f4545m = 1 + j3;
        return Q0.f4440c.e(j3);
    }

    public final void H(byte[] bArr, int i3) {
        if (i3 >= 0 && i3 <= N()) {
            int i4 = i3;
            while (i4 > 0) {
                if (F() == 0) {
                    if (this.d.hasNext()) {
                        P();
                    } else {
                        throw Q.h();
                    }
                }
                int min = Math.min(i4, (int) F());
                long j3 = min;
                Q0.f4440c.c(this.f4545m, bArr, i3 - i4, j3);
                i4 -= min;
                this.f4545m += j3;
            }
        } else if (i3 <= 0) {
            if (i3 == 0) {
                return;
            }
            throw Q.f();
        } else {
            throw Q.h();
        }
    }

    public final int I() {
        if (F() >= 4) {
            long j3 = this.f4545m;
            this.f4545m = 4 + j3;
            P0 p02 = Q0.f4440c;
            return ((p02.e(j3 + 3) & 255) << 24) | (p02.e(j3) & 255) | ((p02.e(1 + j3) & 255) << 8) | ((p02.e(2 + j3) & 255) << 16);
        }
        return (G() & 255) | ((G() & 255) << 8) | ((G() & 255) << 16) | ((G() & 255) << 24);
    }

    public final long J() {
        long G3;
        byte G4;
        if (F() >= 8) {
            long j3 = this.f4545m;
            this.f4545m = 8 + j3;
            P0 p02 = Q0.f4440c;
            G3 = (p02.e(j3) & 255) | ((p02.e(j3 + 1) & 255) << 8) | ((p02.e(2 + j3) & 255) << 16) | ((p02.e(3 + j3) & 255) << 24) | ((p02.e(4 + j3) & 255) << 32) | ((p02.e(5 + j3) & 255) << 40) | ((p02.e(6 + j3) & 255) << 48);
            G4 = p02.e(j3 + 7);
        } else {
            G3 = (G() & 255) | ((G() & 255) << 8) | ((G() & 255) << 16) | ((G() & 255) << 24) | ((G() & 255) << 32) | ((G() & 255) << 40) | ((G() & 255) << 48);
            G4 = G();
        }
        return ((G4 & 255) << 56) | G3;
    }

    public final int K() {
        int i3;
        long j3 = this.f4545m;
        if (this.f4547o != j3) {
            long j4 = j3 + 1;
            P0 p02 = Q0.f4440c;
            byte e3 = p02.e(j3);
            if (e3 >= 0) {
                this.f4545m++;
                return e3;
            } else if (this.f4547o - this.f4545m >= 10) {
                long j5 = 2 + j3;
                int e4 = (p02.e(j4) << 7) ^ e3;
                if (e4 < 0) {
                    i3 = e4 ^ (-128);
                } else {
                    long j6 = 3 + j3;
                    int e5 = (p02.e(j5) << 14) ^ e4;
                    if (e5 >= 0) {
                        i3 = e5 ^ 16256;
                    } else {
                        long j7 = 4 + j3;
                        int e6 = e5 ^ (p02.e(j6) << 21);
                        if (e6 < 0) {
                            i3 = (-2080896) ^ e6;
                        } else {
                            j6 = 5 + j3;
                            byte e7 = p02.e(j7);
                            int i4 = (e6 ^ (e7 << 28)) ^ 266354560;
                            if (e7 < 0) {
                                j7 = 6 + j3;
                                if (p02.e(j6) < 0) {
                                    j6 = 7 + j3;
                                    if (p02.e(j7) < 0) {
                                        j7 = 8 + j3;
                                        if (p02.e(j6) < 0) {
                                            j6 = 9 + j3;
                                            if (p02.e(j7) < 0) {
                                                long j8 = j3 + 10;
                                                if (p02.e(j6) >= 0) {
                                                    i3 = i4;
                                                    j5 = j8;
                                                }
                                            }
                                        }
                                    }
                                }
                                i3 = i4;
                            }
                            i3 = i4;
                        }
                        j5 = j7;
                    }
                    j5 = j6;
                }
                this.f4545m = j5;
                return i3;
            }
        }
        return (int) M();
    }

    public final long L() {
        long j3;
        long j4;
        long j5;
        long j6 = this.f4545m;
        if (this.f4547o != j6) {
            long j7 = j6 + 1;
            P0 p02 = Q0.f4440c;
            byte e3 = p02.e(j6);
            if (e3 >= 0) {
                this.f4545m++;
                return e3;
            } else if (this.f4547o - this.f4545m >= 10) {
                long j8 = 2 + j6;
                int e4 = (p02.e(j7) << 7) ^ e3;
                if (e4 < 0) {
                    j3 = e4 ^ (-128);
                } else {
                    long j9 = 3 + j6;
                    int e5 = (p02.e(j8) << 14) ^ e4;
                    if (e5 >= 0) {
                        j3 = e5 ^ 16256;
                    } else {
                        long j10 = 4 + j6;
                        int e6 = e5 ^ (p02.e(j9) << 21);
                        if (e6 < 0) {
                            j3 = (-2080896) ^ e6;
                            j8 = j10;
                        } else {
                            long j11 = 5 + j6;
                            long e7 = (p02.e(j10) << 28) ^ e6;
                            if (e7 >= 0) {
                                j5 = 266354560;
                            } else {
                                j9 = 6 + j6;
                                long e8 = e7 ^ (p02.e(j11) << 35);
                                if (e8 < 0) {
                                    j4 = -34093383808L;
                                } else {
                                    j11 = 7 + j6;
                                    e7 = e8 ^ (p02.e(j9) << 42);
                                    if (e7 >= 0) {
                                        j5 = 4363953127296L;
                                    } else {
                                        j9 = 8 + j6;
                                        e8 = e7 ^ (p02.e(j11) << 49);
                                        if (e8 < 0) {
                                            j4 = -558586000294016L;
                                        } else {
                                            j11 = 9 + j6;
                                            long e9 = (e8 ^ (p02.e(j9) << 56)) ^ 71499008037633920L;
                                            if (e9 < 0) {
                                                long j12 = j6 + 10;
                                                if (p02.e(j11) >= 0) {
                                                    j3 = e9;
                                                    j8 = j12;
                                                }
                                            } else {
                                                j3 = e9;
                                                j8 = j11;
                                            }
                                        }
                                    }
                                }
                                j3 = j4 ^ e8;
                            }
                            j3 = j5 ^ e7;
                            j8 = j11;
                        }
                    }
                    j8 = j9;
                }
                this.f4545m = j8;
                return j3;
            }
        }
        return M();
    }

    public final long M() {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            byte G3 = G();
            j3 |= (G3 & Byte.MAX_VALUE) << i3;
            if ((G3 & 128) == 0) {
                return j3;
            }
        }
        throw Q.e();
    }

    public final int N() {
        return (int) (((this.f4540h - this.f4544l) - this.f4545m) + this.f4546n);
    }

    public final void O(int i3) {
        if (i3 >= 0 && i3 <= ((this.f4540h - this.f4544l) - this.f4545m) + this.f4546n) {
            while (i3 > 0) {
                if (F() == 0) {
                    if (this.d.hasNext()) {
                        P();
                    } else {
                        throw Q.h();
                    }
                }
                int min = Math.min(i3, (int) F());
                i3 -= min;
                this.f4545m += min;
            }
        } else if (i3 < 0) {
            throw Q.f();
        } else {
            throw Q.h();
        }
    }

    public final void P() {
        ByteBuffer byteBuffer = (ByteBuffer) this.d.next();
        this.f4539g = byteBuffer;
        this.f4544l += (int) (this.f4545m - this.f4546n);
        long position = byteBuffer.position();
        this.f4545m = position;
        this.f4546n = position;
        this.f4547o = this.f4539g.limit();
        long j3 = Q0.f4440c.j(this.f4539g, Q0.f4443g);
        this.f4545m += j3;
        this.f4546n += j3;
        this.f4547o += j3;
    }

    @Override // F2.a
    public final void b(int i3) {
        if (this.f4543k == i3) {
            return;
        }
        throw Q.a();
    }

    @Override // F2.a
    public final int f() {
        return (int) ((this.f4544l + this.f4545m) - this.f4546n);
    }

    @Override // F2.a
    public final boolean g() {
        if ((this.f4544l + this.f4545m) - this.f4546n == this.f4540h) {
            return true;
        }
        return false;
    }

    @Override // F2.a
    public final void i(int i3) {
        this.f4542j = i3;
        int i4 = this.f4540h + this.f4541i;
        this.f4540h = i4;
        if (i4 > i3) {
            int i5 = i4 - i3;
            this.f4541i = i5;
            this.f4540h = i4 - i5;
            return;
        }
        this.f4541i = 0;
    }

    @Override // F2.a
    public final int k(int i3) {
        if (i3 >= 0) {
            int f3 = f() + i3;
            int i4 = this.f4542j;
            if (f3 <= i4) {
                this.f4542j = f3;
                int i5 = this.f4540h + this.f4541i;
                this.f4540h = i5;
                if (i5 > f3) {
                    int i6 = i5 - f3;
                    this.f4541i = i6;
                    this.f4540h = i5 - i6;
                } else {
                    this.f4541i = 0;
                }
                return i4;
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
        if (K3 > 0) {
            long j3 = K3;
            long j4 = this.f4547o;
            long j5 = this.f4545m;
            if (j3 <= j4 - j5) {
                byte[] bArr = new byte[K3];
                Q0.f4440c.c(j5, bArr, 0L, j3);
                this.f4545m += j3;
                C0480l c0480l = AbstractC0482m.f4525b;
                return new C0480l(bArr);
            }
        }
        if (K3 > 0 && K3 <= N()) {
            byte[] bArr2 = new byte[K3];
            H(bArr2, K3);
            C0480l c0480l2 = AbstractC0482m.f4525b;
            return new C0480l(bArr2);
        } else if (K3 == 0) {
            return AbstractC0482m.f4525b;
        } else {
            if (K3 < 0) {
                throw Q.f();
            }
            throw Q.h();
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
        if (K3 > 0) {
            long j3 = K3;
            long j4 = this.f4547o;
            long j5 = this.f4545m;
            if (j3 <= j4 - j5) {
                byte[] bArr = new byte[K3];
                Q0.f4440c.c(j5, bArr, 0L, j3);
                String str = new String(bArr, O.f4433a);
                this.f4545m += j3;
                return str;
            }
        }
        if (K3 > 0 && K3 <= N()) {
            byte[] bArr2 = new byte[K3];
            H(bArr2, K3);
            return new String(bArr2, O.f4433a);
        } else if (K3 == 0) {
            return "";
        } else {
            if (K3 < 0) {
                throw Q.f();
            }
            throw Q.h();
        }
    }

    @Override // F2.a
    public final String z() {
        int K3 = K();
        if (K3 > 0) {
            long j3 = K3;
            long j4 = this.f4547o;
            long j5 = this.f4545m;
            if (j3 <= j4 - j5) {
                String b3 = T0.b((int) (j5 - this.f4546n), this.f4539g, K3);
                this.f4545m += j3;
                return b3;
            }
        }
        if (K3 >= 0 && K3 <= N()) {
            byte[] bArr = new byte[K3];
            H(bArr, K3);
            return T0.f4464a.H(bArr, 0, K3);
        } else if (K3 == 0) {
            return "";
        } else {
            if (K3 <= 0) {
                throw Q.f();
            }
            throw Q.h();
        }
    }
}
