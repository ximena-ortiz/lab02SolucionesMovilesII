package L2;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
/* loaded from: classes.dex */
public final class i implements o, ReadableByteChannel {

    /* renamed from: a  reason: collision with root package name */
    public final o f918a;

    /* renamed from: b  reason: collision with root package name */
    public final d f919b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public boolean f920c;

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, L2.d] */
    public i(o oVar) {
        this.f918a = oVar;
    }

    public final byte a() {
        f(1L);
        return this.f919b.f();
    }

    @Override // L2.o
    public final long b(d dVar, long j3) {
        if (j3 >= 0) {
            if (!this.f920c) {
                d dVar2 = this.f919b;
                if (dVar2.f910b == 0 && this.f918a.b(dVar2, 8192L) == -1) {
                    return -1L;
                }
                return dVar2.b(dVar, Math.min(j3, dVar2.f910b));
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (!this.f920c) {
            this.f920c = true;
            this.f918a.close();
            d dVar = this.f919b;
            dVar.j(dVar.f910b);
        }
    }

    public final f d(long j3) {
        f(j3);
        return this.f919b.h(j3);
    }

    public final int e() {
        f(4L);
        d dVar = this.f919b;
        if (dVar.f910b >= 4) {
            j jVar = dVar.f909a;
            kotlin.jvm.internal.i.b(jVar);
            int i3 = jVar.f922b;
            int i4 = jVar.f923c;
            if (i4 - i3 < 4) {
                return (dVar.f() & 255) | ((dVar.f() & 255) << 24) | ((dVar.f() & 255) << 16) | ((dVar.f() & 255) << 8);
            }
            byte[] bArr = jVar.f921a;
            int i5 = ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3] & 255) << 24);
            int i6 = i3 + 3;
            int i7 = i3 + 4;
            int i8 = i5 | ((bArr[i3 + 2] & 255) << 8) | (bArr[i6] & 255);
            dVar.f910b -= 4;
            if (i7 == i4) {
                dVar.f909a = jVar.a();
                k.a(jVar);
            } else {
                jVar.f922b = i7;
            }
            return i8;
        }
        throw new EOFException();
    }

    public final void f(long j3) {
        d dVar;
        if (j3 >= 0) {
            if (!this.f920c) {
                do {
                    dVar = this.f919b;
                    if (dVar.f910b >= j3) {
                        return;
                    }
                } while (this.f918a.b(dVar, 8192L) != -1);
                throw new EOFException();
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
    }

    public final void g(long j3) {
        if (!this.f920c) {
            while (j3 > 0) {
                d dVar = this.f919b;
                if (dVar.f910b == 0 && this.f918a.b(dVar, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j3, dVar.f910b);
                dVar.j(min);
                j3 -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f920c;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) {
        kotlin.jvm.internal.i.e(sink, "sink");
        d dVar = this.f919b;
        if (dVar.f910b == 0 && this.f918a.b(dVar, 8192L) == -1) {
            return -1;
        }
        return dVar.read(sink);
    }

    public final String toString() {
        return "buffer(" + this.f918a + ')';
    }
}
