package Z0;

import d1.r;
import java.util.ArrayList;
import java.util.List;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public abstract class e implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public final List f2642a;

    public e(List list) {
        this.f2642a = list;
    }

    public final e a(e eVar) {
        ArrayList arrayList = new ArrayList(this.f2642a);
        arrayList.addAll(eVar.f2642a);
        return e(arrayList);
    }

    public final e b(String str) {
        ArrayList arrayList = new ArrayList(this.f2642a);
        arrayList.add(str);
        return e(arrayList);
    }

    public abstract String c();

    @Override // java.lang.Comparable
    /* renamed from: d */
    public final int compareTo(e eVar) {
        boolean z3;
        boolean z4;
        int size = this.f2642a.size();
        int size2 = eVar.f2642a.size();
        for (int i3 = 0; i3 < size && i3 < size2; i3++) {
            String g3 = g(i3);
            String g4 = eVar.g(i3);
            int i4 = 1;
            if (g3.startsWith("__id") && g3.endsWith("__")) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (g4.startsWith("__id") && g4.endsWith("__")) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z3 && !z4) {
                i4 = -1;
            } else if (z3 || !z4) {
                if (z3 && z4) {
                    i4 = Long.compare(Long.parseLong(g3.substring(4, g3.length() - 2)), Long.parseLong(g4.substring(4, g4.length() - 2)));
                } else {
                    i4 = r.f(g3, g4);
                }
            }
            if (i4 != 0) {
                return i4;
            }
        }
        return r.d(size, size2);
    }

    public abstract e e(List list);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof e) && compareTo((e) obj) == 0) {
            return true;
        }
        return false;
    }

    public final String f() {
        List list = this.f2642a;
        return (String) list.get(list.size() - 1);
    }

    public final String g(int i3) {
        return (String) this.f2642a.get(i3);
    }

    public final boolean h() {
        if (this.f2642a.size() == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2642a.hashCode() + ((getClass().hashCode() + 37) * 37);
    }

    public final boolean i(e eVar) {
        List list = this.f2642a;
        if (list.size() > eVar.f2642a.size()) {
            return false;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!g(i3).equals(eVar.g(i3))) {
                return false;
            }
        }
        return true;
    }

    public final e j() {
        boolean z3;
        List list = this.f2642a;
        int size = list.size();
        if (size >= 5) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Can't call popFirst with count > length() (%d > %d)", z3, 5, Integer.valueOf(size));
        return new e(list.subList(5, size));
    }

    public final e k() {
        List list = this.f2642a;
        return e(list.subList(0, list.size() - 1));
    }

    public final String toString() {
        return c();
    }
}
