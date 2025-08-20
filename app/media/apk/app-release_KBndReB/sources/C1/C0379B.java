package c1;

import Y1.m0;
import a.AbstractC0221a;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.M;
import p0.AbstractC0708h;
/* renamed from: c1.B  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0379B extends AbstractC0221a {

    /* renamed from: a  reason: collision with root package name */
    public final EnumC0380C f3683a;

    /* renamed from: b  reason: collision with root package name */
    public final M f3684b;

    /* renamed from: c  reason: collision with root package name */
    public final AbstractC0482m f3685c;
    public final m0 d;

    public C0379B(EnumC0380C enumC0380C, M m3, AbstractC0482m abstractC0482m, m0 m0Var) {
        boolean z3;
        if (m0Var != null && enumC0380C != EnumC0380C.f3688c) {
            z3 = false;
        } else {
            z3 = true;
        }
        AbstractC0708h.B("Got cause for a target change that was not a removal", z3, new Object[0]);
        this.f3683a = enumC0380C;
        this.f3684b = m3;
        this.f3685c = abstractC0482m;
        if (m0Var != null && !m0Var.e()) {
            this.d = m0Var;
        } else {
            this.d = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0379B.class != obj.getClass()) {
            return false;
        }
        C0379B c0379b = (C0379B) obj;
        if (this.f3683a != c0379b.f3683a || !this.f3684b.equals(c0379b.f3684b) || !this.f3685c.equals(c0379b.f3685c)) {
            return false;
        }
        m0 m0Var = c0379b.d;
        m0 m0Var2 = this.d;
        if (m0Var2 != null) {
            if (m0Var != null && m0Var2.f2535a.equals(m0Var.f2535a)) {
                return true;
            }
            return false;
        } else if (m0Var == null) {
            return true;
        } else {
            return false;
        }
    }

    public final int hashCode() {
        int i3;
        int hashCode = this.f3684b.hashCode();
        int hashCode2 = (this.f3685c.hashCode() + ((hashCode + (this.f3683a.hashCode() * 31)) * 31)) * 31;
        m0 m0Var = this.d;
        if (m0Var != null) {
            i3 = m0Var.f2535a.hashCode();
        } else {
            i3 = 0;
        }
        return hashCode2 + i3;
    }

    public final String toString() {
        return "WatchTargetChange{changeType=" + this.f3683a + ", targetIds=" + this.f3684b + '}';
    }
}
