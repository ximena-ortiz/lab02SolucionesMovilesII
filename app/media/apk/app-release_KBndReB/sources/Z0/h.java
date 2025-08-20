package Z0;

import Y0.C0176c;
import java.util.Collections;
import java.util.List;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class h implements Comparable {

    /* renamed from: b  reason: collision with root package name */
    public static final C0176c f2646b;

    /* renamed from: c  reason: collision with root package name */
    public static final Q0.e f2647c;

    /* renamed from: a  reason: collision with root package name */
    public final m f2648a;

    static {
        C0176c c0176c = new C0176c(5);
        f2646b = c0176c;
        f2647c = new Q0.e(Collections.emptyList(), c0176c);
    }

    public h(m mVar) {
        AbstractC0708h.B("Not a document key path: %s", e(mVar), mVar);
        this.f2648a = mVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static h b() {
        m eVar;
        List emptyList = Collections.emptyList();
        m mVar = m.f2660b;
        if (emptyList.isEmpty()) {
            eVar = m.f2660b;
        } else {
            eVar = new e(emptyList);
        }
        return new h(eVar);
    }

    public static h c(String str) {
        boolean z3;
        m l3 = m.l(str);
        if (l3.f2642a.size() > 4 && l3.g(0).equals("projects") && l3.g(2).equals("databases") && l3.g(4).equals("documents")) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Tried to parse an invalid key: %s", z3, l3);
        return new h((m) l3.j());
    }

    public static boolean e(m mVar) {
        if (mVar.f2642a.size() % 2 == 0) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(h hVar) {
        return this.f2648a.compareTo(hVar.f2648a);
    }

    public final m d() {
        return (m) this.f2648a.k();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h.class == obj.getClass()) {
            return this.f2648a.equals(((h) obj).f2648a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2648a.hashCode();
    }

    public final String toString() {
        return this.f2648a.c();
    }
}
