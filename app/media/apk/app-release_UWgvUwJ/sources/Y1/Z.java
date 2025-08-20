package Y1;

import a.AbstractC0221a;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class Z extends Y {

    /* renamed from: e  reason: collision with root package name */
    public final a0 f2439e;

    public Z(String str, boolean z3, a0 a0Var) {
        super(a0Var, str, z3);
        if (!str.endsWith("-bin")) {
            this.f2439e = a0Var;
            return;
        }
        throw new IllegalArgumentException(AbstractC0221a.q("ASCII header is named %s.  Only binary headers may end with %s", str, "-bin"));
    }

    @Override // Y1.Y
    public final Object a(byte[] bArr) {
        return this.f2439e.h(bArr);
    }

    @Override // Y1.Y
    public final byte[] b(Object obj) {
        byte[] mo0a = this.f2439e.mo0a(obj);
        AbstractC0832d.h(mo0a, "null marshaller.toAsciiString()");
        return mo0a;
    }
}
