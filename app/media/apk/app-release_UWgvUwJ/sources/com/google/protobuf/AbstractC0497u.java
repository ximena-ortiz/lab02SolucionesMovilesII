package com.google.protobuf;

import java.util.logging.Level;
import java.util.logging.Logger;
/* renamed from: com.google.protobuf.u  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0497u extends A0 {
    public static final Logger d = Logger.getLogger(AbstractC0497u.class.getName());

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f4575e = Q0.f4441e;

    /* renamed from: c  reason: collision with root package name */
    public C0461b0 f4576c;

    public static int X(int i3) {
        return p0(i3) + 1;
    }

    public static int Y(int i3, AbstractC0482m abstractC0482m) {
        return Z(abstractC0482m) + p0(i3);
    }

    public static int Z(AbstractC0482m abstractC0482m) {
        int size = abstractC0482m.size();
        return r0(size) + size;
    }

    public static int a0(int i3) {
        return p0(i3) + 8;
    }

    public static int b0(int i3, int i4) {
        return h0(i4) + p0(i3);
    }

    public static int c0(int i3) {
        return p0(i3) + 4;
    }

    public static int d0(int i3) {
        return p0(i3) + 8;
    }

    public static int e0(int i3) {
        return p0(i3) + 4;
    }

    public static int f0(int i3, AbstractC0458a abstractC0458a, InterfaceC0500v0 interfaceC0500v0) {
        return abstractC0458a.c(interfaceC0500v0) + (p0(i3) * 2);
    }

    public static int g0(int i3, int i4) {
        return h0(i4) + p0(i3);
    }

    public static int h0(int i3) {
        if (i3 >= 0) {
            return r0(i3);
        }
        return 10;
    }

    public static int i0(int i3, long j3) {
        return t0(j3) + p0(i3);
    }

    public static int j0(int i3) {
        return p0(i3) + 4;
    }

    public static int k0(int i3) {
        return p0(i3) + 8;
    }

    public static int l0(int i3, int i4) {
        return r0((i4 >> 31) ^ (i4 << 1)) + p0(i3);
    }

    public static int m0(int i3, long j3) {
        return t0((j3 >> 63) ^ (j3 << 1)) + p0(i3);
    }

    public static int n0(int i3, String str) {
        return o0(str) + p0(i3);
    }

    public static int o0(String str) {
        int length;
        try {
            length = T0.c(str);
        } catch (S0 unused) {
            length = str.getBytes(O.f4433a).length;
        }
        return r0(length) + length;
    }

    public static int p0(int i3) {
        return r0(i3 << 3);
    }

    public static int q0(int i3, int i4) {
        return r0(i4) + p0(i3);
    }

    public static int r0(int i3) {
        if ((i3 & (-128)) == 0) {
            return 1;
        }
        if ((i3 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i3) == 0) {
            return 3;
        }
        return (i3 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int s0(int i3, long j3) {
        return t0(j3) + p0(i3);
    }

    public static int t0(long j3) {
        int i3;
        if (((-128) & j3) == 0) {
            return 1;
        }
        if (j3 < 0) {
            return 10;
        }
        if (((-34359738368L) & j3) != 0) {
            j3 >>>= 28;
            i3 = 6;
        } else {
            i3 = 2;
        }
        if (((-2097152) & j3) != 0) {
            i3 += 2;
            j3 >>>= 14;
        }
        return (j3 & (-16384)) != 0 ? i3 + 1 : i3;
    }

    public abstract void A0(int i3, int i4);

    public abstract void B0(int i3);

    public abstract void C0(int i3, long j3);

    public abstract void D0(long j3);

    public abstract void E0(int i3, int i4);

    public abstract void F0(int i3);

    public abstract void G0(int i3, AbstractC0458a abstractC0458a, InterfaceC0500v0 interfaceC0500v0);

    public abstract void H0(AbstractC0458a abstractC0458a);

    public abstract void I0(int i3, String str);

    public abstract void J0(String str);

    public abstract void K0(int i3, int i4);

    public abstract void L0(int i3, int i4);

    public abstract void M0(int i3);

    public abstract void N0(int i3, long j3);

    public abstract void O0(long j3);

    public final void u0(String str, S0 s02) {
        d.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) s02);
        byte[] bytes = str.getBytes(O.f4433a);
        try {
            M0(bytes.length);
            W(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e3) {
            throw new C0493s(e3);
        }
    }

    public abstract void v0(byte b3);

    public abstract void w0(int i3, boolean z3);

    public abstract void x0(byte[] bArr, int i3);

    public abstract void y0(int i3, AbstractC0482m abstractC0482m);

    public abstract void z0(AbstractC0482m abstractC0482m);
}
