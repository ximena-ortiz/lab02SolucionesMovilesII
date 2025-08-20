package Y1;

import x0.AbstractC0832d;
/* renamed from: Y1.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0208m {

    /* renamed from: a  reason: collision with root package name */
    public final EnumC0207l f2521a;

    /* renamed from: b  reason: collision with root package name */
    public final m0 f2522b;

    public C0208m(EnumC0207l enumC0207l, m0 m0Var) {
        this.f2521a = enumC0207l;
        AbstractC0832d.h(m0Var, "status is null");
        this.f2522b = m0Var;
    }

    public static C0208m a(EnumC0207l enumC0207l) {
        boolean z3;
        if (enumC0207l != EnumC0207l.f2500c) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.d("state is TRANSIENT_ERROR. Use forError() instead", z3);
        return new C0208m(enumC0207l, m0.f2523e);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0208m)) {
            return false;
        }
        C0208m c0208m = (C0208m) obj;
        if (!this.f2521a.equals(c0208m.f2521a) || !this.f2522b.equals(c0208m.f2522b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f2521a.hashCode() ^ this.f2522b.hashCode();
    }

    public final String toString() {
        m0 m0Var = this.f2522b;
        boolean e3 = m0Var.e();
        EnumC0207l enumC0207l = this.f2521a;
        if (e3) {
            return enumC0207l.toString();
        }
        return enumC0207l + "(" + m0Var + ")";
    }
}
