package a1;

import java.util.HashMap;
import java.util.List;
/* renamed from: a1.o  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0237o extends AbstractC0230h {
    public final Z0.l d;

    public C0237o(Z0.h hVar, Z0.l lVar, C0235m c0235m, List list) {
        super(hVar, c0235m, list);
        this.d = lVar;
    }

    @Override // a1.AbstractC0230h
    public final C0228f a(Z0.k kVar, C0228f c0228f, J0.q qVar) {
        j(kVar);
        if (!this.f2697b.b(kVar)) {
            return c0228f;
        }
        HashMap h3 = h(qVar, kVar);
        Z0.l lVar = new Z0.l(this.d.b());
        lVar.h(h3);
        kVar.a(kVar.f2655c, lVar);
        kVar.f2657f = 1;
        kVar.f2655c = Z0.n.f2661b;
        return null;
    }

    @Override // a1.AbstractC0230h
    public final void b(Z0.k kVar, C0232j c0232j) {
        j(kVar);
        Z0.l lVar = new Z0.l(this.d.b());
        lVar.h(i(kVar, c0232j.f2703b));
        kVar.a(c0232j.f2702a, lVar);
        kVar.f2657f = 2;
    }

    @Override // a1.AbstractC0230h
    public final C0228f d() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0237o.class != obj.getClass()) {
            return false;
        }
        C0237o c0237o = (C0237o) obj;
        if (e(c0237o) && this.d.equals(c0237o.d) && this.f2698c.equals(c0237o.f2698c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + (f() * 31);
    }

    public final String toString() {
        return "SetMutation{" + g() + ", value=" + this.d + "}";
    }
}
