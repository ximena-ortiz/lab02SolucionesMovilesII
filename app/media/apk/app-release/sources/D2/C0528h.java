package d2;

import C1.J;
import W0.C0136i;
import W1.C0173z;
import Y1.C0197b;
import Y1.l0;
import Y1.m0;
import a2.C0285m0;
import a2.C0314w0;
import a2.EnumC0267g0;
import a2.EnumC0313w;
import a2.RunnableC0308u0;
import b2.C0348d;
import b2.C0354j;
import b2.C0357m;
import b2.C0366v;
import b2.RunnableC0356l;
import i2.AbstractC0582b;
import i2.C0583c;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import y.V;
/* renamed from: d2.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0528h implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final L2.i f4720a;

    /* renamed from: b  reason: collision with root package name */
    public final C0526f f4721b;

    /* renamed from: c  reason: collision with root package name */
    public final C0523c f4722c;

    public C0528h(L2.i iVar) {
        this.f4720a = iVar;
        C0526f c0526f = new C0526f(iVar);
        this.f4721b = c0526f;
        this.f4722c = new C0523c(c0526f);
    }

    public final boolean a(RunnableC0356l runnableC0356l) {
        EnumC0521a enumC0521a;
        EnumC0267g0 enumC0267g0;
        m0 m0Var;
        boolean z3 = false;
        try {
            this.f4720a.f(9L);
            int a3 = C0530j.a(this.f4720a);
            if (a3 >= 0 && a3 <= 16384) {
                byte a4 = (byte) (this.f4720a.a() & 255);
                byte a5 = (byte) (this.f4720a.a() & 255);
                int e3 = this.f4720a.e() & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                Logger logger = C0530j.f4727a;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(AbstractC0527g.a(true, e3, a3, a4, a5));
                }
                switch (a4) {
                    case 0:
                        d(runnableC0356l, a3, a5, e3);
                        break;
                    case 1:
                        f(runnableC0356l, a3, a5, e3);
                        break;
                    case 2:
                        if (a3 == 5) {
                            if (e3 != 0) {
                                L2.i iVar = this.f4720a;
                                iVar.e();
                                iVar.a();
                                runnableC0356l.getClass();
                                break;
                            } else {
                                C0530j.c("TYPE_PRIORITY streamId == 0", new Object[0]);
                                throw null;
                            }
                        } else {
                            C0530j.c("TYPE_PRIORITY length: %d != 5", Integer.valueOf(a3));
                            throw null;
                        }
                    case 3:
                        i(runnableC0356l, a3, e3);
                        break;
                    case 4:
                        j(runnableC0356l, a3, a5, e3);
                        break;
                    case 5:
                        h(runnableC0356l, a3, a5, e3);
                        break;
                    case 6:
                        g(runnableC0356l, a3, a5, e3);
                        break;
                    case 7:
                        if (a3 >= 8) {
                            if (e3 == 0) {
                                L2.i iVar2 = this.f4720a;
                                int e4 = iVar2.e();
                                int e5 = iVar2.e();
                                int i3 = a3 - 8;
                                EnumC0521a[] values = EnumC0521a.values();
                                int length = values.length;
                                int i4 = 0;
                                while (true) {
                                    if (i4 < length) {
                                        enumC0521a = values[i4];
                                        if (enumC0521a.f4690a != e5) {
                                            i4++;
                                        }
                                    } else {
                                        enumC0521a = null;
                                    }
                                }
                                if (enumC0521a != null) {
                                    L2.f fVar = L2.f.d;
                                    if (i3 > 0) {
                                        fVar = iVar2.d(i3);
                                    }
                                    runnableC0356l.f3529a.a0(1, e4, enumC0521a, fVar);
                                    EnumC0521a enumC0521a2 = EnumC0521a.ENHANCE_YOUR_CALM;
                                    C0357m c0357m = runnableC0356l.d;
                                    if (enumC0521a == enumC0521a2) {
                                        String k3 = fVar.k();
                                        C0357m.f3533Q.log(Level.WARNING, runnableC0356l + ": Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: " + k3);
                                        if ("too_many_pings".equals(k3)) {
                                            c0357m.f3543J.run();
                                        }
                                    }
                                    long j3 = enumC0521a.f4690a;
                                    EnumC0267g0[] enumC0267g0Arr = EnumC0267g0.d;
                                    if (j3 < enumC0267g0Arr.length && j3 >= 0) {
                                        enumC0267g0 = enumC0267g0Arr[(int) j3];
                                    } else {
                                        enumC0267g0 = null;
                                    }
                                    if (enumC0267g0 == null) {
                                        m0Var = m0.c(EnumC0267g0.f3137c.f3140b.f2535a.f2519a).g("Unrecognized HTTP/2 error code: " + j3);
                                    } else {
                                        m0Var = enumC0267g0.f3140b;
                                    }
                                    m0 a6 = m0Var.a("Received Goaway");
                                    if (fVar.b() > 0) {
                                        a6 = a6.a(fVar.k());
                                    }
                                    Map map = C0357m.f3532P;
                                    c0357m.u(e4, null, a6);
                                    break;
                                } else {
                                    C0530j.c("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(e5));
                                    throw null;
                                }
                            } else {
                                C0530j.c("TYPE_GOAWAY streamId != 0", new Object[0]);
                                throw null;
                            }
                        } else {
                            C0530j.c("TYPE_GOAWAY length < 8: %s", Integer.valueOf(a3));
                            throw null;
                        }
                        break;
                    case 8:
                        if (a3 == 4) {
                            long e6 = this.f4720a.e() & 2147483647L;
                            int i5 = (e6 > 0L ? 1 : (e6 == 0L ? 0 : -1));
                            if (i5 != 0) {
                                runnableC0356l.f3529a.e0(e6, 1, e3);
                                if (i5 == 0) {
                                    if (e3 == 0) {
                                        C0357m.g(runnableC0356l.d, "Received 0 flow control window increment.");
                                        break;
                                    } else {
                                        runnableC0356l.d.j(e3, m0.f2531m.g("Received 0 flow control window increment."), EnumC0313w.f3302a, false, EnumC0521a.PROTOCOL_ERROR, null);
                                        break;
                                    }
                                } else {
                                    synchronized (runnableC0356l.d.f3557k) {
                                        try {
                                            if (e3 == 0) {
                                                runnableC0356l.d.f3556j.e(null, (int) e6);
                                                break;
                                            } else {
                                                C0354j c0354j = (C0354j) runnableC0356l.d.f3560n.get(Integer.valueOf(e3));
                                                if (c0354j != null) {
                                                    runnableC0356l.d.f3556j.e(c0354j.f3525n.o(), (int) e6);
                                                } else if (!runnableC0356l.d.o(e3)) {
                                                    z3 = true;
                                                }
                                                if (z3) {
                                                    C0357m.g(runnableC0356l.d, "Received window_update for unknown stream: " + e3);
                                                    break;
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                }
                            } else {
                                C0530j.c("windowSizeIncrement was 0", new Object[0]);
                                throw null;
                            }
                        } else {
                            C0530j.c("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(a3));
                            throw null;
                        }
                        break;
                    default:
                        this.f4720a.g(a3);
                        break;
                }
                return true;
            }
            C0530j.c("FRAME_SIZE_ERROR: %s", Integer.valueOf(a3));
            throw null;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4720a.close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object, L2.d] */
    public final void d(RunnableC0356l runnableC0356l, int i3, byte b3, int i4) {
        boolean z3;
        short s2;
        C0357m c0357m;
        if ((b3 & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((b3 & 32) == 0) {
            if ((b3 & 8) != 0) {
                s2 = (short) (this.f4720a.a() & 255);
            } else {
                s2 = 0;
            }
            int b4 = C0530j.b(i3, b3, s2);
            L2.i iVar = this.f4720a;
            runnableC0356l.f3529a.Z(1, i4, iVar.f919b, b4, z3);
            C0354j n3 = runnableC0356l.d.n(i4);
            if (n3 == null) {
                if (runnableC0356l.d.o(i4)) {
                    synchronized (runnableC0356l.d.f3557k) {
                        runnableC0356l.d.f3555i.f(i4, EnumC0521a.STREAM_CLOSED);
                    }
                    iVar.g(b4);
                } else {
                    C0357m.g(runnableC0356l.d, "Received data for unknown stream: " + i4);
                    this.f4720a.g(s2);
                    return;
                }
            } else {
                long j3 = b4;
                iVar.f(j3);
                ?? obj = new Object();
                obj.c(iVar.f919b, j3);
                C0583c c0583c = n3.f3525n.f3511I;
                AbstractC0582b.f4952a.getClass();
                synchronized (runnableC0356l.d.f3557k) {
                    n3.f3525n.p(i3 - b4, obj, z3);
                }
            }
            C0357m c0357m2 = runnableC0356l.d;
            int i5 = c0357m2.f3565s + i3;
            c0357m2.f3565s = i5;
            if (i5 >= c0357m2.f3552f * 0.5f) {
                synchronized (c0357m2.f3557k) {
                    runnableC0356l.d.f3555i.h(0, c0357m.f3565s);
                }
                runnableC0356l.d.f3565s = 0;
            }
            this.f4720a.g(s2);
            return;
        }
        C0530j.c("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0100, code lost:
        throw new java.io.IOException("Invalid dynamic table size update " + r5.d);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList e(int r5, short r6, byte r7, int r8) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.C0528h.e(int, short, byte, int):java.util.ArrayList");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [Y1.b0, java.lang.Object] */
    public final void f(RunnableC0356l runnableC0356l, int i3, byte b3, int i4) {
        boolean z3;
        short s2;
        String str;
        m0 m0Var = null;
        boolean z4 = false;
        if (i4 != 0) {
            if ((b3 & 1) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((b3 & 8) != 0) {
                s2 = (short) (this.f4720a.a() & 255);
            } else {
                s2 = 0;
            }
            if ((b3 & 32) != 0) {
                L2.i iVar = this.f4720a;
                iVar.e();
                iVar.a();
                runnableC0356l.getClass();
                i3 -= 5;
            }
            ArrayList e3 = e(C0530j.b(i3, b3, s2), s2, b3, i4);
            C0173z c0173z = runnableC0356l.f3529a;
            if (c0173z.X()) {
                ((Logger) c0173z.f2207b).log((Level) c0173z.f2208c, "INBOUND HEADERS: streamId=" + i4 + " headers=" + e3 + " endStream=" + z3);
            }
            if (runnableC0356l.d.f3544K != Integer.MAX_VALUE) {
                long j3 = 0;
                for (int i5 = 0; i5 < e3.size(); i5++) {
                    C0522b c0522b = (C0522b) e3.get(i5);
                    j3 += c0522b.f4696b.b() + c0522b.f4695a.b() + 32;
                }
                int min = (int) Math.min(j3, 2147483647L);
                int i6 = runnableC0356l.d.f3544K;
                if (min > i6) {
                    m0 m0Var2 = m0.f2529k;
                    Locale locale = Locale.US;
                    if (z3) {
                        str = "trailer";
                    } else {
                        str = "header";
                    }
                    m0Var = m0Var2.g("Response " + str + " metadata larger than " + i6 + ": " + min);
                }
            }
            synchronized (runnableC0356l.d.f3557k) {
                try {
                    C0354j c0354j = (C0354j) runnableC0356l.d.f3560n.get(Integer.valueOf(i4));
                    if (c0354j == null) {
                        if (runnableC0356l.d.o(i4)) {
                            runnableC0356l.d.f3555i.f(i4, EnumC0521a.STREAM_CLOSED);
                        } else {
                            z4 = true;
                        }
                    } else if (m0Var == null) {
                        C0583c c0583c = c0354j.f3525n.f3511I;
                        AbstractC0582b.f4952a.getClass();
                        c0354j.f3525n.q(e3, z3);
                    } else {
                        if (!z3) {
                            runnableC0356l.d.f3555i.f(i4, EnumC0521a.CANCEL);
                        }
                        c0354j.f3525n.h(m0Var, false, new Object());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z4) {
                C0357m.g(runnableC0356l.d, "Received header for unknown stream: " + i4);
                return;
            }
            return;
        }
        C0530j.c("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        throw null;
    }

    public final void g(RunnableC0356l runnableC0356l, int i3, byte b3, int i4) {
        boolean z3 = false;
        C0285m0 c0285m0 = null;
        if (i3 == 8) {
            if (i4 == 0) {
                int e3 = this.f4720a.e();
                int e4 = this.f4720a.e();
                if ((b3 & 1) != 0) {
                    z3 = true;
                }
                long j3 = (e3 << 32) | (e4 & 4294967295L);
                runnableC0356l.f3529a.b0(1, j3);
                if (!z3) {
                    synchronized (runnableC0356l.d.f3557k) {
                        runnableC0356l.d.f3555i.e(true, e3, e4);
                    }
                    return;
                }
                synchronized (runnableC0356l.d.f3557k) {
                    try {
                        C0357m c0357m = runnableC0356l.d;
                        C0285m0 c0285m02 = c0357m.f3569x;
                        if (c0285m02 != null) {
                            long j4 = c0285m02.f3219a;
                            if (j4 == j3) {
                                c0357m.f3569x = null;
                                c0285m0 = c0285m02;
                            } else {
                                Logger logger = C0357m.f3533Q;
                                Level level = Level.WARNING;
                                Locale locale = Locale.US;
                                logger.log(level, "Received unexpected ping ack. Expecting " + j4 + ", got " + j3);
                            }
                        } else {
                            C0357m.f3533Q.warning("Received unexpected ping ack. No ping outstanding");
                        }
                    } finally {
                    }
                }
                if (c0285m0 != null) {
                    c0285m0.b();
                    return;
                }
                return;
            }
            C0530j.c("TYPE_PING streamId != 0", new Object[0]);
            throw null;
        }
        C0530j.c("TYPE_PING length != 8: %s", Integer.valueOf(i3));
        throw null;
    }

    public final void h(RunnableC0356l runnableC0356l, int i3, byte b3, int i4) {
        short s2 = 0;
        if (i4 != 0) {
            if ((b3 & 8) != 0) {
                s2 = (short) (this.f4720a.a() & 255);
            }
            int e3 = this.f4720a.e() & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
            ArrayList e4 = e(C0530j.b(i3 - 4, b3, s2), s2, b3, i4);
            C0173z c0173z = runnableC0356l.f3529a;
            if (c0173z.X()) {
                ((Logger) c0173z.f2207b).log((Level) c0173z.f2208c, "INBOUND PUSH_PROMISE: streamId=" + i4 + " promisedStreamId=" + e3 + " headers=" + e4);
            }
            synchronized (runnableC0356l.d.f3557k) {
                runnableC0356l.d.f3555i.f(i4, EnumC0521a.PROTOCOL_ERROR);
            }
            return;
        }
        C0530j.c("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        throw null;
    }

    public final void i(RunnableC0356l runnableC0356l, int i3, int i4) {
        EnumC0521a enumC0521a;
        boolean z3;
        EnumC0313w enumC0313w;
        if (i3 == 4) {
            if (i4 != 0) {
                int e3 = this.f4720a.e();
                EnumC0521a[] values = EnumC0521a.values();
                int length = values.length;
                int i5 = 0;
                while (true) {
                    if (i5 < length) {
                        enumC0521a = values[i5];
                        if (enumC0521a.f4690a == e3) {
                            break;
                        }
                        i5++;
                    } else {
                        enumC0521a = null;
                        break;
                    }
                }
                if (enumC0521a != null) {
                    runnableC0356l.f3529a.c0(1, i4, enumC0521a);
                    m0 a3 = C0357m.y(enumC0521a).a("Rst Stream");
                    l0 l0Var = a3.f2535a;
                    if (l0Var != l0.CANCELLED && l0Var != l0.DEADLINE_EXCEEDED) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    synchronized (runnableC0356l.d.f3557k) {
                        try {
                            C0354j c0354j = (C0354j) runnableC0356l.d.f3560n.get(Integer.valueOf(i4));
                            if (c0354j != null) {
                                C0583c c0583c = c0354j.f3525n.f3511I;
                                AbstractC0582b.f4952a.getClass();
                                C0357m c0357m = runnableC0356l.d;
                                if (enumC0521a == EnumC0521a.REFUSED_STREAM) {
                                    enumC0313w = EnumC0313w.f3303b;
                                } else {
                                    enumC0313w = EnumC0313w.f3302a;
                                }
                                c0357m.j(i4, a3, enumC0313w, z3, null, null);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                C0530j.c("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(e3));
                throw null;
            }
            C0530j.c("TYPE_RST_STREAM streamId == 0", new Object[0]);
            throw null;
        }
        C0530j.c("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i3));
        throw null;
    }

    public final void j(RunnableC0356l runnableC0356l, int i3, byte b3, int i4) {
        boolean z3;
        char c3;
        int i5;
        boolean z4;
        short s2;
        int i6 = 2;
        if (i4 == 0) {
            if ((b3 & 1) != 0) {
                if (i3 == 0) {
                    runnableC0356l.getClass();
                    return;
                } else {
                    C0530j.c("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                    throw null;
                }
            } else if (i3 % 6 == 0) {
                J j3 = new J();
                int i7 = 0;
                while (i7 < i3) {
                    L2.i iVar = this.f4720a;
                    iVar.f(2L);
                    L2.d dVar = iVar.f919b;
                    if (dVar.f910b >= 2) {
                        L2.j jVar = dVar.f909a;
                        kotlin.jvm.internal.i.b(jVar);
                        int i8 = jVar.f922b;
                        int i9 = jVar.f923c;
                        if (i9 - i8 < i6) {
                            s2 = (short) (((dVar.f() & 255) << 8) | (dVar.f() & 255));
                        } else {
                            int i10 = i8 + 1;
                            byte[] bArr = jVar.f921a;
                            int i11 = i8 + i6;
                            int i12 = (bArr[i10] & 255) | ((bArr[i8] & 255) << 8);
                            dVar.f910b -= 2;
                            if (i11 == i9) {
                                dVar.f909a = jVar.a();
                                L2.k.a(jVar);
                            } else {
                                jVar.f922b = i11;
                            }
                            s2 = (short) i12;
                        }
                        int e3 = this.f4720a.e();
                        switch (s2) {
                            case 1:
                            case 6:
                                break;
                            case 2:
                                if (e3 != 0 && e3 != 1) {
                                    C0530j.c("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                    throw null;
                                }
                                break;
                            case 3:
                                s2 = 4;
                                break;
                            case 4:
                                if (e3 >= 0) {
                                    s2 = 7;
                                    break;
                                } else {
                                    C0530j.c("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                    throw null;
                                }
                            case 5:
                                if (e3 < 16384 || e3 > 16777215) {
                                    C0530j.c("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(e3));
                                    throw null;
                                }
                                break;
                            default:
                                i7 += 6;
                                i6 = 2;
                        }
                        j3.b(s2, e3);
                        i7 += 6;
                        i6 = 2;
                    } else {
                        throw new EOFException();
                    }
                }
                runnableC0356l.f3529a.d0(1, j3);
                synchronized (runnableC0356l.d.f3557k) {
                    try {
                        if (j3.a(4)) {
                            runnableC0356l.d.f3536C = ((int[]) j3.f252c)[4];
                        }
                        if (j3.a(7)) {
                            int i13 = ((int[]) j3.f252c)[7];
                            C0136i c0136i = runnableC0356l.d.f3556j;
                            if (i13 >= 0) {
                                int i14 = i13 - c0136i.f1858a;
                                c0136i.f1858a = i13;
                                for (C0366v c0366v : ((C0357m) c0136i.f1859b).k()) {
                                    c0366v.a(i14);
                                }
                                if (i14 > 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z3 = z4;
                            } else {
                                c0136i.getClass();
                                throw new IllegalArgumentException(V.d(i13, "Invalid initial window size: "));
                            }
                        } else {
                            z3 = false;
                        }
                        if (runnableC0356l.f3531c) {
                            C0357m c0357m = runnableC0356l.d;
                            F.f fVar = c0357m.f3554h;
                            C0197b c0197b = c0357m.u;
                            Iterator it = ((C0314w0) fVar.f558c).f3314j.iterator();
                            if (!it.hasNext()) {
                                c0357m.u = c0197b;
                                F.f fVar2 = runnableC0356l.d.f3554h;
                                C0314w0 c0314w0 = (C0314w0) fVar2.f558c;
                                c0314w0.f3313i.l(2, "READY");
                                c0314w0.f3315k.execute(new RunnableC0308u0(fVar2, 0));
                                runnableC0356l.f3531c = false;
                            } else {
                                it.next().getClass();
                                throw new ClassCastException();
                            }
                        }
                        C0348d c0348d = runnableC0356l.d.f3555i;
                        C0173z c0173z = c0348d.f3470c;
                        if (c0173z.X()) {
                            ((Logger) c0173z.f2207b).log((Level) c0173z.f2208c, "OUTBOUND".concat(" SETTINGS: ack=true"));
                        }
                        try {
                            c0348d.f3469b.a(j3);
                        } catch (IOException e4) {
                            c0348d.f3468a.q(e4);
                        }
                        if (z3) {
                            runnableC0356l.d.f3556j.f();
                        }
                        runnableC0356l.d.v();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i15 = j3.f251b;
                int i16 = -1;
                if ((i15 & 2) != 0) {
                    c3 = 1;
                    i5 = ((int[]) j3.f252c)[1];
                } else {
                    c3 = 1;
                    i5 = -1;
                }
                if (i5 >= 0) {
                    C0523c c0523c = this.f4722c;
                    if ((i15 & 2) != 0) {
                        i16 = ((int[]) j3.f252c)[c3];
                    }
                    c0523c.f4700c = i16;
                    c0523c.d = i16;
                    int i17 = c0523c.f4704h;
                    if (i16 < i17) {
                        if (i16 == 0) {
                            Arrays.fill(c0523c.f4701e, (Object) null);
                            c0523c.f4702f = c0523c.f4701e.length - 1;
                            c0523c.f4703g = 0;
                            c0523c.f4704h = 0;
                            return;
                        }
                        c0523c.a(i17 - i16);
                        return;
                    }
                    return;
                }
                return;
            } else {
                C0530j.c("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i3));
                throw null;
            }
        }
        C0530j.c("TYPE_SETTINGS streamId != 0", new Object[0]);
        throw null;
    }
}
