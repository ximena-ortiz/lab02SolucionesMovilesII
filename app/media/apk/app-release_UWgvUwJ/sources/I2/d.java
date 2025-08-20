package I2;

import B2.A;
/* loaded from: classes.dex */
public final class d extends g {
    public static final d d;

    /* JADX WARN: Type inference failed for: r0v0, types: [I2.g, B2.A, I2.d] */
    static {
        int i3 = j.f734c;
        int i4 = j.d;
        long j3 = j.f735e;
        String str = j.f732a;
        ?? a3 = new A();
        a3.f728c = new b(i3, i4, j3, str);
        d = a3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // B2.A
    public final String toString() {
        return "Dispatchers.Default";
    }
}
