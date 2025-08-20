package d2;

import L2.o;
import java.util.logging.Level;
import java.util.logging.Logger;
/* renamed from: d2.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0526f implements o {

    /* renamed from: a  reason: collision with root package name */
    public final L2.i f4712a;

    /* renamed from: b  reason: collision with root package name */
    public int f4713b;

    /* renamed from: c  reason: collision with root package name */
    public byte f4714c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public int f4715e;

    /* renamed from: f  reason: collision with root package name */
    public short f4716f;

    public C0526f(L2.i iVar) {
        this.f4712a = iVar;
    }

    @Override // L2.o
    public final long b(L2.d dVar, long j3) {
        int i3;
        int e3;
        do {
            int i4 = this.f4715e;
            L2.i iVar = this.f4712a;
            if (i4 == 0) {
                iVar.g(this.f4716f);
                this.f4716f = (short) 0;
                if ((this.f4714c & 4) != 0) {
                    return -1L;
                }
                i3 = this.d;
                int a3 = C0530j.a(iVar);
                this.f4715e = a3;
                this.f4713b = a3;
                byte a4 = (byte) (iVar.a() & 255);
                this.f4714c = (byte) (iVar.a() & 255);
                Logger logger = C0530j.f4727a;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(AbstractC0527g.a(true, this.d, this.f4713b, a4, this.f4714c));
                }
                e3 = iVar.e() & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                this.d = e3;
                if (a4 != 9) {
                    C0530j.c("%s != TYPE_CONTINUATION", Byte.valueOf(a4));
                    throw null;
                }
            } else {
                long b3 = iVar.b(dVar, Math.min(j3, i4));
                if (b3 == -1) {
                    return -1L;
                }
                this.f4715e -= (int) b3;
                return b3;
            }
        } while (e3 == i3);
        C0530j.c("TYPE_CONTINUATION streamId changed", new Object[0]);
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
