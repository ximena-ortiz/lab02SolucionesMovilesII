package Z0;

import W0.z;
/* loaded from: classes.dex */
public final class f implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public final String f2643a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2644b;

    public f(String str, String str2) {
        this.f2643a = str;
        this.f2644b = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        f fVar = (f) obj;
        int compareTo = this.f2643a.compareTo(fVar.f2643a);
        if (compareTo == 0) {
            return this.f2644b.compareTo(fVar.f2644b);
        }
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f2643a.equals(fVar.f2643a) && this.f2644b.equals(fVar.f2644b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2644b.hashCode() + (this.f2643a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DatabaseId(");
        sb.append(this.f2643a);
        sb.append(", ");
        return z.h(sb, this.f2644b, ")");
    }
}
