package Y1;

import a.AbstractC0221a;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class W extends Y {

    /* renamed from: e  reason: collision with root package name */
    public final X f2435e;

    public W(String str, X x3) {
        super(x3, str, false);
        if (!str.endsWith("-bin")) {
            AbstractC0832d.h(x3, "marshaller");
            this.f2435e = x3;
            return;
        }
        throw new IllegalArgumentException(AbstractC0221a.q("ASCII header is named %s.  Only binary headers may end with %s", str, "-bin"));
    }

    @Override // Y1.Y
    public final Object a(byte[] bArr) {
        return this.f2435e.g(new String(bArr, E0.c.f486a));
    }

    @Override // Y1.Y
    public final byte[] b(Object obj) {
        String a3 = this.f2435e.a(obj);
        AbstractC0832d.h(a3, "null marshaller.toAsciiString()");
        return a3.getBytes(E0.c.f486a);
    }
}
