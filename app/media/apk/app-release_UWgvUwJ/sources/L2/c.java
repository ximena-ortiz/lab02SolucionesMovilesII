package L2;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public final class c implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f906a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final n f907b;

    /* renamed from: c  reason: collision with root package name */
    public final Closeable f908c;

    public c(InputStream inputStream, n nVar) {
        this.f908c = inputStream;
        this.f907b = nVar;
    }

    @Override // L2.o
    public final long b(d dVar, long j3) {
        String message;
        Closeable closeable = this.f908c;
        boolean z3 = true;
        n nVar = this.f907b;
        switch (this.f906a) {
            case 0:
                try {
                    long b3 = ((c) closeable).b(dVar, j3);
                    if (!nVar.M()) {
                        return b3;
                    }
                    throw nVar.N(null);
                } catch (IOException e3) {
                    if (!nVar.M()) {
                        throw e3;
                    }
                    throw nVar.N(e3);
                } finally {
                    nVar.M();
                }
            default:
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 == 0) {
                    return 0L;
                }
                if (i3 >= 0) {
                    try {
                        nVar.F();
                        j m3 = dVar.m(1);
                        int read = ((InputStream) closeable).read(m3.f921a, m3.f923c, (int) Math.min(j3, 8192 - m3.f923c));
                        if (read == -1) {
                            if (m3.f922b == m3.f923c) {
                                dVar.f909a = m3.a();
                                k.a(m3);
                            }
                            return -1L;
                        }
                        m3.f923c += read;
                        long j4 = read;
                        dVar.f910b += j4;
                        return j4;
                    } catch (AssertionError e4) {
                        int i4 = g.f914a;
                        if (e4.getCause() == null || (message = e4.getMessage()) == null || A2.i.O(2, message, "getsockname failed", false) < 0) {
                            z3 = false;
                        }
                        if (z3) {
                            throw new IOException(e4);
                        }
                        throw e4;
                    }
                }
                throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f906a) {
            case 0:
                c cVar = (c) this.f908c;
                n nVar = this.f907b;
                try {
                    cVar.close();
                    if (!nVar.M()) {
                        return;
                    }
                    throw nVar.N(null);
                } catch (IOException e3) {
                    if (!nVar.M()) {
                        throw e3;
                    }
                    throw nVar.N(e3);
                } finally {
                    nVar.M();
                }
            default:
                ((InputStream) this.f908c).close();
                return;
        }
    }

    public final String toString() {
        switch (this.f906a) {
            case 0:
                return "AsyncTimeout.source(" + ((c) this.f908c) + ')';
            default:
                return "source(" + ((InputStream) this.f908c) + ')';
        }
    }

    public c(n nVar, c cVar) {
        this.f907b = nVar;
        this.f908c = cVar;
    }
}
