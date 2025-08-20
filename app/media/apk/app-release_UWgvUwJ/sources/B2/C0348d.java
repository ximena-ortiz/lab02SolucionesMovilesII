package b2;

import W1.C0173z;
import d2.C0529i;
import d2.EnumC0521a;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
/* renamed from: b2.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0348d implements Closeable {
    public static final Logger d = Logger.getLogger(C0357m.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final C0357m f3468a;

    /* renamed from: b  reason: collision with root package name */
    public final C0346b f3469b;

    /* renamed from: c  reason: collision with root package name */
    public final C0173z f3470c = new C0173z(Level.FINE);

    public C0348d(C0357m c0357m, C0346b c0346b) {
        this.f3468a = c0357m;
        this.f3469b = c0346b;
    }

    public final void a(boolean z3, int i3, L2.d dVar, int i4) {
        byte b3;
        dVar.getClass();
        this.f3470c.Z(2, i3, dVar, i4, z3);
        try {
            C0529i c0529i = this.f3469b.f3454a;
            synchronized (c0529i) {
                if (!c0529i.f4726e) {
                    if (z3) {
                        b3 = (byte) 1;
                    } else {
                        b3 = 0;
                    }
                    c0529i.a(i3, i4, (byte) 0, b3);
                    if (i4 > 0) {
                        c0529i.f4723a.c(dVar, i4);
                    }
                } else {
                    throw new IOException("closed");
                }
            }
        } catch (IOException e3) {
            this.f3468a.q(e3);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Level level;
        try {
            this.f3469b.close();
        } catch (IOException e3) {
            if (e3.getClass().equals(IOException.class)) {
                level = Level.FINE;
            } else {
                level = Level.INFO;
            }
            d.log(level, "Failed closing connection", (Throwable) e3);
        }
    }

    public final void d(EnumC0521a enumC0521a, byte[] bArr) {
        C0346b c0346b = this.f3469b;
        this.f3470c.a0(2, 0, enumC0521a, L2.f.f(bArr));
        try {
            c0346b.e(enumC0521a, bArr);
            c0346b.flush();
        } catch (IOException e3) {
            this.f3468a.q(e3);
        }
    }

    public final void e(boolean z3, int i3, int i4) {
        C0173z c0173z = this.f3470c;
        if (z3) {
            long j3 = (4294967295L & i4) | (i3 << 32);
            if (c0173z.X()) {
                ((Logger) c0173z.f2207b).log((Level) c0173z.f2208c, "OUTBOUND PING: ack=true bytes=" + j3);
            }
        } else {
            c0173z.b0(2, (4294967295L & i4) | (i3 << 32));
        }
        try {
            this.f3469b.f(z3, i3, i4);
        } catch (IOException e3) {
            this.f3468a.q(e3);
        }
    }

    public final void f(int i3, EnumC0521a enumC0521a) {
        this.f3470c.c0(2, i3, enumC0521a);
        try {
            this.f3469b.g(i3, enumC0521a);
        } catch (IOException e3) {
            this.f3468a.q(e3);
        }
    }

    public final void flush() {
        try {
            this.f3469b.flush();
        } catch (IOException e3) {
            this.f3468a.q(e3);
        }
    }

    public final void g(boolean z3, int i3, ArrayList arrayList) {
        try {
            C0529i c0529i = this.f3469b.f3454a;
            synchronized (c0529i) {
                if (!c0529i.f4726e) {
                    c0529i.d(z3, i3, arrayList);
                } else {
                    throw new IOException("closed");
                }
            }
        } catch (IOException e3) {
            this.f3468a.q(e3);
        }
    }

    public final void h(int i3, long j3) {
        this.f3470c.e0(j3, 2, i3);
        try {
            this.f3469b.i(i3, j3);
        } catch (IOException e3) {
            this.f3468a.q(e3);
        }
    }
}
