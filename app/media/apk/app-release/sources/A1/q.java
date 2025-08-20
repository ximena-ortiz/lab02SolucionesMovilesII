package a1;

import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class q extends AbstractC0230h {
    @Override // a1.AbstractC0230h
    public final C0228f a(Z0.k kVar, C0228f c0228f, J0.q qVar) {
        AbstractC0708h.r("VerifyMutation should only be used in Transactions.", new Object[0]);
        throw null;
    }

    @Override // a1.AbstractC0230h
    public final void b(Z0.k kVar, C0232j c0232j) {
        AbstractC0708h.r("VerifyMutation should only be used in Transactions.", new Object[0]);
        throw null;
    }

    @Override // a1.AbstractC0230h
    public final C0228f d() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q.class == obj.getClass()) {
            return e((q) obj);
        }
        return false;
    }

    public final int hashCode() {
        return f();
    }

    public final String toString() {
        return "VerifyMutation{" + g() + "}";
    }
}
