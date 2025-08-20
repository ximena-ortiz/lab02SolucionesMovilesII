package L2;

import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public final class h implements e {

    /* renamed from: a  reason: collision with root package name */
    public final m f915a;

    /* renamed from: b  reason: collision with root package name */
    public final d f916b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public boolean f917c;

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, L2.d] */
    public h(m mVar) {
        this.f915a = mVar;
    }

    public final void a() {
        if (!this.f917c) {
            d dVar = this.f916b;
            long a3 = dVar.a();
            if (a3 > 0) {
                this.f915a.c(dVar, a3);
                return;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // L2.m
    public final void c(d source, long j3) {
        kotlin.jvm.internal.i.e(source, "source");
        if (!this.f917c) {
            this.f916b.c(source, j3);
            a();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // L2.m, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m mVar = this.f915a;
        if (!this.f917c) {
            try {
                d dVar = this.f916b;
                long j3 = dVar.f910b;
                if (j3 > 0) {
                    mVar.c(dVar, j3);
                }
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                mVar.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.f917c = true;
            if (th != null) {
                throw th;
            }
        }
    }

    public final e d(byte[] source) {
        kotlin.jvm.internal.i.e(source, "source");
        if (!this.f917c) {
            this.f916b.n(source, 0, source.length);
            a();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public final e e(int i3) {
        if (!this.f917c) {
            this.f916b.o(i3);
            a();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public final e f(int i3) {
        if (!this.f917c) {
            d dVar = this.f916b;
            j m3 = dVar.m(4);
            int i4 = m3.f923c;
            byte[] bArr = m3.f921a;
            bArr[i4] = (byte) ((i3 >>> 24) & 255);
            bArr[i4 + 1] = (byte) ((i3 >>> 16) & 255);
            bArr[i4 + 2] = (byte) ((i3 >>> 8) & 255);
            bArr[i4 + 3] = (byte) (i3 & 255);
            m3.f923c = i4 + 4;
            dVar.f910b += 4;
            a();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // L2.m, java.io.Flushable
    public final void flush() {
        if (!this.f917c) {
            d dVar = this.f916b;
            long j3 = dVar.f910b;
            int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            m mVar = this.f915a;
            if (i3 > 0) {
                mVar.c(dVar, j3);
            }
            mVar.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final e g(String string) {
        kotlin.jvm.internal.i.e(string, "string");
        if (!this.f917c) {
            this.f916b.q(string);
            a();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f917c;
    }

    public final String toString() {
        return "buffer(" + this.f915a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) {
        kotlin.jvm.internal.i.e(source, "source");
        if (!this.f917c) {
            int write = this.f916b.write(source);
            a();
            return write;
        }
        throw new IllegalStateException("closed");
    }
}
