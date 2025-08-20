package b2;

import W0.z;
import a2.AbstractC0257d;
import java.io.EOFException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import p0.AbstractC0708h;
/* renamed from: b2.q  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0361q extends AbstractC0257d {

    /* renamed from: a  reason: collision with root package name */
    public final L2.d f3589a;

    public C0361q(L2.d dVar) {
        this.f3589a = dVar;
    }

    @Override // a2.AbstractC0257d, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        L2.d dVar = this.f3589a;
        dVar.j(dVar.f910b);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, L2.d] */
    @Override // a2.AbstractC0257d
    public final AbstractC0257d f(int i3) {
        ?? obj = new Object();
        obj.c(this.f3589a, i3);
        return new C0361q(obj);
    }

    @Override // a2.AbstractC0257d
    public final void g(OutputStream out, int i3) {
        long j3 = i3;
        L2.d dVar = this.f3589a;
        dVar.getClass();
        kotlin.jvm.internal.i.e(out, "out");
        AbstractC0708h.e(dVar.f910b, 0L, j3);
        L2.j jVar = dVar.f909a;
        while (j3 > 0) {
            kotlin.jvm.internal.i.b(jVar);
            int min = (int) Math.min(j3, jVar.f923c - jVar.f922b);
            out.write(jVar.f921a, jVar.f922b, min);
            int i4 = jVar.f922b + min;
            jVar.f922b = i4;
            long j4 = min;
            dVar.f910b -= j4;
            j3 -= j4;
            if (i4 == jVar.f923c) {
                L2.j a3 = jVar.a();
                dVar.f909a = a3;
                L2.k.a(jVar);
                jVar = a3;
            }
        }
    }

    @Override // a2.AbstractC0257d
    public final void h(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // a2.AbstractC0257d
    public final void i(byte[] bArr, int i3, int i4) {
        while (i4 > 0) {
            int e3 = this.f3589a.e(bArr, i3, i4);
            if (e3 != -1) {
                i4 -= e3;
                i3 += e3;
            } else {
                throw new IndexOutOfBoundsException(z.e("EOF trying to read ", i4, " bytes"));
            }
        }
    }

    @Override // a2.AbstractC0257d
    public final int j() {
        try {
            return this.f3589a.f() & 255;
        } catch (EOFException e3) {
            throw new IndexOutOfBoundsException(e3.getMessage());
        }
    }

    @Override // a2.AbstractC0257d
    public final int k() {
        return (int) this.f3589a.f910b;
    }

    @Override // a2.AbstractC0257d
    public final void m(int i3) {
        try {
            this.f3589a.j(i3);
        } catch (EOFException e3) {
            throw new IndexOutOfBoundsException(e3.getMessage());
        }
    }
}
