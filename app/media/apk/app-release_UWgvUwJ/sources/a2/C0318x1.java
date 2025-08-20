package a2;

import java.io.InputStream;
/* renamed from: a2.x1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0318x1 extends InputStream implements Y1.H {

    /* renamed from: a  reason: collision with root package name */
    public AbstractC0257d f3333a;

    @Override // java.io.InputStream
    public final int available() {
        return this.f3333a.k();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3333a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i3) {
        this.f3333a.d();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f3333a.e();
    }

    @Override // java.io.InputStream
    public final int read() {
        AbstractC0257d abstractC0257d = this.f3333a;
        if (abstractC0257d.k() == 0) {
            return -1;
        }
        return abstractC0257d.j();
    }

    @Override // java.io.InputStream
    public final void reset() {
        this.f3333a.l();
    }

    @Override // java.io.InputStream
    public final long skip(long j3) {
        AbstractC0257d abstractC0257d = this.f3333a;
        int min = (int) Math.min(abstractC0257d.k(), j3);
        abstractC0257d.m(min);
        return min;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i4) {
        AbstractC0257d abstractC0257d = this.f3333a;
        if (abstractC0257d.k() == 0) {
            return -1;
        }
        int min = Math.min(abstractC0257d.k(), i4);
        abstractC0257d.i(bArr, i3, min);
        return min;
    }
}
