package W0;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import n1.H0;
import p0.AbstractC0708h;
/* renamed from: W0.k  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0138k extends AbstractC0139l {

    /* renamed from: a  reason: collision with root package name */
    public final EnumC0137j f1872a;

    /* renamed from: b  reason: collision with root package name */
    public final H0 f1873b;

    /* renamed from: c  reason: collision with root package name */
    public final Z0.j f1874c;

    public C0138k(Z0.j jVar, EnumC0137j enumC0137j, H0 h02) {
        this.f1874c = jVar;
        this.f1872a = enumC0137j;
        this.f1873b = h02;
    }

    public static C0138k e(Z0.j jVar, EnumC0137j enumC0137j, H0 h02) {
        boolean z3;
        boolean equals = jVar.equals(Z0.j.f2651b);
        EnumC0137j enumC0137j2 = EnumC0137j.ARRAY_CONTAINS_ANY;
        EnumC0137j enumC0137j3 = EnumC0137j.ARRAY_CONTAINS;
        EnumC0137j enumC0137j4 = EnumC0137j.NOT_IN;
        EnumC0137j enumC0137j5 = EnumC0137j.IN;
        if (equals) {
            if (enumC0137j == enumC0137j5) {
                return new u(jVar, h02, 0);
            }
            if (enumC0137j == enumC0137j4) {
                return new u(jVar, h02, 1);
            }
            if (enumC0137j != enumC0137j3 && enumC0137j != enumC0137j2) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC0708h.B(enumC0137j.f1871a.concat("queries don't make sense on document keys"), z3, new Object[0]);
            return new u(jVar, enumC0137j, h02);
        } else if (enumC0137j == enumC0137j3) {
            return new C0128a(jVar, enumC0137j3, h02, 1);
        } else {
            if (enumC0137j == enumC0137j5) {
                C0138k c0138k = new C0138k(jVar, enumC0137j5, h02);
                AbstractC0708h.B("InFilter expects an ArrayValue", Z0.o.f(h02), new Object[0]);
                return c0138k;
            } else if (enumC0137j == enumC0137j2) {
                C0128a c0128a = new C0128a(jVar, enumC0137j2, h02, 0);
                AbstractC0708h.B("ArrayContainsAnyFilter expects an ArrayValue", Z0.o.f(h02), new Object[0]);
                return c0128a;
            } else if (enumC0137j == enumC0137j4) {
                C0128a c0128a2 = new C0128a(jVar, enumC0137j4, h02, 2);
                AbstractC0708h.B("NotInFilter expects an ArrayValue", Z0.o.f(h02), new Object[0]);
                return c0128a2;
            } else {
                return new C0138k(jVar, enumC0137j, h02);
            }
        }
    }

    @Override // W0.AbstractC0139l
    public final String a() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1874c.c());
        sb.append(this.f1872a.f1871a);
        H0 h02 = Z0.o.f2663a;
        StringBuilder sb2 = new StringBuilder();
        Z0.o.a(sb2, this.f1873b);
        sb.append(sb2.toString());
        return sb.toString();
    }

    @Override // W0.AbstractC0139l
    public final List b() {
        return Collections.singletonList(this);
    }

    @Override // W0.AbstractC0139l
    public final List c() {
        return Collections.singletonList(this);
    }

    @Override // W0.AbstractC0139l
    public boolean d(Z0.k kVar) {
        H0 f3 = kVar.f2656e.f(this.f1874c);
        EnumC0137j enumC0137j = EnumC0137j.NOT_EQUAL;
        H0 h02 = this.f1873b;
        if (this.f1872a == enumC0137j) {
            if (f3 == null || !g(Z0.o.b(f3, h02))) {
                return false;
            }
            return true;
        } else if (f3 == null || Z0.o.l(f3) != Z0.o.l(h02) || !g(Z0.o.b(f3, h02))) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C0138k)) {
            return false;
        }
        C0138k c0138k = (C0138k) obj;
        if (this.f1872a != c0138k.f1872a || !this.f1874c.equals(c0138k.f1874c) || !this.f1873b.equals(c0138k.f1873b)) {
            return false;
        }
        return true;
    }

    public final boolean f() {
        return Arrays.asList(EnumC0137j.LESS_THAN, EnumC0137j.LESS_THAN_OR_EQUAL, EnumC0137j.GREATER_THAN, EnumC0137j.GREATER_THAN_OR_EQUAL, EnumC0137j.NOT_EQUAL, EnumC0137j.NOT_IN).contains(this.f1872a);
    }

    public final boolean g(int i3) {
        EnumC0137j enumC0137j = this.f1872a;
        int ordinal = enumC0137j.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                if (i3 >= 0) {
                                    return true;
                                }
                                return false;
                            }
                            AbstractC0708h.r("Unknown FieldFilter operator: %s", enumC0137j);
                            throw null;
                        } else if (i3 > 0) {
                            return true;
                        } else {
                            return false;
                        }
                    } else if (i3 != 0) {
                        return true;
                    } else {
                        return false;
                    }
                } else if (i3 == 0) {
                    return true;
                } else {
                    return false;
                }
            } else if (i3 <= 0) {
                return true;
            } else {
                return false;
            }
        } else if (i3 < 0) {
            return true;
        } else {
            return false;
        }
    }

    public final int hashCode() {
        int hashCode = this.f1874c.hashCode();
        return this.f1873b.hashCode() + ((hashCode + ((this.f1872a.hashCode() + 1147) * 31)) * 31);
    }

    public final String toString() {
        return a();
    }
}
