package W0;

import java.util.List;
import n1.H0;
import p0.AbstractC0708h;
import y.V;
/* renamed from: W0.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0130c {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1842a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1843b;

    public C0130c(List list, boolean z3) {
        this.f1843b = list;
        this.f1842a = z3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List, java.lang.Object] */
    public final int a(List list, Z0.k kVar) {
        boolean z3;
        boolean z4;
        int b3;
        ?? r02 = this.f1843b;
        if (r02.size() <= list.size()) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Bound has more components than query's orderBy", z3, new Object[0]);
        int i3 = 0;
        for (int i4 = 0; i4 < r02.size(); i4++) {
            A a3 = (A) list.get(i4);
            H0 h02 = (H0) r02.get(i4);
            if (a3.f1767b.equals(Z0.j.f2651b)) {
                AbstractC0708h.B("Bound has a non-key value where the key path is being used %s", Z0.o.i(h02), h02);
                b3 = Z0.h.c(h02.O()).compareTo(kVar.f2653a);
            } else {
                H0 f3 = kVar.f2656e.f(a3.f1767b);
                if (f3 != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                AbstractC0708h.B("Field should exist since document matched the orderBy already.", z4, new Object[0]);
                b3 = Z0.o.b(h02, f3);
            }
            if (V.c(a3.f1766a, 2)) {
                b3 *= -1;
            }
            i3 = b3;
            if (i3 != 0) {
                break;
            }
        }
        return i3;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List, java.lang.Object] */
    public final String b() {
        StringBuilder sb = new StringBuilder();
        boolean z3 = true;
        for (H0 h02 : this.f1843b) {
            if (!z3) {
                sb.append(",");
            }
            H0 h03 = Z0.o.f2663a;
            StringBuilder sb2 = new StringBuilder();
            Z0.o.a(sb2, h02);
            sb.append(sb2.toString());
            z3 = false;
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List, java.lang.Object] */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0130c.class != obj.getClass()) {
            return false;
        }
        C0130c c0130c = (C0130c) obj;
        if (this.f1842a == c0130c.f1842a && this.f1843b.equals(c0130c.f1843b)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List, java.lang.Object] */
    public final int hashCode() {
        return this.f1843b.hashCode() + ((this.f1842a ? 1 : 0) * 31);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List, java.lang.Object] */
    public final String toString() {
        StringBuilder sb = new StringBuilder("Bound(inclusive=");
        sb.append(this.f1842a);
        sb.append(", position=");
        int i3 = 0;
        while (true) {
            ?? r22 = this.f1843b;
            if (i3 < r22.size()) {
                if (i3 > 0) {
                    sb.append(" and ");
                }
                H0 h02 = Z0.o.f2663a;
                StringBuilder sb2 = new StringBuilder();
                Z0.o.a(sb2, (H0) r22.get(i3));
                sb.append(sb2.toString());
                i3++;
            } else {
                sb.append(")");
                return sb.toString();
            }
        }
    }
}
