package b2;

import C1.J;
import d2.C0529i;
import d2.C0530j;
import d2.EnumC0521a;
import java.io.Closeable;
import java.io.IOException;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
/* renamed from: b2.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0346b implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final C0529i f3454a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0347c f3455b;

    public C0346b(C0347c c0347c, C0529i c0529i) {
        this.f3455b = c0347c;
        this.f3454a = c0529i;
    }

    public final void a(J j3) {
        this.f3455b.f3466n++;
        C0529i c0529i = this.f3454a;
        synchronized (c0529i) {
            if (!c0529i.f4726e) {
                int i3 = c0529i.d;
                if ((j3.f251b & 32) != 0) {
                    i3 = ((int[]) j3.f252c)[5];
                }
                c0529i.d = i3;
                c0529i.a(0, 0, (byte) 4, (byte) 1);
                c0529i.f4723a.flush();
            } else {
                throw new IOException("closed");
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3454a.close();
    }

    public final void d() {
        C0529i c0529i = this.f3454a;
        synchronized (c0529i) {
            try {
                if (!c0529i.f4726e) {
                    Logger logger = C0530j.f4727a;
                    if (logger.isLoggable(Level.FINE)) {
                        String c3 = C0530j.f4728b.c();
                        logger.fine(">> CONNECTION " + c3);
                    }
                    c0529i.f4723a.d(C0530j.f4728b.j());
                    c0529i.f4723a.flush();
                } else {
                    throw new IOException("closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(EnumC0521a enumC0521a, byte[] bArr) {
        C0529i c0529i = this.f3454a;
        synchronized (c0529i) {
            try {
                if (!c0529i.f4726e) {
                    if (enumC0521a.f4690a != -1) {
                        c0529i.a(0, bArr.length + 8, (byte) 7, (byte) 0);
                        c0529i.f4723a.f(0);
                        c0529i.f4723a.f(enumC0521a.f4690a);
                        if (bArr.length > 0) {
                            c0529i.f4723a.d(bArr);
                        }
                        c0529i.f4723a.flush();
                    } else {
                        Locale locale = Locale.US;
                        throw new IllegalArgumentException("errorCode.httpCode == -1");
                    }
                } else {
                    throw new IOException("closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(boolean z3, int i3, int i4) {
        if (z3) {
            this.f3455b.f3466n++;
        }
        C0529i c0529i = this.f3454a;
        synchronized (c0529i) {
            if (!c0529i.f4726e) {
                c0529i.a(0, 8, (byte) 6, z3 ? (byte) 1 : (byte) 0);
                c0529i.f4723a.f(i3);
                c0529i.f4723a.f(i4);
                c0529i.f4723a.flush();
            } else {
                throw new IOException("closed");
            }
        }
    }

    public final void flush() {
        C0529i c0529i = this.f3454a;
        synchronized (c0529i) {
            if (!c0529i.f4726e) {
                c0529i.f4723a.flush();
            } else {
                throw new IOException("closed");
            }
        }
    }

    public final void g(int i3, EnumC0521a enumC0521a) {
        this.f3455b.f3466n++;
        C0529i c0529i = this.f3454a;
        synchronized (c0529i) {
            if (!c0529i.f4726e) {
                if (enumC0521a.f4690a != -1) {
                    c0529i.a(i3, 4, (byte) 3, (byte) 0);
                    c0529i.f4723a.f(enumC0521a.f4690a);
                    c0529i.f4723a.flush();
                } else {
                    throw new IllegalArgumentException();
                }
            } else {
                throw new IOException("closed");
            }
        }
    }

    public final void h(J j3) {
        int i3;
        C0529i c0529i = this.f3454a;
        synchronized (c0529i) {
            try {
                if (!c0529i.f4726e) {
                    c0529i.a(0, Integer.bitCount(j3.f251b) * 6, (byte) 4, (byte) 0);
                    for (int i4 = 0; i4 < 10; i4++) {
                        if (j3.a(i4)) {
                            if (i4 == 4) {
                                i3 = 3;
                            } else if (i4 == 7) {
                                i3 = 4;
                            } else {
                                i3 = i4;
                            }
                            L2.h hVar = c0529i.f4723a;
                            if (!hVar.f917c) {
                                L2.d dVar = hVar.f916b;
                                L2.j m3 = dVar.m(2);
                                int i5 = m3.f923c;
                                byte[] bArr = m3.f921a;
                                bArr[i5] = (byte) ((i3 >>> 8) & 255);
                                bArr[i5 + 1] = (byte) (i3 & 255);
                                m3.f923c = i5 + 2;
                                dVar.f910b += 2;
                                hVar.a();
                                c0529i.f4723a.f(((int[]) j3.f252c)[i4]);
                            } else {
                                throw new IllegalStateException("closed");
                            }
                        }
                    }
                    c0529i.f4723a.flush();
                } else {
                    throw new IOException("closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(int i3, long j3) {
        C0529i c0529i = this.f3454a;
        synchronized (c0529i) {
            if (!c0529i.f4726e) {
                if (j3 != 0 && j3 <= 2147483647L) {
                    c0529i.a(i3, 4, (byte) 8, (byte) 0);
                    c0529i.f4723a.f((int) j3);
                    c0529i.f4723a.flush();
                } else {
                    Locale locale = Locale.US;
                    throw new IllegalArgumentException("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j3);
                }
            } else {
                throw new IOException("closed");
            }
        }
    }
}
