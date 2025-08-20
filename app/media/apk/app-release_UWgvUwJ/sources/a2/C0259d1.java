package a2;

import Y1.AbstractC0203h;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
/* renamed from: a2.d1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0259d1 extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    public final int f3100a;

    /* renamed from: b  reason: collision with root package name */
    public final f2 f3101b;

    /* renamed from: c  reason: collision with root package name */
    public long f3102c;
    public long d;

    /* renamed from: e  reason: collision with root package name */
    public long f3103e;

    public C0259d1(InputStream inputStream, int i3, f2 f2Var) {
        super(inputStream);
        this.f3103e = -1L;
        this.f3100a = i3;
        this.f3101b = f2Var;
    }

    public final void a() {
        long j3 = this.d;
        long j4 = this.f3102c;
        if (j3 > j4) {
            long j5 = j3 - j4;
            for (AbstractC0203h abstractC0203h : this.f3101b.f3132a) {
                abstractC0203h.f(j5);
            }
            this.f3102c = this.d;
        }
    }

    public final void d() {
        long j3 = this.d;
        int i3 = this.f3100a;
        if (j3 <= i3) {
            return;
        }
        Y1.m0 m0Var = Y1.m0.f2529k;
        throw new Y1.o0(m0Var.g("Decompressed gRPC message exceeds maximum size " + i3));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i3) {
        ((FilterInputStream) this).in.mark(i3);
        this.f3103e = this.d;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int read = ((FilterInputStream) this).in.read();
        if (read != -1) {
            this.d++;
        }
        d();
        a();
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (((FilterInputStream) this).in.markSupported()) {
            if (this.f3103e != -1) {
                ((FilterInputStream) this).in.reset();
                this.d = this.f3103e;
            } else {
                throw new IOException("Mark not set");
            }
        } else {
            throw new IOException("Mark not supported");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j3) {
        long skip = ((FilterInputStream) this).in.skip(j3);
        this.d += skip;
        d();
        a();
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i3, int i4) {
        int read = ((FilterInputStream) this).in.read(bArr, i3, i4);
        if (read != -1) {
            this.d += read;
        }
        d();
        a();
        return read;
    }
}
