package a1;

import p0.AbstractC0708h;
/* renamed from: a1.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0227e extends AbstractC0230h {
    @Override // a1.AbstractC0230h
    public final C0228f a(Z0.k kVar, C0228f c0228f, J0.q qVar) {
        j(kVar);
        if (this.f2697b.b(kVar)) {
            kVar.b(kVar.f2655c);
            kVar.f2657f = 1;
            kVar.f2655c = Z0.n.f2661b;
            return null;
        }
        return c0228f;
    }

    @Override // a1.AbstractC0230h
    public final void b(Z0.k kVar, C0232j c0232j) {
        j(kVar);
        AbstractC0708h.B("Transform results received by DeleteMutation.", c0232j.f2703b.isEmpty(), new Object[0]);
        kVar.b(c0232j.f2702a);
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
        if (obj != null && C0227e.class == obj.getClass()) {
            return e((C0227e) obj);
        }
        return false;
    }

    public final int hashCode() {
        return f();
    }

    public final String toString() {
        return "DeleteMutation{" + g() + "}";
    }
}
