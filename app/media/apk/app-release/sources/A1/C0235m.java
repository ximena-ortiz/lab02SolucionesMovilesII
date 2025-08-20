package a1;

import p0.AbstractC0708h;
/* renamed from: a1.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0235m {

    /* renamed from: c  reason: collision with root package name */
    public static final C0235m f2706c = new C0235m(null, null);

    /* renamed from: a  reason: collision with root package name */
    public final Z0.n f2707a;

    /* renamed from: b  reason: collision with root package name */
    public final Boolean f2708b;

    public C0235m(Z0.n nVar, Boolean bool) {
        boolean z3;
        if (nVar != null && bool != null) {
            z3 = false;
        } else {
            z3 = true;
        }
        AbstractC0708h.B("Precondition can specify \"exists\" or \"updateTime\" but not both", z3, new Object[0]);
        this.f2707a = nVar;
        this.f2708b = bool;
    }

    public static C0235m a(boolean z3) {
        return new C0235m(null, Boolean.valueOf(z3));
    }

    public final boolean b(Z0.k kVar) {
        boolean z3;
        Z0.n nVar = this.f2707a;
        if (nVar != null) {
            if (!kVar.d() || !kVar.f2655c.equals(nVar)) {
                return false;
            }
            return true;
        }
        Boolean bool = this.f2708b;
        if (bool != null) {
            if (bool.booleanValue() != kVar.d()) {
                return false;
            }
            return true;
        }
        if (nVar == null && bool == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Precondition should be empty", z3, new Object[0]);
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0235m.class != obj.getClass()) {
            return false;
        }
        C0235m c0235m = (C0235m) obj;
        Z0.n nVar = c0235m.f2707a;
        Z0.n nVar2 = this.f2707a;
        if (nVar2 == null ? nVar != null : !nVar2.equals(nVar)) {
            return false;
        }
        Boolean bool = c0235m.f2708b;
        Boolean bool2 = this.f2708b;
        if (bool2 != null) {
            return bool2.equals(bool);
        }
        if (bool == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i3;
        int i4 = 0;
        Z0.n nVar = this.f2707a;
        if (nVar != null) {
            i3 = nVar.f2662a.hashCode();
        } else {
            i3 = 0;
        }
        int i5 = i3 * 31;
        Boolean bool = this.f2708b;
        if (bool != null) {
            i4 = bool.hashCode();
        }
        return i5 + i4;
    }

    public final String toString() {
        Boolean bool = this.f2708b;
        Z0.n nVar = this.f2707a;
        if (nVar == null && bool == null) {
            return "Precondition{<none>}";
        }
        if (nVar != null) {
            return "Precondition{updateTime=" + nVar + "}";
        } else if (bool != null) {
            return "Precondition{exists=" + bool + "}";
        } else {
            AbstractC0708h.r("Invalid Precondition", new Object[0]);
            throw null;
        }
    }
}
