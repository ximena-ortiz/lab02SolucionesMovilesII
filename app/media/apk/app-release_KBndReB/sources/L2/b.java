package L2;

import java.io.IOException;
import java.io.OutputStream;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class b implements m {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f903a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final n f904b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f905c;

    public b(OutputStream outputStream, n nVar) {
        this.f905c = outputStream;
        this.f904b = nVar;
    }

    @Override // L2.m
    public final void c(d dVar, long j3) {
        switch (this.f903a) {
            case 0:
                AbstractC0708h.e(dVar.f910b, 0L, j3);
                while (true) {
                    long j4 = 0;
                    if (j3 > 0) {
                        j jVar = dVar.f909a;
                        kotlin.jvm.internal.i.b(jVar);
                        while (true) {
                            if (j4 < 65536) {
                                j4 += jVar.f923c - jVar.f922b;
                                if (j4 >= j3) {
                                    j4 = j3;
                                } else {
                                    jVar = jVar.f925f;
                                    kotlin.jvm.internal.i.b(jVar);
                                }
                            }
                        }
                        b bVar = (b) this.f905c;
                        n nVar = this.f904b;
                        try {
                            bVar.c(dVar, j4);
                            if (!nVar.M()) {
                                j3 -= j4;
                            } else {
                                throw nVar.N(null);
                            }
                        } catch (IOException e3) {
                            if (!nVar.M()) {
                                throw e3;
                            }
                            throw nVar.N(e3);
                        } finally {
                            nVar.M();
                        }
                    } else {
                        return;
                    }
                }
            default:
                AbstractC0708h.e(dVar.f910b, 0L, j3);
                while (j3 > 0) {
                    this.f904b.F();
                    j jVar2 = dVar.f909a;
                    kotlin.jvm.internal.i.b(jVar2);
                    int min = (int) Math.min(j3, jVar2.f923c - jVar2.f922b);
                    ((OutputStream) this.f905c).write(jVar2.f921a, jVar2.f922b, min);
                    int i3 = jVar2.f922b + min;
                    jVar2.f922b = i3;
                    long j5 = min;
                    j3 -= j5;
                    dVar.f910b -= j5;
                    if (i3 == jVar2.f923c) {
                        dVar.f909a = jVar2.a();
                        k.a(jVar2);
                    }
                }
                return;
        }
    }

    @Override // L2.m, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f903a) {
            case 0:
                b bVar = (b) this.f905c;
                n nVar = this.f904b;
                try {
                    bVar.close();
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
                ((OutputStream) this.f905c).close();
                return;
        }
    }

    @Override // L2.m, java.io.Flushable
    public final void flush() {
        switch (this.f903a) {
            case 0:
                b bVar = (b) this.f905c;
                n nVar = this.f904b;
                try {
                    bVar.flush();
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
                ((OutputStream) this.f905c).flush();
                return;
        }
    }

    public final String toString() {
        switch (this.f903a) {
            case 0:
                return "AsyncTimeout.sink(" + ((b) this.f905c) + ')';
            default:
                return "sink(" + ((OutputStream) this.f905c) + ')';
        }
    }

    public b(n nVar, b bVar) {
        this.f904b = nVar;
        this.f905c = bVar;
    }
}
