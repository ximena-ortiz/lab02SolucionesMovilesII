package com.google.protobuf;

import java.io.OutputStream;
/* renamed from: com.google.protobuf.t  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0495t extends AbstractC0497u {

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f4569f;

    /* renamed from: g  reason: collision with root package name */
    public final int f4570g;

    /* renamed from: h  reason: collision with root package name */
    public int f4571h;

    /* renamed from: i  reason: collision with root package name */
    public final OutputStream f4572i;

    public C0495t(OutputStream outputStream, int i3) {
        if (i3 >= 0) {
            int max = Math.max(i3, 20);
            this.f4569f = new byte[max];
            this.f4570g = max;
            if (outputStream != null) {
                this.f4572i = outputStream;
                return;
            }
            throw new NullPointerException("out");
        }
        throw new IllegalArgumentException("bufferSize must be >= 0");
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void A0(int i3, int i4) {
        V0(14);
        R0(i3, 5);
        P0(i4);
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void B0(int i3) {
        V0(4);
        P0(i3);
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void C0(int i3, long j3) {
        V0(18);
        R0(i3, 1);
        Q0(j3);
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void D0(long j3) {
        V0(8);
        Q0(j3);
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void E0(int i3, int i4) {
        V0(20);
        R0(i3, 0);
        if (i4 >= 0) {
            S0(i4);
        } else {
            T0(i4);
        }
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void F0(int i3) {
        if (i3 >= 0) {
            M0(i3);
        } else {
            O0(i3);
        }
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void G0(int i3, AbstractC0458a abstractC0458a, InterfaceC0500v0 interfaceC0500v0) {
        K0(i3, 2);
        M0(abstractC0458a.c(interfaceC0500v0));
        interfaceC0500v0.d(abstractC0458a, this.f4576c);
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void H0(AbstractC0458a abstractC0458a) {
        M0(((G) abstractC0458a).c(null));
        abstractC0458a.e(this);
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void I0(int i3, String str) {
        K0(i3, 2);
        J0(str);
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void J0(String str) {
        try {
            int length = str.length() * 3;
            int r02 = AbstractC0497u.r0(length);
            int i3 = r02 + length;
            int i4 = this.f4570g;
            if (i3 > i4) {
                byte[] bArr = new byte[length];
                int P2 = T0.f4464a.P(str, bArr, 0, length);
                M0(P2);
                W0(bArr, 0, P2);
                return;
            }
            if (i3 > i4 - this.f4571h) {
                U0();
            }
            int r03 = AbstractC0497u.r0(str.length());
            int i5 = this.f4571h;
            byte[] bArr2 = this.f4569f;
            try {
                if (r03 == r02) {
                    int i6 = i5 + r03;
                    this.f4571h = i6;
                    int P3 = T0.f4464a.P(str, bArr2, i6, i4 - i6);
                    this.f4571h = i5;
                    S0((P3 - i5) - r03);
                    this.f4571h = P3;
                } else {
                    int c3 = T0.c(str);
                    S0(c3);
                    this.f4571h = T0.f4464a.P(str, bArr2, this.f4571h, c3);
                }
            } catch (S0 e3) {
                this.f4571h = i5;
                throw e3;
            } catch (ArrayIndexOutOfBoundsException e4) {
                throw new C0493s(e4);
            }
        } catch (S0 e5) {
            u0(str, e5);
        }
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void K0(int i3, int i4) {
        M0((i3 << 3) | i4);
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void L0(int i3, int i4) {
        V0(20);
        R0(i3, 0);
        S0(i4);
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void M0(int i3) {
        V0(5);
        S0(i3);
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void N0(int i3, long j3) {
        V0(20);
        R0(i3, 0);
        T0(j3);
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void O0(long j3) {
        V0(10);
        T0(j3);
    }

    public final void P0(int i3) {
        int i4 = this.f4571h;
        int i5 = i4 + 1;
        this.f4571h = i5;
        byte[] bArr = this.f4569f;
        bArr[i4] = (byte) (i3 & 255);
        int i6 = i4 + 2;
        this.f4571h = i6;
        bArr[i5] = (byte) ((i3 >> 8) & 255);
        int i7 = i4 + 3;
        this.f4571h = i7;
        bArr[i6] = (byte) ((i3 >> 16) & 255);
        this.f4571h = i4 + 4;
        bArr[i7] = (byte) ((i3 >> 24) & 255);
    }

    public final void Q0(long j3) {
        int i3 = this.f4571h;
        int i4 = i3 + 1;
        this.f4571h = i4;
        byte[] bArr = this.f4569f;
        bArr[i3] = (byte) (j3 & 255);
        int i5 = i3 + 2;
        this.f4571h = i5;
        bArr[i4] = (byte) ((j3 >> 8) & 255);
        int i6 = i3 + 3;
        this.f4571h = i6;
        bArr[i5] = (byte) ((j3 >> 16) & 255);
        int i7 = i3 + 4;
        this.f4571h = i7;
        bArr[i6] = (byte) (255 & (j3 >> 24));
        int i8 = i3 + 5;
        this.f4571h = i8;
        bArr[i7] = (byte) (((int) (j3 >> 32)) & 255);
        int i9 = i3 + 6;
        this.f4571h = i9;
        bArr[i8] = (byte) (((int) (j3 >> 40)) & 255);
        int i10 = i3 + 7;
        this.f4571h = i10;
        bArr[i9] = (byte) (((int) (j3 >> 48)) & 255);
        this.f4571h = i3 + 8;
        bArr[i10] = (byte) (((int) (j3 >> 56)) & 255);
    }

    public final void R0(int i3, int i4) {
        S0((i3 << 3) | i4);
    }

    public final void S0(int i3) {
        boolean z3 = AbstractC0497u.f4575e;
        byte[] bArr = this.f4569f;
        if (z3) {
            while ((i3 & (-128)) != 0) {
                int i4 = this.f4571h;
                this.f4571h = i4 + 1;
                Q0.l(bArr, i4, (byte) ((i3 & 127) | 128));
                i3 >>>= 7;
            }
            int i5 = this.f4571h;
            this.f4571h = i5 + 1;
            Q0.l(bArr, i5, (byte) i3);
            return;
        }
        while ((i3 & (-128)) != 0) {
            int i6 = this.f4571h;
            this.f4571h = i6 + 1;
            bArr[i6] = (byte) ((i3 & 127) | 128);
            i3 >>>= 7;
        }
        int i7 = this.f4571h;
        this.f4571h = i7 + 1;
        bArr[i7] = (byte) i3;
    }

    public final void T0(long j3) {
        boolean z3 = AbstractC0497u.f4575e;
        byte[] bArr = this.f4569f;
        if (z3) {
            while ((j3 & (-128)) != 0) {
                int i3 = this.f4571h;
                this.f4571h = i3 + 1;
                Q0.l(bArr, i3, (byte) ((((int) j3) & 127) | 128));
                j3 >>>= 7;
            }
            int i4 = this.f4571h;
            this.f4571h = i4 + 1;
            Q0.l(bArr, i4, (byte) j3);
            return;
        }
        while ((j3 & (-128)) != 0) {
            int i5 = this.f4571h;
            this.f4571h = i5 + 1;
            bArr[i5] = (byte) ((((int) j3) & 127) | 128);
            j3 >>>= 7;
        }
        int i6 = this.f4571h;
        this.f4571h = i6 + 1;
        bArr[i6] = (byte) j3;
    }

    public final void U0() {
        this.f4572i.write(this.f4569f, 0, this.f4571h);
        this.f4571h = 0;
    }

    public final void V0(int i3) {
        if (this.f4570g - this.f4571h < i3) {
            U0();
        }
    }

    @Override // com.google.protobuf.A0
    public final void W(byte[] bArr, int i3, int i4) {
        W0(bArr, i3, i4);
    }

    public final void W0(byte[] bArr, int i3, int i4) {
        int i5 = this.f4571h;
        int i6 = this.f4570g;
        int i7 = i6 - i5;
        byte[] bArr2 = this.f4569f;
        if (i7 >= i4) {
            System.arraycopy(bArr, i3, bArr2, i5, i4);
            this.f4571h += i4;
            return;
        }
        System.arraycopy(bArr, i3, bArr2, i5, i7);
        int i8 = i3 + i7;
        int i9 = i4 - i7;
        this.f4571h = i6;
        U0();
        if (i9 <= i6) {
            System.arraycopy(bArr, i8, bArr2, 0, i9);
            this.f4571h = i9;
            return;
        }
        this.f4572i.write(bArr, i8, i9);
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void v0(byte b3) {
        if (this.f4571h == this.f4570g) {
            U0();
        }
        int i3 = this.f4571h;
        this.f4571h = i3 + 1;
        this.f4569f[i3] = b3;
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void w0(int i3, boolean z3) {
        V0(11);
        R0(i3, 0);
        byte b3 = z3 ? (byte) 1 : (byte) 0;
        int i4 = this.f4571h;
        this.f4571h = i4 + 1;
        this.f4569f[i4] = b3;
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void x0(byte[] bArr, int i3) {
        M0(i3);
        W0(bArr, 0, i3);
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void y0(int i3, AbstractC0482m abstractC0482m) {
        K0(i3, 2);
        z0(abstractC0482m);
    }

    @Override // com.google.protobuf.AbstractC0497u
    public final void z0(AbstractC0482m abstractC0482m) {
        M0(abstractC0482m.size());
        abstractC0482m.w(this);
    }
}
